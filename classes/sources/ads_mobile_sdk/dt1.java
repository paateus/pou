package ads_mobile_sdk;

import android.util.Base64;
import android.view.MotionEvent;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.dd4;
import defpackage.r94;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dt1 implements r94 {
    public final Object a;
    public final defpackage.x24 b;
    public final dd4 c;
    public final boolean d;

    public dt1(Object obj, defpackage.x24 x24Var, dd4 dd4Var, boolean z) {
        this.a = obj;
        this.b = x24Var;
        this.c = dd4Var;
        this.d = z;
    }

    public final synchronized void a(MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((tn0) this.b).getClass();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put("aid", null);
            map.put("evt", motionEvent);
            this.a.getClass().getDeclaredMethod("he", Map.class).invoke(this.a, map);
            dd4 dd4Var = this.c;
            ((st1) ((y9) dd4Var).a).a(3003, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.c(Boolean.TRUE);
            taskCompletionSource.a();
        } catch (Exception e) {
            throw new ly3(2005, e);
        }
    }

    public final synchronized int b() {
        try {
        } catch (Exception e) {
            throw new ly3(2006, e);
        }
        return ((Integer) this.a.getClass().getDeclaredMethod("lcs", null).invoke(this.a, null)).intValue();
    }

    public final synchronized boolean c() {
        try {
        } catch (Exception e) {
            throw new ly3(2001, e);
        }
        return ((Boolean) this.a.getClass().getDeclaredMethod("init", null).invoke(this.a, null)).booleanValue();
    }

    public final synchronized void a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.a.getClass().getDeclaredMethod("close", null).invoke(this.a, null);
            dd4 dd4Var = this.c;
            ((st1) ((y9) dd4Var).a).a(3001, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.c(Boolean.TRUE);
            taskCompletionSource.a();
        } catch (Exception e) {
            throw new ly3(2003, e);
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(((bi) bi.v().i(ph.DG).h(du.a(bArr)).b()).c(), 11);
    }

    public final synchronized byte[] a(HashMap map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            this.c.a(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) this.a.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.a, null, map);
    }
}
