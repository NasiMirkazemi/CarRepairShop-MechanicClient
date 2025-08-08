package com.example.mymechanic.interceptor;

import com.example.mymechanic.context.MechanicRequestContext;
import com.example.mymechanic.dto.LoginResponse;
import com.example.mymechanic.service.CoreCallerService;
import com.example.mymechanic.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtInterceptor implements ClientHttpRequestInterceptor {
    private final RedisService redisService;
    private final UserIdHolder userIdHolder;
    private final CoreCallerService coreCallerService;
    /*
    ✅ What is a ClientHttpRequestInterceptor?
    Definition:
    A ClientHttpRequestInterceptor is an interface in Spring used with RestTemplate (or WebClient has a similar concept).
    It intercepts outgoing HTTP requests that your app sends out as a client to other services.
    It’s like a filter, but for HTTP requests your app sends, not the ones it receives.
⸻
    ✅ Why do we use it?
    When your application acts as a client (like your Mechanic App talking to the Core App):
    •	You often need to add headers (like JWT tokens).
    •	Or log outgoing requests.
    •	Or retry requests on failure.
    •	Or measure performance.
    •	Or modify the request body.
    ✅ The 3 parts of the method:
    Part                                   Purpose
    HttpRequest request                    The actual request object before it’s sent (URL, headers, method).
    byte[] body                            The request body in bytes, if any (for POST/PUT).
    ClientHttpRequestExecution execution   The thing that actually executes the request. You must call execution.
                                           execute(...) to send it!
*/


    @Override
    public ClientHttpResponse intercept(HttpRequest request
            , byte[] body
            , ClientHttpRequestExecution execution) throws IOException {
        if (userIdHolder.hasUseId()) {
            Integer userId = userIdHolder.getUserId();
            String token = redisService.getCurrentToken(userId);
            if (token != null) {
                request.getHeaders().add("Authorization", "Bearer " + token);
            }
        }
        ClientHttpResponse response = execution.execute(request, body);
        if (response.getStatusCode() == HttpStatus.UNAUTHORIZED) {
            response.close();
            try {
                LoginResponse loginResponse = coreCallerService.refreshToken();
                request.getHeaders().set("Authorization", "Bearer " + loginResponse.getAccessToken());
                return execution.execute(request, body);
            } catch (Exception e) {
                if (userIdHolder.hasUseId()) {
                    redisService.deleteToken(userIdHolder.getUserId());
                }
                throw new RuntimeException("Token refresh failed", e);
            }
        }
        return response;
    }

}
