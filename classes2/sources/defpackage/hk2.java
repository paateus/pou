package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class hk2 {
    public static final ot2 a = new ot2("NO_VALUE");

    public static final kg1 a(int i, int i2, qn qnVar) {
        if (i < 0) {
            d23.a("replay cannot be negative, but was ", i);
            return null;
        }
        if (i2 < 0) {
            d23.a("extraBufferCapacity cannot be negative, but was ", i2);
            return null;
        }
        if (i <= 0 && i2 <= 0 && qnVar != qn.a) {
            dn1.a("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", qnVar);
            return null;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new gk2(i, i3, qnVar);
    }

    public static /* synthetic */ kg1 b(int i, int i2, qn qnVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            qnVar = qn.a;
        }
        return a(i, i2, qnVar);
    }

    public static final mh0 e(fk2 fk2Var, a20 a20Var, int i, qn qnVar) {
        return ((i == 0 || i == -3) && qnVar == qn.a) ? fk2Var : new gs(fk2Var, a20Var, i, qnVar);
    }

    public static final Object f(Object[] objArr, long j) {
        return objArr[((int) j) & (objArr.length - 1)];
    }

    public static final void g(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }
}
