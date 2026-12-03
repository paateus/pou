package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class k93 extends vt1 {
    public ez2 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ k93 e;

        public a(k93 k93Var, Bitmap bitmap, String str, int i, int i2) {
            this.a = bitmap;
            this.b = str;
            this.c = i;
            this.d = i2;
            this.e = k93Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(n23.b(this.b + "l2", this.c, true)).f(canvas);
            new ez2(n23.b(this.b + "l3", this.d, false)).f(canvas);
        }
    }

    public k93(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2, int i3) {
        k93 k93Var;
        super(app, ut1Var, zp2Var);
        String str = i + "_" + i2 + "_" + i3;
        Bitmap bitmapW1 = App.W1("outfits/wizard/", str);
        if (bitmapW1 == null) {
            Bitmap bitmapB = n23.b("outfits/wizard/l1", i, false);
            if (bitmapB != null) {
                k93Var = this;
                bitmapW1 = n23.j(bitmapB.getWidth(), bitmapB.getHeight(), new a(k93Var, bitmapB, "outfits/wizard/", i2, i3));
            } else {
                k93Var = this;
                bitmapW1 = bitmapB;
            }
            App.C3(bitmapW1, "outfits/wizard/", str);
        } else {
            k93Var = this;
        }
        ez2 ez2VarO = new ez2(bitmapW1).o();
        k93Var.r = ez2VarO;
        float f = -ez2VarO.g;
        float f2 = k93Var.d;
        ez2VarO.x(f - (3.0f * f2), f2 * (-3.0f));
        ez2 ez2Var = k93Var.r;
        ez2Var.w(-ez2Var.k, -ez2Var.l);
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        this.r.f(canvas);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.r;
        return Math.max(fD, (ez2Var.k + ez2Var.e) * this.c.j);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.r.k * this.c.j);
    }

    @Override // defpackage.vt1
    public void j(float f) {
        super.j(f);
        this.r.z(f, f);
    }
}
