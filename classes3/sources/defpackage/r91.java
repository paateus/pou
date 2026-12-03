package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class r91 extends gl2 {
    public r91(int i, int i2, int i3, int i4) {
        super(13, i2, i, i3, i4);
    }

    public static String k(int i) {
        return i != 100 ? i != 200 ? "" : "thick" : "thin";
    }

    public int l() {
        int i = this.c - this.d;
        if (i == 1) {
            return -15658735;
        }
        if (i != 18) {
            return mw.c(i);
        }
        return -1118482;
    }

    public String m(App app) {
        return app.b2(mw.f(this.c - this.d));
    }

    public int n() {
        int i = this.d;
        if (i != 100) {
            return i != 200 ? 0 : 8;
        }
        return 4;
    }
}
