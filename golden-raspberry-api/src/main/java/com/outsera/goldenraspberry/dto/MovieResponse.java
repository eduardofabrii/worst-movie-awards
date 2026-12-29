package com.outsera.goldenraspberry.dto;

import java.util.List;

public record MovieResponse(
        String title, int year, List<String> studios, List<String> producers, boolean winner
) {}