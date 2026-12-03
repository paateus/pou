package defpackage;

import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ng0 extends mg0 {
    public static final gg0 o(File file, ig0 ig0Var) {
        file.getClass();
        ig0Var.getClass();
        return new gg0(file, ig0Var);
    }

    public static /* synthetic */ gg0 p(File file, ig0 ig0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            ig0Var = ig0.a;
        }
        return o(file, ig0Var);
    }

    public static gg0 q(File file) {
        file.getClass();
        return o(file, ig0.a);
    }
}
