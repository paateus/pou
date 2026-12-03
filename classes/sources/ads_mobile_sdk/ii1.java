package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.common.base.Splitter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ii1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ defpackage.kz3 d;
    public final /* synthetic */ ec3 e;
    public final /* synthetic */ i2 f;
    public final /* synthetic */ ResponseInfo g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(String str, String str2, defpackage.kz3 kz3Var, r10 r10Var, ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo) {
        super(2, r10Var);
        this.b = str;
        this.c = str2;
        this.d = kz3Var;
        this.e = ec3Var;
        this.f = i2Var;
        this.g = responseInfo;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ii1(this.b, this.c, this.d, r10Var, this.e, this.f, this.g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            Splitter splitter = f01.a;
            f01.b("Invoking function [" + this.b + "] asynchronously on listener [" + this.c + "]", null);
            defpackage.bx3 bx3Var = (defpackage.bx3) this.d;
            ec3 ec3Var = this.e;
            i2 i2Var = this.f;
            ResponseInfo responseInfo = this.g;
            this.a = 1;
            if (bx3Var.a(ec3Var, i2Var, responseInfo, this) == objF) {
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
