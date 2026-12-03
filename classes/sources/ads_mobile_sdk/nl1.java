package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nl1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ cm1 b;
    public final /* synthetic */ OnAdapterInitializationCompleteListener c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl1(cm1 cm1Var, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, r10 r10Var) {
        super(2, r10Var);
        this.b = cm1Var;
        this.c = onAdapterInitializationCompleteListener;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new nl1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new nl1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (ads_mobile_sdk.hf.a(r1, r2, r6, (r10) r5) == r0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.dx dxVar = this.b.A;
            this.a = 1;
            if (dxVar.h0(this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        cm1 cm1Var = this.b;
        hf hfVar = cm1Var.i;
        InitializationConfig initializationConfigA = cm1Var.s.a();
        AdapterInitializationConfig adapterInitializationConfigB = initializationConfigA != null ? initializationConfigA.b() : null;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener = this.c;
        this.a = 2;
        hfVar.getClass();
    }
}
