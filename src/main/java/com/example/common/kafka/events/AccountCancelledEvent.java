package com.example.common.kafka.events;

public record AccountCancelledEvent(String accountId, String reason) {}

