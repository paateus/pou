package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class a30 extends cv2 {
    public df1 o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public a() {
        }

        public void a(boolean z) {
            a30 a30Var = a30.this;
            if (!z) {
                ((l60) a30Var).b.N3(App.k3(xz1.j));
                return;
            }
            a30Var.o.e();
            ((l60) a30.this).d.I(new ef1(((l60) a30.this).b, ((l60) a30.this).c, ((l60) a30.this).d, ((l60) a30.this).a, a30.this.o, (ff1) a30.this.o.a(0, af1.b(), a30.this.o.c(), true), new ArrayList()));
        }
    }

    public a30(fn1 fn1Var, df1 df1Var) {
        super(fn1Var, 440, 100, fn1Var.a.getString(xz1.l0), true);
        this.o = df1Var;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.v1(new a());
    }
}
