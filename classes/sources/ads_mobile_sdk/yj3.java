package ads_mobile_sdk;

import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yj3 extends s10 {
    public Object a;
    public Closeable b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ com.google.android.libraries.ads.mobile.sdk.internal.signals.a e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj3(com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, r10 r10Var) {
        super(r10Var);
        this.e = aVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return com.google.android.libraries.ads.mobile.sdk.internal.signals.a.d(this.e, this);
    }
}
