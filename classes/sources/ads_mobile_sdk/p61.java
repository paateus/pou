package ads_mobile_sdk;

import android.content.Context;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import com.google.android.play.core.hsdp.service.HsdpPrewarmRequest;
import defpackage.hc4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p61 {
    public final Context a;
    public final ex0 b;
    public final defpackage.g81 c;

    public p61(Context context, ex0 ex0Var) {
        context.getClass();
        ex0Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = i81.a(new k61(this));
    }

    public final Object a(String str, String str2, Map map, boolean z, vg2 vg2Var) {
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        a aVar = s80.b;
        return fw2.e(s80.y(((s80) ex0Var.a("gads:hsdp_open_timeout:ms", hc4.a(60, defpackage.w80.e, "gads:hsdp_open_timeout:ms", "key"), yr.j)).W()), new m61(this, str, str2, map, z, null), vg2Var);
    }

    public final void a(String str) {
        str.getClass();
        synchronized (((HsdpDeepLinkService) this.c.getValue())) {
            ((HsdpDeepLinkService) this.c.getValue()).c(str);
            j03 j03Var = j03.a;
        }
    }

    public final Object a(HsdpPrewarmRequest hsdpPrewarmRequest, jo2 jo2Var) {
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        a aVar = s80.b;
        return fw2.e(s80.y(((s80) ex0Var.a("gads:hsdp_prewarm_timeout:ms", hc4.a(60, defpackage.w80.e, "gads:hsdp_prewarm_timeout:ms", "key"), yr.j)).W()), new o61(this, hsdpPrewarmRequest, null), jo2Var);
    }
}
