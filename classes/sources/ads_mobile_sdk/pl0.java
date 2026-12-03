package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.OnAppEventListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pl0 extends lt2 implements bn0 {
    public final /* synthetic */ fm0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl0(r10 r10Var, fm0 fm0Var, String str, String str2) {
        super(2, r10Var);
        this.a = fm0Var;
        this.b = str;
        this.c = str2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new pl0(r10Var, this.a, this.b, this.c);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        OnAppEventListener onAppEventListener;
        xz0.f();
        n32.b(obj);
        fm0 fm0Var = this.a;
        synchronized (fm0Var) {
            onAppEventListener = fm0Var.e;
        }
        if (onAppEventListener != null) {
            onAppEventListener.a(this.b, this.c);
        }
        return j03.a;
    }
}
