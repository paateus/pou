package defpackage;

import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ji3 implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ rm3 b;

    public ji3(rm3 rm3Var, mk3 mk3Var) {
        this.b = rm3Var;
        this.a = mk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md3 md3VarA;
        rm3 rm3Var = this.b;
        if (rm3Var.a()) {
            try {
                md3VarA = gc3.a(new JSONObject(rm3Var.j.version()));
            } catch (Exception e) {
                tf3.a(zj3.ONE_DT_GENERAL_ERROR, e);
                sd3.b("%s: resolveIgniteServiceVersion : unable to resolve version : %s", "IgniteAuthenticationComponent", e.toString());
            }
        } else {
            md3VarA = new md3(false, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }
        rm3Var.i = md3VarA;
        oi3.b.post(this.a);
    }
}
