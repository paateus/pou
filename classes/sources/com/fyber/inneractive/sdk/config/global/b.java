package com.fyber.inneractive.sdk.config.global;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public String a;
    public int b;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public static void a(b bVar, JSONObject jSONObject, boolean z) {
        String next;
        d cVar;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                next = itKeys.next();
                next.getClass();
                switch (next) {
                    case "demand":
                        cVar = new c(jSONObject.getJSONArray(next), z);
                        break;
                    case "pub_id":
                        cVar = new i(jSONObject.getJSONArray(next), z);
                        break;
                    case "placement_type":
                        cVar = new h(jSONObject.getJSONArray(next), z);
                        break;
                    case "os":
                        cVar = new f(z, jSONObject.getString(next));
                        break;
                    case "sdk":
                        cVar = new j(z, jSONObject.getString(next));
                        break;
                    default:
                        cVar = null;
                        break;
                }
                if (cVar != null) {
                    bVar.d.add(cVar);
                } else {
                    IAlog.a("b: Unsupported filter type: ".concat(next), new Object[0]);
                }
            }
        }
    }

    public final String toString() {
        return String.format("experiment: id=%s, variants=%s, filters=%s", this.a, this.c, this.d);
    }
}
