package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y83 extends s10 {
    public b93 a;
    public Object b;
    public ng1 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ b93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y83(b93 b93Var, r10 r10Var) {
        super(r10Var);
        this.e = b93Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((Bundle) null, (Bundle) null, (AdSize) null, (String) null, (String) null, (r10) this);
    }
}
