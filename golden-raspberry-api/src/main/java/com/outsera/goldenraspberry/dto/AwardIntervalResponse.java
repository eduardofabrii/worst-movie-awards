package com.outsera.goldenraspberry.dto;

import java.util.List;

public record AwardIntervalResponse(
        List<ProducerIntervalResponse> min, List<ProducerIntervalResponse> max
) {}