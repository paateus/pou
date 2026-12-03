package defpackage;

import defpackage.a20;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qw implements a20, Serializable {
    public final a20 a;
    public final a20.b b;

    public qw(a20 a20Var, a20.b bVar) {
        a20Var.getClass();
        bVar.getClass();
        this.a = a20Var;
        this.b = bVar;
    }

    public static String d(String str, a20.b bVar) {
        str.getClass();
        bVar.getClass();
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    public static j03 h(a20[] a20VarArr, c12 c12Var, j03 j03Var, a20.b bVar) {
        j03Var.getClass();
        bVar.getClass();
        int i = c12Var.a;
        c12Var.a = i + 1;
        a20VarArr[i] = bVar;
        return j03.a;
    }

    private final int k() {
        int i = 2;
        while (true) {
            a20 a20Var = this.a;
            this = a20Var instanceof qw ? (qw) a20Var : null;
            if (this == null) {
                return i;
            }
            i++;
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int iK = k();
        final a20[] a20VarArr = new a20[iK];
        final c12 c12Var = new c12();
        fold(j03.a, new bn0() { // from class: ow
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return qw.h(a20VarArr, c12Var, (j03) obj, (a20.b) obj2);
            }
        });
        if (c12Var.a == iK) {
            return new a(a20VarArr);
        }
        t72.a("Check failed.");
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw)) {
            return false;
        }
        qw qwVar = (qw) obj;
        return qwVar.k() == k() && qwVar.j(this);
    }

    @Override // defpackage.a20
    public Object fold(Object obj, bn0 bn0Var) {
        bn0Var.getClass();
        return bn0Var.invoke(this.a.fold(obj, bn0Var), this.b);
    }

    @Override // defpackage.a20
    public a20.b get(a20.c cVar) {
        cVar.getClass();
        while (true) {
            a20.b bVar = this.b.get(cVar);
            if (bVar != null) {
                return bVar;
            }
            a20 a20Var = this.a;
            if (!(a20Var instanceof qw)) {
                return a20Var.get(cVar);
            }
            this = (qw) a20Var;
        }
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    public final boolean i(a20.b bVar) {
        return vz0.a(get(bVar.getKey()), bVar);
    }

    public final boolean j(qw qwVar) {
        while (i(qwVar.b)) {
            a20 a20Var = qwVar.a;
            if (!(a20Var instanceof qw)) {
                a20Var.getClass();
                return i((a20.b) a20Var);
            }
            qwVar = (qw) a20Var;
        }
        return false;
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        cVar.getClass();
        a20.b bVar = this.b.get(cVar);
        a20 a20Var = this.a;
        if (bVar != null) {
            return a20Var;
        }
        a20 a20VarMinusKey = a20Var.minusKey(cVar);
        if (a20VarMinusKey == this.a) {
            return this;
        }
        sb0 sb0Var = sb0.a;
        a20.b bVar2 = this.b;
        return a20VarMinusKey == sb0Var ? bVar2 : new qw(a20VarMinusKey, bVar2);
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return a20.a.b(this, a20Var);
    }

    public String toString() {
        return "[" + ((String) fold("", new bn0() { // from class: pw
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return qw.d((String) obj, (a20.b) obj2);
            }
        })) + ']';
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Serializable {
        public static final C0038a b = new C0038a(null);
        private static final long serialVersionUID = 0;
        public final a20[] a;

        public a(a20[] a20VarArr) {
            a20VarArr.getClass();
            this.a = a20VarArr;
        }

        private final Object readResolve() {
            a20[] a20VarArr = this.a;
            a20 a20VarPlus = sb0.a;
            for (a20 a20Var : a20VarArr) {
                a20VarPlus = a20VarPlus.plus(a20Var);
            }
            return a20VarPlus;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: qw$a$a, reason: collision with other inner class name */
        public static final class C0038a {
            public /* synthetic */ C0038a(d50 d50Var) {
                this();
            }

            public C0038a() {
            }
        }
    }
}
