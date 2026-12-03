package ads_mobile_sdk;

import defpackage.db4;
import defpackage.hc4;
import defpackage.ng1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bn2 extends nc1 {
    public final o20 c;
    public final ex0 d;
    public boolean e;
    public final ng1 f;
    public final LinkedHashMap g;
    public final ReferenceQueue h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn2(o20 o20Var, ex0 ex0Var) {
        super((s11) null, 3);
        o20Var.getClass();
        ex0Var.getClass();
        this.c = o20Var;
        this.d = ex0Var;
        this.f = tg1.b(false, 1, (Object) null);
        this.g = new LinkedHashMap();
        this.h = new ReferenceQueue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r14.c(null, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (t50.b(r6, r0) == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0095 -> B:21:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0098 -> B:22:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c9 -> B:17:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bn2 bn2Var, r10 r10Var) {
        xm2 xm2Var;
        g01 g01Var;
        g01 g01Var2;
        bn2Var.getClass();
        if (r10Var instanceof xm2) {
            xm2Var = (xm2) r10Var;
            int i = xm2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xm2Var.f = i - Integer.MIN_VALUE;
            } else {
                xm2Var = new xm2(bn2Var, r10Var);
            }
        }
        Object obj = xm2Var.d;
        Object objF = xz0.f();
        int i2 = xm2Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                ng1 ng1Var = xm2Var.c;
                g01Var2 = xm2Var.b;
                bn2 bn2Var2 = xm2Var.a;
                n32.b(obj);
                ng1 ng1Var2 = ng1Var;
                bn2Var = bn2Var2;
                try {
                    ng1Var2.b(null);
                    o20 o20Var = bn2Var.c;
                    ym2 ym2Var = new ym2(g01Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(ym2Var, null), 2, (Object) null);
                    Reference referencePoll = bn2Var.h.poll();
                    if (!(referencePoll instanceof g01)) {
                        g01Var2 = null;
                        if (g01Var2 != null) {
                        }
                        return objF;
                    }
                    g01Var = (g01) referencePoll;
                    g01Var2 = g01Var;
                    if (g01Var2 != null) {
                        ng1Var2 = bn2Var.f;
                        xm2Var.a = bn2Var;
                        xm2Var.b = g01Var2;
                        xm2Var.c = ng1Var2;
                        xm2Var.f = 1;
                    } else {
                        ex0 ex0Var = bn2Var.d;
                        ex0Var.getClass();
                        a aVar = s80.b;
                        long jW = ((s80) ex0Var.a("gads:phantom_reference_interval:seconds", hc4.a(2, defpackage.w80.f, "gads:phantom_reference_interval:seconds", "key"), yr.l)).W();
                        xm2Var.a = bn2Var;
                        xm2Var.b = null;
                        xm2Var.c = null;
                        xm2Var.f = 2;
                    }
                    return objF;
                } catch (Throwable th) {
                    ng1Var2.b(null);
                    throw th;
                }
            }
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bn2Var = xm2Var.a;
        }
        n32.b(obj);
        Reference referencePoll2 = bn2Var.h.poll();
        g01Var = referencePoll2 instanceof g01 ? (g01) referencePoll2 : null;
        g01Var2 = g01Var;
        if (g01Var2 != null) {
        }
        return objF;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        ex0 ex0Var = this.d;
        ex0Var.getClass();
        boolean z = s80.o(((s80) ex0Var.a("gads:phantom_reference_interval:seconds", hc4.a(2, defpackage.w80.f, "gads:phantom_reference_interval:seconds", "key"), yr.l)).W(), s80.b.c()) > 0;
        this.e = z;
        if (z) {
            o20 o20Var = this.c;
            an2 an2Var = new an2(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(an2Var, null), 2, (Object) null);
        }
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(bn2 bn2Var, Object obj, db4 db4Var, r10 r10Var) {
        zm2 zm2Var;
        ng1 ng1Var;
        if (r10Var instanceof zm2) {
            zm2Var = (zm2) r10Var;
            int i = zm2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                zm2Var.g = i - Integer.MIN_VALUE;
            } else {
                zm2Var = new zm2(bn2Var, r10Var);
            }
        }
        Object obj2 = zm2Var.e;
        Object objF = xz0.f();
        int i2 = zm2Var.g;
        if (i2 == 0) {
            n32.b(obj2);
            if (!bn2Var.e) {
                return j03.a;
            }
            ng1Var = bn2Var.f;
            zm2Var.a = bn2Var;
            zm2Var.b = obj;
            zm2Var.c = db4Var;
            zm2Var.d = ng1Var;
            zm2Var.g = 1;
            if (ng1Var.c(null, zm2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = zm2Var.d;
            db4Var = zm2Var.c;
            obj = zm2Var.b;
            bn2 bn2Var2 = zm2Var.a;
            n32.b(obj2);
            ng1Var = ng1Var2;
            bn2Var = bn2Var2;
        }
        try {
            bn2Var.g.put(new g01(db4Var, obj, bn2Var.h), fn.a(true));
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
