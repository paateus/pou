package defpackage;

import ads_mobile_sdk.iq3;
import ads_mobile_sdk.km1;
import ads_mobile_sdk.q02;
import ads_mobile_sdk.s02;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class k54 {
    public static s02 a(c34 c34Var, AdChoicesPlacement adChoicesPlacement) {
        km1 km1Var;
        km1 km1Var2;
        c34Var.getClass();
        adChoicesPlacement.getClass();
        s02 s02Var = new s02();
        s02Var.b = q02.a;
        s02Var.a = 6;
        ArrayList arrayListF = c34Var.f();
        k74 k74Var = arrayListF != null ? (k74) bw.W(arrayListF) : null;
        if (k74Var != null) {
            Drawable drawableE = k74Var.e();
            Uri uriD = k74Var.d();
            if (uriD == null) {
                uriD = Uri.EMPTY;
            }
            uriD.getClass();
            km1Var = new km1(drawableE, uriD, k74Var.a(), k74Var.c(), k74Var.b());
        } else {
            km1Var = null;
        }
        s02Var.f = km1Var;
        k74 icon = c34Var.getIcon();
        if (icon != null) {
            Drawable drawableE2 = icon.e();
            Uri uriD2 = icon.d();
            if (uriD2 == null) {
                uriD2 = Uri.EMPTY;
            }
            uriD2.getClass();
            km1Var2 = new km1(drawableE2, uriD2, icon.a(), icon.c(), icon.b());
        } else {
            km1Var2 = null;
        }
        s02Var.g = km1Var2;
        for (Map.Entry entry : dc1.l(new lo1[]{xx2.a("headline", c34Var.getHeadline()), xx2.a("body", c34Var.getBody()), xx2.a("advertiser", c34Var.getAdvertiser()), xx2.a("call_to_action", c34Var.getCallToAction()), xx2.a("store", c34Var.getStore()), xx2.a("price", c34Var.getPrice())}).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                s02Var.d.put(str, str2);
            }
        }
        s02Var.k = c34Var.a();
        s02Var.m = c34Var.getHasVideoContent() ? new iq3() : null;
        s02Var.r = c34Var.getExtras();
        s02Var.s = c34Var.e();
        s02Var.t = c34Var.c();
        s02Var.u = adChoicesPlacement;
        return s02Var;
    }
}
