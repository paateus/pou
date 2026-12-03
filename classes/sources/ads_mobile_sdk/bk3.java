package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bk3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ com.google.android.libraries.ads.mobile.sdk.internal.signals.a b;
    public final /* synthetic */ sh3 c;
    public final /* synthetic */ Signals d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, sh3 sh3Var, Signals signals, r10 r10Var) {
        super(2, r10Var);
        this.b = aVar;
        this.c = sh3Var;
        this.d = signals;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new bk3(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar = this.b;
            sh3 sh3Var = this.c;
            Signals signals = this.d;
            this.a = 1;
            if (aVar.b(sh3Var, signals, this) == objF) {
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
