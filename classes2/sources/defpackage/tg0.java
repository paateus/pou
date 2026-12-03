package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Array;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class tg0 extends uo0 {
    public int N0;
    public double O0;
    public boolean P0;
    public String Q0;
    public c62 R0;
    public Paint S0;
    public ez2[] T0;
    public int U0;
    public int V0;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public ut1 a1;
    public int b1;
    public int c1;
    public int d1;
    public String[] e1;
    public int[] f1;
    public int[] g1;
    public int[] h1;
    public float[][] i1;
    public float[][] j1;
    public float[][] k1;
    public it1[] l1;

    public tg0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (super.A(i, f, f2) || this.b0 != null || this.N0 != 0 || Math.abs(f2 - (this.W0 + this.Z0)) >= this.f * 100.0f) {
            return false;
        }
        int i2 = (int) (f / (this.b / this.V0));
        ez2 ez2Var = this.T0[i2];
        ez2Var.u(this.X0);
        ez2Var.o = 7.0f;
        this.N0 = 1;
        if (i2 == this.b1) {
            this.v0.a(1);
            W((int) Math.ceil(this.R0.d() / 2.0f));
            d(ez2Var.i(), ez2Var.j());
            this.a.m.d(ap2.p);
            this.a.m.d(ap2.A);
            this.a1.a();
        } else {
            this.P0 = true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        int i;
        ez2[] ez2VarArr;
        int i2;
        int i3 = this.N0;
        if (i3 == 1) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = this.V0;
                if (i4 >= i) {
                    break;
                }
                ez2 ez2Var = this.T0[i4];
                ez2Var.C();
                if (Math.abs(ez2Var.l - ez2Var.n) < this.f) {
                    i5++;
                }
                i4++;
            }
            if (i5 == i) {
                if (this.P0) {
                    a0(false, this.a.getResources().getString(xz1.Y1));
                    return;
                } else {
                    F0(this.R0.d() + 1, 1.0d);
                    return;
                }
            }
            return;
        }
        if (i3 == 2) {
            if (d > this.O0) {
                int i6 = 0;
                while (true) {
                    int i7 = this.V0;
                    ez2VarArr = this.T0;
                    if (i6 >= i7) {
                        break;
                    }
                    ez2VarArr[i6].C();
                    i6++;
                }
                ez2 ez2Var2 = ez2VarArr[0];
                if (Math.abs(ez2Var2.l - ez2Var2.n) < this.f) {
                    this.N0 = 3;
                    this.c1 = this.R0.d();
                    int i8 = this.V0;
                    if (i8 == 2) {
                        this.d1 = 2;
                    } else if (i8 == 3) {
                        this.d1 = 13;
                    } else if (i8 != 4) {
                        this.d1 = 86;
                    } else {
                        this.d1 = 40;
                    }
                    H0();
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i2 = this.V0;
            if (i9 >= i2) {
                break;
            }
            if (this.g1[i9] < this.h1[i9]) {
                ez2 ez2Var3 = this.T0[i9];
                if (ed1.a(ez2Var3.k, ez2Var3.l, ez2Var3.m, ez2Var3.n) > this.f) {
                    ez2Var3.C();
                } else {
                    int[] iArr = this.g1;
                    int i11 = iArr[i9] + 1;
                    iArr[i9] = i11;
                    if (i11 < this.h1[i9]) {
                        ez2Var3.t(this.i1[i9][i11], this.j1[i9][i11]);
                        ez2Var3.o = this.k1[i9][i11];
                    } else {
                        i10++;
                    }
                }
            }
            i9++;
        }
        if (i10 == i2) {
            int i12 = this.f1[this.b1];
            this.b1 = i12;
            this.a1.b(E0(i12), this.W0);
            this.l1[this.b1].x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.c);
            float f = this.W0 + this.Z0;
            for (int i13 = 0; i13 < this.V0; i13++) {
                this.T0[i13].s(E0(i13), f);
                if (i13 != this.b1) {
                    this.l1[i13].s(E0(i13), this.W0);
                }
            }
            int i14 = this.c1 - 1;
            this.c1 = i14;
            if (i14 == 0) {
                this.N0 = 0;
            } else {
                H0();
            }
        }
    }

    public final float E0(int i) {
        return (this.b / this.V0) * (i + 0.5f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.e;
        float f2 = this.f;
        float f3 = f + (55.0f * f2);
        this.W0 = f3;
        this.X0 = f3 - (f2 * 200.0f);
    }

    public final void F0(int i, double d) {
        this.R0.g(i);
        this.y0.o(this.Q0 + " " + i);
        this.N0 = 2;
        this.O0 = this.m0 + d;
        if (i <= 5) {
            this.V0 = 2;
        } else if (i <= 10) {
            this.V0 = 3;
        } else if (i <= 20) {
            this.V0 = 4;
        } else {
            this.V0 = 5;
        }
        this.Y0 = (this.b / this.V0) / this.T0[0].e;
        this.a1.b(E0(this.b1), this.W0);
        this.a1.g0(this.Y0 * 0.3f);
        float f = this.f * (-25.0f) * this.Y0;
        this.Z0 = f;
        float f2 = (this.W0 - (this.T0[0].f / 2.0f)) + f;
        for (int i2 = 0; i2 < this.U0; i2++) {
            int i3 = this.V0;
            ez2[] ez2VarArr = this.T0;
            if (i2 < i3) {
                ez2 ez2Var = ez2VarArr[i2];
                float f3 = this.Y0;
                ez2Var.z(f3, f3);
                ez2Var.s(E0(i2), this.X0);
                ez2Var.n = f2;
                ez2Var.o = 7.0f;
                ez2Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                int i4 = this.b1;
                it1[] it1VarArr = this.l1;
                if (i2 != i4) {
                    it1 it1Var = it1VarArr[i2];
                    it1Var.s(ez2Var.i(), this.W0);
                    float f4 = this.Y0;
                    it1Var.z(f4 * 0.8f, f4 * 0.8f);
                } else {
                    it1VarArr[i2].x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.c);
                }
            } else {
                ez2VarArr[i2].x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.c);
                this.l1[i2].x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.c);
            }
        }
    }

    public final void G0(int i, char c, boolean z) {
        float f = this.W0 + this.Z0;
        float[] fArr = this.i1[i];
        float[] fArr2 = this.j1[i];
        float[] fArr3 = this.k1[i];
        float f2 = this.f * (-150.0f) * (z ? -1 : 1);
        float f3 = -f2;
        if (c != '-') {
            switch (c) {
                case 'A':
                    int i2 = i + 1;
                    this.f1[i] = i2;
                    this.h1[i] = 3;
                    fArr[0] = E0(i);
                    float fE0 = E0(i2);
                    fArr[2] = fE0;
                    fArr[1] = fE0;
                    float f4 = f2 + f;
                    fArr2[1] = f4;
                    fArr2[0] = f4;
                    fArr2[2] = f;
                    fArr3[2] = 3.0f;
                    fArr3[1] = 3.0f;
                    fArr3[0] = 3.0f;
                    break;
                case 'B':
                    int i3 = i + 2;
                    this.f1[i] = i3;
                    this.h1[i] = 3;
                    fArr[0] = E0(i);
                    float fE02 = E0(i3);
                    fArr[2] = fE02;
                    fArr[1] = fE02;
                    float f5 = f2 + f;
                    fArr2[1] = f5;
                    fArr2[0] = f5;
                    fArr2[2] = f;
                    fArr3[2] = 3.0f;
                    fArr3[1] = 3.0f;
                    fArr3[0] = 3.0f;
                    break;
                case 'C':
                    int i4 = i + 3;
                    this.f1[i] = i4;
                    this.h1[i] = 3;
                    fArr[0] = E0(i);
                    float fE03 = E0(i4);
                    fArr[2] = fE03;
                    fArr[1] = fE03;
                    float f6 = f2 + f;
                    fArr2[1] = f6;
                    fArr2[0] = f6;
                    fArr2[2] = f;
                    fArr3[2] = 3.0f;
                    fArr3[1] = 3.0f;
                    fArr3[0] = 3.0f;
                    break;
                case 'D':
                    int i5 = i + 4;
                    this.f1[i] = i5;
                    this.h1[i] = 3;
                    fArr[0] = E0(i);
                    float fE04 = E0(i5);
                    fArr[2] = fE04;
                    fArr[1] = fE04;
                    float f7 = f2 + f;
                    fArr2[1] = f7;
                    fArr2[0] = f7;
                    fArr2[2] = f;
                    fArr3[2] = 3.0f;
                    fArr3[1] = 3.0f;
                    fArr3[0] = 3.0f;
                    break;
                default:
                    switch (c) {
                        case 'W':
                            int i6 = i - 4;
                            this.f1[i] = i6;
                            this.h1[i] = 3;
                            fArr[0] = E0(i);
                            float fE05 = E0(i6);
                            fArr[2] = fE05;
                            fArr[1] = fE05;
                            float f8 = f3 + f;
                            fArr2[1] = f8;
                            fArr2[0] = f8;
                            fArr2[2] = f;
                            fArr3[2] = 3.0f;
                            fArr3[1] = 3.0f;
                            fArr3[0] = 3.0f;
                            break;
                        case 'X':
                            int i7 = i - 3;
                            this.f1[i] = i7;
                            this.h1[i] = 3;
                            fArr[0] = E0(i);
                            float fE06 = E0(i7);
                            fArr[2] = fE06;
                            fArr[1] = fE06;
                            float f9 = f3 + f;
                            fArr2[1] = f9;
                            fArr2[0] = f9;
                            fArr2[2] = f;
                            fArr3[2] = 3.0f;
                            fArr3[1] = 3.0f;
                            fArr3[0] = 3.0f;
                            break;
                        case 'Y':
                            int i8 = i - 2;
                            this.f1[i] = i8;
                            this.h1[i] = 3;
                            fArr[0] = E0(i);
                            float fE07 = E0(i8);
                            fArr[2] = fE07;
                            fArr[1] = fE07;
                            float f10 = f3 + f;
                            fArr2[1] = f10;
                            fArr2[0] = f10;
                            fArr2[2] = f;
                            fArr3[2] = 3.0f;
                            fArr3[1] = 3.0f;
                            fArr3[0] = 3.0f;
                            break;
                        case 'Z':
                            int i9 = i - 1;
                            this.f1[i] = i9;
                            this.h1[i] = 3;
                            fArr[0] = E0(i);
                            float fE08 = E0(i9);
                            fArr[2] = fE08;
                            fArr[1] = fE08;
                            float f11 = f3 + f;
                            fArr2[1] = f11;
                            fArr2[0] = f11;
                            fArr2[2] = f;
                            fArr3[2] = 3.0f;
                            fArr3[1] = 3.0f;
                            fArr3[0] = 3.0f;
                            break;
                        default:
                            switch (c) {
                                case 'a':
                                    int i10 = i + 1;
                                    this.f1[i] = i10;
                                    this.h1[i] = 1;
                                    fArr[0] = E0(i10);
                                    fArr2[0] = f;
                                    fArr3[0] = 4.0f;
                                    break;
                                case 'b':
                                    int i11 = i + 2;
                                    this.f1[i] = i11;
                                    this.h1[i] = 2;
                                    fArr[0] = E0(i + 1);
                                    fArr[1] = E0(i11);
                                    fArr2[1] = f;
                                    fArr2[0] = f;
                                    fArr3[1] = 4.0f;
                                    fArr3[0] = 4.0f;
                                    break;
                                case 'c':
                                    int i12 = i + 3;
                                    this.f1[i] = i12;
                                    this.h1[i] = 3;
                                    fArr[0] = E0(i + 1);
                                    fArr[1] = E0(i + 2);
                                    fArr[2] = E0(i12);
                                    fArr2[2] = f;
                                    fArr2[1] = f;
                                    fArr2[0] = f;
                                    fArr3[2] = 3.0f;
                                    fArr3[1] = 3.0f;
                                    fArr3[0] = 3.0f;
                                    break;
                                case 'd':
                                    int i13 = i + 4;
                                    this.f1[i] = i13;
                                    this.h1[i] = 4;
                                    fArr[0] = E0(i + 1);
                                    fArr[1] = E0(i + 2);
                                    fArr[2] = E0(i + 3);
                                    fArr[3] = E0(i13);
                                    fArr2[3] = f;
                                    fArr2[2] = f;
                                    fArr2[1] = f;
                                    fArr2[0] = f;
                                    fArr3[3] = 2.0f;
                                    fArr3[2] = 2.0f;
                                    fArr3[1] = 2.0f;
                                    fArr3[0] = 2.0f;
                                    break;
                                default:
                                    switch (c) {
                                        case JSON_ENCODE_ERROR_VALUE:
                                            int i14 = i - 4;
                                            this.f1[i] = i14;
                                            this.h1[i] = 4;
                                            fArr[0] = E0(i - 1);
                                            fArr[1] = E0(i - 2);
                                            fArr[2] = E0(i - 3);
                                            fArr[3] = E0(i14);
                                            fArr2[3] = f;
                                            fArr2[2] = f;
                                            fArr2[1] = f;
                                            fArr2[0] = f;
                                            fArr3[3] = 2.0f;
                                            fArr3[2] = 2.0f;
                                            fArr3[1] = 2.0f;
                                            fArr3[0] = 2.0f;
                                            break;
                                        case 'x':
                                            int i15 = i - 3;
                                            this.f1[i] = i15;
                                            this.h1[i] = 3;
                                            fArr[0] = E0(i - 1);
                                            fArr[1] = E0(i - 2);
                                            fArr[2] = E0(i15);
                                            fArr2[2] = f;
                                            fArr2[1] = f;
                                            fArr2[0] = f;
                                            fArr3[2] = 3.0f;
                                            fArr3[1] = 3.0f;
                                            fArr3[0] = 3.0f;
                                            break;
                                        case TPAT_ERROR_VALUE:
                                            int i16 = i - 2;
                                            this.f1[i] = i16;
                                            this.h1[i] = 2;
                                            fArr[0] = E0(i - 1);
                                            fArr[1] = E0(i16);
                                            fArr2[1] = f;
                                            fArr2[0] = f;
                                            fArr3[1] = 4.0f;
                                            fArr3[0] = 4.0f;
                                            break;
                                        case INVALID_ADS_ENDPOINT_VALUE:
                                            int i17 = i - 1;
                                            this.f1[i] = i17;
                                            this.h1[i] = 1;
                                            fArr[0] = E0(i17);
                                            fArr2[0] = f;
                                            fArr3[0] = 4.0f;
                                            break;
                                    }
                            }
                    }
            }
        } else {
            this.f1[i] = i;
            this.h1[i] = 0;
        }
        this.T0[i].t(fArr[0], fArr2[0]);
        this.T0[i].o = fArr3[0];
        this.g1[i] = 0;
    }

    public final void H0() {
        String str = this.e1[(int) (Math.random() * this.d1)];
        int i = 0;
        boolean z = Math.random() < 0.5d;
        int length = str.length();
        while (i < this.V0) {
            G0(i, i < length ? str.charAt(i) : '-', z);
            i++;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.a1.o0(d);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        int i;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.S0);
        if (this.b0 == null) {
            int i2 = this.N0;
            if (i2 == 1 || i2 == 2) {
                this.a1.d(canvas);
            }
            synchronized (this.T0) {
                for (int i3 = 0; i3 < this.V0; i3++) {
                    try {
                        if (i3 != this.b1 && ((i = this.N0) == 1 || i == 2)) {
                            this.l1[i3].f(canvas);
                        }
                        this.T0[i3].f(canvas);
                    } finally {
                    }
                }
            }
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 80.0d;
        zp2VarK.t = false;
        zp2VarK.m = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        this.a1 = new ut1(this.a, zp2VarK);
        Bitmap bitmapT = n23.t("games/cups/cup.png");
        this.U0 = 5;
        this.T0 = new ez2[5];
        this.l1 = new it1[5];
        int i = 0;
        while (true) {
            int i2 = this.U0;
            if (i >= i2) {
                this.e1 = new String[]{"az", "AZ", "-az", "-AZ", "B-Y", "aaY", "Bzz", "AAy", "bZZ", "AAY", "BZZ", "aAY", "BZz", "--az", "--AZ", "-B-Y", "-aaY", "-Bzz", "-aAY", "-BZz", "C--X", "aB-X", "AB-X", "B-aX", "B-AX", "C-Yz", "C-YZ", "Cz-Y", "CZ-Y", "aaaX", "Czzz", "AAAx", "cZZZ", "AAAX", "CZZZ", "CazX", "azaz", "azAZ", "AZaz", "AZAZ", "---az", "---AZ", "--B-Y", "--aaY", "--Bzz", "--aAY", "--BZz", "-C--X", "-aB-X", "-AB-X", "-B-aX", "-B-AX", "-C-Yz", "-C-YZ", "-Cz-Y", "-CZ-Y", "-aaaX", "-Czzz", "-AAAx", "-cZZZ", "-CazX", "-azaz", "-azAZ", "-AZaz", "-AZAZ", "D---W", "aC--W", "AC--W", "C--aW", "C--AW", "D--Xz", "D--XZ", "Dz--X", "DZ--X", "aaaaW", "Dzzzz", "AAAAw", "dZZZZ", "AAAAW", "DZZZZ", "az-az", "az-AZ", "AZ-az", "AZ-AZ", "Daz-W", "D-azW"};
                this.f1 = new int[i2];
                Class cls = Float.TYPE;
                this.i1 = (float[][]) Array.newInstance((Class<?>) cls, i2, 4);
                this.j1 = (float[][]) Array.newInstance((Class<?>) cls, this.U0, 4);
                this.k1 = (float[][]) Array.newInstance((Class<?>) cls, this.U0, 4);
                int i3 = this.U0;
                this.g1 = new int[i3];
                this.h1 = new int[i3];
                Paint paint = new Paint();
                this.S0 = paint;
                paint.setColor(-2236963);
                this.Q0 = App.X1(xz1.V1);
                this.R0 = new c62();
                return;
            }
            this.T0[i] = new ez2(bitmapT).o();
            this.l1[i] = new it1();
            i++;
        }
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.P0 = false;
        this.b1 = Math.random() >= 0.5d ? 1 : 0;
        F0(1, 1.2d);
    }
}
