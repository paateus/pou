package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class xt1 {
    public static int N = 2;
    public static int O = 3;
    public static int P = 4;
    public static int Q = 5;
    public static int R = 6;
    public static int S = 7;
    public static int T = 8;
    public static int U = 9;
    public static int V = 10;
    public static int W = 11;
    public static int X = 12;
    public static int Y = 13;
    public static int Z = 14;
    public double A;
    public boolean B;
    public double C;
    public double D;
    public double E;
    public double F;
    public double G;
    public double H;
    public double I;
    public double J;
    public Bitmap K;
    public float L;
    public float M;
    public App a;
    public zp2 b;
    public Paint e;
    public Paint f;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public int w;
    public int x;
    public double y;
    public double z;
    public float g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float n = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float c = 2.25f;
    public Path d = new Path();

    public xt1(App app, zp2 zp2Var) {
        this.a = app;
        this.b = zp2Var;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-8509924);
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        n(zp2Var.V.b);
        Bitmap bitmapT = n23.t("pou/thermometer.png");
        this.K = bitmapT;
        if (bitmapT != null) {
            this.L = bitmapT.getWidth();
            this.M = this.K.getHeight();
        }
        s(0.0d);
        j();
        i();
    }

    public void a() {
        this.w = R;
        float f = this.c;
        this.o = (-15.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u = f * 15.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public void b() {
        this.w = P;
        float f = this.b.j;
        float f2 = this.c;
        this.o = (-75.0f) * f * f2;
        this.p = (-30.0f) * f * f2;
        this.q = f * (-90.0f) * f2;
        this.r = f * 22.5f * f2;
        this.s = (-90.0f) * f * f2;
        this.t = 22.5f * f * f2;
        this.u = (-45.0f) * f * f2;
        this.v = f * 7.5f * f2;
        this.x = 5;
    }

    public void c() {
        this.w = O;
        float f = this.c;
        this.o = (-15.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u = f * 15.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public void d() {
        this.w = N;
        float f = this.c;
        this.o = (-15.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = f * (-22.5f);
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = (-22.5f) * f;
        this.u = f * 15.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public void e() {
        this.w = Q;
        float f = this.c;
        this.o = (-45.0f) * f;
        float f2 = (-10.0f) * f;
        this.p = f2;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = f2;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = f * 45.0f;
        this.u = f * 45.0f;
        this.v = f2;
        this.x = 5;
    }

    public void f() {
        this.w = Z;
        this.J = (SystemClock.elapsedRealtime() / 1000.0d) + 0.1d;
        float f = this.c;
        this.o = (-15.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u = f * 15.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public void g(Canvas canvas) {
        this.d.reset();
        this.d.moveTo(this.g, this.h);
        this.d.quadTo(this.i, this.j, this.m, this.n);
        this.d.quadTo(this.k, this.l, this.g, this.h);
        this.d.close();
        canvas.drawPath(this.d, this.e);
        canvas.drawPath(this.d, this.f);
        if (this.b.q) {
            canvas.drawBitmap(this.K, this.g - this.L, this.h - this.M, this.e);
        }
    }

    public void h() {
        this.w = S;
        float f = this.b.j;
        float f2 = this.c;
        this.o = (-67.5f) * f * f2;
        this.p = f2 * 30.0f;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-75.0f) * f2;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = 120.0f * f * f2;
        this.u = f * 67.5f * f2;
        this.v = f2 * 30.0f;
        this.x = 5;
    }

    public final void i() {
        this.D = (SystemClock.elapsedRealtime() / 1000.0d) + 4.0d + (Math.random() * 2.0d);
    }

    public void j() {
        this.g = this.o;
        this.h = this.p;
        this.i = this.q;
        this.j = this.r;
        this.k = this.s;
        this.l = this.t;
        this.m = this.u;
        this.n = this.v;
    }

    public void k(float f) {
        this.w = Y;
        this.I = (SystemClock.elapsedRealtime() / 1000.0d) + 0.4d;
        float f2 = this.c;
        float f3 = (-((f * 40.0f) + 20.0f)) * f2;
        this.o = f3;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-((20.0f * f) + 15.0f)) * f2;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = ((f * 55.0f) + 40.0f) * f2;
        this.u = -f3;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public void l(double d) {
        this.w = V;
        this.F = d;
        float f = this.c;
        this.o = (-15.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = f * (-22.5f);
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = (-22.5f) * f;
        this.u = f * 15.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
        this.a.m.f(ap2.l, 1.25f - (this.b.j * 0.25f));
    }

    public final void m() {
        this.w = W;
        float f = this.b.j;
        float f2 = this.c;
        this.o = (-67.5f) * f * f2;
        this.p = f * 60.0f * f2;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-((45.0f * f) + 75.0f)) * f2;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = 105.0f * f * f2;
        this.u = 67.5f * f * f2;
        this.v = f * 60.0f * f2;
        this.x = 2;
    }

    public void n(r91 r91Var) {
        Paint paint = this.f;
        if (r91Var == null) {
            paint.setColor(-15658735);
            this.f.setStrokeWidth(this.c * 4.0f);
        } else {
            paint.setColor(r91Var.l());
            this.f.setStrokeWidth(r91Var.n() * this.c);
        }
    }

    public void o(double d, double d2, boolean z) {
        this.w = T;
        this.A = d + d2;
        this.B = z;
        float f = this.c;
        this.o = (-30.0f) * f;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-15.0f) * f;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = 90.0f * f;
        this.u = f * 30.0f;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 5;
    }

    public boolean p(double d, double d2) {
        if (this.w == T) {
            return false;
        }
        this.w = X;
        this.H = d + d2;
        float f = this.b.j;
        float f2 = this.c;
        float f3 = (-((f * 30.0f) + 30.0f)) * f2;
        this.o = f3;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-((15.0f * f) + 30.0f)) * f2;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = ((f * 35.0f) + 70.0f) * f2;
        this.u = -f3;
        this.v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x = 10;
        return true;
    }

    public final void q() {
        this.w = U;
        float f = this.c;
        this.o = (-45.0f) * f;
        this.p = f * 45.0f;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r = (-90.0f) * f;
        this.s = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.t = 90.0f * f;
        this.u = f * 45.0f;
        this.v = f * 45.0f;
        this.x = 10;
    }

    public void r() {
        this.w = 0;
        i();
    }

    public void s(double d) {
        int i = this.w;
        if (i == T) {
            if (d >= this.A) {
                this.w = 0;
                i();
                if (this.B) {
                    p(d, 0.4d);
                    this.a.m.d(ap2.k);
                }
            } else if (d - this.z > 0.1d) {
                this.z = d;
                float f = this.t;
                float f2 = this.r;
                if (f == f2) {
                    this.t = f2 + (this.c * 45.0f);
                } else {
                    this.t = f2;
                }
            }
        } else if (i != S) {
            if (i == V) {
                if (d - this.F > 0.3d) {
                    m();
                    this.G = d;
                }
            } else if (i == W) {
                if (d - this.G > 0.25d) {
                    this.w = 0;
                }
            } else if (i == Y) {
                if (d > this.I) {
                    this.w = 0;
                }
            } else if (i == Z) {
                if (d > this.J) {
                    this.w = 0;
                }
            } else if (i == X) {
                if (d > this.H) {
                    this.w = 0;
                }
            } else if (i != U) {
                zp2 zp2Var = this.b;
                if (zp2Var.z && zp2Var.w && d > this.D) {
                    q();
                    this.C = d;
                    this.E = (Math.random() * 1.0d) + 1.0d;
                } else if (!zp2Var.m && (zp2Var.w || zp2Var.y)) {
                    double d2 = zp2Var.v;
                    if (d2 > 90.0d) {
                        int i2 = Q;
                        if (i == i2) {
                            if (d > this.y) {
                                b();
                                this.y = d + 3.0d + Math.random();
                            }
                        } else if ((i != i2 && i != P) || d > this.y) {
                            e();
                            this.y = d + 1.0d + Math.random();
                        }
                    } else if (d2 > 60.0d) {
                        if (i != P) {
                            b();
                        }
                    } else if (d2 > 40.0d) {
                        if (i != O) {
                            c();
                        }
                    } else if (i != N) {
                        d();
                    }
                } else if (i != R) {
                    a();
                }
            } else if (d - this.C > this.E) {
                this.w = 0;
                this.x = 5;
                i();
            }
        }
        float f3 = this.g;
        float f4 = this.o;
        if (f3 != f4) {
            float f5 = f3 + ((f4 - f3) / this.x);
            this.g = f5;
            if (Math.abs(f5 - f4) < this.c) {
                this.g = this.o;
            }
        }
        float f6 = this.h;
        float f7 = this.p;
        if (f6 != f7) {
            float f8 = f6 + ((f7 - f6) / this.x);
            this.h = f8;
            if (Math.abs(f8 - f7) < this.c) {
                this.h = this.p;
            }
        }
        float f9 = this.i;
        float f10 = this.q;
        if (f9 != f10) {
            float f11 = f9 + ((f10 - f9) / this.x);
            this.i = f11;
            if (Math.abs(f11 - f10) < this.c) {
                this.i = this.q;
            }
        }
        float f12 = this.j;
        float f13 = this.r;
        if (f12 != f13) {
            float f14 = f12 + ((f13 - f12) / this.x);
            this.j = f14;
            if (Math.abs(f14 - f13) < this.c) {
                this.j = this.r;
            }
        }
        float f15 = this.k;
        float f16 = this.s;
        if (f15 != f16) {
            float f17 = f15 + ((f16 - f15) / this.x);
            this.k = f17;
            if (Math.abs(f17 - f16) < this.c) {
                this.k = this.s;
            }
        }
        float f18 = this.l;
        float f19 = this.t;
        if (f18 != f19) {
            float f20 = f18 + ((f19 - f18) / this.x);
            this.l = f20;
            if (Math.abs(f20 - f19) < this.c) {
                this.l = this.t;
            }
        }
        float f21 = this.m;
        float f22 = this.u;
        if (f21 != f22) {
            float f23 = f21 + ((f22 - f21) / this.x);
            this.m = f23;
            if (Math.abs(f23 - f22) < this.c) {
                this.m = this.u;
            }
        }
        float f24 = this.n;
        float f25 = this.v;
        if (f24 != f25) {
            float f26 = f24 + ((f25 - f24) / this.x);
            this.n = f26;
            if (Math.abs(f26 - f25) < this.c) {
                this.n = this.v;
            }
        }
    }
}
