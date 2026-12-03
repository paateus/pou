package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class x82 extends w82 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterable, p61 {
        public final /* synthetic */ p82 a;

        public a(p82 p82Var) {
            this.a = p82Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends k32 implements bn0 {
        public final /* synthetic */ p82 A;
        public final /* synthetic */ bn0 B;
        public Object u;
        public Object v;
        public Object w;
        public int x;
        public /* synthetic */ Object y;
        public final /* synthetic */ Object z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, p82 p82Var, bn0 bn0Var, r10 r10Var) {
            super(2, r10Var);
            this.z = obj;
            this.A = p82Var;
            this.B = bn0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            b bVar = new b(this.z, this.A, this.B, r10Var);
            bVar.y = obj;
            return bVar;
        }

        @Override // defpackage.bn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r82 r82Var, r10 r10Var) {
            return ((b) create(r82Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
        
            if (r0.a(r7, r6) == r1) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objInvoke;
            Iterator it;
            r82 r82Var = (r82) this.y;
            Object objF = xz0.f();
            int i = this.x;
            if (i == 0) {
                n32.b(obj);
                Object obj2 = this.z;
                this.y = r82Var;
                this.x = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.v;
                    Object obj3 = this.u;
                    n32.b(obj);
                    objInvoke = obj3;
                    while (it.hasNext()) {
                        Object next = it.next();
                        objInvoke = this.B.invoke(objInvoke, next);
                        this.y = r82Var;
                        this.u = objInvoke;
                        this.v = it;
                        this.w = lp2.a(next);
                        this.x = 2;
                        if (r82Var.a(objInvoke, this) == objF) {
                            return objF;
                        }
                    }
                    return j03.a;
                }
                n32.b(obj);
            }
            objInvoke = this.z;
            it = this.A.iterator();
            while (it.hasNext()) {
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements p82 {
        public final /* synthetic */ p82 a;
        public final /* synthetic */ Comparator b;

        public c(p82 p82Var, Comparator comparator) {
            this.a = p82Var;
            this.b = comparator;
        }

        @Override // defpackage.p82
        public Iterator iterator() {
            List listU = x82.u(this.a);
            xv.A(listU, this.b);
            return listU.iterator();
        }
    }

    public static Iterable i(p82 p82Var) {
        p82Var.getClass();
        return new a(p82Var);
    }

    public static p82 j(p82 p82Var, int i) {
        p82Var.getClass();
        if (i >= 0) {
            return i == 0 ? p82Var : p82Var instanceof q80 ? ((q80) p82Var).b(i) : new p80(p82Var, i);
        }
        gs2.a("Requested element count ", i, " is less than zero.");
        return null;
    }

    public static p82 k(p82 p82Var, nm0 nm0Var) {
        p82Var.getClass();
        nm0Var.getClass();
        return new qg0(p82Var, true, nm0Var);
    }

    public static final Appendable l(p82 p82Var, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) throws IOException {
        p82Var.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : p82Var) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            qr2.a(appendable, obj, nm0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String m(p82 p82Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) {
        p82Var.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) l(p82Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nm0Var)).toString();
    }

    public static /* synthetic */ String n(p82 p82Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nm0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nm0 nm0Var2 = nm0Var;
        return m(p82Var, charSequence, charSequence2, charSequence3, i, charSequence5, nm0Var2);
    }

    public static p82 o(p82 p82Var, nm0 nm0Var) {
        p82Var.getClass();
        nm0Var.getClass();
        return new ex2(p82Var, nm0Var);
    }

    public static p82 p(p82 p82Var, Object obj, bn0 bn0Var) {
        p82Var.getClass();
        bn0Var.getClass();
        return s82.b(new b(obj, p82Var, bn0Var, null));
    }

    public static p82 q(p82 p82Var, Comparator comparator) {
        p82Var.getClass();
        comparator.getClass();
        return new c(p82Var, comparator);
    }

    public static p82 r(p82 p82Var, int i) {
        p82Var.getClass();
        if (i >= 0) {
            return i == 0 ? v82.f() : p82Var instanceof q80 ? ((q80) p82Var).a(i) : new ku2(p82Var, i);
        }
        gs2.a("Requested element count ", i, " is less than zero.");
        return null;
    }

    public static final Collection s(p82 p82Var, Collection collection) {
        p82Var.getClass();
        collection.getClass();
        Iterator it = p82Var.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List t(p82 p82Var) {
        p82Var.getClass();
        Iterator it = p82Var.iterator();
        if (!it.hasNext()) {
            return tv.l();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return sv.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final List u(p82 p82Var) {
        p82Var.getClass();
        return (List) s(p82Var, new ArrayList());
    }
}
