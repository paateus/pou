package defpackage;

import ads_mobile_sdk.i01;
import ads_mobile_sdk.ir0;
import ads_mobile_sdk.j01;
import ads_mobile_sdk.k01;
import ads_mobile_sdk.kk1;
import ads_mobile_sdk.l01;
import ads_mobile_sdk.m01;
import ads_mobile_sdk.n01;
import ads_mobile_sdk.o01;
import ads_mobile_sdk.p01;
import ads_mobile_sdk.r01;
import ads_mobile_sdk.s01;
import ads_mobile_sdk.t01;
import ads_mobile_sdk.u01;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class sp3 {
    public static String a(i01 i01Var) throws ok1 {
        i01Var.getClass();
        if (i01Var.a() == kk1.a) {
            return ir0.b.d();
        }
        if (i01Var instanceof t01) {
            return ir0.b.d();
        }
        if (i01Var instanceof s01) {
            s01 s01Var = (s01) i01Var;
            return "WebView HTTP error " + s01Var.d() + ": " + s01Var.c() + " on url: " + s01Var.e();
        }
        if (i01Var instanceof u01) {
            return ir0.e.d();
        }
        if (i01Var instanceof m01) {
            return ((m01) i01Var).c();
        }
        if (i01Var instanceof j01) {
            j01 j01Var = (j01) i01Var;
            String strD = j01Var.d();
            return strD == null ? j01Var.c().toString() : strD;
        }
        if (i01Var instanceof l01) {
            return ((l01) i01Var).c().toString();
        }
        if (i01Var instanceof k01) {
            return i01Var.toString();
        }
        if (i01Var instanceof p01) {
            return ((p01) i01Var).c();
        }
        if (i01Var instanceof n01) {
            return ((n01) i01Var).c();
        }
        if (i01Var instanceof r01) {
            return ((r01) i01Var).c();
        }
        if (i01Var instanceof o01) {
            return ((o01) i01Var).c();
        }
        iq3.a();
        return null;
    }
}
