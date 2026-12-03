package com.unity3d.ads.core.extensions;

import defpackage.h02;
import defpackage.nz0;
import defpackage.qz0;
import defpackage.uv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JSONArrayExtensionsKt {
    public static final Map<String, List<String>> getHeadersMap(JSONArray jSONArray) throws JSONException {
        jSONArray.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            obj.getClass();
            JSONArray jSONArray2 = (JSONArray) obj;
            List arrayList = (List) linkedHashMap.get(jSONArray2.getString(0));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            String string = jSONArray2.getString(1);
            string.getClass();
            arrayList.add(string);
            linkedHashMap.put(jSONArray2.getString(0), arrayList);
        }
        return linkedHashMap;
    }

    public static final Object[] toTypedArray(JSONArray jSONArray) {
        jSONArray.getClass();
        qz0 qz0VarN = h02.n(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(uv.w(qz0VarN, 10));
        Iterator it = qz0VarN.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.get(((nz0) it).nextInt()));
        }
        return arrayList.toArray(new Object[0]);
    }
}
