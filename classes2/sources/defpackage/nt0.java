package defpackage;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class nt0 extends qv {
    public final y82 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(y61 y61Var) {
        super(y61Var);
        y61Var.getClass();
        this.b = new mt0(y61Var.getDescriptor());
    }

    @Override // defpackage.pv, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.b;
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public HashSet a() {
        return new HashSet();
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(HashSet hashSet) {
        hashSet.getClass();
        return hashSet.size();
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(HashSet hashSet, int i) {
        hashSet.getClass();
    }

    @Override // defpackage.pv
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(HashSet hashSet, int i, Object obj) {
        hashSet.getClass();
        hashSet.add(obj);
    }

    @Override // defpackage.f
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public HashSet k(Set set) {
        set.getClass();
        HashSet hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet(set) : hashSet;
    }

    @Override // defpackage.f
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Set l(HashSet hashSet) {
        hashSet.getClass();
        return hashSet;
    }
}
