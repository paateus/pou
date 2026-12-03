package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import defpackage.ng1;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class te extends s10 {
    public hf a;
    public Object b;
    public Object c;
    public Closeable d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public AdapterInitializationConfig i;
    public ng1 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ hf l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(hf hfVar, r10 r10Var) {
        super(r10Var);
        this.l = hfVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return hf.a(this.l, (AdapterInitializationConfig) null, (OnAdapterInitializationCompleteListener) null, (r10) this);
    }
}
