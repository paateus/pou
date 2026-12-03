package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ej extends qv {
    public final y82 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(y61 y61Var) {
        super(y61Var);
        y61Var.getClass();
        this.b = new dj(y61Var.getDescriptor());
    }

    @Override // defpackage.pv, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.b;
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ArrayList a() {
        return new ArrayList();
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(ArrayList arrayList) {
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(ArrayList arrayList, int i) {
        arrayList.getClass();
        arrayList.ensureCapacity(i);
    }

    @Override // defpackage.pv
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(ArrayList arrayList, int i, Object obj) {
        arrayList.getClass();
        arrayList.add(i, obj);
    }

    @Override // defpackage.f
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList k(List list) {
        list.getClass();
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList(list) : arrayList;
    }

    @Override // defpackage.f
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public List l(ArrayList arrayList) {
        arrayList.getClass();
        return arrayList;
    }
}
