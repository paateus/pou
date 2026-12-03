package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SetFactory<T> implements Factory<Set<T>> {
    public static final Factory c = InstanceFactory.a(Collections.EMPTY_SET);
    public final List a;
    public final List b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<T> {
    }

    @Override // javax.inject.Provider
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Set get() {
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(this.b.size());
        int size2 = this.b.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ((Provider) this.b.get(i)).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetB = DaggerCollections.b(size);
        int size3 = this.a.size();
        for (int i2 = 0; i2 < size3; i2++) {
            hashSetB.add(Preconditions.b(((Provider) this.a.get(i2)).get()));
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            Iterator it = ((Collection) arrayList.get(i3)).iterator();
            while (it.hasNext()) {
                hashSetB.add(Preconditions.b(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetB);
    }
}
