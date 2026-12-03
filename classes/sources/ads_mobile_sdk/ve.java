package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ve extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ hf b;
    public final /* synthetic */ AdapterInitializationConfig c;
    public final /* synthetic */ Set d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(hf hfVar, AdapterInitializationConfig adapterInitializationConfig, Set set, r10 r10Var) {
        super(1, r10Var);
        this.b = hfVar;
        this.c = adapterInitializationConfig;
        this.d = set;
    }

    public final r10 create(r10 r10Var) {
        return new ve(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            hf hfVar = this.b;
            o20 o20Var = hfVar.a;
            ue ueVar = new ue(hfVar, this.c, this.d, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            b21 b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(ueVar, null), 2, (Object) null);
            this.a = 1;
            if (b21VarD.h0(this) == objF) {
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
