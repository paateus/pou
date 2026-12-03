package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class v82 extends t82 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements p82 {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.p82
        public Iterator iterator() {
            return this.a;
        }
    }

    public static p82 d(Iterator it) {
        it.getClass();
        return e(new a(it));
    }

    public static p82 e(p82 p82Var) {
        p82Var.getClass();
        return p82Var instanceof jz ? p82Var : new jz(p82Var);
    }

    public static final p82 f() {
        return wb0.a;
    }

    public static p82 g(final Object obj, nm0 nm0Var) {
        nm0Var.getClass();
        return obj == null ? wb0.a : new ip0(new lm0() { // from class: u82
            @Override // defpackage.lm0
            public final Object invoke() {
                return v82.h(obj);
            }
        }, nm0Var);
    }

    public static final Object h(Object obj) {
        return obj;
    }
}
