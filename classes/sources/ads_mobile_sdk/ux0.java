package ads_mobile_sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ux0 {
    public static final Pattern b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final ArrayList a = new ArrayList();

    public final void a(View view, tx0 tx0Var, String str) {
        sx0 sx0Var;
        if (view == null) {
            kn.a("FriendlyObstruction is null");
            return;
        }
        if (str != null) {
            if (str.length() > 50) {
                kn.a("FriendlyObstruction has detailed reason over 50 characters in length");
                return;
            } else if (!b.matcher(str).matches()) {
                kn.a("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
                return;
            }
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                sx0Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            sx0Var = (sx0) obj;
            if (sx0Var.a.get() == view) {
                break;
            }
        }
        if (sx0Var == null) {
            this.a.add(new sx0(view, tx0Var, str));
        }
    }
}
