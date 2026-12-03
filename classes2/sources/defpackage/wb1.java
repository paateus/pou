package defpackage;

import defpackage.js2;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class wb1 extends e71 {
    public final y82 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Map.Entry, p61 {
        public final Object a;
        public final Object b;

        public a(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return vz0.a(getKey(), aVar.getKey()) && vz0.a(getValue(), aVar.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return ((getKey() == null ? 0 : getKey().hashCode()) * 31) + (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements nm0 {
        public final /* synthetic */ y61 i;
        public final /* synthetic */ y61 j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y61 y61Var, y61 y61Var2) {
            super(1);
            this.i = y61Var;
            this.j = y61Var2;
        }

        public final void a(ot otVar) {
            otVar.getClass();
            ot.b(otVar, "key", this.i.getDescriptor(), null, false, 12, null);
            ot.b(otVar, "value", this.j.getDescriptor(), null, false, 12, null);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(y61 y61Var, y61 y61Var2) {
        super(y61Var, y61Var2, null);
        y61Var.getClass();
        y61Var2.getClass();
        this.c = c92.c("kotlin.collections.Map.Entry", js2.c.a, new y82[0], new b(y61Var, y61Var2));
    }

    @Override // defpackage.e71
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object a(Map.Entry entry) {
        entry.getClass();
        return entry.getKey();
    }

    @Override // defpackage.e71
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object b(Map.Entry entry) {
        entry.getClass();
        return entry.getValue();
    }

    @Override // defpackage.e71
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map.Entry c(Object obj, Object obj2) {
        return new a(obj, obj2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.c;
    }
}
