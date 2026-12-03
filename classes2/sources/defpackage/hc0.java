package defpackage;

import defpackage.f92;
import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class hc0 extends ns1 {
    public final f92 m;
    public final g81 n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public final /* synthetic */ int i;
        public final /* synthetic */ String j;
        public final /* synthetic */ hc0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str, hc0 hc0Var) {
            super(0);
            this.i = i;
            this.j = str;
            this.k = hc0Var;
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y82[] invoke() {
            int i = this.i;
            y82[] y82VarArr = new y82[i];
            for (int i2 = 0; i2 < i; i2++) {
                y82VarArr[i2] = c92.d(this.j + '.' + this.k.f(i2), js2.d.a, new y82[0], null, 8, null);
            }
            return y82VarArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(String str, int i) {
        super(str, null, i, 2, null);
        str.getClass();
        this.m = f92.b.a;
        this.n = i81.a(new a(i, str, this));
    }

    @Override // defpackage.ns1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y82)) {
            return false;
        }
        y82 y82Var = (y82) obj;
        return y82Var.getKind() == f92.b.a && vz0.a(a(), y82Var.a()) && vz0.a(js1.a(this), js1.a(y82Var));
    }

    @Override // defpackage.ns1, defpackage.y82
    public f92 getKind() {
        return this.m;
    }

    @Override // defpackage.ns1, defpackage.y82
    public y82 h(int i) {
        return q()[i];
    }

    @Override // defpackage.ns1
    public int hashCode() {
        int iHashCode = a().hashCode();
        int iHashCode2 = 1;
        for (String str : b92.b(this)) {
            int i = iHashCode2 * 31;
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final y82[] q() {
        return (y82[]) this.n.getValue();
    }

    @Override // defpackage.ns1
    public String toString() {
        return bw.c0(b92.b(this), ", ", a() + '(', ")", 0, null, null, 56, null);
    }
}
