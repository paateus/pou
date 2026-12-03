package defpackage;

import defpackage.ad1;
import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ad1 implements wc1 {
    public final Matcher a;
    public final CharSequence b;
    public final vc1 c;
    public List d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends x {
        public a() {
        }

        @Override // defpackage.e, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return e((String) obj);
            }
            return false;
        }

        @Override // defpackage.e
        public int d() {
            return ad1.this.f().groupCount() + 1;
        }

        public /* bridge */ boolean e(String str) {
            return super.contains(str);
        }

        @Override // defpackage.x, java.util.List
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            String strGroup = ad1.this.f().group(i);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int g(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int h(String str) {
            return super.lastIndexOf(str);
        }

        @Override // defpackage.x, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return g((String) obj);
            }
            return -1;
        }

        @Override // defpackage.x, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return h((String) obj);
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends e implements vc1 {
        public b() {
        }

        public static uc1 e(b bVar, int i) {
            return bVar.get(i);
        }

        @Override // defpackage.e, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof uc1) {
                return f((uc1) obj);
            }
            return false;
        }

        @Override // defpackage.e
        public int d() {
            return ad1.this.f().groupCount() + 1;
        }

        public /* bridge */ boolean f(uc1 uc1Var) {
            return super.contains(uc1Var);
        }

        public uc1 get(int i) {
            qz0 qz0VarH = j12.h(ad1.this.f(), i);
            if (qz0VarH.d().intValue() < 0) {
                return null;
            }
            String strGroup = ad1.this.f().group(i);
            strGroup.getClass();
            return new uc1(strGroup, qz0VarH);
        }

        @Override // defpackage.e, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return x82.o(bw.M(tv.m(this)), new nm0() { // from class: bd1
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return ad1.b.e(this.a, ((Integer) obj).intValue());
                }
            }).iterator();
        }
    }

    public ad1(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new b();
    }

    public wc1$b a() {
        return wc1$a.a(this);
    }

    public List b() {
        if (this.d == null) {
            this.d = new a();
        }
        List list = this.d;
        list.getClass();
        return list;
    }

    public vc1 c() {
        return this.c;
    }

    public qz0 d() {
        return j12.g(f());
    }

    public final MatchResult f() {
        return this.a;
    }

    public String getValue() {
        String strGroup = f().group();
        strGroup.getClass();
        return strGroup;
    }

    public wc1 next() {
        int iEnd = f().end() + (f().end() == f().start() ? 1 : 0);
        if (iEnd > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        matcher.getClass();
        return j12.e(matcher, iEnd, this.b);
    }
}
