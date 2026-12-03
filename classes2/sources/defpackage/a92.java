package defpackage;

import defpackage.y82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a92 implements y82, ep {
    public final String a;
    public final f92 b;
    public final int c;
    public final List d;
    public final Set e;
    public final String[] f;
    public final y82[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final y82[] k;
    public final g81 l;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public a() {
            super(0);
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            a92 a92Var = a92.this;
            return Integer.valueOf(os1.a(a92Var, a92Var.k));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements nm0 {
        public b() {
            super(1);
        }

        public final CharSequence a(int i) {
            return a92.this.f(i) + ": " + a92.this.h(i).a();
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public a92(String str, f92 f92Var, int i, List list, ot otVar) {
        str.getClass();
        f92Var.getClass();
        list.getClass();
        otVar.getClass();
        this.a = str;
        this.b = f92Var;
        this.c = i;
        this.d = otVar.c();
        this.e = bw.u0(otVar.f());
        Object[] array = otVar.f().toArray(new String[0]);
        array.getClass();
        String[] strArr = (String[]) array;
        this.f = strArr;
        this.g = js1.b(otVar.e());
        Object[] array2 = otVar.d().toArray(new List[0]);
        array2.getClass();
        this.h = (List[]) array2;
        this.i = bw.s0(otVar.g());
        Iterable<ly0> iterableP0 = oj.p0(strArr);
        ArrayList arrayList = new ArrayList(uv.w(iterableP0, 10));
        for (ly0 ly0Var : iterableP0) {
            arrayList.add(xx2.a(ly0Var.b(), Integer.valueOf(ly0Var.a())));
        }
        this.j = dc1.t(arrayList);
        this.k = js1.b(list);
        this.l = i81.a(new a());
    }

    @Override // defpackage.y82
    public String a() {
        return this.a;
    }

    @Override // defpackage.ep
    public Set b() {
        return this.e;
    }

    @Override // defpackage.y82
    public boolean c() {
        return y82.a.c(this);
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.y82
    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a92)) {
            return false;
        }
        y82 y82Var = (y82) obj;
        if (!vz0.a(a(), y82Var.a()) || !Arrays.equals(this.k, ((a92) obj).k) || e() != y82Var.e()) {
            return false;
        }
        int iE = e();
        for (int i = 0; i < iE; i++) {
            if (!vz0.a(h(i).a(), y82Var.h(i).a()) || !vz0.a(h(i).getKind(), y82Var.h(i).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.y82
    public String f(int i) {
        return this.f[i];
    }

    @Override // defpackage.y82
    public List g(int i) {
        return this.h[i];
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        return this.d;
    }

    @Override // defpackage.y82
    public f92 getKind() {
        return this.b;
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        return this.g[i];
    }

    public int hashCode() {
        return k();
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        return this.i[i];
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return y82.a.b(this);
    }

    public final int k() {
        return ((Number) this.l.getValue()).intValue();
    }

    public String toString() {
        return bw.c0(h02.n(0, e()), ", ", a() + '(', ")", 0, null, new b(), 24, null);
    }
}
