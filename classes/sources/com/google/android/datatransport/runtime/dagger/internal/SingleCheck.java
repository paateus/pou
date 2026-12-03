package com.google.android.datatransport.runtime.dagger.internal;

import javax.inject.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SingleCheck<T> implements Provider<T> {
    public static final Object c = new Object();
    public volatile Provider a;
    public volatile Object b;

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        Provider provider = this.a;
        if (provider == null) {
            return this.b;
        }
        Object obj2 = provider.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
