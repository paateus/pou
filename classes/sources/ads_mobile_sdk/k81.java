package ads_mobile_sdk;

import defpackage.o54;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k81 implements o54 {
    public final defpackage.dm3 a;

    public k81(defpackage.dm3 dm3Var) {
        dm3Var.getClass();
        this.a = dm3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        j81 j81Var;
        if (r10Var instanceof j81) {
            j81Var = (j81) r10Var;
            int i = j81Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                j81Var.c = i - Integer.MIN_VALUE;
            } else {
                j81Var = new j81(this, r10Var);
            }
        }
        Object obj = j81Var.a;
        Object objF = xz0.f();
        int i2 = j81Var.c;
        try {
            if (i2 == 0) {
                n32.b(obj);
                String str = (String) map.get("u");
                if (str == null) {
                    xs3.a("URL is missing from an httpTrack GMSG: " + map, null, 6);
                    return j03.a;
                }
                defpackage.dm3 dm3Var = this.a;
                URL url = new URL(str);
                j81Var.c = 1;
                if (defpackage.dm3.a(dm3Var, url, null, j81Var, 30) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
        } catch (Exception e) {
            xs3.a(xs3.a, e);
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NAME_HTTP_TRACK;
    }
}
