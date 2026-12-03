package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class s82 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements p82 {
        public final /* synthetic */ bn0 a;

        public a(bn0 bn0Var) {
            this.a = bn0Var;
        }

        @Override // defpackage.p82
        public Iterator iterator() {
            return s82.a(this.a);
        }
    }

    public static final Iterator a(bn0 bn0Var) {
        bn0Var.getClass();
        q82 q82Var = new q82();
        q82Var.f(wz0.a(bn0Var, q82Var, q82Var));
        return q82Var;
    }

    public static final p82 b(bn0 bn0Var) {
        bn0Var.getClass();
        return new a(bn0Var);
    }
}
