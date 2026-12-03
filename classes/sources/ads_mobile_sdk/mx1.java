package ads_mobile_sdk;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.R;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mx1 {
    public final an0 a;
    public final ix1 b;
    public final o21 c;
    public final o20 d;
    public final f0 e;

    public mx1(an0 an0Var, ix1 ix1Var, o21 o21Var, o20 o20Var, f0 f0Var) {
        an0Var.getClass();
        ix1Var.getClass();
        o21Var.getClass();
        o20Var.getClass();
        f0Var.getClass();
        this.a = an0Var;
        this.b = ix1Var;
        this.c = o21Var;
        this.d = o20Var;
        this.e = f0Var;
    }

    public final j03 a(r31 r31Var, Map map) {
        String string;
        String string2;
        String string3;
        String string4;
        Activity activityG = this.e.g();
        if (activityG == null) {
            zn.d(this.d, (a20) null, (s20) null, new kx1(this, r31Var, "Activity context is required to show calendar event alert.", null), 3, (Object) null);
            return j03.a;
        }
        an0 an0Var = this.a;
        an0Var.getClass();
        Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
        type.getClass();
        if (!an0Var.a(type)) {
            zn.d(this.d, (a20) null, (s20) null, new kx1(this, r31Var, "This feature is not available on the device.", null), 3, (Object) null);
            return j03.a;
        }
        String str = (String) map.get("start_ticks");
        Long lS = str != null ? zr2.s(str) : null;
        String str2 = (String) map.get("end_ticks");
        Long lS2 = str2 != null ? zr2.s(str2) : null;
        String str3 = (String) map.get("description");
        String str4 = str3 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str3;
        String str5 = (String) map.get("summary");
        String str6 = str5 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str5;
        String str7 = (String) map.get("location");
        String str8 = str7 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str7;
        Resources resources = activityG.getResources();
        if (resources == null || (string = resources.getString(R.string.f)) == null) {
            string = "Create calendar event";
        }
        if (resources == null || (string2 = resources.getString(R.string.d)) == null) {
            string2 = "Allow Ad to create a calendar event?";
        }
        if (resources == null || (string3 = resources.getString(R.string.b)) == null) {
            string3 = "Accept";
        }
        if (resources == null || (string4 = resources.getString(R.string.c)) == null) {
            string4 = "Decline";
        }
        zn.d(this.d, (a20) null, (s20) null, new lx1(activityG, string, string2, string3, string4, str4, str8, str6, lS, lS2, this, r31Var, null), 3, (Object) null);
        return j03.a;
    }
}
