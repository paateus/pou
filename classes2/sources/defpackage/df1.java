package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class df1 extends bf1 {
    public do0 c;
    public xn0 d;
    public String e;
    public String f;

    public df1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var);
        this.c = do0Var;
        this.d = do0Var.v();
    }

    public boolean d() {
        return true;
    }

    public void e() {
        this.e = this.d.w() + " " + ((int) ((Math.random() * 999.0d) + 1.0d));
    }

    public int f() {
        return 1;
    }

    public abstract int g();

    public int h() {
        return 2;
    }
}
