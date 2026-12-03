package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ui1 extends iu2 {
    public abstract String Z(String str, String str2);

    public String a0(y82 y82Var, int i) {
        y82Var.getClass();
        return y82Var.f(i);
    }

    @Override // defpackage.iu2
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final String V(y82 y82Var, int i) {
        y82Var.getClass();
        return c0(a0(y82Var, i));
    }

    public final String c0(String str) {
        str.getClass();
        String str2 = (String) U();
        if (str2 == null) {
            str2 = "";
        }
        return Z(str2, str);
    }
}
