package ads_mobile_sdk;

import android.view.ViewGroup;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qo extends lt2 implements nm0 {
    public final /* synthetic */ defpackage.lj3 a;
    public final /* synthetic */ AdLoadCallback b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo(defpackage.lj3 lj3Var, AdLoadCallback adLoadCallback, ViewGroup viewGroup, boolean z, r10 r10Var) {
        super(1, r10Var);
        this.a = lj3Var;
        this.b = adLoadCallback;
        this.c = viewGroup;
        this.d = z;
    }

    public final r10 create(r10 r10Var) {
        return new qo(this.a, this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        wy2 wy2VarA = this.a.a();
        ek1 ek1Var = new ek1(this.b, new po(this.a, null));
        ViewGroup viewGroup = this.c;
        boolean z = this.d;
        wy2VarA.getClass();
        wy2VarA.B = viewGroup;
        if (z) {
            wy2VarA.y = ek1Var;
        }
        wy2VarA.a(ek1Var);
        return j03.a;
    }
}
