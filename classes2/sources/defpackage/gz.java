package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class gz {
    public static boolean a() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(App.n2().getApplicationContext());
        String string = defaultSharedPreferences.getString("IABTCF_PurposeConsents", "");
        String string2 = defaultSharedPreferences.getString("IABTCF_VendorConsents", "");
        String string3 = defaultSharedPreferences.getString("IABTCF_VendorLegitimateInterests", "");
        String string4 = defaultSharedPreferences.getString("IABTCF_PurposeLegitimateInterests", "");
        boolean zB = b(string2, 755);
        boolean zB2 = b(string3, 755);
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(2);
        arrayList2.add(7);
        arrayList2.add(9);
        arrayList2.add(10);
        return c(arrayList, string, zB) && d(arrayList2, string, string4, zB, zB2);
    }

    public static boolean b(String str, int i) {
        return str != null && str.length() >= i && str.charAt(i - 1) == '1';
    }

    public static boolean c(List list, String str, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!b(str, ((Integer) it.next()).intValue())) {
                return false;
            }
        }
        return z;
    }

    public static boolean d(List list, String str, String str2, boolean z, boolean z2) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return true;
            }
            Integer num = (Integer) it.next();
            boolean z3 = b(str2, num.intValue()) && z2;
            boolean z4 = b(str, num.intValue()) && z;
            if (!z3 && !z4) {
                return false;
            }
        }
    }
}
