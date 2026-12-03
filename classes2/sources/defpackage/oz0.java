package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class oz0 implements Iterable, p61 {
    public static final a d = new a(null);
    public final int a;
    public final int b;
    public final int c;

    public oz0(int i, int i2, int i3) {
        if (i3 == 0) {
            kn.a("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            kn.a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = gy1.c(i, i2, i3);
        this.c = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof oz0)) {
            return false;
        }
        if (isEmpty() && ((oz0) obj).isEmpty()) {
            return true;
        }
        oz0 oz0Var = (oz0) obj;
        return this.a == oz0Var.a && this.b == oz0Var.b && this.c == oz0Var.c;
    }

    public final int f() {
        return this.a;
    }

    public final int g() {
        return this.b;
    }

    public final int h() {
        return this.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    @Override // java.lang.Iterable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public nz0 iterator() {
        return new pz0(this.a, this.b, this.c);
    }

    public boolean isEmpty() {
        int i = this.c;
        int i2 = this.a;
        int i3 = this.b;
        return i > 0 ? i2 > i3 : i2 < i3;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        int i2 = this.c;
        int i3 = this.a;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(this.b);
            sb.append(" step ");
            i = this.c;
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(this.b);
            sb.append(" step ");
            i = -this.c;
        }
        sb.append(i);
        return sb.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final oz0 a(int i, int i2, int i3) {
            return new oz0(i, i2, i3);
        }

        public a() {
        }
    }
}
