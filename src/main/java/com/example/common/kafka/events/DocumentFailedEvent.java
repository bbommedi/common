package com.example.common.kafka.events;

public record DocumentFailedEvent(String accountId, String reason) {}

