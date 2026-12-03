package com.unity3d.ads.core.extensions;

import defpackage.p82;
import defpackage.v82;
import defpackage.vz0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JSONObjectExtensionsKt {
    public static final Map<String, Object> toBuiltInMap(JSONObject jSONObject) {
        jSONObject.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        p82 p82VarD = v82.d(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : p82VarD) {
            Object objOpt = jSONObject.opt((String) obj);
            if (objOpt == null || vz0.a(String.valueOf(objOpt), "undefined") || vz0.a(String.valueOf(objOpt), "null")) {
                objOpt = null;
            }
            linkedHashMap.put(obj, objOpt);
        }
        return linkedHashMap;
    }
}
