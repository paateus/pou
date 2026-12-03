package defpackage;

import ads_mobile_sdk.yr;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vm3 extends yr {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm3(md4 md4Var) {
        super(md4Var);
        md4Var.getClass();
    }

    public final String c() {
        return (String) a("gads:sdk_core_constants:experiment_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, yr.o);
    }

    public final long f() {
        a aVar = s80.b;
        return ((s80) a("gads:js_eng_full_load:timeout_millis", hc4.a(60, w80.e, "gads:js_eng_full_load:timeout_millis", "key"), yr.j)).W();
    }

    public final List g() {
        List listO = tv.o(new String[]{"/noop", "/updateActiveView", "/trackActiveViewUnit", "/jsLoaded", "/impressionRecorded", "/refresh", "/requestReload", "/navigation", "/closeStoreOverlay", "/instrument"});
        listO.getClass();
        return (List) a("gads:missing_gmsg_handlers_to_ignore", listO, yr.g);
    }
}
