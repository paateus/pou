package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i70 implements up {
    public final h70 a;

    public i70(h70 h70Var) {
        this.a = h70Var;
    }

    @Override // defpackage.up
    public void f(Throwable th) {
        this.a.e();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }
}
