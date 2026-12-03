package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalGenerationCallback;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xg3 extends lt2 implements bn0 {
    public final /* synthetic */ SignalGenerationCallback a;
    public final /* synthetic */ ja4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg3(ja4 ja4Var, SignalGenerationCallback signalGenerationCallback, r10 r10Var) {
        super(2, r10Var);
        this.a = signalGenerationCallback;
        this.b = ja4Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xg3(this.b, this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        SignalGenerationCallback signalGenerationCallback = this.a;
        return new xg3(this.b, signalGenerationCallback, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        defpackage.wx3 wx3Var = o21.f;
        SignalGenerationCallback signalGenerationCallback = this.a;
        zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new wg3(this.b, signalGenerationCallback, null), 3, (Object) null);
        return j03.a;
    }
}
