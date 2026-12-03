package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x {
    public final /* synthetic */ y a;

    public x(y yVar) {
        this.a = yVar;
    }

    public final void a(com.fyber.inneractive.sdk.network.t tVar, String str, String str2, com.fyber.inneractive.sdk.ignite.r rVar) {
        y yVar = this.a;
        InneractiveAdRequest inneractiveAdRequest = yVar.a;
        com.fyber.inneractive.sdk.response.e eVar = yVar.b;
        com.fyber.inneractive.sdk.config.global.r rVar2 = yVar.c;
        JSONArray jSONArrayB = rVar2 != null ? rVar2.b() : null;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.b = tVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        JSONObject jSONObject = new JSONObject();
        if (rVar != null) {
            String strB = rVar.b();
            try {
                jSONObject.put("ignitem", strB);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", "ignitem", strB);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("message", str);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "message", str);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject.put("error_code", str2);
            } catch (Exception unused3) {
                IAlog.f("Got exception adding param to json object: %s, %s", "error_code", str2);
            }
        }
        wVar.f.put(jSONObject);
        wVar.a((String) null);
    }

    public final void a(com.fyber.inneractive.sdk.network.u uVar, com.fyber.inneractive.sdk.ignite.r rVar) {
        y yVar = this.a;
        InneractiveAdRequest inneractiveAdRequest = yVar.a;
        com.fyber.inneractive.sdk.response.e eVar = yVar.b;
        com.fyber.inneractive.sdk.config.global.r rVar2 = yVar.c;
        JSONArray jSONArrayB = rVar2 != null ? rVar2.b() : null;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        com.fyber.inneractive.sdk.network.x xVar = new com.fyber.inneractive.sdk.network.x();
        xVar.a(rVar.b(), "ignitem");
        this.a.a(xVar, (Object[]) null);
        wVar.f.put(xVar.a);
        wVar.a((String) null);
    }
}
