package com.mondessin.app.core;

public abstract class AClonable implements IForme {
    public AClonable clone() throws CloneNotSupportedException {
        return (AClonable) super.clone();
    }

}