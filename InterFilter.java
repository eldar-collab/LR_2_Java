package com.cherepanov.diplom.filters.impl;

import com.cherepanov.diplom.service.SlidingWindow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InterFilter implements DigitalFilter {

    Logger LOG = LoggerFactory.getLogger(InterFilter.class);

    private int[][] imagePixels;
    private ImageImpl image;
    private final SlidingWindow slidingWindow;

    public InterFilter(SlidingWindowImpl slidingWindow, ImageImpl image) {
        this.slidingWindow = slidingWindow;
        this.image = image;
    }

    public void setImagePixels(int[][] imagePixels) {
        this.imagePixels = imagePixels;
    }
}