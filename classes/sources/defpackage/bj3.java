package defpackage;

import ads_mobile_sdk.f01;
import ads_mobile_sdk.ks3;
import ads_mobile_sdk.s11;
import ads_mobile_sdk.uj2;
import com.google.common.base.Splitter;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class bj3 {
    public static void a(int i, String str) {
        str.getClass();
        Splitter splitter = f01.a;
        f01.b(i + ": " + str, null);
    }

    public static void b(s11 s11Var, UUID uuid) {
        s11Var.getClass();
        uuid.getClass();
        Splitter splitter = f01.a;
        f01.b("Trace " + s11Var.name() + " started.", null);
    }

    public static void c(uj2 uj2Var, ks3 ks3Var) {
        uj2Var.getClass();
        ks3Var.getClass();
        String str = uj2Var.m ? "successfully" : "unsuccessfully";
        Splitter splitter = f01.a;
        f01.b("Trace " + uj2Var.c.name() + " completed " + str + " in " + s80.y(uj2Var.c()) + "ms.", null);
    }
}
