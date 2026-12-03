package defpackage;

import androidx.room.g;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gc0 extends jk2 {
    public gc0(g gVar) {
        super(gVar);
    }

    public abstract void g(kt2 kt2Var, Object obj);

    public final void h(Object obj) {
        kt2 kt2VarA = a();
        try {
            g(kt2VarA, obj);
            kt2VarA.K0();
        } finally {
            f(kt2VarA);
        }
    }
}
