package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class mb1 extends h20 {
    public final String O() {
        mb1 mb1VarU;
        mb1 mb1VarC = c70.c();
        if (this == mb1VarC) {
            return "Dispatchers.Main";
        }
        try {
            mb1VarU = mb1VarC.u();
        } catch (UnsupportedOperationException unused) {
            mb1VarU = null;
        }
        if (this == mb1VarU) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // defpackage.h20
    public h20 o(int i, String str) {
        k91.a(i);
        return k91.b(this, str);
    }

    public abstract mb1 u();
}
