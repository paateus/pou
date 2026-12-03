package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sb3 extends cv2 {
    public int o;
    public m32 p;

    public sb3(fn1 fn1Var, int i, m32 m32Var) {
        super(fn1Var, 440, 100, String.valueOf(i), true);
        this.o = i;
        this.p = m32Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.F3(this.o, true);
        this.d.j();
        m32 m32Var = this.p;
        if (m32Var != null) {
            m32Var.q0();
        }
    }
}
