package ads_mobile_sdk;

import android.util.Base64;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mv {
    public final String a;
    public final lv b;
    public final xw c;

    public mv(String str, lv lvVar, xw xwVar) {
        str.getClass();
        lvVar.getClass();
        this.a = str;
        this.b = lvVar;
        this.c = xwVar;
    }

    public final String a() {
        xw xwVar = this.c;
        if (xwVar != null) {
            return Base64.encodeToString(xwVar.c(), 10);
        }
        return null;
    }

    public final lv b() {
        return this.b;
    }

    public final xw c() {
        return this.c;
    }
}
