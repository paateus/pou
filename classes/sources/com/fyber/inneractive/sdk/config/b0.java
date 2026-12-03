package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.e1;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b0 implements u {
    public final /* synthetic */ IAConfigManager a;

    public b0(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    @Override // com.fyber.inneractive.sdk.config.u
    public final void onGlobalConfigChanged(v vVar, r rVar) {
        com.fyber.inneractive.sdk.network.f fVar = this.a.H;
        fVar.getClass();
        int iA = IAConfigManager.Q.u.b.a("send_events_batch_interval", 30, -1);
        int i = iA >= 0 ? iA : 30;
        String property = System.getProperty("fyber.marketplace.use_batch_interval");
        if (property != null && !Boolean.getBoolean(property)) {
            i = 0;
        }
        fVar.f = true;
        fVar.e = i;
        e1 e1Var = fVar.d;
        if (e1Var != null && e1Var.hasMessages(12312329)) {
            fVar.d.removeMessages(12312329);
        }
        long j = fVar.e * 1000;
        e1 e1Var2 = fVar.d;
        if (e1Var2 != null) {
            e1Var2.post(new com.fyber.inneractive.sdk.network.c(fVar, 12312329, j));
        }
        IAConfigManager iAConfigManager = this.a;
        com.fyber.inneractive.sdk.serverapi.extradata.d dVar = iAConfigManager.J;
        r rVar2 = iAConfigManager.u.b;
        JSONObject jSONObject = new JSONObject();
        String strA = rVar2.a("k", (String) null);
        if (strA != null) {
            try {
                jSONObject = new JSONObject(strA);
            } catch (JSONException unused) {
            }
        }
        dVar.getClass();
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, Integer.valueOf(jSONObject.optInt(next, 0)));
        }
        dVar.e.clear();
        dVar.e.putAll(map);
    }
}
