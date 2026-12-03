package ads_mobile_sdk;

import ads_mobile_sdk.qn;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ng1;
import defpackage.w44;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qn {
    public final w44 a;
    public final ng1 b;
    public final LinkedHashMap c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;
    public final AtomicInteger f;
    public final AtomicReference g;
    public final AtomicBoolean h;

    public qn(jw0 jw0Var, w44 w44Var) {
        jw0Var.getClass();
        w44Var.getClass();
        this.a = w44Var;
        this.b = tg1.b(false, 1, (Object) null);
        this.c = new LinkedHashMap();
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
        this.f = new AtomicInteger(0);
        this.g = new AtomicReference(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        this.h = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(qn qnVar, String str, String str2, r10 r10Var) {
        nn nnVar;
        ng1 ng1Var;
        if (r10Var instanceof nn) {
            nnVar = (nn) r10Var;
            int i = nnVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                nnVar.g = i - Integer.MIN_VALUE;
            } else {
                nnVar = new nn(qnVar, r10Var);
            }
        }
        Object obj = nnVar.e;
        Object objF = xz0.f();
        int i2 = nnVar.g;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = qnVar.b;
            nnVar.a = qnVar;
            nnVar.b = str;
            nnVar.c = str2;
            nnVar.d = ng1Var;
            nnVar.g = 1;
            if (ng1Var.c(null, nnVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = nnVar.d;
            str2 = nnVar.c;
            str = nnVar.b;
            qn qnVar2 = nnVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            qnVar = qnVar2;
        }
        if (str2 != null) {
            try {
                if (str2.length() == 0) {
                    qnVar.c.remove(str);
                } else {
                    qnVar.c.put(str, str2);
                    j03 j03Var = j03.a;
                }
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        } else {
            qnVar.c.remove(str);
        }
        ng1Var.b(null);
        return j03.a;
    }

    public final void b(j53 j53Var) {
        j53Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.e;
        final gn gnVar = gn.a;
        ((AtomicInteger) concurrentHashMap.computeIfAbsent(j53Var, new Function() { // from class: s44
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return qn.b(gnVar, obj);
            }
        })).incrementAndGet();
    }

    public static final AtomicInteger b(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        return (AtomicInteger) nm0Var.invoke(obj);
    }

    public final void a(j53 j53Var) {
        j53Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.d;
        final fn fnVar = fn.a;
        ((AtomicInteger) concurrentHashMap.computeIfAbsent(j53Var, new Function() { // from class: r44
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return qn.a(fnVar, obj);
            }
        })).incrementAndGet();
    }

    public static final AtomicInteger a(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        return (AtomicInteger) nm0Var.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(qn qnVar, r10 r10Var) {
        cn cnVar;
        qn qnVar2;
        ng1 ng1Var;
        if (r10Var instanceof cn) {
            cnVar = (cn) r10Var;
            int i = cnVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnVar.e = i - Integer.MIN_VALUE;
            } else {
                cnVar = new cn(qnVar, r10Var);
            }
        }
        Object obj = cnVar.c;
        Object objF = xz0.f();
        int i2 = cnVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = qnVar.b;
            cnVar.a = qnVar;
            cnVar.b = ng1Var2;
            cnVar.e = 1;
            if (ng1Var2.c(null, cnVar) == objF) {
                return objF;
            }
            qnVar2 = qnVar;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = cnVar.b;
            qnVar2 = cnVar.a;
            n32.b(obj);
        }
        try {
            LinkedHashMap linkedHashMap = qnVar2.c;
            ng1Var.b(null);
            return dc1.v(linkedHashMap);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
