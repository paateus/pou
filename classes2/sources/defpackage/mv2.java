package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class mv2 {
    public static final mv2 a = new mv2();
    public static final ThreadLocal b = nv2.a(new ot2("ThreadLocalEventLoop"));

    public final qc0 a() {
        return (qc0) b.get();
    }

    public final qc0 b() {
        ThreadLocal threadLocal = b;
        qc0 qc0Var = (qc0) threadLocal.get();
        if (qc0Var != null) {
            return qc0Var;
        }
        qc0 qc0VarA = tc0.a();
        threadLocal.set(qc0VarA);
        return qc0VarA;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(qc0 qc0Var) {
        b.set(qc0Var);
    }
}
