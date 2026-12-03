package ads_mobile_sdk;

import android.net.Uri;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ts0 implements tz0 {
    public final ss0 a;
    public final ex0 b;

    public ts0(ss0 ss0Var, ex0 ex0Var) {
        ss0Var.getClass();
        ex0Var.getClass();
        this.a = ss0Var;
        this.b = ex0Var;
    }

    public final h32 intercept(a aVar) {
        aVar.getClass();
        Uri.Builder builderAppendQueryParameter = Uri.parse(as2.H(aVar.b().j().toString(), this.b.R(), this.a.c, false, 4, (Object) null)).buildUpon().appendQueryParameter("gmp_app_id", this.a.a).appendQueryParameter("fbs_aiid", this.a.b);
        if (builderAppendQueryParameter.build().getQueryParameter("fbs_aeid") == null) {
            builderAppendQueryParameter.appendQueryParameter("fbs_aeid", this.a.c);
        }
        Uri uriBuild = builderAppendQueryParameter.build();
        a aVar2 = new a();
        String string = uriBuild.toString();
        string.getClass();
        return aVar.a(aVar2.p(string).b());
    }
}
