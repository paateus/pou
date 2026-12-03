package defpackage;

import defpackage.on0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class vh0 {
    public static final mh0 a(mh0 mh0Var, int i, qn qnVar) {
        if (i < 0 && i != -2 && i != -1) {
            d23.a("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i);
            return null;
        }
        if (i == -1 && qnVar != qn.a) {
            kn.a("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == -1) {
            qnVar = qn.b;
            i = 0;
        }
        int i2 = i;
        qn qnVar2 = qnVar;
        if (mh0Var instanceof on0) {
            return on0.a.a((on0) mh0Var, null, i2, qnVar2, 1, null);
        }
        return new gs(mh0Var, null, i2, qnVar2, 2, null);
    }

    public static /* synthetic */ mh0 b(mh0 mh0Var, int i, qn qnVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            qnVar = qn.a;
        }
        return rh0.c(mh0Var, i, qnVar);
    }
}
