package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Table;
import com.google.errorprone.annotations.Immutable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
    public static final ImmutableTable g = new SparseImmutableTable(ImmutableList.B(), ImmutableSet.C(), ImmutableSet.C());
    public final ImmutableMap c;
    public final ImmutableMap d;
    public final int[] e;
    public final int[] f;

    /* JADX WARN: Multi-variable type inference failed */
    public SparseImmutableTable(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        ImmutableMap immutableMapU = Maps.u(immutableSet);
        LinkedHashMap linkedHashMapC = Maps.C();
        UnmodifiableIterator it = immutableSet.iterator();
        while (it.hasNext()) {
            linkedHashMapC.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMapC2 = Maps.C();
        UnmodifiableIterator it2 = immutableSet2.iterator();
        while (it2.hasNext()) {
            linkedHashMapC2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i = 0; i < immutableList.size(); i++) {
            Table.Cell cell = (Table.Cell) immutableList.get(i);
            Object objB = cell.b();
            Object objA = cell.a();
            Object value = cell.getValue();
            Integer num = (Integer) immutableMapU.get(objB);
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            Map map = (Map) linkedHashMapC.get(objB);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i] = map2.size();
            x(objB, objA, map2.put(objA, value), value);
            Map map3 = (Map) linkedHashMapC2.get(objA);
            Objects.requireNonNull(map3);
            map3.put(objB, value);
        }
        this.e = iArr;
        this.f = iArr2;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(linkedHashMapC.size());
        for (Map.Entry entry : linkedHashMapC.entrySet()) {
            builder.g(entry.getKey(), ImmutableMap.e((Map) entry.getValue()));
        }
        this.c = builder.d();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(linkedHashMapC2.size());
        for (Map.Entry entry2 : linkedHashMapC2.entrySet()) {
            builder2.g(entry2.getKey(), ImmutableMap.e((Map) entry2.getValue()));
        }
        this.d = builder2.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.RegularImmutableTable
    public Object A(int i) {
        ImmutableMap immutableMap = (ImmutableMap) this.c.values().c().get(this.e[i]);
        return immutableMap.values().c().get(this.f[i]);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: m */
    public ImmutableMap y0() {
        return ImmutableMap.e(this.d);
    }

    @Override // com.google.common.collect.ImmutableTable
    public ImmutableTable.SerializedForm p() {
        ImmutableMap immutableMapU = Maps.u(l());
        int[] iArr = new int[o().size()];
        UnmodifiableIterator it = o().iterator();
        int i = 0;
        while (it.hasNext()) {
            Integer num = (Integer) immutableMapU.get(((Table.Cell) it.next()).a());
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            i++;
        }
        return ImmutableTable.SerializedForm.a(this, this.e, iArr);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.e.length;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: v */
    public ImmutableMap f() {
        return ImmutableMap.e(this.c);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    public Table.Cell z(int i) {
        Map.Entry entry = (Map.Entry) this.c.entrySet().c().get(this.e[i]);
        ImmutableMap immutableMap = (ImmutableMap) entry.getValue();
        Map.Entry entry2 = (Map.Entry) immutableMap.entrySet().c().get(this.f[i]);
        return ImmutableTable.j(entry.getKey(), entry2.getKey(), entry2.getValue());
    }
}
