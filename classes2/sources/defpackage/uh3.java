package defpackage;

import android.view.View;
import defpackage.rc3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class uh3 implements rc3 {
    public final rc3 a;

    public uh3(rc3 rc3Var) {
        this.a = rc3Var;
    }

    @Override // defpackage.rc3
    public void a(View view, JSONObject jSONObject, rc3.a aVar, boolean z, boolean z2) {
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
        ti3 ti3VarE = ti3.e();
        if (ti3VarE != null) {
            Collection collectionA = ti3VarE.a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionA.size() * 2) + 3);
            Iterator it = collectionA.iterator();
            while (it.hasNext()) {
                View viewO = ((nc3) it.next()).o();
                if (viewO != null && xp3.g(viewO) && (rootView = viewO.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fD = xp3.d(rootView);
                    int size = arrayList.size();
                    while (size > 0 && xp3.d((View) arrayList.get(size - 1)) > fD) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.rc3
    public JSONObject a(View view) throws JSONException {
        JSONObject jSONObjectC = vh3.c(0, 0, 0, 0);
        vh3.e(jSONObjectC, cm3.a());
        return jSONObjectC;
    }
}
