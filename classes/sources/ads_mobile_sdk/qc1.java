package ads_mobile_sdk;

import ads_mobile_sdk.qc1;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.aw3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qc1 {
    public final aw3 a;
    public final aw3 b;
    public final ExecutorService c;
    public final aw3 d;
    public ListenableFuture e = null;

    public qc1(aw3 aw3Var, aw3 aw3Var2, ExecutorService executorService, aw3 aw3Var3) {
        this.a = aw3Var;
        this.b = aw3Var2;
        this.c = executorService;
        this.d = aw3Var3;
    }

    public final synchronized ListenableFuture a() {
        return (ListenableFuture) Preconditions.r(this.e);
    }

    public final synchronized ListenableFuture b() {
        try {
            ListenableFuture listenableFuture = this.e;
            if (listenableFuture != null) {
                return listenableFuture;
            }
            Set set = (Set) this.b.get();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((defpackage.k34) it.next()).a());
            }
            this.e = ((ts3) this.d.get()).a(lq0.EVENT_ID_INITIALIZATION, Futures.n(Futures.b(arrayList), new Function() { // from class: n44
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return qc1.a((List) obj);
                }
            }, this.c));
            Iterator it2 = ((Set) this.a.get()).iterator();
            while (it2.hasNext()) {
                ((defpackage.k34) it2.next()).a();
            }
            return (ListenableFuture) Preconditions.r(this.e);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ Void a(List list) {
        return null;
    }
}
