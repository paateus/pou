package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f31 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f31(r31 r31Var, r10 r10Var, String str, String str2, String str3, String str4) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new f31(this.a, r10Var, this.b, this.c, this.d, this.e);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.loadDataWithBaseURL(this.b, this.c, this.d, this.e, null);
        return j03.a;
    }
}
