package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class by3 implements defpackage.fs3 {
    public final int[] a = new int[2];

    @Override // defpackage.fs3
    public final void a(View view, JSONObject jSONObject, defpackage.gq3 gq3Var, boolean z, boolean z2) throws JSONException {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!z) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    ((rt3) gq3Var).a(viewGroup.getChildAt(i), this, jSONObject, z2);
                }
                return;
            }
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
            }
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ArrayList arrayList3 = (ArrayList) map.get((Float) obj);
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ((rt3) gq3Var).a((View) obj2, this, jSONObject, z2);
                }
            }
        }
    }

    @Override // defpackage.fs3
    public final JSONObject a(View view) {
        if (view == null) {
            return pe2.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.a);
        int[] iArr = this.a;
        return pe2.a(iArr[0], iArr[1], width, height);
    }
}
