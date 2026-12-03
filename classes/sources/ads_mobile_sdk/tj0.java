package ads_mobile_sdk;

import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.common.AdInspectorError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tj0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ok0 b;
    public final /* synthetic */ AdInspectorError c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj0(ok0 ok0Var, AdInspectorError adInspectorError, r10 r10Var) {
        super(2, r10Var);
        this.b = ok0Var;
        this.c = adInspectorError;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new tj0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new tj0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ok0 ok0Var = this.b;
            String strA = this.c.a();
            this.a = 1;
            if (ok0.a(ok0Var, true, strA, (Activity) null, false, (r10) this, 12) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
