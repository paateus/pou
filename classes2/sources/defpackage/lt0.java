package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class lt0 extends zb1 {
    public final y82 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(y61 y61Var, y61 y61Var2) {
        super(y61Var, y61Var2, null);
        y61Var.getClass();
        y61Var2.getClass();
        this.c = new kt0(y61Var.getDescriptor(), y61Var2.getDescriptor());
    }

    @Override // defpackage.zb1, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.c;
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public HashMap a() {
        return new HashMap();
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(HashMap map) {
        map.getClass();
        return map.size() * 2;
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(HashMap map, int i) {
        map.getClass();
    }

    @Override // defpackage.f
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Iterator d(Map map) {
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.f
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public int e(Map map) {
        map.getClass();
        return map.size();
    }

    @Override // defpackage.f
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public HashMap k(Map map) {
        map.getClass();
        HashMap map2 = map instanceof HashMap ? (HashMap) map : null;
        return map2 == null ? new HashMap(map) : map2;
    }

    @Override // defpackage.f
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Map l(HashMap map) {
        map.getClass();
        return map;
    }
}
