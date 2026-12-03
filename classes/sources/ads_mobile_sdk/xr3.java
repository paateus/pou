package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xr3 extends t71 implements lm0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr3(String str, Exception exc) {
        super(0);
        this.a = str;
        this.b = exc;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Unsampled trapped exception (" + this.a + "): " + this.b;
    }
}
