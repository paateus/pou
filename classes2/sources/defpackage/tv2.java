package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class tv2 extends fn1 {
    public io0 U;
    public int[] V;
    public int[] W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public ez2 h0;
    public ez2 i0;
    public ez2 j0;
    public ez2 k0;
    public ez2 l0;
    public uv2[] m0;
    public dz2 n0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ tv2 b;

        public a(tv2 tv2Var, boolean z) {
            this.a = z;
            this.b = tv2Var;
        }

        public void a(boolean z) throws JSONException {
            if (z) {
                io0 io0Var = new io0(this.b.U);
                io0Var.l = true;
                io0Var.k = true;
                if (this.a) {
                    io0Var.h = io0Var.d == 1 ? 2 : 1;
                    io0Var.j = this.b.c0;
                }
                this.b.e0(io0Var);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public final /* synthetic */ io0 a;
        public final /* synthetic */ tv2 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements lo0 {
            public a() {
            }

            public void a(ArrayList arrayList, int i, int i2, int i3) {
                b bVar = b.this;
                fn1 fn1Var = bVar.b;
                g33 g33Var = fn1Var.e;
                g33Var.I(new mo0(fn1Var.a, fn1Var.b, g33Var, null, bVar.a.a, arrayList));
            }
        }

        public b(tv2 tv2Var, io0 io0Var) {
            this.a = io0Var;
            this.b = tv2Var;
        }

        /* JADX WARN: Type inference failed for: r0v12, types: [j60, tv2] */
        public void q0() {
            if (this.a.c()) {
                tv2 tv2Var = this.b;
                tv2Var.U.a.n.a(tv2Var.c0);
                ?? r0 = this.b;
                r0.b.D.l.a(r0.c0);
                this.b.e.P();
                this.b.U.a.j.e();
            }
            io0 io0Var = this.a;
            if (!io0Var.k) {
                this.b.e.j();
                this.b.a.h.J(this.a.a, 1, new a());
                return;
            }
            boolean zC = io0Var.c();
            g33 g33Var = this.b.e;
            xn0 xn0VarV = this.a.a.v();
            fn1 fn1Var = this.b;
            App app = fn1Var.a;
            zp2 zp2Var = fn1Var.b;
            g33 g33Var2 = fn1Var.e;
            io0 io0Var2 = this.a;
            g33Var.I(xn0VarV.s(app, zp2Var, g33Var2, io0Var2.a, new go0(zC, io0Var2.a(), 0, zC ? this.b.c0 : 0, null)));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements ym {
        public final /* synthetic */ io0 a;
        public final /* synthetic */ tv2 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements lo0 {
            public a() {
            }

            public void a(ArrayList arrayList, int i, int i2, int i3) {
                c cVar = c.this;
                fn1 fn1Var = cVar.b;
                g33 g33Var = fn1Var.e;
                g33Var.I(new mo0(fn1Var.a, fn1Var.b, g33Var, null, cVar.a.a, arrayList));
            }
        }

        public c(tv2 tv2Var, io0 io0Var) {
            this.a = io0Var;
            this.b = tv2Var;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [j60, tv2] */
        public void a(boolean z) {
            ?? r0 = this.b;
            if (z) {
                r0.e.j();
                this.b.a.h.J(this.a.a, 1, new a());
            } else {
                r0.d0();
                this.b.d0 = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tv2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, String str, int i, int i2, int i3, int i4, io0 io0Var) throws JSONException {
        ez2 ez2Var;
        super(app, zp2Var, g33Var, j60Var, true, str);
        this.X = i;
        this.Y = i2;
        this.Z = i * i2;
        this.a0 = i3;
        this.c0 = i4;
        this.U = io0Var;
        this.d0 = !io0Var.d();
        if (io0Var.e()) {
            io0Var.a.h.e();
        }
        int i5 = 450 / i2;
        this.b0 = i5;
        float f = i5 * this.d;
        float f2 = f / 2.0f;
        ez2 ez2Var2 = new ez2(null);
        this.h0 = ez2Var2;
        ez2Var2.o();
        ez2 ez2Var3 = new ez2(null);
        this.i0 = ez2Var3;
        ez2Var3.o();
        if (io0Var.d == 1) {
            this.j0 = this.h0;
            ez2Var = this.i0;
        } else {
            this.j0 = this.i0;
            ez2Var = this.h0;
        }
        int i6 = (int) f;
        this.j0.q(n23.m(app.j, i6, i6));
        this.j0.s(f2, f2);
        Bitmap bitmapA = io0Var.b.a(f);
        if (bitmapA == null) {
            ez2Var.q(n23.t("pou/icon150.png"));
            float f3 = f * 0.8f;
            ez2Var.m(f3, f3);
        } else {
            ez2Var.q(bitmapA);
        }
        ez2Var.s(f2, f2);
        dz2 dz2Var = new dz2(io0Var.a(), 30.0f, io0Var.b(), 6.0f, -16777216, app.z);
        this.n0 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        if (!this.d0) {
            this.k0 = new ez2(n23.t("icons/surrender.png"));
            ez2 ez2Var4 = new ez2(n23.t("icons/next_green.png"));
            this.l0 = ez2Var4;
            ez2Var4.o();
        }
        this.V = new int[this.Z];
        int[] iArr = new int[3];
        this.W = iArr;
        iArr[0] = 0;
        int i7 = io0Var.d;
        iArr[1] = i7 == 1 ? 1711319807 : 1727987712;
        iArr[2] = i7 == 2 ? 1711319807 : 1727987712;
        String str2 = io0Var.m;
        if (str2 == null || str2.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(io0Var.m);
            if (jSONObject.getInt("nR") == i && jSONObject.getInt("nC") == i2) {
                String string = jSONObject.getString("pI");
                if (string.length() != this.Z) {
                    this.e0 = true;
                    return;
                }
                for (int i8 = 0; i8 < this.Z; i8++) {
                    this.V[i8] = Integer.parseInt("" + string.charAt(i8));
                }
                return;
            }
            this.e0 = true;
        } catch (Exception unused) {
            this.e0 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float P() {
        return this.d * 60.0f;
    }

    public ArrayList R() {
        this.m0 = new uv2[this.Z];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.X; i++) {
            int i2 = 0;
            while (true) {
                int i3 = this.Y;
                if (i2 < i3) {
                    int i4 = (i * i3) + i2;
                    int i5 = this.V[i4];
                    tv2 tv2Var = this;
                    uv2 uv2Var = new uv2(tv2Var, this.b0, i, this.X, i2, i3, i5, this.W[i5], i5 == 0 ? null : i5 == 1 ? this.h0 : this.i0, this.d0);
                    arrayList.add(uv2Var);
                    tv2Var.m0[i4] = uv2Var;
                    i2++;
                    this = tv2Var;
                }
            }
        }
        return arrayList;
    }

    public float S() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final void X(uv2 uv2Var, sv2 sv2Var) {
        int i;
        int i2;
        if (uv2Var.o || (i = uv2Var.l) <= 0 || i != sv2Var.a) {
            return;
        }
        sv2Var.b.add(uv2Var);
        uv2Var.o = true;
        int i3 = uv2Var.j;
        if (i3 > 0 && (i2 = uv2Var.k) > 0) {
            X(this.m0[((i3 - 1) * this.Y) + (i2 - 1)], sv2Var);
        }
        int i4 = uv2Var.j;
        if (i4 < this.X - 1) {
            int i5 = uv2Var.k;
            int i6 = this.Y;
            if (i5 < i6 - 1) {
                X(this.m0[((i4 + 1) * i6) + i5 + 1], sv2Var);
            }
        }
    }

    public final void Y(uv2 uv2Var, sv2 sv2Var) {
        int i;
        if (uv2Var.n || (i = uv2Var.l) <= 0 || i != sv2Var.a) {
            return;
        }
        sv2Var.b.add(uv2Var);
        uv2Var.n = true;
        int i2 = uv2Var.j;
        if (i2 > 0) {
            Y(this.m0[((i2 - 1) * this.Y) + uv2Var.k], sv2Var);
        }
        int i3 = uv2Var.j;
        if (i3 < this.X - 1) {
            Y(this.m0[((i3 + 1) * this.Y) + uv2Var.k], sv2Var);
        }
    }

    public final void Z(uv2 uv2Var, sv2 sv2Var) {
        int i;
        int i2;
        if (uv2Var.p || (i = uv2Var.l) <= 0 || i != sv2Var.a) {
            return;
        }
        sv2Var.b.add(uv2Var);
        uv2Var.p = true;
        int i3 = uv2Var.j;
        if (i3 > 0) {
            int i4 = uv2Var.k;
            int i5 = this.Y;
            if (i4 < i5 - 1) {
                Z(this.m0[((i3 - 1) * i5) + i4 + 1], sv2Var);
            }
        }
        int i6 = uv2Var.j;
        if (i6 >= this.X - 1 || (i2 = uv2Var.k) <= 0) {
            return;
        }
        Z(this.m0[((i6 + 1) * this.Y) + (i2 - 1)], sv2Var);
    }

    public final void a0(uv2 uv2Var, sv2 sv2Var) {
        int i;
        if (uv2Var.m || (i = uv2Var.l) <= 0 || i != sv2Var.a) {
            return;
        }
        sv2Var.b.add(uv2Var);
        uv2Var.m = true;
        int i2 = uv2Var.k;
        if (i2 > 0) {
            a0(this.m0[(uv2Var.j * this.Y) + (i2 - 1)], sv2Var);
        }
        int i3 = uv2Var.k;
        int i4 = this.Y;
        if (i3 < i4 - 1) {
            a0(this.m0[(uv2Var.j * i4) + i3 + 1], sv2Var);
        }
    }

    public boolean b0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.Z; i++) {
            uv2 uv2Var = this.m0[i];
            uv2Var.p = false;
            uv2Var.o = false;
            uv2Var.n = false;
            uv2Var.m = false;
        }
        for (int i2 = 0; i2 < this.X; i2++) {
            int i3 = this.Y * i2;
            for (int i4 = 0; i4 < this.Y; i4++) {
                uv2 uv2Var2 = this.m0[i3 + i4];
                if (uv2Var2.l > 0) {
                    if (!uv2Var2.m) {
                        sv2 sv2Var = new sv2();
                        sv2Var.a = uv2Var2.l;
                        a0(uv2Var2, sv2Var);
                        if (sv2Var.b.size() >= this.a0) {
                            arrayList.add(sv2Var);
                        }
                    }
                    if (!uv2Var2.n) {
                        sv2 sv2Var2 = new sv2();
                        sv2Var2.a = uv2Var2.l;
                        Y(uv2Var2, sv2Var2);
                        if (sv2Var2.b.size() >= this.a0) {
                            arrayList.add(sv2Var2);
                        }
                    }
                    if (!uv2Var2.o) {
                        sv2 sv2Var3 = new sv2();
                        sv2Var3.a = uv2Var2.l;
                        X(uv2Var2, sv2Var3);
                        if (sv2Var3.b.size() >= this.a0) {
                            arrayList.add(sv2Var3);
                        }
                    }
                    if (!uv2Var2.p) {
                        sv2 sv2Var4 = new sv2();
                        sv2Var4.a = uv2Var2.l;
                        Z(uv2Var2, sv2Var4);
                        if (sv2Var4.b.size() >= this.a0) {
                            arrayList.add(sv2Var4);
                        }
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ArrayList arrayList2 = ((sv2) obj).b;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                ((uv2) obj2).f();
            }
        }
        return true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        this.n0.c(canvas);
        if (this.d0) {
            return;
        }
        this.k0.f(canvas);
        if (this.g0) {
            this.l0.f(canvas);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c0(uv2 uv2Var) {
        if (this.d0) {
            return;
        }
        d0();
        if (uv2Var.l != 0) {
            this.g0 = false;
            this.l0.p(Boolean.FALSE);
            return;
        }
        uv2Var.f();
        int i = this.U.d;
        uv2Var.h(i, this.W[i], this.j0);
        boolean zB0 = b0();
        this.f0 = zB0;
        if (zB0) {
            this.a.m.d(ap2.y);
        }
        this.g0 = true;
        this.l0.p(Boolean.TRUE);
    }

    public void d0() {
        for (int i = 0; i < this.Z; i++) {
            this.m0[i].g();
        }
        this.g0 = false;
        this.l0.p(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(io0 io0Var) throws JSONException {
        try {
            if (this.d0) {
                return;
            }
            this.d0 = true;
            String str = "";
            for (int i = 0; i < this.Z; i++) {
                str = str + this.m0[i].l;
            }
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("nR").value(this.X).key("nC").value(this.Y).key("pI").value(str);
            jSONStringer.endObject();
            io0Var.m = jSONStringer.toString();
            this.a.h.E(io0Var, new b(this, io0Var), new c(this, io0Var));
        } catch (Exception unused) {
            this.a.e4("Oups! Error occured...");
            this.d0 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o() {
        super/*j60*/.o();
        if (this.e0) {
            this.a.e4("Oups! Error occured!");
            this.e.I(this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q(float f, float f2) throws JSONException {
        int i;
        if (!super.q(f, f2)) {
            if (this.d0) {
                return true;
            }
            if (this.k0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                d0();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = this.Z;
                    if (i2 >= i) {
                        break;
                    }
                    if (this.m0[i2].l == 0) {
                        i3++;
                    }
                    i2++;
                }
                boolean z = i3 <= i / 2;
                App app = this.a;
                String string = app.getString(xz1.F1);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a.getString(xz1.H1));
                sb.append(z ? " " + this.a.getString(xz1.G1) : "");
                app.V3(string, sb.toString(), new a(this, z));
            } else if (this.g0 && this.l0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                io0 io0Var = new io0(this.U);
                if (this.f0) {
                    io0Var.k = true;
                    io0Var.h = io0Var.d;
                } else {
                    uv2 uv2Var = null;
                    int i4 = 0;
                    for (int i5 = 0; i5 < this.Z; i5++) {
                        uv2 uv2Var2 = this.m0[i5];
                        if (uv2Var2.l == 0) {
                            i4++;
                            if (uv2Var == null) {
                                uv2Var = uv2Var2;
                            }
                        }
                    }
                    if (i4 == 0) {
                        io0Var.k = true;
                    } else {
                        int i6 = io0Var.d;
                        if (i4 == 1) {
                            int i7 = i6 != 1 ? 1 : 2;
                            uv2Var.l = i7;
                            if (b0()) {
                                io0Var.k = true;
                                io0Var.h = i7;
                                io0Var.j = this.c0;
                            } else {
                                io0Var.k = true;
                            }
                        } else {
                            io0Var.f = i6 == 1 ? 2 : 1;
                        }
                    }
                }
                e0(io0Var);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s() {
        super.s();
        this.n0.l(this.r, this.q - (this.d * 25.0f));
        if (this.d0) {
            return;
        }
        ez2 ez2Var = this.k0;
        ez2Var.x(this.n + this.m, (this.q - (this.d * 10.0f)) - ez2Var.f);
        ez2 ez2Var2 = this.l0;
        ez2Var2.x((this.p - this.m) - ez2Var2.e, this.k0.l);
    }

    public void u(double d) {
        super.u(d);
        this.l0.B(d);
    }
}
