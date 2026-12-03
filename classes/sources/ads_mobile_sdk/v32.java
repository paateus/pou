package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.gson.JsonObject;
import defpackage.o54;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v32 implements o54 {
    public final j12 a;

    public v32(j12 j12Var) {
        j12Var.getClass();
        this.a = j12Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        JsonObject jsonObject;
        j12 j12VarP;
        defpackage.m14 m14Var = (defpackage.m14) this.a.c.get();
        if (m14Var != null) {
            p32 p32Var = (p32) m14Var;
            synchronized (p32Var) {
                if (p32Var.d.get()) {
                    jsonObject = new JsonObject();
                } else {
                    InternalNativeAd internalNativeAd = p32Var.i;
                    if (internalNativeAd == null || (j12VarP = internalNativeAd.p()) == null) {
                        jsonObject = new JsonObject();
                    } else {
                        FrameLayout frameLayout = p32Var.b;
                        LinkedHashMap linkedHashMap = p32Var.h;
                        ImageView.ScaleType scaleType = p32Var.f;
                        if (scaleType == null) {
                            scaleType = t32.i;
                        }
                        jsonObject = j12VarP.a(frameLayout, scaleType, linkedHashMap);
                    }
                }
            }
        } else {
            jsonObject = new JsonObject();
        }
        Object objA = r31Var.a(jsonObject, "nativeAdViewSignalsReady", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NATIVE_AD_VIEW_SIGNALS;
    }
}
