package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ak3 extends s10 {
    public Object a;
    public Object b;
    public Signals c;
    public List d;
    public Iterator e;
    public pu f;
    public /* synthetic */ Object g;
    public final /* synthetic */ com.google.android.libraries.ads.mobile.sdk.internal.signals.a h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak3(com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, r10 r10Var) {
        super(r10Var);
        this.h = aVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return com.google.android.libraries.ads.mobile.sdk.internal.signals.a.c(this.h, this);
    }
}
