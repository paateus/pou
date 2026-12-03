package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class n80 extends vt1 {
    public ez2 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ n80 g;

        public a(n80 n80Var, Bitmap bitmap, int i, boolean z, int i2, int i3, int i4) {
            this.a = bitmap;
            this.b = i;
            this.c = z;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = n80Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            if (this.b > 0) {
                new ez2(this.g.o("d".concat(this.c ? "S" : ""), this.b)).f(canvas);
            } else if (this.d > 0) {
                new ez2(this.g.o(InneractiveMediationDefs.GENDER_FEMALE.concat(this.c ? "S" : ""), this.d)).f(canvas);
            } else if (this.e > 0) {
                new ez2(this.g.o("h".concat(this.c ? "S" : ""), this.e)).f(canvas);
            }
            int i = this.f;
            if (i > 0) {
                new ez2(this.g.o("wo", i)).f(canvas);
                new ez2(this.g.o("wb", 6)).f(canvas);
            }
        }
    }

    public n80(App app, ut1 ut1Var, zp2 zp2Var, boolean z, int i, int i2, int i3, int i4, int i5) {
        String str;
        Bitmap bitmapJ;
        super(app, ut1Var, zp2Var);
        str = "ns";
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            bitmapJ = o(z ? "s" : "ns", i);
        } else {
            String str2 = i + "_" + i2 + "_" + (z ? 1 : 0) + "_" + i3 + "_" + i4 + "_" + i5;
            Bitmap bitmapW1 = App.W1("outfits/dress", str2);
            if (bitmapW1 == null) {
                if (i2 > 0) {
                    str = "no";
                } else if (z) {
                    str = "s";
                }
                Bitmap bitmapO = o(str, i);
                bitmapJ = bitmapO != null ? n23.j(bitmapO.getWidth(), bitmapO.getHeight(), new a(this, bitmapO, i3, z, i4, i5, i2)) : bitmapO;
                App.C3(bitmapJ, "outfits/dress", str2);
            } else {
                bitmapJ = bitmapW1;
            }
        }
        ez2 ez2VarO = new ez2(bitmapJ).o();
        this.r = ez2VarO;
        float f = -ez2VarO.g;
        float f2 = this.d;
        ez2VarO.x(f - (3.0f * f2), (-(z ? 37 : 3)) * f2);
        ez2 ez2Var = this.r;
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

    public final Bitmap o(String str, int i) {
        if (i == 6) {
            return n23.t("outfits/dress/" + str + ".png");
        }
        String str2 = str + "_" + i;
        Bitmap bitmapW1 = App.W1("outfits/dress", str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("outfits/dress/" + str + ".png"), i);
        App.C3(bitmapA, "outfits/dress", str2);
        return bitmapA;
    }
}
