package com.google.android.gms.internal.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzi {
    public final Class a;
    public final Object b;

    public zzi(Class cls, Object obj) {
        this.a = cls;
        this.b = obj;
    }

    public static zzi a(Class cls, Object obj) {
        return new zzi(cls, obj);
    }

    public final Class b() {
        return this.a;
    }

    public final Object c() {
        return this.b;
    }

    public /* synthetic */ zzi(Class cls, Object obj, byte[] bArr) {
        this(cls, obj);
    }
}
