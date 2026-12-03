package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o91 extends zb1 {
    public final y82 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o91(y61 y61Var, y61 y61Var2) {
        super(y61Var, y61Var2, null);
        y61Var.getClass();
        y61Var2.getClass();
        this.c = new n91(y61Var.getDescriptor(), y61Var2.getDescriptor());
    }

    @Override // defpackage.zb1, defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.c;
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap a() {
        return new LinkedHashMap();
    }

    @Override // defpackage.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(LinkedHashMap linkedHashMap, int i) {
        linkedHashMap.getClass();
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
    public LinkedHashMap k(Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap(map) : linkedHashMap;
    }

    @Override // defpackage.f
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Map l(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
