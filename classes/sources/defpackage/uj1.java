package defpackage;

import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class uj1 {
    public ViewParent a;
    public ViewParent b;
    public final View c;
    public boolean d;
    public int[] e;

    public uj1(View view) {
        this.c = view;
    }

    public boolean a(float f, float f2, boolean z) {
        ViewParent viewParentG;
        if (!j() || (viewParentG = g(0)) == null) {
            return false;
        }
        return u33.a(viewParentG, this.c, f, f2, z);
    }

    public boolean b(float f, float f2) {
        ViewParent viewParentG;
        if (!j() || (viewParentG = g(0)) == null) {
            return false;
        }
        return u33.b(viewParentG, this.c, f, f2);
    }

    public boolean c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentG;
        int i4;
        int i5;
        if (!j() || (viewParentG = g(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = h();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        u33.c(viewParentG, this.c, i, i2, iArr3, i3);
        if (iArr2 != null) {
            this.c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void d(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        f(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public boolean e(int i, int i2, int i3, int i4, int[] iArr) {
        return f(i, i2, i3, i4, iArr, 0, null);
    }

    public final boolean f(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentG;
        int i6;
        int i7;
        int[] iArr3;
        if (!j() || (viewParentG = g(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrH = h();
            iArrH[0] = 0;
            iArrH[1] = 0;
            iArr3 = iArrH;
        } else {
            iArr3 = iArr2;
        }
        u33.d(viewParentG, this.c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public final ViewParent g(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return null;
        }
        return this.b;
    }

    public final int[] h() {
        if (this.e == null) {
            this.e = new int[2];
        }
        return this.e;
    }

    public boolean i(int i) {
        return g(i) != null;
    }

    public boolean j() {
        return this.d;
    }

    public void k(boolean z) {
        if (this.d) {
            j33.f0(this.c);
        }
        this.d = z;
    }

    public final void l(int i, ViewParent viewParent) {
        if (i == 0) {
            this.a = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.b = viewParent;
        }
    }

    public boolean m(int i, int i2) {
        if (i(i2)) {
            return true;
        }
        if (!j()) {
            return false;
        }
        View view = this.c;
        for (ViewParent parent = this.c.getParent(); parent != null; parent = parent.getParent()) {
            if (u33.f(parent, view, this.c, i, i2)) {
                l(i2, parent);
                u33.e(parent, view, this.c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void n(int i) {
        ViewParent viewParentG = g(i);
        if (viewParentG != null) {
            u33.g(viewParentG, this.c, i);
            l(i, null);
        }
    }
}
