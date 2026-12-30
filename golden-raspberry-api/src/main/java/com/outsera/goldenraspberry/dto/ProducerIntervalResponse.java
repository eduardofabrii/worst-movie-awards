package com.outsera.goldenraspberry.dto;

public record ProducerIntervalResponse(
        String producer, int interval, int previousWin, int followingWin
) {}