package com.example.mymechanic.events;

/*
@Component
@RequiredArgsConstructor
public class AssignmentKafkaConsumer {
    private final SimpMessagingTemplate simpMessagingTemplate;

    @Value("${kafka.topic.assignment-new}")
    private String assignmentNewTopic;


    @KafkaListener(
            topics = "#{'${kafka.topic.assignment-new}'}", // must match the topic from the Core app
            groupId = "mechanic-group", // same group ID you configured
            containerFactory = "kafkaListenerContainerFactory")
//•containerFactory: refers to the bean name kafkaListenerContainerFactory from your config
    public void listen(AssignmentMessage assignmentMessage) {
        String username=assignmentMessage.getUsername();
        simpMessagingTemplate.convertAndSendToUser(username,"/queue/assignments",assignmentMessage);

    }
}
*/
