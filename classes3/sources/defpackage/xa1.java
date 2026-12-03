package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xa1 extends l60 {
    public o1 j;
    public cz2 k;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: xa1$a$a, reason: collision with other inner class name */
        public class C0026a implements m32 {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: xa1$a$a$a, reason: collision with other inner class name */
            public class C0027a implements m32 {
                public C0027a() {
                }

                @Override // defpackage.m32
                public void q0() {
                    xa1.this.b.A3(false);
                }
            }

            public C0026a() {
            }

            @Override // defpackage.m32
            public void q0() {
                xa1.this.b.h.c0(new C0027a());
            }
        }

        public a() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            if (z) {
                xa1.this.b.B3(true, xa1.this.b.j.d, false, true, new C0026a());
            }
        }
    }

    public xa1(fn1 fn1Var, o1 o1Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = o1Var;
        cz2 cz2Var = new cz2(App.X1(xz1.Z2), 25, -256, ((j60) fn1Var).a.z, this.e * 420.0f);
        this.k = cz2Var;
        cz2Var.h((this.h / 2.0f) - (cz2Var.l / 2.0f), this.e * 20.0f);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.b(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.k.k(f, f2)) {
            this.b.m.d(ap2.B);
            App app = this.b;
            app.V3(app.getString(xz1.b3), this.b.getString(xz1.a3) + ":\n" + this.j.k, new a());
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
