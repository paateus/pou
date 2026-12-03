package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.AggregateFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {
    public List p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
        public ListFuture(ImmutableCollection immutableCollection, boolean z) {
            super(immutableCollection, z);
            U();
        }

        @Override // com.google.common.util.concurrent.CollectionFuture
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public List Z(List list) {
            ArrayList arrayListK = Lists.k(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Present present = (Present) it.next();
                arrayListK.add(present != null ? present.a : null);
            }
            return Collections.unmodifiableList(arrayListK);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Present<V> {
        public final Object a;

        public Present(Object obj) {
            this.a = obj;
        }
    }

    public CollectionFuture(ImmutableCollection immutableCollection, boolean z) {
        super(immutableCollection, z, true);
        List listK = immutableCollection.isEmpty() ? Collections.EMPTY_LIST : Lists.k(immutableCollection.size());
        for (int i = 0; i < immutableCollection.size(); i++) {
            listK.add(null);
        }
        this.p = listK;
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void P(int i, Object obj) {
        List list = this.p;
        if (list != null) {
            list.set(i, new Present(obj));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void S() {
        List list = this.p;
        if (list != null) {
            B(Z(list));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public void Y(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.Y(releaseResourcesReason);
        this.p = null;
    }

    public abstract Object Z(List list);
}
