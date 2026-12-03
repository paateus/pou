package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w80 {
    public static final w80 b = new w80("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
    public static final w80 c = new w80("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
    public static final w80 d = new w80("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
    public static final w80 e = new w80("SECONDS", 3, TimeUnit.SECONDS);
    public static final w80 f = new w80("MINUTES", 4, TimeUnit.MINUTES);
    public static final w80 g = new w80("HOURS", 5, TimeUnit.HOURS);
    public static final w80 h = new w80("DAYS", 6, TimeUnit.DAYS);
    public static final /* synthetic */ w80[] i;
    public static final /* synthetic */ ic0 j;
    public final TimeUnit a;

    static {
        w80[] w80VarArrD = d();
        i = w80VarArrD;
        j = jc0.a(w80VarArrD);
    }

    public w80(String str, int i2, TimeUnit timeUnit) {
        this.a = timeUnit;
    }

    public static final /* synthetic */ w80[] d() {
        return new w80[]{b, c, d, e, f, g, h};
    }

    public static w80 valueOf(String str) {
        return (w80) Enum.valueOf(w80.class, str);
    }

    public static w80[] values() {
        return (w80[]) i.clone();
    }

    public final TimeUnit e() {
        return this.a;
    }
}
