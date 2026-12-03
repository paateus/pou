package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pm2 extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ float d;
        public final /* synthetic */ int e;
        public final /* synthetic */ pm2 f;

        public a(pm2 pm2Var, Bitmap bitmap, int i, int i2, float f, int i3) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = f;
            this.e = i3;
            this.f = pm2Var;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            pm2 pm2Var = this.f;
            new ez2(pm2Var.v(this.b, 2, pm2Var.s(this.c, 2), this.d)).f(canvas);
            int i = this.b;
            switch (i) {
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                    pm2 pm2Var2 = this.f;
                    new ez2(pm2Var2.v(i, 3, pm2Var2.s(this.c, 3), this.d)).f(canvas);
                    break;
            }
            new ez2(this.f.z(this.e, this.d)).f(canvas);
        }
    }

    public pm2(il2 il2Var, int i) {
        super(il2Var, i);
    }

    private int q(int i) {
        return i % 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    public static int t() {
        return 25;
    }

    public static int u() {
        return 77;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap v(int i, int i2, int i3, float f) {
        String str = i + "/l" + i2;
        if (i3 == 6) {
            return y(str, f);
        }
        String str2 = "skateboards/d/s" + f + "/" + str;
        String str3 = "" + i3;
        Bitmap bitmapW1 = App.W1(str2, str3);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(y(str, f), i3);
        App.C3(bitmapA, str2, str3);
        return bitmapA;
    }

    public static int x() {
        return 28;
    }

    private Bitmap y(String str, float f) {
        if (f == 1.0f) {
            return n23.t("skateboards/d/" + str + ".png");
        }
        String str2 = "skateboards/d/s" + f + "/" + str;
        Bitmap bitmapW1 = App.W1(str2, "6");
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapH = n23.h(n23.t("skateboards/d/" + str + ".png"), f);
        App.C3(bitmapH, str2, "6");
        return bitmapH;
    }

    @Override // defpackage.jl2
    public int j() {
        return 46;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        switch (q(f())) {
            case 1:
                return 599;
            case 2:
            case 3:
            case 4:
            case 5:
                return 899;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 1299;
            default:
                return 0;
        }
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        switch (q(f())) {
            case 1:
                return 1;
            case 2:
            case 3:
            case 4:
            case 5:
                return 30;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 60;
            default:
                return 0;
        }
    }

    public Bitmap r(float f) {
        int iF = f();
        int iQ = q(iF);
        String str = "skateboards/d/s" + f;
        String str2 = "" + f();
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        int iS = s(iF, 1);
        Bitmap bitmapV = v(iQ, 1, iS, f);
        if (iQ == 1) {
            bitmapW1 = bitmapV;
        } else if (bitmapV != null) {
            bitmapW1 = n23.j(bitmapV.getWidth(), bitmapV.getHeight(), new a(this, bitmapV, iQ, iF, f, iS));
        }
        App.C3(bitmapW1, str, str2);
        return bitmapW1;
    }

    public String w() {
        int iF = f() / 1000;
        int i = iF % 100;
        if (i == 0) {
            return "";
        }
        String strE = mw.e(i);
        int i2 = (iF / 100) % 100;
        if (i2 == 0) {
            return strE;
        }
        int i3 = (iF / 10000) % 100;
        if (i3 != 0) {
            return mw.e(i3);
        }
        return strE + "-" + mw.e(i2);
    }

    public final Bitmap z(int i, float f) {
        if (i == 6) {
            return y("s", f);
        }
        String str = "skateboards/d/s" + f + "/s";
        String str2 = "" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(y("s", f), i);
        App.C3(bitmapA, str, str2);
        return bitmapA;
    }
}
