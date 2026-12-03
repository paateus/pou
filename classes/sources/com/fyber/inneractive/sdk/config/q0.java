package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.d1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q0 implements com.fyber.inneractive.sdk.util.c1 {
    public Integer a = null;
    public UnitDisplayType b;
    public Boolean c;
    public Integer d;

    @Override // com.fyber.inneractive.sdk.util.c1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        d1.a(jSONObject, "refresh", this.a);
        d1.a(jSONObject, "unitDisplayType", this.b);
        d1.a(jSONObject, "close", this.c);
        d1.a(jSONObject, "hideDelay", this.d);
        return jSONObject;
    }
}
