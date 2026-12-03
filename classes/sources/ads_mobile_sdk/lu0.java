package ads_mobile_sdk;

import defpackage.me3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lu0 extends lt2 implements bn0 {
    public final /* synthetic */ me3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu0(me3 me3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = me3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lu0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new lu0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.a(ky.c);
        return j03.a;
    }
}
