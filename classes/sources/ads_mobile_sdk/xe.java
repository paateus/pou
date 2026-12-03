package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import defpackage.ng1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xe extends s10 {
    public hf a;
    public Object b;
    public Collection c;
    public Iterator d;
    public Map.Entry e;
    public ng1 f;
    public Collection g;
    public /* synthetic */ Object h;
    public final /* synthetic */ hf i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(hf hfVar, r10 r10Var) {
        super(r10Var);
        this.i = hfVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return hf.a(this.i, (AdapterInitializationConfig) null, (Set) null, (r10) this);
    }
}
