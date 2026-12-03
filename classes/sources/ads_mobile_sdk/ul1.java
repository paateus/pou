package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ul1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ cm1 b;
    public final /* synthetic */ OnAdapterInitializationCompleteListener c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul1(cm1 cm1Var, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, r10 r10Var) {
        super(2, r10Var);
        this.b = cm1Var;
        this.c = onAdapterInitializationCompleteListener;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ul1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ul1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            cm1 cm1Var = this.b;
            OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener = this.c;
            this.a = 1;
            if (cm1Var.a(onAdapterInitializationCompleteListener, (r10) this) == objF) {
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
