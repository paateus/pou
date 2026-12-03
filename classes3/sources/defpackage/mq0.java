package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mq0 {
    public int a;
    public int b;
    public y13 c;
    public y13 d;

    public mq0(int i, int i2, y13 y13Var, y13 y13Var2) {
        this.a = i;
        this.b = i2;
        this.c = y13Var;
        this.d = y13Var2;
    }

    public static final String a(int i, y13 y13Var, App app) {
        String strB2 = app.b2("msg_" + i);
        return i == 1 ? strB2.replace("#", y13Var.i) : strB2;
    }

    public final boolean b() {
        int i = this.b;
        return i > 0 && i <= 18;
    }
}
