package com.example.common.kafka.events;

public record DocumentGeneratedEvent(String accountId, String documentPath) {}
