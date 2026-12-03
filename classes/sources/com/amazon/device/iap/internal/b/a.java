package com.amazon.device.iap.internal.b;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class a extends RuntimeException {
    private final String a;
    private final String b;

    public a(String str, String str2, Throwable th) {
        super(th);
        this.a = str;
        this.b = str2;
    }

    public String a() {
        return this.a;
    }
}
