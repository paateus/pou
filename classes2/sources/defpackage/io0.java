package defpackage;

import android.content.res.Resources;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class io0 {
    public do0 a;
    public y13 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public String m = "";

    public io0(io0 io0Var) {
        this.a = io0Var.a;
        this.c = io0Var.c;
        this.d = io0Var.d;
        this.b = io0Var.b;
        this.e = io0Var.e;
        this.f = io0Var.f;
        this.g = io0Var.g;
        this.k = io0Var.k;
        this.l = io0Var.l;
        this.h = io0Var.h;
        this.j = io0Var.j;
    }

    public String a() {
        Resources resources = App.n2().getResources();
        if (!this.k) {
            return d() ? resources.getString(xz1.e2) : resources.getString(xz1.a2).replace("#", this.b.i);
        }
        if (f()) {
            return resources.getString(xz1.S1);
        }
        String str = "";
        if (c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(resources.getString(xz1.d2));
            if (this.l) {
                str = " (" + resources.getString(xz1.E1) + ")";
            }
            sb.append(str);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(resources.getString(xz1.b2).replace("#", this.b.i));
        if (this.l) {
            str = " (" + resources.getString(xz1.E1) + ")";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public int b() {
        if (!this.k) {
            return d() ? -8334081 : -1;
        }
        if (f()) {
            return -3355444;
        }
        return c() ? -8323200 : -32640;
    }

    public boolean c() {
        return this.k && this.h == this.d;
    }

    public boolean d() {
        return !this.k && this.f == this.d;
    }

    public boolean e() {
        return !this.k && d() && this.e <= 2;
    }

    public boolean f() {
        return this.k && this.h == 0;
    }

    public io0(do0 do0Var, int i, int i2, y13 y13Var, int i3, int i4, int i5, boolean z, boolean z2, int i6, int i7) {
        this.a = do0Var;
        this.c = i;
        this.d = i2;
        this.b = y13Var;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.k = z;
        this.l = z2;
        this.h = i6;
        this.j = i7;
    }
}
