package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class vi1 extends ju2 {
    public abstract String a0(String str, String str2);

    public String b0(y82 y82Var, int i) {
        y82Var.getClass();
        return y82Var.f(i);
    }

    @Override // defpackage.ju2
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final String X(y82 y82Var, int i) {
        y82Var.getClass();
        return d0(b0(y82Var, i));
    }

    public final String d0(String str) {
        str.getClass();
        String str2 = (String) W();
        if (str2 == null) {
            str2 = "";
        }
        return a0(str2, str);
    }
}
