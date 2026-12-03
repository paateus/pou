package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k91 {
    public static final void a(int i) {
        if (i >= 1) {
            return;
        }
        d23.a("Expected positive parallelism level, but got ", i);
    }

    public static final h20 b(h20 h20Var, String str) {
        return str != null ? new ti1(h20Var, str) : h20Var;
    }
}
