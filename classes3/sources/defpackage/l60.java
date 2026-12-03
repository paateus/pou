package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class l60 {
    public fn1 a;
    public App b;
    public zp2 c;
    public g33 d;
    public float e = 2.25f;
    public float f;
    public float g;
    public float h;
    public float i;

    public l60(fn1 fn1Var, float f, float f2) {
        this.a = fn1Var;
        this.b = ((j60) fn1Var).a;
        this.c = ((j60) fn1Var).b;
        this.d = ((j60) fn1Var).e;
        this.h = f * 2.25f;
        this.i = f2 * 2.25f;
    }

    public abstract void a(Canvas canvas);

    public abstract void c(float f, float f2);

    public abstract void e(double d);

    public void b() {
    }

    public void d() {
    }
}
