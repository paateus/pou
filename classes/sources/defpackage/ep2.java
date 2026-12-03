package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ep2 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public ep2(int i) {
        if (i == 0) {
            this.b = w00.a;
            this.c = w00.c;
        } else {
            int iE = w00.e(i);
            this.b = new int[iE];
            this.c = new Object[iE];
        }
    }

    public void a(int i, Object obj) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.b[i2 - 1]) {
            h(i, obj);
            return;
        }
        if (this.a && i2 >= this.b.length) {
            fp2.d(this);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iE = w00.e(i3 + 1);
            this.b = Arrays.copyOf(this.b, iE);
            this.c = Arrays.copyOf(this.c, iE);
        }
        this.b[i3] = i;
        this.c[i3] = obj;
        this.d = i3 + 1;
    }

    public void c() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ep2 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ep2 ep2Var = (ep2) objClone;
        ep2Var.b = (int[]) this.b.clone();
        ep2Var.c = (Object[]) this.c.clone();
        return ep2Var;
    }

    public Object f(int i) {
        return fp2.c(this, i);
    }

    public int g(int i) {
        if (this.a) {
            fp2.d(this);
        }
        return this.b[i];
    }

    public void h(int i, Object obj) {
        int iA = w00.a(this.b, this.d, i);
        if (iA >= 0) {
            this.c[iA] = obj;
            return;
        }
        int i2 = ~iA;
        if (i2 < this.d && this.c[i2] == fp2.a) {
            this.b[i2] = i;
            this.c[i2] = obj;
            return;
        }
        if (this.a && this.d >= this.b.length) {
            fp2.d(this);
            i2 = ~w00.a(this.b, this.d, i);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iE = w00.e(i3 + 1);
            this.b = Arrays.copyOf(this.b, iE);
            this.c = Arrays.copyOf(this.c, iE);
        }
        int i4 = this.d;
        if (i4 - i2 != 0) {
            int[] iArr = this.b;
            int i5 = i2 + 1;
            mj.f(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.c;
            mj.h(objArr, objArr, i5, i2, this.d);
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d++;
    }

    public int i() {
        if (this.a) {
            fp2.d(this);
        }
        return this.d;
    }

    public Object j(int i) {
        if (this.a) {
            fp2.d(this);
        }
        return this.c[i];
    }

    public String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(g(i2));
            sb.append('=');
            Object objJ = j(i2);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ep2() {
        this(0, 1, null);
    }

    public /* synthetic */ ep2(int i, int i2, d50 d50Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
