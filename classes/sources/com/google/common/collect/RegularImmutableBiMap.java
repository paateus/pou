package com.google.common.collect;

import com.google.common.collect.RegularImmutableMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    public static final RegularImmutableBiMap j = new RegularImmutableBiMap();
    public final transient Object e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;
    public final transient RegularImmutableBiMap i;

    public RegularImmutableBiMap(Object[] objArr, int i) {
        this.f = objArr;
        this.h = i;
        this.g = 0;
        int iR = i >= 2 ? ImmutableSet.r(i) : 0;
        this.e = RegularImmutableMap.v(objArr, i, iR, 0);
        this.i = new RegularImmutableBiMap(RegularImmutableMap.v(objArr, i, iR, 1), objArr, i, this);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet f() {
        return new RegularImmutableMap.EntrySet(this, this.f, this.g, this.h);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet g() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.f, this.g, this.h));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objW = RegularImmutableMap.w(this.e, this.f, this.h, this.g, obj);
        if (objW == null) {
            return null;
        }
        return objW;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean k() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.BiMap
    /* renamed from: s */
    public ImmutableBiMap B0() {
        return this.i;
    }

    @Override // java.util.Map
    public int size() {
        return this.h;
    }

    private RegularImmutableBiMap() {
        this.e = null;
        this.f = new Object[0];
        this.g = 0;
        this.h = 0;
        this.i = this;
    }

    public RegularImmutableBiMap(Object obj, Object[] objArr, int i, RegularImmutableBiMap regularImmutableBiMap) {
        this.e = obj;
        this.f = objArr;
        this.g = 1;
        this.h = i;
        this.i = regularImmutableBiMap;
    }
}
