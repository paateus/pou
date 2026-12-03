package defpackage;

import android.view.View;
import defpackage.cd3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class ai3 implements cd3 {
    public final cd3 a;

    public ai3(cd3 cd3Var) {
        this.a = cd3Var;
    }

    @Override // defpackage.cd3
    public void a(View view, JSONObject jSONObject, cd3.a aVar, boolean z, boolean z2) {
        ArrayList arrayListB = b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            aVar.a((View) obj, this.a, jSONObject, z2);
        }
    }

    public ArrayList b() {
        View rootView;
        ArrayList arrayList = new ArrayList();
        zh3 zh3VarE = zh3.e();
        if (zh3VarE != null) {
            Collection collectionA = zh3VarE.a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionA.size() * 2) + 3);
            Iterator it = collectionA.iterator();
            while (it.hasNext()) {
                View viewH = ((yc3) it.next()).h();
                if (viewH != null && zp3.e(viewH) && (rootView = viewH.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fC = zp3.c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && zp3.c((View) arrayList.get(size - 1)) > fC) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.cd3
    public JSONObject a(View view) throws JSONException {
        JSONObject jSONObjectC = bi3.c(0, 0, 0, 0);
        bi3.e(jSONObjectC, bm3.a());
        return jSONObjectC;
    }
}
