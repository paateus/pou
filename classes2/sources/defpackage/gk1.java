package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class gk1 extends q71 {
    public do0 p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements a23 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: gk1$a$a, reason: collision with other inner class name */
        public class C0026a implements jo0 {
            public C0026a() {
            }

            public void a(io0 io0Var) {
                ((l60) gk1.this).d.I(gk1.this.p.v().z(((l60) gk1.this).b, ((l60) gk1.this).c, ((l60) gk1.this).d, ((l60) gk1.this).a, io0Var));
                ko0 ko0Var = new ko0(((l60) gk1.this).a, io0Var);
                ((l60) gk1.this).a.M(ko0Var, 1);
                ko0Var.l();
            }
        }

        public a() {
        }

        public void a(y13 y13Var) {
            ((l60) gk1.this).b.h.e0(y13Var, gk1.this.p, new C0026a());
        }
    }

    public gk1(fn1 fn1Var, do0 do0Var) {
        super(fn1Var, 440, 100, App.X1(xz1.m3), n23.t("icons/more.png"), true);
        this.p = do0Var;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        g33 g33Var = ((l60) this).d;
        App app = ((l60) this).b;
        zp2 zp2Var = ((l60) this).c;
        g33Var.I(new wl0(app, zp2Var, g33Var, ((l60) this).a, zp2Var.b, true, new a()));
    }
}
