package defpackage;

import defpackage.js2;
import defpackage.y82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ns1 implements y82, ep {
    public final String a;
    public final hp0 b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public List g;
    public final boolean[] h;
    public Map i;
    public final g81 j;
    public final g81 k;
    public final g81 l;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public a() {
            super(0);
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            ns1 ns1Var = ns1.this;
            return Integer.valueOf(os1.a(ns1Var, ns1Var.o()));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements lm0 {
        public b() {
            super(0);
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y61[] invoke() {
            y61[] y61VarArrChildSerializers;
            hp0 hp0Var = ns1.this.b;
            return (hp0Var == null || (y61VarArrChildSerializers = hp0Var.childSerializers()) == null) ? ps1.a : y61VarArrChildSerializers;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends t71 implements nm0 {
        public c() {
            super(1);
        }

        public final CharSequence a(int i) {
            return ns1.this.f(i) + ": " + ns1.this.h(i).a();
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements lm0 {
        public d() {
            super(0);
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y82[] invoke() {
            ArrayList arrayList;
            y61[] y61VarArrTypeParametersSerializers;
            hp0 hp0Var = ns1.this.b;
            if (hp0Var == null || (y61VarArrTypeParametersSerializers = hp0Var.typeParametersSerializers()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(y61VarArrTypeParametersSerializers.length);
                for (y61 y61Var : y61VarArrTypeParametersSerializers) {
                    arrayList.add(y61Var.getDescriptor());
                }
            }
            return js1.b(arrayList);
        }
    }

    public ns1(String str, hp0 hp0Var, int i) {
        str.getClass();
        this.a = str;
        this.b = hp0Var;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.h = new boolean[i3];
        this.i = dc1.i();
        k81 k81Var = k81.b;
        this.j = i81.b(k81Var, new b());
        this.k = i81.b(k81Var, new d());
        this.l = i81.b(k81Var, new a());
    }

    public static /* synthetic */ void l(ns1 ns1Var, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: addElement");
            return;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        ns1Var.k(str, z);
    }

    private final int p() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.y82
    public String a() {
        return this.a;
    }

    @Override // defpackage.ep
    public Set b() {
        return this.i.keySet();
    }

    @Override // defpackage.y82
    public boolean c() {
        return y82.a.c(this);
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.y82
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns1)) {
            return false;
        }
        y82 y82Var = (y82) obj;
        if (!vz0.a(a(), y82Var.a()) || !Arrays.equals(o(), ((ns1) obj).o()) || e() != y82Var.e()) {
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
        return this.e[i];
    }

    @Override // defpackage.y82
    public List g(int i) {
        List list = this.f[i];
        return list == null ? tv.l() : list;
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        List list = this.g;
        return list == null ? tv.l() : list;
    }

    @Override // defpackage.y82
    public f92 getKind() {
        return js2.a.a;
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        return n()[i].getDescriptor();
    }

    public int hashCode() {
        return p();
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        return this.h[i];
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return y82.a.b(this);
    }

    public final void k(String str, boolean z) {
        str.getClass();
        String[] strArr = this.e;
        int i = this.d + 1;
        this.d = i;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            this.i = m();
        }
    }

    public final Map m() {
        HashMap map = new HashMap();
        int length = this.e.length;
        for (int i = 0; i < length; i++) {
            map.put(this.e[i], Integer.valueOf(i));
        }
        return map;
    }

    public final y61[] n() {
        return (y61[]) this.j.getValue();
    }

    public final y82[] o() {
        return (y82[]) this.k.getValue();
    }

    public String toString() {
        return bw.c0(h02.n(0, this.c), ", ", a() + '(', ")", 0, null, new c(), 24, null);
    }

    public /* synthetic */ ns1(String str, hp0 hp0Var, int i, int i2, d50 d50Var) {
        this(str, (i2 & 2) != 0 ? null : hp0Var, i);
    }
}
