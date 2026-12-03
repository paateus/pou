package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q91 extends qv {
    public final y82 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(y61 y61Var) {
        super(y61Var);
        y61Var.getClass();
        this.b = new p91(y61Var.getDescriptor());
    }

    @Override // defpackage.pv, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.b;
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet a() {
        return new LinkedHashSet();
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(LinkedHashSet linkedHashSet) {
        linkedHashSet.getClass();
        return linkedHashSet.size();
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(LinkedHashSet linkedHashSet, int i) {
        linkedHashSet.getClass();
    }

    @Override // defpackage.pv
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(LinkedHashSet linkedHashSet, int i, Object obj) {
        linkedHashSet.getClass();
        linkedHashSet.add(obj);
    }

    @Override // defpackage.f
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet k(Set set) {
        set.getClass();
        LinkedHashSet linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet(set) : linkedHashSet;
    }

    @Override // defpackage.f
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Set l(LinkedHashSet linkedHashSet) {
        linkedHashSet.getClass();
        return linkedHashSet;
    }
}
