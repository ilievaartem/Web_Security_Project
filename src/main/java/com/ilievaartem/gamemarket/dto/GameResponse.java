package com.ilievaartem.gamemarket.dto;

import java.time.LocalDateTime;

public record GameResponse(
        Long id,
        String title,
        String platform,
        double price,
        String seller,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String createdBy,
        String updatedBy
) {}
