package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.wg4;
import java.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class as extends ci1 {
    public final wg4 n;
    public boolean o;
    public boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as(String str, i2 i2Var, zy zyVar, ks3 ks3Var, Optional optional, v3 v3Var, fm0 fm0Var, wg4 wg4Var, bn2 bn2Var, s93 s93Var, eo2 eo2Var, BaseRequest baseRequest) {
        super(str, i2Var, zyVar, ks3Var, optional, v3Var, fm0Var, bn2Var, s93Var, eo2Var, baseRequest);
        str.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ks3Var.getClass();
        optional.getClass();
        v3Var.getClass();
        fm0Var.getClass();
        wg4Var.getClass();
        bn2Var.getClass();
        s93Var.getClass();
        eo2Var.getClass();
        baseRequest.getClass();
        this.n = wg4Var;
    }

    public final void a(Context context) {
        context.getClass();
        b21 b21VarL = l();
        if (b21VarL != null) {
            a.a(b21VarL, (CancellationException) null, 1, (Object) null);
        }
        a((b21) null);
        this.n.a(context, this.o, this.p);
    }
}
