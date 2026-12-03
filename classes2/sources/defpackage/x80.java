package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class x80 {
    public static final double a(double d, w80 w80Var, w80 w80Var2) {
        w80Var.getClass();
        w80Var2.getClass();
        long jConvert = w80Var2.e().convert(1L, w80Var.e());
        return jConvert > 0 ? d * jConvert : d / w80Var.e().convert(1L, w80Var2.e());
    }

    public static final long b(long j, w80 w80Var, w80 w80Var2) {
        w80Var.getClass();
        w80Var2.getClass();
        return w80Var2.e().convert(j, w80Var.e());
    }

    public static final long c(long j, w80 w80Var, w80 w80Var2) {
        w80Var.getClass();
        w80Var2.getClass();
        return w80Var2.e().convert(j, w80Var.e());
    }
}
