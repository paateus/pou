package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qv2 {
    public final a20 a;
    public final Object[] b;
    public final hv2[] c;
    public int d;

    public qv2(a20 a20Var, int i) {
        this.a = a20Var;
        this.b = new Object[i];
        this.c = new hv2[i];
    }

    public final void a(hv2 hv2Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        hv2[] hv2VarArr = this.c;
        this.d = i + 1;
        hv2Var.getClass();
        hv2VarArr[i] = hv2Var;
    }

    public final void b(a20 a20Var) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            hv2 hv2Var = this.c[length];
            hv2Var.getClass();
            hv2Var.restoreThreadContext(a20Var, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
