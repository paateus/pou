package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationStatus;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class we extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ OnAdapterInitializationCompleteListener b;
    public final /* synthetic */ hf c;
    public final /* synthetic */ Set d;
    public OnAdapterInitializationCompleteListener e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(r10 r10Var, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, hf hfVar, Set set) {
        super(2, r10Var);
        this.b = onAdapterInitializationCompleteListener;
        this.c = hfVar;
        this.d = set;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new we(r10Var, this.b, this.c, this.d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener2 = this.b;
            hf hfVar = this.c;
            Set set = this.d;
            this.e = onAdapterInitializationCompleteListener2;
            this.a = 1;
            hfVar.getClass();
            Object objA = hf.a(hfVar, set, (r10) this);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
            onAdapterInitializationCompleteListener = onAdapterInitializationCompleteListener2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            onAdapterInitializationCompleteListener = this.e;
            n32.b(obj);
        }
        onAdapterInitializationCompleteListener.a((InitializationStatus) obj);
        return j03.a;
    }
}
