package com.example.common.kafka.events;

public record NotificationSentEvent(String accountId, String channel) {}

