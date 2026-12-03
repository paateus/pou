package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class z80 implements in {
    public int e;
    public int f;
    public final q23[] g = new q23[4];
    public final a h = new a(10);
    public final q23 i = new q23();
    public final defpackage.a j = new defpackage.a();
    public final l02 k = new l02();
    public final defpackage.a l = new defpackage.a();
    public final dw m = new dw();
    public final q23 n = new q23();
    public a90 a = null;
    public int c = 0;
    public int d = 16;
    public a90[] b = new a90[16];

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a {
        public a90[] a;
        public int b;
        public int c = 0;

        public a(int i) {
            this.a = new a90[i];
            this.b = i;
        }

        public int a() {
            return this.c;
        }

        public a90 b() {
            a90[] a90VarArr = this.a;
            int i = this.c - 1;
            this.c = i;
            return a90VarArr[i];
        }

        public void c(a90 a90Var) {
            int i = this.c;
            int i2 = this.b;
            if (i == i2) {
                a90[] a90VarArr = this.a;
                a90[] a90VarArr2 = new a90[i2 * 2];
                this.a = a90VarArr2;
                this.b = a90VarArr2.length;
                System.arraycopy(a90VarArr, 0, a90VarArr2, 0, a90VarArr.length);
            }
            a90[] a90VarArr3 = this.a;
            int i3 = this.c;
            this.c = i3 + 1;
            a90VarArr3[i3] = a90Var;
        }

        public void d() {
            this.c = 0;
        }
    }

    public z80() {
        int i = 0;
        int i2 = 16 - 1;
        while (i2 >= 0) {
            this.b[i2] = new a90(i2);
            a90[] a90VarArr = this.b;
            a90 a90Var = a90VarArr[i2];
            a90Var.c = i2 == this.d - 1 ? null : a90VarArr[i2 + 1];
            a90Var.g = -1;
            i2--;
        }
        this.e = 0;
        this.f = 0;
        while (true) {
            q23[] q23VarArr = this.g;
            if (i >= q23VarArr.length) {
                return;
            }
            q23VarArr[i] = new q23();
            i++;
        }
    }

    @Override // defpackage.in
    public final boolean a(int i, defpackage.a aVar, q23 q23Var) {
        a90 a90Var = this.b[i];
        defpackage.a aVar2 = a90Var.a;
        q23 q23Var2 = aVar2.a;
        float f = q23Var2.a;
        q23 q23Var3 = aVar.a;
        if (f > q23Var3.a && q23Var2.b > q23Var3.b) {
            q23 q23Var4 = aVar.b;
            float f2 = q23Var4.a;
            q23 q23Var5 = aVar2.b;
            if (f2 > q23Var5.a && q23Var4.b > q23Var5.b) {
                return false;
            }
        }
        k(a90Var);
        q23 q23Var6 = aVar2.a;
        q23 q23Var7 = aVar2.b;
        q23 q23Var8 = aVar.a;
        q23Var6.a = q23Var8.a - 0.1f;
        q23Var6.b = q23Var8.b - 0.1f;
        q23 q23Var9 = aVar.b;
        float f3 = q23Var9.a + 0.1f;
        q23Var7.a = f3;
        float f4 = q23Var9.b + 0.1f;
        q23Var7.b = f4;
        float f5 = q23Var.a * 2.0f;
        float f6 = q23Var.b * 2.0f;
        if (f5 < 0.0f) {
            q23Var6.a += f5;
        } else {
            q23Var7.a = f3 + f5;
        }
        if (f6 < 0.0f) {
            q23Var6.b += f6;
        } else {
            q23Var7.b = f4 + f6;
        }
        j(i);
        return true;
    }

    @Override // defpackage.in
    public final void b(int i) {
        a90 a90Var = this.b[i];
        k(a90Var);
        i(a90Var);
    }

    @Override // defpackage.in
    public final int c(defpackage.a aVar, Object obj) {
        a90 a90VarG = g();
        int i = a90VarG.f;
        defpackage.a aVar2 = a90VarG.a;
        q23 q23Var = aVar2.a;
        q23 q23Var2 = aVar.a;
        q23Var.a = q23Var2.a - 0.1f;
        q23Var.b = q23Var2.b - 0.1f;
        q23 q23Var3 = aVar2.b;
        q23 q23Var4 = aVar.b;
        q23Var3.a = q23Var4.a + 0.1f;
        q23Var3.b = q23Var4.b + 0.1f;
        a90VarG.b = obj;
        j(i);
        return i;
    }

    @Override // defpackage.in
    public final Object d(int i) {
        return this.b[i].b;
    }

    @Override // defpackage.in
    public final void e(gx2 gx2Var, defpackage.a aVar) {
        this.h.d();
        this.h.c(this.a);
        while (this.h.a() > 0) {
            a90 a90VarB = this.h.b();
            if (a90VarB != null && defpackage.a.c(a90VarB.a, aVar)) {
                a90 a90Var = a90VarB.d;
                if (a90Var != null) {
                    this.h.c(a90Var);
                    this.h.c(a90VarB.e);
                } else if (!gx2Var.a(a90VarB.f)) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.in
    public final defpackage.a f(int i) {
        return this.b[i].a;
    }

    public final a90 g() {
        int i;
        if (this.e == -1) {
            a90[] a90VarArr = this.b;
            int i2 = this.d * 2;
            this.d = i2;
            a90[] a90VarArr2 = new a90[i2];
            this.b = a90VarArr2;
            System.arraycopy(a90VarArr, 0, a90VarArr2, 0, a90VarArr.length);
            int i3 = this.d;
            while (true) {
                i3--;
                i = this.c;
                if (i3 < i) {
                    break;
                }
                this.b[i3] = new a90(i3);
                a90[] a90VarArr3 = this.b;
                a90 a90Var = a90VarArr3[i3];
                a90Var.c = i3 == this.d + (-1) ? null : a90VarArr3[i3 + 1];
                a90Var.g = -1;
            }
            this.e = i;
        }
        a90 a90Var2 = this.b[this.e];
        a90 a90Var3 = a90Var2.c;
        this.e = a90Var3 != null ? a90Var3.f : -1;
        a90Var2.c = null;
        a90Var2.d = null;
        a90Var2.e = null;
        a90Var2.g = 0;
        a90Var2.b = null;
        this.c++;
        return a90Var2;
    }

    public final a90 h(a90 a90Var) {
        if (!a90Var.a() && a90Var.g >= 2) {
            a90 a90Var2 = a90Var.d;
            a90 a90Var3 = a90Var.e;
            int i = a90Var3.g - a90Var2.g;
            if (i > 1) {
                a90 a90Var4 = a90Var3.d;
                a90 a90Var5 = a90Var3.e;
                a90Var3.d = a90Var;
                a90Var3.c = a90Var.c;
                a90Var.c = a90Var3;
                a90 a90Var6 = a90Var3.c;
                if (a90Var6 == null) {
                    this.a = a90Var3;
                } else if (a90Var6.d == a90Var) {
                    a90Var6.d = a90Var3;
                } else {
                    a90Var6.e = a90Var3;
                }
                if (a90Var4.g > a90Var5.g) {
                    a90Var3.e = a90Var4;
                    a90Var.e = a90Var5;
                    a90Var5.c = a90Var;
                    a90Var.a.a(a90Var2.a, a90Var5.a);
                    a90Var3.a.a(a90Var.a, a90Var4.a);
                    int iJ = fd1.j(a90Var2.g, a90Var5.g) + 1;
                    a90Var.g = iJ;
                    a90Var3.g = fd1.j(iJ, a90Var4.g) + 1;
                    return a90Var3;
                }
                a90Var3.e = a90Var5;
                a90Var.e = a90Var4;
                a90Var4.c = a90Var;
                a90Var.a.a(a90Var2.a, a90Var4.a);
                a90Var3.a.a(a90Var.a, a90Var5.a);
                int iJ2 = fd1.j(a90Var2.g, a90Var4.g) + 1;
                a90Var.g = iJ2;
                a90Var3.g = fd1.j(iJ2, a90Var5.g) + 1;
                return a90Var3;
            }
            if (i < -1) {
                a90 a90Var7 = a90Var2.d;
                a90 a90Var8 = a90Var2.e;
                a90Var2.d = a90Var;
                a90Var2.c = a90Var.c;
                a90Var.c = a90Var2;
                a90 a90Var9 = a90Var2.c;
                if (a90Var9 == null) {
                    this.a = a90Var2;
                } else if (a90Var9.d == a90Var) {
                    a90Var9.d = a90Var2;
                } else {
                    a90Var9.e = a90Var2;
                }
                if (a90Var7.g > a90Var8.g) {
                    a90Var2.e = a90Var7;
                    a90Var.d = a90Var8;
                    a90Var8.c = a90Var;
                    a90Var.a.a(a90Var3.a, a90Var8.a);
                    a90Var2.a.a(a90Var.a, a90Var7.a);
                    int iJ3 = fd1.j(a90Var3.g, a90Var8.g) + 1;
                    a90Var.g = iJ3;
                    a90Var2.g = fd1.j(iJ3, a90Var7.g) + 1;
                    return a90Var2;
                }
                a90Var2.e = a90Var8;
                a90Var.d = a90Var7;
                a90Var7.c = a90Var;
                a90Var.a.a(a90Var3.a, a90Var7.a);
                a90Var2.a.a(a90Var.a, a90Var8.a);
                int iJ4 = fd1.j(a90Var3.g, a90Var7.g) + 1;
                a90Var.g = iJ4;
                a90Var2.g = fd1.j(iJ4, a90Var8.g) + 1;
                return a90Var2;
            }
        }
        return a90Var;
    }

    public final void i(a90 a90Var) {
        int i = this.e;
        a90Var.c = i != -1 ? this.b[i] : null;
        a90Var.g = -1;
        this.e = a90Var.f;
        this.c--;
    }

    public final void j(int i) {
        float fB;
        float fB2;
        this.f++;
        a90 a90Var = this.b[i];
        a90 a90Var2 = this.a;
        if (a90Var2 == null) {
            this.a = a90Var;
            a90Var.c = null;
            return;
        }
        defpackage.a aVar = a90Var.a;
        while (true) {
            a90 a90Var3 = a90Var2.d;
            if (a90Var3 == null) {
                break;
            }
            a90 a90Var4 = a90Var2.e;
            float fB3 = a90Var2.a.b();
            this.l.a(a90Var2.a, aVar);
            float fB4 = this.l.b();
            float f = fB4 * 2.0f;
            float f2 = (fB4 - fB3) * 2.0f;
            boolean zA = a90Var3.a();
            defpackage.a aVar2 = this.l;
            if (zA) {
                aVar2.a(aVar, a90Var3.a);
                fB = this.l.b() + f2;
            } else {
                aVar2.a(aVar, a90Var3.a);
                fB = (this.l.b() - a90Var3.a.b()) + f2;
            }
            boolean zA2 = a90Var4.a();
            defpackage.a aVar3 = this.l;
            if (zA2) {
                aVar3.a(aVar, a90Var4.a);
                fB2 = this.l.b() + f2;
            } else {
                aVar3.a(aVar, a90Var4.a);
                fB2 = (this.l.b() - a90Var4.a.b()) + f2;
            }
            if (f < fB && f < fB2) {
                break;
            } else {
                a90Var2 = fB < fB2 ? a90Var3 : a90Var4;
            }
        }
        a90 a90Var5 = this.b[a90Var2.f].c;
        a90 a90VarG = g();
        a90VarG.c = a90Var5;
        a90VarG.b = null;
        a90VarG.a.a(aVar, a90Var2.a);
        a90VarG.g = a90Var2.g + 1;
        if (a90Var5 != null) {
            if (a90Var5.d == a90Var2) {
                a90Var5.d = a90VarG;
            } else {
                a90Var5.e = a90VarG;
            }
            a90VarG.d = a90Var2;
            a90VarG.e = a90Var;
            a90Var2.c = a90VarG;
            a90Var.c = a90VarG;
        } else {
            a90VarG.d = a90Var2;
            a90VarG.e = a90Var;
            a90Var2.c = a90VarG;
            a90Var.c = a90VarG;
            this.a = a90VarG;
        }
        a90 a90Var6 = a90Var.c;
        while (a90Var6 != null) {
            a90 a90VarH = h(a90Var6);
            a90 a90Var7 = a90VarH.d;
            a90 a90Var8 = a90VarH.e;
            a90VarH.g = fd1.j(a90Var7.g, a90Var8.g) + 1;
            a90VarH.a.a(a90Var7.a, a90Var8.a);
            a90Var6 = a90VarH.c;
        }
    }

    public final void k(a90 a90Var) {
        if (a90Var == this.a) {
            this.a = null;
            return;
        }
        a90 a90Var2 = a90Var.c;
        a90 a90Var3 = a90Var2.c;
        a90 a90Var4 = a90Var2.d;
        if (a90Var4 == a90Var) {
            a90Var4 = a90Var2.e;
        }
        if (a90Var3 == null) {
            this.a = a90Var4;
            a90Var4.c = null;
            i(a90Var2);
            return;
        }
        if (a90Var3.d == a90Var2) {
            a90Var3.d = a90Var4;
        } else {
            a90Var3.e = a90Var4;
        }
        a90Var4.c = a90Var3;
        i(a90Var2);
        while (a90Var3 != null) {
            a90 a90VarH = h(a90Var3);
            a90 a90Var5 = a90VarH.d;
            a90 a90Var6 = a90VarH.e;
            a90VarH.a.a(a90Var5.a, a90Var6.a);
            a90VarH.g = fd1.j(a90Var5.g, a90Var6.g) + 1;
            a90Var3 = a90VarH.c;
        }
    }
}
