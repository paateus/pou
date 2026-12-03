package ads_mobile_sdk;

import android.content.Intent;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gd3 implements o54 {
    public final o21 a;

    public gd3(o21 o21Var) {
        o21Var.getClass();
        this.a = o21Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("text");
        String str2 = (String) map.get("title");
        if (str == null || es2.f0(str)) {
            return j03.a;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        if (str2 != null && !es2.f0(str2)) {
            intent.putExtra("android.intent.extra.TITLE", str2);
        }
        this.a.a(intent);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_SHARE_SHEET;
    }
}
