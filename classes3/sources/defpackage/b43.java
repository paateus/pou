package defpackage;

import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class b43 extends eo2 {
    public ArrayList M;
    public ez2 N;
    public ez2 O;
    public boolean P;
    public boolean Q;
    public int R;

    public b43(App app, zp2 zp2Var, g33 g33Var, ArrayList arrayList, String str) {
        super(app, zp2Var, g33Var, App.X1(xz1.l4));
        this.M = arrayList;
        this.O = new ez2(n23.t("icons/prev_naked.png"));
        this.N = new ez2(n23.t("icons/next_naked.png"));
        Q(str);
    }

    public final void Q(String str) {
        P(((j60) this).a.Z1(str), n23.p(str), true);
        this.G = str;
        int iIndexOf = this.M.indexOf(str);
        this.R = iIndexOf;
        this.P = iIndexOf > 0;
        this.Q = iIndexOf < this.M.size() - 1;
    }

    @Override // defpackage.eo2
    public void c(Canvas canvas) {
        super.c(canvas);
        if (this.P) {
            this.O.f(canvas);
        }
        if (this.Q) {
            this.N.f(canvas);
        }
    }

    @Override // defpackage.eo2
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.K) {
            if (this.P && this.O.k(f, f2, false)) {
                ((j60) this).a.m.d(ap2.B);
                if (!this.L) {
                    this.M.remove(this.R);
                }
                Q((String) this.M.get(this.R - 1));
                s();
                return true;
            }
            if (this.Q && this.N.k(f, f2, false)) {
                ((j60) this).a.m.d(ap2.B);
                if (!this.L) {
                    this.M.remove(this.R);
                }
                ArrayList arrayList = this.M;
                boolean z = this.L;
                int i = this.R;
                if (z) {
                    i++;
                }
                Q((String) arrayList.get(i));
                s();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.eo2
    public void s() {
        super.s();
        ez2 ez2Var = this.O;
        ez2Var.x(((j60) this).n + ((j60) this).m, ((j60) this).s - ez2Var.h);
        ez2 ez2Var2 = this.N;
        ez2Var2.x((((j60) this).p - ((j60) this).m) - ez2Var2.e, this.O.l);
    }

    @Override // defpackage.eo2
    public void u(double d) {
    }
}
