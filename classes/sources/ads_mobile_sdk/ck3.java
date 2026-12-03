package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ck3 extends s10 {
    public sh3 a;
    public Signals b;
    public /* synthetic */ Object c;
    public final /* synthetic */ com.google.android.libraries.ads.mobile.sdk.internal.signals.a d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, r10 r10Var) {
        super(r10Var);
        this.d = aVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, null, this);
    }
}
