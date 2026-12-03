package com.fyber.inneractive.sdk.protobuf;

import com.fyber.inneractive.sdk.bidder.o0;
import java.util.AbstractList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i1 extends AbstractList {
    public final List a;
    public final h1 b;

    public i1(List list, h1 h1Var) {
        this.a = list;
        this.b = h1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        h1 h1Var = this.b;
        Object obj = this.a.get(i);
        ((com.fyber.inneractive.sdk.bidder.j) h1Var).getClass();
        o0 o0VarA = o0.a(((Integer) obj).intValue());
        return o0VarA == null ? o0.UNRECOGNIZED : o0VarA;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
