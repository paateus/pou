package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f12 extends pv {
    public final l61 b;
    public final y82 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f12(l61 l61Var, y61 y61Var) {
        super(y61Var, null);
        l61Var.getClass();
        y61Var.getClass();
        this.b = l61Var;
        this.c = new zi(y61Var.getDescriptor());
    }

    @Override // defpackage.pv, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.c;
    }

    @Override // defpackage.f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ArrayList a() {
        return new ArrayList();
    }

    @Override // defpackage.f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public int b(ArrayList arrayList) {
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void c(ArrayList arrayList, int i) {
        arrayList.getClass();
        arrayList.ensureCapacity(i);
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Iterator d(Object[] objArr) {
        objArr.getClass();
        return cj.a(objArr);
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int e(Object[] objArr) {
        objArr.getClass();
        return objArr.length;
    }

    @Override // defpackage.pv
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(ArrayList arrayList, int i, Object obj) {
        arrayList.getClass();
        arrayList.add(i, obj);
    }

    @Override // defpackage.f
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList k(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(mj.c(objArr));
    }

    @Override // defpackage.f
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Object[] l(ArrayList arrayList) {
        arrayList.getClass();
        return gs1.n(arrayList, this.b);
    }
}
