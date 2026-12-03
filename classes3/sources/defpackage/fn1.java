package defpackage;

import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class fn1 extends jw2 {
    public boolean E;
    public ArrayList F;
    public int G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public int M;
    public int N;
    public boolean O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;

    public fn1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, String str, boolean z2) {
        super(app, zp2Var, g33Var, j60Var, true, str, z2, z);
        this.E = true;
    }

    public void K(l60 l60Var) {
        L(l60Var, true);
    }

    public void L(l60 l60Var, boolean z) {
        synchronized (this.F) {
            try {
                this.F.add(l60Var);
                int i = this.G + 1;
                this.G = i;
                if (i == 1) {
                    l60Var.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            s();
        }
    }

    public void M(l60 l60Var, int i) {
        synchronized (this.F) {
            try {
                this.F.add(i, l60Var);
                int i2 = this.G + 1;
                this.G = i2;
                if (i2 == 1) {
                    l60Var.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s();
    }

    public void N(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            L((l60) obj, false);
        }
        s();
    }

    public final void O() {
        synchronized (this.F) {
            try {
                int i = this.G;
                if (i == 0) {
                    return;
                }
                if (this.M >= i) {
                    this.M = i - 1;
                }
                if (this.N >= i) {
                    this.N = i - 1;
                }
                float f = -Math.min(0.0f, Math.max(this.R, this.P));
                l60 l60Var = (l60) this.F.get(this.M);
                if (!T(l60Var, f)) {
                    l60Var.b();
                    int i2 = this.M;
                    while (true) {
                        if (i2 >= this.G - 1) {
                            break;
                        }
                        i2++;
                        l60 l60Var2 = (l60) this.F.get(i2);
                        if (T(l60Var2, f)) {
                            this.M = i2;
                            break;
                        }
                        l60Var2.b();
                    }
                } else {
                    int i3 = this.M;
                    while (i3 > 0) {
                        i3--;
                        l60 l60Var3 = (l60) this.F.get(i3);
                        if (!T(l60Var3, f)) {
                            break;
                        }
                        l60Var3.d();
                        this.M = i3;
                    }
                }
                l60 l60Var4 = (l60) this.F.get(this.N);
                if (!T(l60Var4, f)) {
                    l60Var4.b();
                    int i4 = this.N;
                    while (true) {
                        if (i4 <= 0) {
                            break;
                        }
                        i4--;
                        l60 l60Var5 = (l60) this.F.get(i4);
                        if (T(l60Var5, f)) {
                            this.N = i4;
                            break;
                        }
                        l60Var5.b();
                    }
                } else {
                    int i5 = this.N;
                    while (i5 < this.G - 1) {
                        i5++;
                        l60 l60Var6 = (l60) this.F.get(i5);
                        if (!T(l60Var6, f)) {
                            break;
                        }
                        l60Var6.d();
                        this.N = i5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float P() {
        return 0.0f;
    }

    public float Q() {
        return 0.0f;
    }

    public abstract ArrayList R();

    public float S() {
        return ((j60) this).d * 5.0f;
    }

    public final boolean T(l60 l60Var, float f) {
        float f2 = l60Var.g;
        return l60Var.i + f2 > f && f2 < f + this.L;
    }

    public void U(int i) {
        synchronized (this.F) {
            this.F.remove(i);
            this.G--;
        }
        s();
    }

    public void V() {
        this.E = true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        synchronized (this.F) {
            try {
                if (this.G > 0) {
                    canvas.save();
                    canvas.clipRect(this.H, this.I, this.J, this.K);
                    canvas.translate(this.H, this.I + Math.min(0.0f, Math.max(this.R, this.P)));
                    for (int i = this.M; i <= this.N; i++) {
                        l60 l60Var = (l60) this.F.get(i);
                        canvas.save();
                        canvas.translate(l60Var.f, l60Var.g);
                        l60Var.a(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(float f, float f2) {
        if (!this.O) {
            float f3 = ((j60) this).w;
            if (f3 <= this.I || f3 >= this.K) {
                return;
            }
            this.Q = this.R;
            this.S = 0.0f;
            this.O = true;
        }
        float f4 = f2 - ((j60) this).w;
        this.R = this.Q + f4;
        this.T = f4 - this.S;
        this.S = f4;
        O();
    }

    public void p() {
        this.O = false;
        this.R = Math.min(0.0f, Math.max(this.R, this.P));
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (this.G <= 0) {
            return false;
        }
        float f3 = this.H;
        if (f <= f3 || f >= this.J) {
            return false;
        }
        float f4 = this.I;
        if (f2 <= f4 || f2 >= this.K) {
            return false;
        }
        float f5 = f - f3;
        float f6 = (f2 - f4) - this.R;
        for (int i = this.M; i <= this.N; i++) {
            l60 l60Var = (l60) this.F.get(i);
            float f7 = l60Var.f;
            if (f5 > f7 && f5 < l60Var.h + f7) {
                float f8 = l60Var.g;
                if (f6 > f8 && f6 < l60Var.i + f8) {
                    l60Var.c(f5 - f7, f6 - f8);
                    return true;
                }
            }
        }
        return false;
    }

    public void r() {
        super/*j60*/.r();
        if (this.E) {
            this.E = false;
            ArrayList arrayListR = R();
            this.F = arrayListR;
            synchronized (arrayListR) {
                try {
                    int size = this.F.size();
                    this.G = size;
                    if (size > 0) {
                        ((l60) this.F.get(0)).d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void s() {
        super.s();
        synchronized (this.F) {
            try {
                float f = (((j60) this).p - ((j60) this).n) - (((j60) this).m * 2.0f);
                float fS = S();
                ArrayList arrayList = this.F;
                int size = arrayList.size();
                l60 l60Var = null;
                int i = 0;
                float f2 = 0.0f;
                float f3 = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l60 l60Var2 = (l60) obj;
                    if (l60Var != null && l60Var2.h + f3 > f) {
                        f4 += l60Var.i + fS;
                        f3 = 0.0f;
                    }
                    l60Var2.f = f3;
                    l60Var2.g = f4;
                    float f6 = l60Var2.h;
                    if (f3 + f6 > f2) {
                        f2 = f3 + f6;
                    }
                    float f7 = l60Var2.i;
                    if (f4 + f7 > f5) {
                        f5 = f4 + f7;
                    }
                    f3 += f6 + fS;
                    l60Var = l60Var2;
                }
                float f8 = f2 / 2.0f;
                float f9 = ((j60) this).r;
                this.H = f9 - f8;
                this.J = f9 + f8;
                float fQ = ((j60) this).o + (((j60) this).d * 65.0f) + ((j60) this).l + Q();
                this.I = fQ;
                float fMin = Math.min(fQ + f5, (((j60) this).q - P()) - ((j60) this).l);
                this.K = fMin;
                float f10 = fMin - this.I;
                this.L = f10;
                this.P = -(f5 - f10);
            } catch (Throwable th) {
                throw th;
            }
        }
        O();
    }

    public void u(double d) {
        synchronized (this.F) {
            try {
                if (this.G > 0) {
                    for (int i = this.M; i <= this.N; i++) {
                        ((l60) this.F.get(i)).e(d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.O) {
            return;
        }
        float f = this.T;
        if (f != 0.0f) {
            float f2 = this.R + f;
            this.R = f2;
            this.T = f * 0.9f;
            this.R = Math.min(0.0f, Math.max(f2, this.P));
            O();
        }
    }

    public fn1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, String str) {
        this(app, zp2Var, g33Var, j60Var, z, str, true);
    }

    public void j(float f, float f2, float f3, float f4) {
    }
}
