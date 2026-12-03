package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tk2 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ tk2 b;

        public a(tk2 tk2Var, Bitmap bitmap) {
            this.a = bitmap;
            this.b = tk2Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            int iF = this.b.f();
            int iV = this.b.v(iF);
            if (this.b.v(iF) != 10 || this.b.B(iF) != this.b.C(iF)) {
                new ez2(this.b.E(2)).f(canvas);
            }
            if (this.b.A(iV) > 0) {
                new ez2(this.b.z()).f(canvas);
            }
        }
    }

    public tk2(il2 il2Var, int i) {
        super(il2Var, i);
    }

    public static final int G(int i) {
        return (i == 10 || i == 20 || i == 30 || i == 60 || i == 61) ? 3 : 2;
    }

    public static final int t(int i, int i2, int i3) {
        return (i3 * 100000) + (i2 * 1000) + i;
    }

    public static final int u(int i, int i2, int i3, int i4) {
        return (i4 * 10000000) + (i3 * 100000) + (i2 * 1000) + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v(int i) {
        return i % 1000;
    }

    public final int A(int i) {
        if (i == 10 || i == 20) {
            return 1;
        }
        if (i == 30) {
            return 2;
        }
        if (i != 60) {
            return i != 61 ? 0 : 2;
        }
        return 1;
    }

    public final int B(int i) {
        return (i / 1000) % 100;
    }

    public final int C(int i) {
        return (i / 100000) % 100;
    }

    public final int D(int i) {
        return i / 10000000;
    }

    public final Bitmap E(int i) {
        int iF = f();
        int iV = v(iF);
        int iD = i != 1 ? i != 2 ? i != 3 ? 0 : D(iF) : C(iF) : B(iF);
        String str = "shoes/" + (iV == 61 ? 60 : iV) + "/l" + i + ".png";
        if (iD == 6) {
            return n23.t(str);
        }
        String str2 = (iV + "_" + i) + "_" + iD;
        Bitmap bitmapW1 = App.W1("shoes", str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t(str), iD);
        App.C3(bitmapA, "shoes", str2);
        return bitmapA;
    }

    public String F() {
        int iF = f();
        return App.Y1(mw.f(G(v(iF)) == 3 ? D(iF) : C(iF)));
    }

    @Override // defpackage.jl2
    public int j() {
        return 44;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iV = v(f());
        if (iV == 10) {
            return 1999;
        }
        if (iV == 20) {
            return 2499;
        }
        if (iV == 30) {
            return 2999;
        }
        if (iV == 40) {
            return 1999;
        }
        if (iV == 50) {
            return 2499;
        }
        if (iV != 70) {
            return (iV == 60 || iV == 61) ? 1499 : 1;
        }
        return 2999;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iV = v(f());
        if (iV != 10) {
            if (iV == 20) {
                return 80;
            }
            if (iV == 30) {
                return 100;
            }
            if (iV != 40) {
                if (iV == 50) {
                    return 80;
                }
                if (iV != 70) {
                    return (iV == 60 || iV == 61) ? 40 : 1;
                }
                return 100;
            }
        }
        return 60;
    }

    public Bitmap w() {
        String str = "" + f();
        Bitmap bitmapW1 = App.W1("shoes", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapE = E(1);
        if (bitmapE != null) {
            bitmapW1 = n23.j(bitmapE.getWidth(), bitmapE.getHeight(), new a(this, bitmapE));
        }
        App.C3(bitmapW1, "shoes", str);
        return bitmapW1;
    }

    public int x() {
        return 80;
    }

    public int y() {
        return 128;
    }

    public final Bitmap z() {
        int iF = f();
        int iV = v(iF);
        int iD = D(iF);
        int iA = A(iV);
        String str = "shoes/ls" + iA + ".png";
        if (iD == 6) {
            return n23.t(str);
        }
        String str2 = "ls" + iA + "_" + iD;
        Bitmap bitmapW1 = App.W1("shoes", str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t(str), iD);
        App.C3(bitmapA, "shoes", str2);
        return bitmapA;
    }
}
