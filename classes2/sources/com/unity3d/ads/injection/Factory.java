package com.unity3d.ads.injection;

import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Factory<T> implements g81 {
    private final lm0 initializer;

    public Factory(lm0 lm0Var) {
        lm0Var.getClass();
        this.initializer = lm0Var;
    }

    public T getValue() {
        return (T) this.initializer.invoke();
    }

    public boolean isInitialized() {
        return false;
    }
}
