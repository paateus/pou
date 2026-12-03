package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import com.google.common.base.Splitter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mq3 extends lt2 implements bn0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ defpackage.kz3 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq3(String str, String str2, defpackage.kz3 kz3Var, r10 r10Var, boolean z) {
        super(2, r10Var);
        this.a = str;
        this.b = str2;
        this.c = kz3Var;
        this.d = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new mq3(this.a, this.b, this.c, r10Var, this.d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        Splitter splitter = f01.a;
        f01.b("Invoking function [" + this.a + "] asynchronously on listener [" + this.b + "]", null);
        ((VideoController.VideoLifecycleCallbacks) this.c).onVideoMute(this.d);
        return j03.a;
    }
}
