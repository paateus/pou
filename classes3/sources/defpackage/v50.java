package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class v50 extends l60 {
    public o1 j;
    public cz2 k;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: v50$a$a, reason: collision with other inner class name */
        public class C0021a implements hr2 {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: v50$a$a$a, reason: collision with other inner class name */
            public class C0022a implements m32 {
                public C0022a() {
                }

                @Override // defpackage.m32
                public void q0() {
                    v50.this.b.A3(false);
                }
            }

            public C0021a() {
            }

            public boolean a(String str) {
                if (!str.equals("delete")) {
                    return false;
                }
                v50.this.b.h.D(new C0022a());
                return true;
            }
        }

        public a() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            if (z) {
                v50.this.b.d4(v50.this.b.b2("warning") + "!!", v50.this.b.b2("delete_account_confirm_type") + " delete", false, "", false, new C0021a());
            }
        }
    }

    public v50(fn1 fn1Var, o1 o1Var) {
        super(fn1Var, 440.0f, 150.0f);
        this.j = o1Var;
        cz2 cz2Var = new cz2(this.b.b2("delete_pou_account"), 15, -65536, ((j60) fn1Var).a.z, this.e * 420.0f);
        this.k = cz2Var;
        cz2Var.h((this.h / 2.0f) - (cz2Var.l / 2.0f), (this.i / 2.0f) - (cz2Var.m / 2.0f));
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
            app.V3(app.b2("delete_pou_account_title"), this.b.b2("delete_account_confirm"), new a());
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
