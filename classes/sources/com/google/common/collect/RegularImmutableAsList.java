package com.google.common.collect;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class RegularImmutableAsList<E> extends ImmutableAsList<E> {
    public final ImmutableCollection c;
    public final ImmutableList d;

    @Override // com.google.common.collect.ImmutableAsList
    public ImmutableCollection K() {
        return this.c;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public int d(Object[] objArr, int i) {
        return this.d.d(objArr, i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] e() {
        return this.d.e();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int f() {
        return this.d.f();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int g() {
        return this.d.g();
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.d.get(i);
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    /* renamed from: z */
    public UnmodifiableListIterator listIterator(int i) {
        return this.d.listIterator(i);
    }
}
