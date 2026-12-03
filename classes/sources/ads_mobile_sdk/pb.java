package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdSourceResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pb {
    public final ex0 a;
    public String b;
    public zy c;
    public JsonObject d;
    public AdSourceResponseInfo e;
    public List f;
    public final Map g;

    public pb(ex0 ex0Var) {
        ex0Var.getClass();
        this.a = ex0Var;
        this.f = Collections.synchronizedList(new ArrayList());
        this.g = Collections.synchronizedMap(new LinkedHashMap());
    }

    public final Bundle a(JsonObject jsonObject) {
        zy zyVar = this.c;
        if (zyVar == null) {
            vz0.l("commonConfiguration");
            zyVar = null;
        }
        JsonObject jsonObject2 = zyVar.q;
        JsonObject jsonObject3 = this.d;
        if (jsonObject3 == null) {
            jsonObject3 = new JsonObject();
        }
        JsonObject jsonObjectD = jsonObject2.D();
        for (Map.Entry entry : jsonObject3.entrySet()) {
            entry.getClass();
            jsonObjectD.x((String) entry.getKey(), (JsonElement) entry.getValue());
        }
        if (jsonObject != null) {
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:enable_ad_specific_response_info_extras:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                for (Map.Entry entry2 : jsonObject.entrySet()) {
                    entry2.getClass();
                    jsonObjectD.x((String) entry2.getKey(), (JsonElement) entry2.getValue());
                }
            }
        }
        ds1 ds1Var = ds1.a;
        jsonObjectD.getClass();
        Bundle bundleB = ds1.b(jsonObjectD);
        if (bundleB.containsKey("ad_value") && (bundleB.get("ad_value") instanceof Integer)) {
            bundleB.putDouble("ad_value", bundleB.getInt("ad_value"));
        }
        return bundleB;
    }

    public final ResponseInfo a() {
        if (this.c == null) {
            return null;
        }
        AdSourceResponseInfo adSourceResponseInfo = this.e;
        String strB = adSourceResponseInfo != null ? adSourceResponseInfo.b() : null;
        String str = this.b;
        Bundle bundleA = a(null);
        AdSourceResponseInfo adSourceResponseInfo2 = this.e;
        List list = this.f;
        list.getClass();
        return new ResponseInfo(strB, str, bundleA, adSourceResponseInfo2, list);
    }

    public final void a(i2 i2Var, int i) {
        String str = i2Var.d;
        if (str.length() == 0) {
            return;
        }
        Map map = this.g;
        map.getClass();
        if (map.containsKey(str)) {
            return;
        }
        String str2 = i2Var.f;
        ds1 ds1Var = ds1.a;
        AdSourceResponseInfo adSourceResponseInfo = new AdSourceResponseInfo(str2, 0L, null, ds1.b(i2Var.c), i2Var.h, i2Var.i, i2Var.j, i2Var.k);
        this.f.add(i, adSourceResponseInfo);
        Map map2 = this.g;
        map2.getClass();
        map2.put(str, adSourceResponseInfo);
    }

    public final void a(i2 i2Var, long j, MediationAdError mediationAdError) {
        String str = i2Var.d;
        AdSourceResponseInfo adSourceResponseInfo = (AdSourceResponseInfo) this.g.get(str);
        if (adSourceResponseInfo == null) {
            return;
        }
        AdSourceResponseInfo adSourceResponseInfo2 = new AdSourceResponseInfo(adSourceResponseInfo.b(), s80.y(j), mediationAdError, adSourceResponseInfo.c(), adSourceResponseInfo.h(), adSourceResponseInfo.d(), adSourceResponseInfo.f(), adSourceResponseInfo.e());
        Map map = this.g;
        map.getClass();
        map.put(str, adSourceResponseInfo2);
        this.f.set(this.f.indexOf(adSourceResponseInfo), adSourceResponseInfo2);
    }
}
