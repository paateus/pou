package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.ng1;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b53 {
    public final d94 a;
    public final ng1 b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final HashSet e;

    public b53(d94 d94Var) {
        d94Var.getClass();
        this.a = d94Var;
        this.b = tg1.b(false, 1, (Object) null);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new HashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(b53 b53Var, JsonObject jsonObject, String str, j53 j53Var, r10 r10Var) {
        a53 a53Var;
        String strA;
        ng1 ng1Var;
        if (r10Var instanceof a53) {
            a53Var = (a53) r10Var;
            int i = a53Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                a53Var.g = i - Integer.MIN_VALUE;
            } else {
                a53Var = new a53(b53Var, r10Var);
            }
        }
        Object obj = a53Var.e;
        Object objF = xz0.f();
        int i2 = a53Var.g;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return j03.a;
            }
            ng1Var = b53Var.b;
            a53Var.a = b53Var;
            a53Var.b = jsonObject;
            a53Var.c = strA;
            a53Var.d = ng1Var;
            a53Var.g = 1;
            if (ng1Var.c(null, a53Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = a53Var.d;
            String str2 = a53Var.c;
            JsonObject jsonObject2 = a53Var.b;
            b53 b53Var2 = a53Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            b53Var = b53Var2;
            strA = str2;
            jsonObject = jsonObject2;
        }
        try {
            hr3 hr3VarA = defpackage.mp3.a(jsonObject);
            if (hr3VarA == null) {
                b53Var.d.remove(strA);
            } else {
                b53Var.d.put(strA, hr3VarA);
                j03 j03Var = j03.a;
            }
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(b53 b53Var, String str, j53 j53Var, r10 r10Var) {
        w43 w43Var;
        String strA;
        ng1 ng1Var;
        if (r10Var instanceof w43) {
            w43Var = (w43) r10Var;
            int i = w43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                w43Var.f = i - Integer.MIN_VALUE;
            } else {
                w43Var = new w43(b53Var, r10Var);
            }
        }
        Object obj = w43Var.d;
        Object objF = xz0.f();
        int i2 = w43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return fn.a(false);
            }
            ng1Var = b53Var.b;
            w43Var.a = b53Var;
            w43Var.b = strA;
            w43Var.c = ng1Var;
            w43Var.f = 1;
            if (ng1Var.c(null, w43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = w43Var.c;
            strA = w43Var.b;
            b53 b53Var2 = w43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            b53Var = b53Var2;
        }
        try {
            return fn.a(b53Var.d.containsKey(strA));
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(b53 b53Var, String str, j53 j53Var, r10 r10Var) {
        x43 x43Var;
        String strA;
        b53 b53Var2;
        ng1 ng1Var;
        if (r10Var instanceof x43) {
            x43Var = (x43) r10Var;
            int i = x43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                x43Var.f = i - Integer.MIN_VALUE;
            } else {
                x43Var = new x43(b53Var, r10Var);
            }
        }
        Object obj = x43Var.d;
        Object objF = xz0.f();
        int i2 = x43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return j03.a;
            }
            ng1 ng1Var2 = b53Var.b;
            x43Var.a = b53Var;
            x43Var.b = strA;
            x43Var.c = ng1Var2;
            x43Var.f = 1;
            if (ng1Var2.c(null, x43Var) == objF) {
                return objF;
            }
            b53Var2 = b53Var;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = x43Var.c;
            strA = x43Var.b;
            b53Var2 = x43Var.a;
            n32.b(obj);
        }
        try {
            b53Var2.c.remove(strA);
            b53Var2.e.remove(strA);
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(b53 b53Var, String str, j53 j53Var, r10 r10Var) {
        y43 y43Var;
        String strA;
        ng1 ng1Var;
        Integer num;
        if (r10Var instanceof y43) {
            y43Var = (y43) r10Var;
            int i = y43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                y43Var.f = i - Integer.MIN_VALUE;
            } else {
                y43Var = new y43(b53Var, r10Var);
            }
        }
        Object obj = y43Var.d;
        Object objF = xz0.f();
        int i2 = y43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return j03.a;
            }
            ng1Var = b53Var.b;
            y43Var.a = b53Var;
            y43Var.b = strA;
            y43Var.c = ng1Var;
            y43Var.f = 1;
            if (ng1Var.c(null, y43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = y43Var.c;
            strA = y43Var.b;
            b53 b53Var2 = y43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            b53Var = b53Var2;
        }
        try {
            hr3 hr3Var = (hr3) b53Var.d.get(strA);
            if (hr3Var == null) {
                return j03.a;
            }
            int iIntValue = (!b53Var.e.contains(strA) || (num = hr3Var.b) == null) ? hr3Var.a : num.intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            if (iIntValue <= 0) {
                return j03.a;
            }
            LinkedHashMap linkedHashMap = b53Var.c;
            Object ajVar = linkedHashMap.get(strA);
            if (ajVar == null) {
                ajVar = new aj();
                linkedHashMap.put(strA, ajVar);
            }
            aj ajVar2 = (aj) ajVar;
            b53Var.a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ajVar2.add(fn.d(jElapsedRealtime));
            long jY = jElapsedRealtime - s80.y(hr3Var.c);
            while (!ajVar2.isEmpty() && (ajVar2.size() > iIntValue || ((Number) ajVar2.first()).longValue() < jY)) {
                yv.I(ajVar2);
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object e(b53 b53Var, String str, j53 j53Var, r10 r10Var) {
        z43 z43Var;
        String strA;
        ng1 ng1Var;
        Integer num;
        if (r10Var instanceof z43) {
            z43Var = (z43) r10Var;
            int i = z43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                z43Var.f = i - Integer.MIN_VALUE;
            } else {
                z43Var = new z43(b53Var, r10Var);
            }
        }
        Object obj = z43Var.d;
        Object objF = xz0.f();
        int i2 = z43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return s80.k(s80.b.c());
            }
            ng1Var = b53Var.b;
            z43Var.a = b53Var;
            z43Var.b = strA;
            z43Var.c = ng1Var;
            z43Var.f = 1;
            if (ng1Var.c(null, z43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = z43Var.c;
            strA = z43Var.b;
            b53 b53Var2 = z43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            b53Var = b53Var2;
        }
        try {
            aj ajVar = (aj) b53Var.c.get(strA);
            if (ajVar != null && !ajVar.isEmpty()) {
                hr3 hr3Var = (hr3) b53Var.d.get(strA);
                if (hr3Var == null) {
                    return s80.k(s80.b.c());
                }
                int iIntValue = (!b53Var.e.contains(strA) || (num = hr3Var.b) == null) ? hr3Var.a : num.intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                b53Var.a.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - s80.y(hr3Var.c);
                while (!ajVar.isEmpty() && (ajVar.size() > iIntValue || ((Number) ajVar.first()).longValue() < jElapsedRealtime)) {
                    yv.I(ajVar);
                }
                if (iIntValue <= 0 || ajVar.size() < iIntValue) {
                    return s80.k(s80.b.c());
                }
                b53Var.e.add(strA);
                return s80.k(hr3Var.d);
            }
            return s80.k(s80.b.c());
        } finally {
            ng1Var.b(null);
        }
    }

    public final Object b(j53 j53Var, String str, xa2 xa2Var) {
        return e(this, str, j53Var, xa2Var);
    }

    public static String a(j53 j53Var, String str) {
        if (str == null || str.length() == 0 || j53Var == null) {
            return null;
        }
        return j53Var + "#" + str;
    }

    public final Object a(j53 j53Var, String str, xa2 xa2Var) {
        return b(this, str, j53Var, xa2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(b53 b53Var, String str, j53 j53Var, r10 r10Var) {
        v43 v43Var;
        String strA;
        ng1 ng1Var;
        zr0 zr0Var;
        if (r10Var instanceof v43) {
            v43Var = (v43) r10Var;
            int i = v43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                v43Var.f = i - Integer.MIN_VALUE;
            } else {
                v43Var = new v43(b53Var, r10Var);
            }
        }
        Object obj = v43Var.d;
        Object objF = xz0.f();
        int i2 = v43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            b53Var.getClass();
            strA = a(j53Var, str);
            if (strA == null) {
                return zr0.c;
            }
            ng1Var = b53Var.b;
            v43Var.a = b53Var;
            v43Var.b = strA;
            v43Var.c = ng1Var;
            v43Var.f = 1;
            if (ng1Var.c(null, v43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = v43Var.c;
            strA = v43Var.b;
            b53 b53Var2 = v43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            b53Var = b53Var2;
        }
        try {
            hr3 hr3Var = (hr3) b53Var.d.get(strA);
            if (hr3Var == null || (zr0Var = hr3Var.e) == null) {
                zr0Var = zr0.c;
            }
            ng1Var.b(null);
            return zr0Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
