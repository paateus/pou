package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class q21 extends cv2 {
    public df1 o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public a() {
        }

        public void a(boolean z) {
            q21 q21Var = q21.this;
            if (z) {
                ((l60) q21Var).d.I(new hf1(((l60) q21.this).b, ((l60) q21.this).c, ((l60) q21.this).d, ((l60) q21.this).a, q21.this.o));
            } else {
                ((l60) q21Var).b.N3(App.k3(xz1.j));
            }
        }
    }

    public q21(fn1 fn1Var, df1 df1Var) {
        super(fn1Var, 440, 100, fn1Var.a.getString(xz1.H2), true);
        this.o = df1Var;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.v1(new a());
    }
}
