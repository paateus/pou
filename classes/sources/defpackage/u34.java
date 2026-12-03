package defpackage;

import ads_mobile_sdk.by3;
import ads_mobile_sdk.fd;
import ads_mobile_sdk.gl3;
import ads_mobile_sdk.na3;
import ads_mobile_sdk.p9;
import ads_mobile_sdk.pe2;
import ads_mobile_sdk.q9;
import ads_mobile_sdk.ra3;
import ads_mobile_sdk.rt3;
import android.util.Log;
import android.view.View;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u34 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        rt3 rt3Var = rt3.g;
        rt3Var.getClass();
        rt3Var.b.clear();
        Iterator it = Collections.unmodifiableCollection(q9.c.b).iterator();
        while (it.hasNext()) {
            ((p9) it.next()).getClass();
        }
        rt3Var.f = System.nanoTime();
        rt3Var.d.a();
        long jNanoTime = System.nanoTime();
        na3 na3Var = rt3Var.c.b;
        if (rt3Var.d.f.size() > 0) {
            Iterator it2 = rt3Var.d.f.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                JSONObject jSONObjectA = na3Var.a(null);
                View view = (View) rt3Var.d.c.get(str);
                by3 by3Var = rt3Var.c.a;
                String str2 = (String) rt3Var.d.g.get(str);
                if (str2 != null) {
                    JSONObject jSONObjectA2 = by3Var.a(view);
                    try {
                        jSONObjectA2.put("adSessionId", str);
                    } catch (JSONException e) {
                        gg3.a("Error with setting ad session id", e);
                    }
                    try {
                        jSONObjectA2.put("notVisibleReason", str2);
                    } catch (JSONException e2) {
                        Log.e("OMIDLIB", "Error with setting not visible reason", e2);
                    }
                    pe2.a(jSONObjectA, jSONObjectA2);
                }
                pe2.b(jSONObjectA);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                gl3 gl3Var = rt3Var.e;
                gl3Var.b.a(new w94(gl3Var, hashSet, jSONObjectA, jNanoTime));
            }
        }
        if (rt3Var.d.e.size() > 0) {
            JSONObject jSONObjectA3 = na3Var.a(null);
            na3Var.a(null, jSONObjectA3, rt3Var, true, false);
            pe2.b(jSONObjectA3);
            gl3 gl3Var2 = rt3Var.e;
            gl3Var2.b.a(new vd3(gl3Var2, rt3Var.d.e, jSONObjectA3, jNanoTime));
        } else {
            gl3 gl3Var3 = rt3Var.e;
            gl3Var3.b.a(new w54(gl3Var3));
        }
        fd fdVar = rt3Var.d;
        fdVar.a.clear();
        fdVar.b.clear();
        fdVar.c.clear();
        fdVar.d.clear();
        fdVar.e.clear();
        fdVar.f.clear();
        fdVar.g.clear();
        fdVar.j = false;
        fdVar.h.clear();
        System.nanoTime();
        if (rt3Var.a.size() > 0) {
            Iterator it3 = rt3Var.a.iterator();
            if (it3.hasNext()) {
                it3.next().getClass();
                t54.a();
                return;
            }
        }
        ra3.d.a();
    }
}
