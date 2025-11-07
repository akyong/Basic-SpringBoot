package com.bobby.demo.common;

import org.springframework.stereotype.Component;

/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of demo2.
 * Licensed under the MIT License.
 */

@Component
public class CricketCoach implements Coach {

    @Override
    public String getDailyWorkout() {
        return "Practice fast bowling for 15 minutes!!~";
    }
}
