package com.coriander.sample.designpatterns.decorator.classic;

public abstract class ChargeDecorator implements Chargeable {

    protected final Chargeable inner;

    protected ChargeDecorator(Chargeable inner) {
        this.inner = inner;
    }

    @Override
    public String id() {
        return inner.id();
    }
}
