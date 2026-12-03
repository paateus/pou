package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class os2 {
    public pn0 a;
    public dz2[] b;
    public RectF c;
    public float d;
    public float e;
    public float f;
    public float g;
    public Paint h = new Paint();
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;

    public os2(pn0 pn0Var, int i, int i2, float f, float f2, RectF rectF) {
        this.a = pn0Var;
        this.o = i;
        this.p = i2;
        this.d = f;
        this.e = f2;
        this.c = rectF;
    }

    public void a(int i, boolean z) {
        int iD = d();
        boolean z2 = false;
        boolean z3 = iD == 0;
        if (iD == 1) {
            int iE = e();
            m(this.b[iE - 1], iE, true);
        }
        dz2 dz2Var = new dz2("" + i, 36.0f, -1, this.j ? 8.0f : 3.0f, -16777216, App.c2());
        dz2Var.h(Paint.Align.CENTER);
        m(dz2Var, i, !z3);
        this.b[i - 1] = dz2Var;
        if (z3) {
            this.k = true;
            this.i = true;
        } else {
            this.k = false;
        }
        if (this.k) {
            l(i);
        }
        if (z && z3) {
            z2 = true;
        }
        this.l = z2;
    }

    public void b(float f, float f2) {
        this.f = (int) f;
        this.g = (int) f2;
    }

    public void c(Canvas canvas) {
        if (this.i) {
            canvas.save();
            canvas.translate(this.f, this.g);
            if (this.l) {
                canvas.drawRect(this.c, this.h);
            }
            for (int i = 0; i < 9; i++) {
                dz2 dz2Var = this.b[i];
                if (dz2Var != null) {
                    dz2Var.c(canvas);
                }
            }
            canvas.restore();
        }
    }

    public int d() {
        int i = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            if (this.b[i2] != null) {
                i++;
            }
        }
        return i;
    }

    public int e() {
        for (int i = 0; i < 9; i++) {
            if (this.b[i] != null) {
                return i + 1;
            }
        }
        return 0;
    }

    public boolean f(int i) {
        return this.b[i - 1] != null;
    }

    public boolean g() {
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            if (this.b[i] != null) {
                if (z) {
                    return false;
                }
                z = true;
            }
        }
        return z;
    }

    public void h(int i) {
        this.b[i - 1] = null;
        int iD = d();
        if (iD == 1) {
            int iE = e();
            m(this.b[iE - 1], iE, false);
            l(iE);
        }
        this.l = false;
        this.i = iD > 0;
        this.k = iD == 1;
    }

    public void i(boolean z) {
        this.j = z;
        this.n = false;
        this.m = false;
        this.l = false;
        this.k = false;
        this.i = false;
        this.q = 0;
        this.b = new dz2[9];
        l(0);
    }

    public void j(boolean z) {
        this.m = z;
        if (this.k) {
            l(0);
        }
    }

    public void k(boolean z) {
        this.n = z;
        if (this.k) {
            l(0);
        }
    }

    public void l(int i) {
        if (i == 0 && !this.m && this.n) {
            i = e();
        }
        this.h.setColor(this.m ? -65536 : this.n ? this.a.b[i - 1] - 16777216 : -5592406);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(dz2 dz2Var, int i, boolean z) {
        float f;
        dz2Var.m(z ? 14 : 38);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (!z) {
            dz2Var.l(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 33.75f);
            return;
        }
        if (i == 1) {
            f = this.d * (-0.3f);
        } else if (i == 2) {
            f = 0.0f;
        } else if (i != 4) {
            if (i != 5) {
                if (i != 7) {
                    if (i != 8) {
                        f = this.d * 0.3f;
                    }
                }
            }
        }
        if (i < 4) {
            f2 = this.e * (-0.3f);
        } else if (i >= 7) {
            f2 = this.e * 0.3f;
        }
        dz2Var.l(f, f2 + 11.25f);
    }
}
