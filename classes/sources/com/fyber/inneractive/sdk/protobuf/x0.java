package com.fyber.inneractive.sdk.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x0 extends e0 {
    public final d2 a;
    public final Object b;
    public final d2 c;
    public final w0 d;

    public x0(d2 d2Var, Object obj, d2 d2Var2, w0 w0Var) {
        if (d2Var == null) {
            kn.a("Null containingTypeDefaultInstance");
            throw null;
        }
        if (w0Var.c == j4.MESSAGE && d2Var2 == null) {
            kn.a("Null messageDefaultInstance");
            throw null;
        }
        this.a = d2Var;
        this.b = obj;
        this.c = d2Var2;
        this.d = w0Var;
    }
}
