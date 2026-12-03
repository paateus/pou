package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class kc0 extends x implements ic0, Serializable {
    public final Enum[] b;

    public kc0(Enum[] enumArr) {
        enumArr.getClass();
        this.b = enumArr;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new lc0(this.b);
    }

    @Override // defpackage.e, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return e((Enum) obj);
        }
        return false;
    }

    @Override // defpackage.e
    public int d() {
        return this.b.length;
    }

    public boolean e(Enum r2) {
        r2.getClass();
        return ((Enum) oj.N(this.b, r2.ordinal())) == r2;
    }

    @Override // defpackage.x, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Enum get(int i) {
        x.a.b(i, this.b.length);
        return this.b[i];
    }

    public int g(Enum r2) {
        r2.getClass();
        int iOrdinal = r2.ordinal();
        if (((Enum) oj.N(this.b, iOrdinal)) == r2) {
            return iOrdinal;
        }
        return -1;
    }

    public int h(Enum r1) {
        r1.getClass();
        return g(r1);
    }

    @Override // defpackage.x, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return g((Enum) obj);
        }
        return -1;
    }

    @Override // defpackage.x, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return h((Enum) obj);
        }
        return -1;
    }
}
