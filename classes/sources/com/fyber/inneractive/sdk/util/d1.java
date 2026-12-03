package com.fyber.inneractive.sdk.util;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d1 {
    public static void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (obj != null) {
            try {
                if (obj instanceof c1) {
                    jSONObject.putOpt(str, ((c1) obj).a());
                } else {
                    jSONObject.putOpt(str, obj);
                }
            } catch (JSONException unused) {
            }
        }
    }
}
