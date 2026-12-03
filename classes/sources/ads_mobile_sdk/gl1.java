package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class gl1 {
    private final eo a;
    private final er0 b;
    private volatile du c;
    protected volatile eo d;
    private volatile boolean e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a<K> implements Map.Entry<K, Object> {
        private final Map.Entry<K, gl1> a;

        private a(Map.Entry<K, gl1> entry) {
            this.a = entry;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            gl1 value = this.a.getValue();
            if (value == null) {
                return null;
            }
            return value.d();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (!(obj instanceof eo)) {
                kn.a("Lazy field only supports MessageLite values.");
                return null;
            }
            eo eoVar = this.a.getValue().d;
            this.a.setValue(new gl1((eo) obj));
            return eoVar;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {
        private Iterator<Map.Entry<K, Object>> a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.a.next();
            return next.getValue() instanceof gl1 ? new a(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }

    public gl1(eo eoVar) {
        if (eoVar == null) {
            kn.a("message cannot be null");
            throw null;
        }
        this.d = eoVar;
        this.a = eoVar.getDefaultInstanceForType();
        this.b = er0.a();
        this.c = null;
        this.e = false;
    }

    private void b() {
        if (this.d != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    throw new np1("Repeat access to corrupted lazy field");
                }
                try {
                    my myVarG = this.c.g();
                    myVarG.a(true);
                    boolean zC = this.b.c();
                    eo eoVar = this.a;
                    this.d = zC ? (eo) eoVar.getParserForType().a(myVarG, this.b) : (eo) eoVar.getParserForType().b(myVarG, this.b);
                    myVarG.a(0);
                } catch (np1 e) {
                    this.e = true;
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a() {
        return oy.d(c());
    }

    public int c() {
        return this.c != null ? this.c.size() : this.d.getSerializedSize();
    }

    public eo d() {
        try {
            b();
            return this.d;
        } catch (np1 e) {
            if (this.b.c()) {
                throw new defpackage.jz3(e);
            }
            return this.a;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl1)) {
            return d().equals(obj);
        }
        gl1 gl1Var = (gl1) obj;
        if (this.c == null || gl1Var.c == null || this.b != gl1Var.b || !this.c.equals(gl1Var.c)) {
            return d().equals(gl1Var.d());
        }
        return true;
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d().toString();
    }
}
