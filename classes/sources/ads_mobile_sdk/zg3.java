package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.Signal;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalGenerationResult;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zg3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ eh3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg3(eh3 eh3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = eh3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new zg3(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new zg3(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            eh3 eh3Var = this.b;
            this.a = 1;
            eh3Var.getClass();
            obj = eh3.a(eh3Var, (r10) this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof q01) {
            return new SignalGenerationResult.Success((Signal) ((q01) ja4Var).b);
        }
        if (ja4Var instanceof i01) {
            return new SignalGenerationResult.Failure(defpackage.zy3.a((i01) ja4Var));
        }
        defpackage.iq3.a();
        return null;
    }
}
