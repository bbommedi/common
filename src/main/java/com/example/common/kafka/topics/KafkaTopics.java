package com.example.common.kafka.topics;

public final class KafkaTopics {
    private KafkaTopics() {}

    public static final String ACCOUNT_CREATED    = "account.created.event";
    public static final String DOCUMENT_GENERATED = "document.generated.event";
    public static final String DOCUMENT_FAILED    = "document.failed.event";
    public static final String NOTIFICATION_SENT  = "notification.sent.event";
    public static final String ACCOUNT_CANCELLED  = "account.cancelled.event";
}
