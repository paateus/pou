package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.d1;
import com.unity3d.services.core.device.MimeTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w0 implements x0 {
    public String a;
    public String b;
    public q0 c;
    public t0 d;
    public u0 e;
    public y0 f;
    public z0 g;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        d1.a(jSONObject, "id", this.a);
        d1.a(jSONObject, "spotId", this.b);
        d1.a(jSONObject, "display", this.c);
        d1.a(jSONObject, "monitor", this.d);
        d1.a(jSONObject, "native", this.e);
        d1.a(jSONObject, MimeTypes.BASE_TYPE_VIDEO, this.f);
        d1.a(jSONObject, "viewability", this.g);
        return jSONObject.toString();
    }
}
