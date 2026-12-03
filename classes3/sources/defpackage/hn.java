package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hn implements gx2 {
    public final in a;
    public int[] c;
    public int d;
    public int e;
    public int i;
    public int b = 0;
    public int g = 16;
    public int h = 0;
    public ko1[] f = new ko1[16];

    public hn(in inVar) {
        for (int i = 0; i < this.g; i++) {
            this.f[i] = new ko1();
        }
        this.d = 16;
        this.e = 0;
        this.c = new int[16];
        this.a = inVar;
        this.i = -1;
    }

    @Override // defpackage.gx2
    public final boolean a(int i) {
        if (i == this.i) {
            return true;
        }
        int i2 = this.h;
        int i3 = this.g;
        if (i2 == i3) {
            ko1[] ko1VarArr = this.f;
            int i4 = i3 * 2;
            this.g = i4;
            ko1[] ko1VarArr2 = new ko1[i4];
            this.f = ko1VarArr2;
            System.arraycopy(ko1VarArr, 0, ko1VarArr2, 0, ko1VarArr.length);
            for (int length = ko1VarArr.length; length < this.g; length++) {
                this.f[length] = new ko1();
            }
        }
        int i5 = this.i;
        ko1[] ko1VarArr3 = this.f;
        if (i < i5) {
            ko1 ko1Var = ko1VarArr3[this.h];
            ko1Var.a = i;
            ko1Var.b = i5;
        } else {
            ko1 ko1Var2 = ko1VarArr3[this.h];
            ko1Var2.a = i5;
            ko1Var2.b = i;
        }
        this.h++;
        return true;
    }

    public final void b(int i) {
        int i2 = this.e;
        int i3 = this.d;
        if (i2 == i3) {
            int[] iArr = this.c;
            int i4 = i3 * 2;
            this.d = i4;
            int[] iArr2 = new int[i4];
            this.c = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        int[] iArr3 = this.c;
        int i5 = this.e;
        iArr3[i5] = i;
        this.e = i5 + 1;
    }

    public final int c(a aVar, Object obj) {
        int iC = this.a.c(aVar, obj);
        this.b++;
        b(iC);
        return iC;
    }

    public final void d(int i) {
        h(i);
        this.b--;
        this.a.b(i);
    }

    public Object e(int i) {
        return this.a.d(i);
    }

    public final void f(int i, a aVar, q23 q23Var) {
        if (this.a.a(i, aVar, q23Var)) {
            b(i);
        }
    }

    public boolean g(int i, int i2) {
        a aVarF = this.a.f(i);
        a aVarF2 = this.a.f(i2);
        q23 q23Var = aVarF2.a;
        float f = q23Var.a;
        q23 q23Var2 = aVarF.b;
        if (f - q23Var2.a <= 0.0f && q23Var.b - q23Var2.b <= 0.0f) {
            q23 q23Var3 = aVarF.a;
            float f2 = q23Var3.a;
            q23 q23Var4 = aVarF2.b;
            if (f2 - q23Var4.a <= 0.0f && q23Var3.b - q23Var4.b <= 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void h(int i) {
        for (int i2 = 0; i2 < this.e; i2++) {
            int[] iArr = this.c;
            if (iArr[i2] == i) {
                iArr[i2] = -1;
            }
        }
    }

    public final void i(mo1 mo1Var) {
        ko1 ko1Var;
        int i = 0;
        this.h = 0;
        for (int i2 = 0; i2 < this.e; i2++) {
            int i3 = this.c[i2];
            this.i = i3;
            if (i3 != -1) {
                this.a.e(this, this.a.f(i3));
            }
        }
        this.e = 0;
        Arrays.sort(this.f, 0, this.h);
        while (i < this.h) {
            ko1 ko1Var2 = this.f[i];
            mo1Var.a(this.a.d(ko1Var2.a), this.a.d(ko1Var2.b));
            do {
                i++;
                if (i < this.h) {
                    ko1Var = this.f[i];
                    if (ko1Var.a == ko1Var2.a) {
                    }
                }
            } while (ko1Var.b == ko1Var2.b);
        }
    }
}
