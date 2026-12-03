package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class df extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ hf b;
    public final /* synthetic */ AdapterInitializationConfig c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(hf hfVar, AdapterInitializationConfig adapterInitializationConfig, r10 r10Var) {
        super(2, r10Var);
        this.b = hfVar;
        this.c = adapterInitializationConfig;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new df(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new df(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            hf hfVar = this.b;
            AdapterInitializationConfig adapterInitializationConfig = this.c;
            this.a = 1;
            hfVar.getClass();
            if (hf.a(hfVar, adapterInitializationConfig, (OnAdapterInitializationCompleteListener) null, (r10) this) == objF) {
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
