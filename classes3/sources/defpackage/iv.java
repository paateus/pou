package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class iv extends gl2 {
    public String o;
    public int p;
    public c62 q;

    public iv(int i, int i2, String str, String str2, int i3, String str3, boolean z) {
        super(3, i, z ? 1 : 2, -1, 1);
        this.q = new c62(i2);
        this.m = str2;
        this.p = i3;
        this.n = str3;
        this.o = str;
    }

    @Override // defpackage.gl2
    public String b() {
        String strReplace = App.X1(xz1.a).replace("#", this.o);
        if (!strReplace.equals("")) {
            return strReplace;
        }
        return this.o + " Coins";
    }

    @Override // defpackage.gl2
    public void h(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        if (z) {
            zp2Var.D.c.a(this.q.d());
            if (!app.J) {
                app.J = true;
            }
        } else {
            zp2Var.D.b.a(this.q.d());
        }
        if (g33Var != null) {
            g33Var.P();
        }
        super.h(app, zp2Var, g33Var, z);
    }

    public Bitmap k() {
        int i;
        switch (this.c) {
            case 2:
            case 5:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                i = 4;
                break;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        return n23.t("coin/pack" + i + ".png");
    }
}
