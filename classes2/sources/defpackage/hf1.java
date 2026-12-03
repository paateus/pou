package defpackage;

import android.graphics.Canvas;
import java.net.InetAddress;
import java.util.ArrayList;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class hf1 extends fn1 {
    public df1 U;
    public double V;
    public double W;
    public ez2 X;
    public ez2 Y;
    public double Z;
    public h73 a0;
    public hm b0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements h73 {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ hf1 b;

        public a(hf1 hf1Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = hf1Var;
        }

        @Override // defpackage.h73
        public void a(InetAddress inetAddress, String str) {
            j73 j73Var;
            ArrayList arrayList = ((fn1) this.b).F;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    j73Var = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof j73) {
                    j73Var = (j73) l60Var;
                    if (j73Var.q.equals(inetAddress)) {
                        break;
                    }
                }
            }
            if (j73Var != null) {
                j73Var.g(str);
            } else {
                hf1 hf1Var = this.b;
                hf1Var.K(new j73(this.a, hf1Var.U, inetAddress, str));
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements hm {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ hf1 b;

        public b(hf1 hf1Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = hf1Var;
        }

        @Override // defpackage.hm
        public void a(String str, String str2) {
            im imVar;
            ArrayList arrayList = ((fn1) this.b).F;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    imVar = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof im) {
                    imVar = (im) l60Var;
                    if (imVar.p.equals(str)) {
                        break;
                    }
                }
            }
            if (imVar != null) {
                imVar.g(str2);
            } else {
                hf1 hf1Var = this.b;
                hf1Var.K(new im(this.a, hf1Var.U, str, str2));
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements m32 {
        public c() {
        }

        public void q0() {
            hf1.this.Z = 0.0d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements m32 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements ym {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: hf1$d$a$a, reason: collision with other inner class name */
            public class C0027a implements m32 {
                public C0027a() {
                }

                public void q0() {
                    hf1.this.Z = 0.0d;
                }
            }

            public a() {
            }

            public void a(boolean z) {
                if (z) {
                    hf1.this.a.G.r(new C0027a());
                }
            }
        }

        public d() {
        }

        public void q0() {
            boolean z = hf1.this.a.G.z();
            fn1 fn1Var = hf1.this;
            if (z) {
                App app = fn1Var.a;
                app.P3(null, app.getString(xz1.A));
            } else {
                App app2 = fn1Var.a;
                app2.V3(null, app2.getString(xz1.C), new a());
            }
        }
    }

    public hf1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, df1 df1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.o5), false);
        this.U = df1Var;
        this.X = new ez2(null);
        b0();
        this.Y = new ez2(null);
        a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a0() {
        boolean z = this.a.i4() && this.a.G.z();
        ez2 ez2Var = this.Y;
        StringBuilder sb = new StringBuilder("icons/multiplayer/bluetooth_");
        sb.append(z ? "on" : "off");
        sb.append(".png");
        ez2Var.q(n23.t(sb.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b0() {
        boolean z = this.U.d() && this.a.F.p() != null;
        ez2 ez2Var = this.X;
        StringBuilder sb = new StringBuilder("icons/multiplayer/wifi_o");
        sb.append(z ? "n" : "ff");
        sb.append(".png");
        ez2Var.q(n23.t(sb.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float P() {
        return this.d * 60.0f;
    }

    public ArrayList R() {
        this.a0 = new a(this, this);
        this.b0 = new b(this, this);
        return new ArrayList();
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        this.X.f(canvas);
        this.Y.f(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        super/*j60*/.i();
        this.a.F.y();
        if (this.a.i4()) {
            this.a.G.I();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o() {
        super/*j60*/.o();
        if (this.i || !this.a.i4() || this.U.d()) {
            return;
        }
        this.a.G.r(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q(float f, float f2) throws SecurityException {
        String string;
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.X.k(f, f2, false)) {
            if (!this.Y.k(f, f2, false)) {
                return true;
            }
            this.a.m.d(ap2.B);
            boolean zI4 = this.a.i4();
            App app = this.a;
            if (zI4) {
                app.G.r(new d());
                return true;
            }
            app.P3(null, app.getString(xz1.y3));
            return true;
        }
        this.a.m.d(ap2.B);
        boolean zD = this.U.d();
        App app2 = this.a;
        if (zD) {
            String strP = app2.F.p();
            App app3 = this.a;
            if (strP != null) {
                string = app3.getString(xz1.G6).replace("#", strP) + " " + this.a.getString(xz1.H6);
            } else {
                boolean zQ = app3.F.q();
                App app4 = this.a;
                if (zQ) {
                    string = app4.getString(xz1.M6) + " " + this.a.getString(xz1.N6);
                } else {
                    string = app4.getString(xz1.J6) + " " + this.a.getString(xz1.K6);
                }
            }
        } else {
            string = app2.getString(xz1.F6);
        }
        this.a.P3(null, string);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s() {
        super.s();
        ez2 ez2Var = this.X;
        ez2Var.x((this.r - (this.m / 2.0f)) - ez2Var.e, (this.q - (this.d * 10.0f)) - ez2Var.f);
        this.Y.x(this.r + (this.m / 2.0f), this.X.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u(double d2) {
        super.u(d2);
        if (d2 > this.V) {
            this.V = 2.0d + d2;
            if (this.U.d()) {
                try {
                    this.a.F.t(new JSONObject().put("gI", this.U.d.f()), this.a0);
                } catch (JSONException unused) {
                }
            }
        }
        if (d2 > this.W) {
            this.W = 10.0d + d2;
            if (this.a.i4()) {
                this.a.G.E(this.b0);
            }
        }
        if (d2 > this.Z) {
            this.Z = d2 + 1.0d;
            b0();
            a0();
        }
    }
}
