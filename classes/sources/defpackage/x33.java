package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class x33 {
    public Interpolator c;
    public y33 d;
    public boolean e;
    public long b = -1;
    public final z33 f = new a();
    public final ArrayList a = new ArrayList();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends z33 {
        public boolean a = false;
        public int b = 0;

        public a() {
        }

        @Override // defpackage.y33
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == x33.this.a.size()) {
                y33 y33Var = x33.this.d;
                if (y33Var != null) {
                    y33Var.b(null);
                }
                d();
            }
        }

        @Override // defpackage.z33, defpackage.y33
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            y33 y33Var = x33.this.d;
            if (y33Var != null) {
                y33Var.c(null);
            }
        }

        public void d() {
            this.b = 0;
            this.a = false;
            x33.this.b();
        }
    }

    public void a() {
        if (this.e) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((w33) obj).c();
            }
            this.e = false;
        }
    }

    public void b() {
        this.e = false;
    }

    public x33 c(w33 w33Var) {
        if (!this.e) {
            this.a.add(w33Var);
        }
        return this;
    }

    public x33 d(w33 w33Var, w33 w33Var2) {
        this.a.add(w33Var);
        w33Var2.i(w33Var.d());
        this.a.add(w33Var2);
        return this;
    }

    public x33 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public x33 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public x33 g(y33 y33Var) {
        if (!this.e) {
            this.d = y33Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w33 w33Var = (w33) obj;
            long j = this.b;
            if (j >= 0) {
                w33Var.e(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                w33Var.f(interpolator);
            }
            if (this.d != null) {
                w33Var.g(this.f);
            }
            w33Var.k();
        }
        this.e = true;
    }
}
