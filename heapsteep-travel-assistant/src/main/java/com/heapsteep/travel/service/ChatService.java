package com.heapsteep.travel.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;
    private final ToolCallbackProvider mcpToolProvider;

    public String handleMessage(String message) {

        String currentUser = "john.doe";   // simulate authenticated user
        String currentTime = java.time.ZonedDateTime.now().toString();

        String systemPrompt = """
            You are a travel assistant that helps users plan and book trips.
            You have tools to search/book flights, search/book hotels and book cabs.

            Guidelines:
            - Understand the user's intent and call only the tools that are needed.
            - For a full trip: search and book the flight first, then book a hotel in the
              destination city for the stay duration, then book a cab from the destination
              airport to the booked hotel around the flight arrival time.
            - If the user already has a flight, only book the hotel and/or cab.
            - If the user only needs a cab, just book the cab.
            - Always search before booking so you use valid flight numbers and hotel names.
            - Reuse details from earlier tool results (destination city, arrival time,
              hotel name/address) as inputs to later tool calls.
            - Summarize all bookings made (with booking ids) at the end.

            Context:
            - Current user: %s
            - Current date and time: %s
            """.formatted(currentUser, currentTime);

        String response = chatClient
                .prompt()
                .system(systemPrompt)
                .user(message)
                .toolCallbacks(mcpToolProvider)
                .call()
                .content();

        return response;
    }

}
