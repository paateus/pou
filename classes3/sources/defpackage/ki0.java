package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ki0 extends wx0 {
    public hi0 l;
    public int m;
    public ez2 n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            ki0.this.j();
        }
    }

    public ki0(fn1 fn1Var, hi0 hi0Var, int i) {
        super(fn1Var, null, "");
        this.l = hi0Var;
        this.m = i;
        this.n = new ez2((Bitmap) null);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String str;
        if (this.l.i() > 0 || this.l.e.d() == 0) {
            this.n.q((Bitmap) null);
            this.j.a = App.X1(xz1.X3);
        } else {
            hi0 hi0Var = this.l;
            if (hi0Var.k) {
                this.n.q(dl2.h());
                dz2 dz2Var = this.j;
                if (this.l.f.d() > zp2.w0.d()) {
                    str = "Spcl";
                } else {
                    str = "" + this.l.f.d();
                }
                dz2Var.a = str;
            } else {
                int iD = hi0Var.e.d();
                ez2 ez2Var = this.n;
                if (iD > 0) {
                    ez2Var.q(dl2.d());
                    this.j.a = this.l.e.d() + "";
                } else {
                    ez2Var.q(dl2.c());
                    this.j.a = this.l.m;
                }
            }
        }
        Rect rectD = this.j.d();
        this.n.s(((this.h / 2.0f) - ((rectD.right - rectD.left) / 2)) - (this.e * 5.0f), this.j.c - ((rectD.bottom - rectD.top) / 2));
        this.j.b = (this.h / 2.0f) + (this.n.e / 2.0f);
    }

    @Override // defpackage.wx0, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.n.f(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        hi0 hi0Var = this.l;
        boolean z = hi0Var.k;
        zn1 zn1Var = this.d;
        if (z) {
            zn1Var.I(new c01(this.b, this.c, zn1Var, this.a, new ml2(hi0Var, new a())));
        } else {
            zn1Var.I(new li0(this.b, this.c, zn1Var, this.a, hi0Var, this.m));
        }
    }

    public void i() {
        f(this.l.k(this.b));
        if (this.l.d > 0) {
            this.k.k += hi0.n(r0) * this.e;
            this.k.l += hi0.o(this.l.d) * this.e;
        }
    }
}
