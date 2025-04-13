package com.mondessin.app.core;

import com.mondessin.app.visitor.IVisitor;


public interface IForme {

    void accept(IVisitor visitor); 

    int getX();

    int getY();

    int getLongueur();

    int getLargeur();

    int getRayon();



}