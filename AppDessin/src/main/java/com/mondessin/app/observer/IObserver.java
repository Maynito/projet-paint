package com.mondessin.app.observer;

import com.mondessin.app.core.AForme;

import java.awt.Canvas;

public interface IObserver {
    void update(AForme forme, Canvas canvas);
}
