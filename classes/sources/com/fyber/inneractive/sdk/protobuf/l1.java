package com.fyber.inneractive.sdk.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class l1 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static z0 a(Object obj, Object obj2) {
        d2 d2Var = (d2) obj2;
        t0 t0Var = (t0) ((d2) obj).toBuilder();
        if (!t0Var.a.getClass().isInstance(d2Var)) {
            kn.a("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        t0Var.c();
        t0.a(t0Var.b, (z0) ((b) d2Var));
        return t0Var.b();
    }

    public static String a(byte[] bArr) {
        return new String(bArr, a);
    }
}
