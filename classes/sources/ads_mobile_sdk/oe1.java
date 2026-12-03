package ads_mobile_sdk;

import ads_mobile_sdk.oe1;
import com.google.android.libraries.ads.mobile.sdk.common.AdInspectorError;
import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oe1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ if1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe1(if1 if1Var, r10 r10Var) {
        super(2, r10Var);
        this.b = if1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new oe1(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new oe1(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if1 if1Var = this.b;
            ae1 ae1Var = ae1.c;
            OnAdInspectorClosedListener onAdInspectorClosedListener = new OnAdInspectorClosedListener() { // from class: t14
                @Override // com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener
                public final void a(AdInspectorError adInspectorError) {
                    oe1.a(adInspectorError);
                }
            };
            this.a = 1;
            if1Var.getClass();
            if (if1.a(if1Var, ae1Var, onAdInspectorClosedListener, (r10) this) == objF) {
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

    public static final void a(AdInspectorError adInspectorError) {
    }
}
