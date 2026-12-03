package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class vx extends rx {
    public final v21 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx(v41 v41Var, v21 v21Var) {
        super(v41Var);
        v41Var.getClass();
        v21Var.getClass();
        this.c = v21Var;
    }

    @Override // defpackage.rx
    public void b() {
        n(true);
        this.d++;
    }

    @Override // defpackage.rx
    public void c() {
        n(false);
        j("\n");
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            j(this.c.e().i());
        }
    }

    @Override // defpackage.rx
    public void o() {
        e(' ');
    }

    @Override // defpackage.rx
    public void p() {
        this.d--;
    }
}
