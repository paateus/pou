package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x1 {
    public static final v1 b = new v1();
    public final b2 a;

    public x1() {
        b2 b2Var;
        try {
            b2Var = (b2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            b2Var = b;
        }
        w1 w1Var = new w1(r0.a, b2Var);
        Charset charset = l1.a;
        this.a = w1Var;
    }
}
