package defpackage;

import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class gr1 extends wx0 {
    public int l;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements qq0 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ App b;
        public final /* synthetic */ zp2 c;
        public final /* synthetic */ o1 d;
        public final /* synthetic */ gr1 e;

        public a(gr1 gr1Var, g33 g33Var, App app, zp2 zp2Var, o1 o1Var) {
            this.a = g33Var;
            this.b = app;
            this.c = zp2Var;
            this.d = o1Var;
            this.e = gr1Var;
        }

        public void a(ArrayList arrayList, int i) {
            g33 g33Var = this.a;
            g33Var.I(new rq0(this.b, this.c, g33Var, ((l60) this.e).a, this.d, arrayList, i, (a23) null));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements qq0 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ App b;
        public final /* synthetic */ zp2 c;
        public final /* synthetic */ gr1 d;

        public b(gr1 gr1Var, g33 g33Var, App app, zp2 zp2Var) {
            this.a = g33Var;
            this.b = app;
            this.c = zp2Var;
            this.d = gr1Var;
        }

        public void a(ArrayList arrayList, int i) {
            g33 g33Var = this.a;
            g33Var.I(new rq0(this.b, this.c, g33Var, ((l60) this.d).a, this.c.b, arrayList, i, (a23) null));
        }
    }

    public gr1(fn1 fn1Var, int i) {
        super(fn1Var, n23.t("icons/phone/" + m(i) + ".png"), fn1Var.a.getString(n(i)));
        this.l = i;
    }

    public static String m(int i) {
        switch (i) {
            case 1:
                return "achievements";
            case 2:
                return "friends";
            case 3:
                return "guestbook";
            case 4:
                return "account";
            case 5:
                return "settings";
            case 6:
                return "help";
            case 7:
                return "games";
            case 8:
                return "go_home";
            case 9:
                return "photos";
            default:
                return "";
        }
    }

    public static int n(int i) {
        switch (i) {
            case 1:
                return xz1.f;
            case 2:
                return xz1.r1;
            case 3:
                return xz1.s2;
            case 4:
                return xz1.c;
            case 5:
                return xz1.E5;
            case 6:
                return xz1.A2;
            case 7:
                return xz1.h2;
            case 8:
                return xz1.n2;
            case 9:
                return xz1.m4;
            default:
                return 0;
        }
    }

    public void c(float f, float f2) {
        final App app = ((l60) this).b;
        final zp2 zp2Var = ((l60) this).c;
        final g33 g33Var = ((l60) this).d;
        app.m.d(ap2.B);
        switch (this.l) {
            case 1:
                g33Var.I(new z1(app, zp2Var, g33Var, ((l60) this).a, 0));
                break;
            case 2:
                y13 y13Var = zp2Var.b;
                if (y13Var != null) {
                    g33Var.I(new wl0(app, zp2Var, g33Var, ((l60) this).a, y13Var, false, (a23) null));
                    break;
                } else {
                    app.h.V(zp2Var, g33Var, ((l60) this).a, new p1() { // from class: dr1
                        public final void a(o1 o1Var) {
                            this.a.o(g33Var, app, zp2Var, o1Var);
                        }
                    });
                    break;
                }
            case 3:
                y13 y13Var2 = zp2Var.b;
                ea2 ea2Var = app.h;
                if (y13Var2 != null) {
                    ea2Var.P(y13Var2, 0, new b(this, g33Var, app, zp2Var));
                    break;
                } else {
                    ea2Var.V(zp2Var, g33Var, ((l60) this).a, new p1() { // from class: er1
                        public final void a(o1 o1Var) {
                            this.a.p(app, g33Var, zp2Var, o1Var);
                        }
                    });
                    break;
                }
            case 4:
                o1 o1Var = zp2Var.b;
                if (o1Var != null) {
                    g33Var.I(new q1(app, zp2Var, g33Var, ((l60) this).a, o1Var));
                    break;
                } else {
                    app.h.V(zp2Var, g33Var, ((l60) this).a, new p1() { // from class: fr1
                        public final void a(o1 o1Var2) {
                            this.a.q(g33Var, app, zp2Var, o1Var2);
                        }
                    });
                    break;
                }
            case 5:
                g33Var.I(new ak2(app, zp2Var, g33Var, ((l60) this).a));
                break;
            case 6:
                app.o3("http://help.pou.me");
                break;
            case 7:
                g33Var.I(new vo0(app, zp2Var, g33Var, ((l60) this).a, (ArrayList) null));
                break;
            case 8:
                AppView.p(zp2Var.e(), zp2Var, null);
                break;
            case 9:
                g33Var.I(new fo2(app, zp2Var, g33Var, ((l60) this).a));
                break;
        }
    }

    public final /* synthetic */ void o(g33 g33Var, App app, zp2 zp2Var, o1 o1Var) {
        g33Var.I(new wl0(app, zp2Var, g33Var, ((l60) this).a, o1Var, false, (a23) null));
    }

    public final /* synthetic */ void p(App app, g33 g33Var, zp2 zp2Var, o1 o1Var) {
        app.h.P(o1Var, 0, new a(this, g33Var, app, zp2Var, o1Var));
    }

    public final /* synthetic */ void q(g33 g33Var, App app, zp2 zp2Var, o1 o1Var) {
        g33Var.I(new q1(app, zp2Var, g33Var, ((l60) this).a, o1Var));
    }
}
