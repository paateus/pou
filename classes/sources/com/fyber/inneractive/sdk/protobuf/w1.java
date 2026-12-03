package com.fyber.inneractive.sdk.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w1 implements b2 {
    public final b2[] a;

    public w1(b2... b2VarArr) {
        this.a = b2VarArr;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.b2
    public final boolean a(Class cls) {
        for (b2 b2Var : this.a) {
            if (b2Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.b2
    public final r2 b(Class cls) {
        for (b2 b2Var : this.a) {
            if (b2Var.a(cls)) {
                return b2Var.b(cls);
            }
        }
        nk.a("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
