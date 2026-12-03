package com.fyber.inneractive.sdk.measurement;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.network.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f {
    public k3 a;
    public g3 b;
    public kd1 c;
    public boolean d = false;
    public boolean e = false;
    public v0 f;

    public final ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            w23 w23VarB = null;
            try {
                if (hVar.a != null) {
                    w23VarB = (TextUtils.isEmpty(hVar.e) || TextUtils.isEmpty(hVar.d)) ? w23.b(hVar.a) : w23.a(hVar.e, hVar.a, hVar.d);
                }
            } catch (Throwable th) {
                a(th);
            }
            if (w23VarB != null) {
                arrayList.add(w23VarB);
            }
        }
        return arrayList;
    }

    public final void a(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String str = "OpenMeasurementNativeVideoTracker - " + th.getMessage();
        v0 v0Var = this.f;
        z.a(simpleName, str, v0Var != null ? v0Var.a : null, v0Var != null ? v0Var.b : null);
    }
}
