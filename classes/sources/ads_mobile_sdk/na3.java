package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import defpackage.ag4;
import defpackage.pe4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class na3 implements defpackage.fs3 {
    public final defpackage.fs3 a;

    public na3(by3 by3Var) {
        this.a = by3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fs3
    public final void a(View view, JSONObject jSONObject, defpackage.gq3 gq3Var, boolean z, boolean z2) throws JSONException {
        View rootView;
        ArrayList arrayList = new ArrayList();
        q9 q9Var = q9.c;
        if (q9Var != null) {
            Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(q9Var.b);
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionUnmodifiableCollection.size() * 2) + 3);
            Iterator it = collectionUnmodifiableCollection.iterator();
            while (it.hasNext()) {
                View view2 = (View) ((p9) it.next()).c.get();
                if (view2 != null && defpackage.eu3.d(view2) && (rootView = view2.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fB = defpackage.eu3.b(rootView);
                    int size = arrayList.size();
                    while (size > 0 && defpackage.eu3.b((View) arrayList.get(size - 1)) > fB) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ((rt3) gq3Var).a((View) obj, this.a, jSONObject, z2);
        }
    }

    @Override // defpackage.fs3
    public final JSONObject a(View view) throws JSONException {
        JSONObject jSONObjectA = pe2.a(0, 0, 0, 0);
        try {
            jSONObjectA.put("noOutputDevice", pe4.a(sd2.a() != 1 ? 2 : ag4.a) == 0);
            return jSONObjectA;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with setting output device status", e);
            return jSONObjectA;
        }
    }
}
