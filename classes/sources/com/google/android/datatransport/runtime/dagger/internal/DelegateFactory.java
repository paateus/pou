package com.google.android.datatransport.runtime.dagger.internal;

import defpackage.zr3;
import javax.inject.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DelegateFactory<T> implements Factory<T> {
    public Provider a;

    @Override // javax.inject.Provider
    public Object get() {
        Provider provider = this.a;
        if (provider != null) {
            return provider.get();
        }
        zr3.a();
        return null;
    }
}
