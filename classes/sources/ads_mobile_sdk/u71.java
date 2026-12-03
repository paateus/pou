package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u71 extends t71 implements nm0 {
    public final /* synthetic */ gp a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(gp gpVar) {
        super(1);
        this.a = gpVar;
    }

    public final Object invoke(Object obj) {
        try {
            this.a.cancel();
        } catch (Throwable unused) {
        }
        return j03.a;
    }
}
