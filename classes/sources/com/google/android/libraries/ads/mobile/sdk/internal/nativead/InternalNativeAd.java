package com.google.android.libraries.ads.mobile.sdk.internal.nativead;

import ads_mobile_sdk.b42;
import ads_mobile_sdk.bn2;
import ads_mobile_sdk.ci1;
import ads_mobile_sdk.eo2;
import ads_mobile_sdk.ex0;
import ads_mobile_sdk.fm0;
import ads_mobile_sdk.hl1;
import ads_mobile_sdk.i2;
import ads_mobile_sdk.j12;
import ads_mobile_sdk.ks3;
import ads_mobile_sdk.q02;
import ads_mobile_sdk.s02;
import ads_mobile_sdk.s93;
import ads_mobile_sdk.t32;
import ads_mobile_sdk.v3;
import ads_mobile_sdk.yr;
import ads_mobile_sdk.zy;
import android.view.ViewGroup;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.cn1;
import defpackage.v04;
import defpackage.z94;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class InternalNativeAd extends ci1 {
    public final ex0 A;
    public final v04 B;
    private final Optional<PerAdNativeJavscriptEngineJsContext> jsEngineContext;
    private PerAdNativeJavscriptEngineJsContext localJsEngineContext;
    public final o20 s;
    public final s02 t;
    public final j12 u;
    public final t32 v;
    public final b42 w;
    public final hl1 x;
    public final Gson y;
    public final z94 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalNativeAd(o20 o20Var, String str, i2 i2Var, zy zyVar, ks3 ks3Var, Optional optional, v3 v3Var, fm0 fm0Var, s02 s02Var, j12 j12Var, t32 t32Var, b42 b42Var, hl1 hl1Var, Optional optional2, bn2 bn2Var, s93 s93Var, Gson gson, z94 z94Var, eo2 eo2Var, ex0 ex0Var, BaseRequest baseRequest, v04 v04Var) {
        super(str, i2Var, zyVar, ks3Var, optional, v3Var, fm0Var, bn2Var, s93Var, eo2Var, baseRequest);
        o20Var.getClass();
        str.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ks3Var.getClass();
        optional.getClass();
        v3Var.getClass();
        fm0Var.getClass();
        s02Var.getClass();
        j12Var.getClass();
        t32Var.getClass();
        b42Var.getClass();
        hl1Var.getClass();
        optional2.getClass();
        bn2Var.getClass();
        s93Var.getClass();
        gson.getClass();
        z94Var.getClass();
        eo2Var.getClass();
        ex0Var.getClass();
        baseRequest.getClass();
        this.s = o20Var;
        this.t = s02Var;
        this.u = j12Var;
        this.v = t32Var;
        this.w = b42Var;
        this.x = hl1Var;
        this.jsEngineContext = optional2;
        this.y = gson;
        this.z = z94Var;
        this.A = ex0Var;
        this.B = v04Var;
        this.localJsEngineContext = (PerAdNativeJavscriptEngineJsContext) cn1.b(optional2);
    }

    @Override // ads_mobile_sdk.ci1, defpackage.bg4
    public final Object a(r10 r10Var) {
        this.localJsEngineContext = (PerAdNativeJavscriptEngineJsContext) cn1.b(this.jsEngineContext);
        Object objA = super.a(r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        if (this.t.b != q02.b || this.v.a(viewGroup)) {
            return;
        }
        viewGroup.removeAllViews();
    }

    @Override // ads_mobile_sdk.ci1, defpackage.bg4
    public final void destroy() {
        super.destroy();
        this.u.a();
    }

    public final void e() {
        List list = this.t.p;
    }

    @Override // ads_mobile_sdk.ci1, defpackage.bg4
    public final JsonObject g() {
        return this.t.w;
    }

    public final v04 h() {
        return this.B;
    }

    public final s02 k() {
        return this.t;
    }

    public final j12 p() {
        return this.u;
    }

    public final t32 q() {
        return this.v;
    }

    public final b42 r() {
        return this.w;
    }

    public final void s() {
        this.u.k();
    }

    public final boolean t() {
        ex0 ex0Var = this.A;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads:native_ad_view:on_intercept_touch_event:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean u() {
        ex0 ex0Var = this.A;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads:report_touch_event_on_intercept_touch:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }
}
