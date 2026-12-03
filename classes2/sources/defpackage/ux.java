package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ux extends rx {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux(v41 v41Var, boolean z) {
        super(v41Var);
        v41Var.getClass();
        this.c = z;
    }

    @Override // defpackage.rx
    public void d(byte b) {
        boolean z = this.c;
        String strF = xy2.f(xy2.c(b));
        if (z) {
            m(strF);
        } else {
            j(strF);
        }
    }

    @Override // defpackage.rx
    public void h(int i) {
        boolean z = this.c;
        String string = Long.toString(gz2.c(i) & 4294967295L, 10);
        if (z) {
            m(string);
        } else {
            j(string);
        }
    }

    @Override // defpackage.rx
    public void i(long j) {
        boolean z = this.c;
        long jC = lz2.c(j);
        if (z) {
            m(w.a(jC, 10));
        } else {
            j(w.a(jC, 10));
        }
    }

    @Override // defpackage.rx
    public void k(short s) {
        boolean z = this.c;
        String strF = rz2.f(rz2.c(s));
        if (z) {
            m(strF);
        } else {
            j(strF);
        }
    }
}
