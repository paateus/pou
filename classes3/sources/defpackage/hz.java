package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hz extends r21 {
    public final km[] l;
    public float m;
    public q23[] n;
    public float o;
    public ua3 p;
    public m70[] q;

    public hz(ua3 ua3Var, iz izVar) {
        super(ua3Var.g(), izVar);
        this.o = 0.0f;
        this.p = ua3Var;
        throw null;
    }

    @Override // defpackage.r21
    public void c() {
        int i = 0;
        while (true) {
            m70[] m70VarArr = this.q;
            if (i >= m70VarArr.length) {
                return;
            }
            this.p.f(m70VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        kt1[] kt1VarArr = yo2Var.b;
        q23[] q23VarArrS = this.k.s(this.l.length);
        int i = 0;
        int i2 = 0;
        while (true) {
            km[] kmVarArr = this.l;
            if (i2 >= kmVarArr.length) {
                break;
            }
            int length = i2 == 0 ? kmVarArr.length - 1 : i2 - 1;
            q23VarArrS[i2].n(kt1VarArr[kmVarArr[i2 == kmVarArr.length + (-1) ? 0 : i2 + 1].c].a);
            q23VarArrS[i2].p(kt1VarArr[this.l[length].c].a);
            i2++;
        }
        aw2 aw2Var = yo2Var.a;
        if (!aw2Var.f) {
            this.o = 0.0f;
            return;
        }
        this.o *= aw2Var.c;
        while (true) {
            km[] kmVarArr2 = this.l;
            if (i >= kmVarArr2.length) {
                return;
            }
            km kmVar = kmVarArr2[i];
            q23 q23Var = t23VarArr[kmVar.c].a;
            float f = q23Var.a;
            float f2 = kmVar.r;
            q23 q23Var2 = q23VarArrS[i];
            float f3 = q23Var2.b * f2 * 0.5f;
            float f4 = this.o;
            q23Var.a = f + (f3 * f4);
            q23Var.b += f2 * (-q23Var2.a) * 0.5f * f4;
            i++;
        }
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        return j(yo2Var.b);
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        kt1[] kt1VarArr = yo2Var.b;
        q23[] q23VarArrS = this.k.s(this.l.length);
        float fD = 0.0f;
        int i = 0;
        float fI = 0.0f;
        int i2 = 0;
        while (true) {
            km[] kmVarArr = this.l;
            if (i2 >= kmVarArr.length) {
                break;
            }
            int length = i2 == 0 ? kmVarArr.length - 1 : i2 - 1;
            q23VarArrS[i2].n(kt1VarArr[kmVarArr[i2 == kmVarArr.length + (-1) ? 0 : i2 + 1].c].a);
            q23VarArrS[i2].p(kt1VarArr[this.l[length].c].a);
            fI += q23VarArrS[i2].i() / this.l[i2].i();
            fD += q23.d(t23VarArr[this.l[i2].c].a, q23VarArrS[i2]);
            i2++;
        }
        float f = (fD * (-2.0f)) / fI;
        this.o += f;
        while (true) {
            km[] kmVarArr2 = this.l;
            if (i >= kmVarArr2.length) {
                return;
            }
            km kmVar = kmVarArr2[i];
            q23 q23Var = t23VarArr[kmVar.c].a;
            float f2 = q23Var.a;
            float f3 = kmVar.r;
            q23 q23Var2 = q23VarArrS[i];
            q23Var.a = f2 + (q23Var2.b * f3 * 0.5f * f);
            q23Var.b += f3 * (-q23Var2.a) * 0.5f * f;
            i++;
        }
    }

    public final boolean j(kt1[] kt1VarArr) {
        float f = 0.0f;
        int i = 0;
        while (true) {
            km[] kmVarArr = this.l;
            if (i >= kmVarArr.length) {
                break;
            }
            q23 q23Var = kt1VarArr[kmVarArr[i == kmVarArr.length - 1 ? 0 : i + 1].c].a;
            float f2 = q23Var.a;
            q23 q23Var2 = kt1VarArr[kmVarArr[i].c].a;
            float f3 = f2 - q23Var2.a;
            float f4 = q23Var.b - q23Var2.b;
            float fP = fd1.p((f3 * f3) + (f4 * f4));
            if (fP < 1.1920929E-7f) {
                fP = 1.0f;
            }
            q23 q23Var3 = this.n[i];
            q23Var3.a = f4 / fP;
            q23Var3.b = (-f3) / fP;
            f += fP;
            i++;
        }
        q23 q23VarH = this.k.h();
        float fK = ((this.m - k(kt1VarArr)) * 0.5f) / f;
        int i2 = 0;
        boolean z = true;
        while (true) {
            km[] kmVarArr2 = this.l;
            if (i2 >= kmVarArr2.length) {
                this.k.r(1);
                return z;
            }
            int i3 = i2 == kmVarArr2.length - 1 ? 0 : i2 + 1;
            q23[] q23VarArr = this.n;
            q23 q23Var4 = q23VarArr[i2];
            float f5 = q23Var4.a;
            q23 q23Var5 = q23VarArr[i3];
            q23VarH.m((f5 + q23Var5.a) * fK, (q23Var4.b + q23Var5.b) * fK);
            float fI = q23VarH.i();
            if (fI > 0.040000003f) {
                q23VarH.j(0.2f / fd1.p(fI));
            }
            if (fI > 2.5E-5f) {
                z = false;
            }
            q23 q23Var6 = kt1VarArr[this.l[i3].c].a;
            q23Var6.a += q23VarH.a;
            q23Var6.b += q23VarH.b;
            i2++;
        }
    }

    public final float k(kt1[] kt1VarArr) {
        float f = 0.0f;
        int i = 0;
        while (true) {
            km[] kmVarArr = this.l;
            if (i >= kmVarArr.length) {
                return f * 0.5f;
            }
            int i2 = i == kmVarArr.length + (-1) ? 0 : i + 1;
            q23 q23Var = kt1VarArr[kmVarArr[i].c].a;
            float f2 = q23Var.a;
            q23 q23Var2 = kt1VarArr[kmVarArr[i2].c].a;
            f += (f2 * q23Var2.b) - (q23Var2.a * q23Var.b);
            i++;
        }
    }
}
