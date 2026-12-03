package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mm2 extends il2 {
    public mm2(int i) {
        super(i);
    }

    private int e(int i) {
        return i % 1000;
    }

    private int f(int i, int i2) {
        return i2 == 1 ? (i / 1000) % 100 : i2 == 2 ? (i / 100000) % 100 : i / 10000000;
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int iE = e(iA);
        int i = 1;
        if (iE == 1) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new pm2(this, jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (iE == 2 || iE == 3 || iE == 4 || iE == 5) {
            int iF = f(iA, 1);
            if (iF == 0 || f(iA, 2) != 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            while (i <= 20) {
                if (i != iF) {
                    arrayList2.add(new pm2(this, jl2.a(iA, i, 5)));
                }
                i++;
            }
            return arrayList2;
        }
        int iF2 = f(iA, 1);
        int iF3 = f(iA, 2);
        if (iF2 == 0 || iF3 == 0 || f(iA, 3) != 0) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        while (i <= 20) {
            if (i != iF2 || i != iF3) {
                arrayList3.add(new pm2(this, jl2.a(iA, i, 7)));
            }
            i++;
        }
        return arrayList3;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        int iE = e(iA);
        int i = 1;
        if (iE == 1) {
            return null;
        }
        if (f(iA, 1) == 0) {
            ArrayList arrayList = new ArrayList();
            while (i <= 20) {
                arrayList.add(new mm2(jl2.a(iA, i, 3)));
                i++;
            }
            return arrayList;
        }
        if (!j(iE) || f(iA, 2) != 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i <= 20) {
            arrayList2.add(new mm2(jl2.a(iA, i, 5)));
            i++;
        }
        return arrayList2;
    }

    public Bitmap g(fl2 fl2Var, SparseArray sparseArray, SparseArray sparseArray2) {
        int iC;
        pm2 pm2Var;
        int iA = a();
        int iE = e(iA);
        if (iA == iE) {
            switch (iA) {
                case 1:
                    iC = jl2.b(iA, 6);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    iC = jl2.c(iA, 6, 3);
                    break;
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                    iC = jl2.d(iA, 6, 3, 10);
                    break;
                default:
                    iC = 0;
                    break;
            }
        } else {
            int i = 1;
            int iF = f(iA, 1);
            int iF2 = f(iA, 2);
            if (iF2 == 0) {
                iF2 = iF == 18 ? 1 : 18;
            }
            if (j(iE)) {
                if (iF != iF2) {
                    i = iF;
                } else if (iF != 18) {
                    i = 18;
                }
                iC = jl2.d(iE, iF, iF2, i);
            } else {
                iC = jl2.c(iE, iF, iF2);
            }
        }
        if (iC == 0 || (pm2Var = (pm2) fl2Var.c(iC, sparseArray, sparseArray2)) == null) {
            return null;
        }
        return pm2Var.r(0.5f);
    }

    public String h() {
        int iA = a();
        int iF = f(iA, 1);
        if (iF == 0) {
            return "";
        }
        int iF2 = f(iA, 2);
        if (iF2 != 0) {
            iF = iF2;
        }
        return mw.e(iF);
    }

    public String i() {
        int iA = a();
        int iF = f(iA, 1);
        if (iF == 0) {
            return App.X1(xz1.q5);
        }
        String strE = mw.e(iF);
        int iF2 = f(iA, 2);
        if (iF2 == 0) {
            return strE;
        }
        return strE + "-" + mw.e(iF2);
    }

    public final boolean j(int i) {
        switch (i) {
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return true;
            default:
                return false;
        }
    }
}
