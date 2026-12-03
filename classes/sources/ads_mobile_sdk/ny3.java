package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import defpackage.dd4;
import defpackage.y94;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ny3 {
    public static final HashMap h = new HashMap();
    public final Context a;
    public final defpackage.x24 b;
    public final dd4 c;
    public final jy3 d;
    public final boolean e;
    public dt1 f;
    public final Object g = new Object();

    public ny3(Context context, defpackage.x24 x24Var, dd4 dd4Var, jy3 jy3Var, boolean z) {
        this.a = context;
        this.b = x24Var;
        this.c = dd4Var;
        this.d = jy3Var;
        this.e = z;
    }

    public final dt1 a(uu2 uu2Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, ly3, InvocationTargetException {
        Class<?> clsLoadClass;
        synchronized (this) {
            try {
                jv2 jv2Var = uu2Var.a;
                if (jv2Var == null) {
                    throw new ly3(4010, "mc");
                }
                String strY = jv2Var.y();
                HashMap map = h;
                clsLoadClass = (Class) map.get(strY);
                if (clsLoadClass == null) {
                    try {
                        jy3 jy3Var = this.d;
                        File file = uu2Var.b;
                        jy3Var.getClass();
                        if (!jy3.a(file)) {
                            throw new ly3(2026, "VM did not pass signature verification");
                        }
                        try {
                            File file2 = uu2Var.c;
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            clsLoadClass = new DexClassLoader(uu2Var.b.getAbsolutePath(), file2.getAbsolutePath(), null, this.a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                            map.put(strY, clsLoadClass);
                        } catch (ClassNotFoundException e) {
                            e = e;
                            throw new ly3(2008, e);
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            throw new ly3(2008, e);
                        } catch (SecurityException e3) {
                            e = e3;
                            throw new ly3(2008, e);
                        }
                    } catch (GeneralSecurityException e4) {
                        throw new ly3(2026, e4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            dt1 dt1Var = new dt1(clsLoadClass.getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.a, "msa-r", uu2Var.a(), null, new Bundle(), 2), this.b, this.c, this.e);
            if (!dt1Var.c()) {
                throw new ly3(4000, "init failed");
            }
            int iB = dt1Var.b();
            if (iB == 0) {
                return dt1Var;
            }
            throw new ly3(4001, y94.a("ci: ", iB));
        } catch (Exception e5) {
            throw new ly3(2004, e5);
        }
    }

    public final dt1 a() {
        dt1 dt1Var;
        synchronized (this.g) {
            dt1Var = this.f;
        }
        return dt1Var;
    }

    public final void a(dt1 dt1Var) {
        synchronized (this.g) {
            dt1 dt1Var2 = this.f;
            if (dt1Var2 != null) {
                try {
                    dt1Var2.a();
                } catch (ly3 e) {
                    this.c.a(e.a, -1L, e);
                }
                this.f = dt1Var;
            } else {
                this.f = dt1Var;
            }
        }
    }
}
