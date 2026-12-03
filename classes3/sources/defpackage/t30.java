package defpackage;

import android.os.Process;
import android.util.Log;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.impl.b;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class t30 extends b {
    public static final String c = "t30";
    public final AtomicInteger a;
    public final i02 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[b.c.values().length];
            d = iArr;
            try {
                iArr[b.c.CRONET_SOURCE_STATICALLY_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[b.c.CRONET_SOURCE_PLAY_SERVICES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[b.c.CRONET_SOURCE_FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[b.c.CRONET_SOURCE_PLATFORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[b.c.CRONET_SOURCE_UNSPECIFIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[b.d.EnumC0013b.values().length];
            c = iArr2;
            try {
                iArr2[b.d.EnumC0013b.SUCCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[b.d.EnumC0013b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[b.d.EnumC0013b.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[b.C0012b.a.values().length];
            b = iArr3;
            try {
                iArr3[b.C0012b.a.API.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[b.C0012b.a.IMPL.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr4 = new int[b.d.a.values().length];
            a = iArr4;
            try {
                iArr4[b.d.a.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[b.d.a.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public t30(i02 i02Var) {
        this.a = new AtomicInteger();
        this.b = i02Var;
    }

    public static int e(int i) {
        if (i != 1) {
            return i != 2 ? 0 : 1;
        }
        return 2;
    }

    public static int f(b.C0012b.a aVar) {
        int i = a.b[aVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public static int g(b.c cVar) {
        int i = a.d[cVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static int h(b.c cVar) {
        int i = a.d[cVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static int i(b.d.EnumC0013b enumC0013b) {
        int i = a.c[enumC0013b.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public static int j(b.d.a aVar) {
        int i = a.a[aVar.ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : 100;
        }
        return 1;
    }

    public static int k(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        kn.a("Expected httpCacheMode to range from 0 to 3");
        return 0;
    }

    @Override // org.chromium.net.impl.b
    public long a() {
        long jNextLong = ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        return jNextLong >= -1 ? jNextLong + 2 : jNextLong;
    }

    @Override // org.chromium.net.impl.b
    public void b(b.C0012b c0012b) {
        b72 b72VarA = b72.a("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        try {
            long j = c0012b.a;
            int iF = f(c0012b.b);
            int i = c0012b.c;
            int iG = g(c0012b.d);
            int iF2 = bn1.e(c0012b.e).f();
            int iB = c0012b.f.b();
            int iC = c0012b.f.c();
            int iA = c0012b.f.a();
            int iD = c0012b.f.d();
            b.e eVar = c0012b.g;
            int iB2 = eVar == null ? -1 : eVar.b();
            b.e eVar2 = c0012b.g;
            int iC2 = eVar2 == null ? -1 : eVar2.c();
            b.e eVar3 = c0012b.g;
            int iA2 = eVar3 == null ? -1 : eVar3.a();
            b.e eVar4 = c0012b.g;
            v30.a(762, j, iF, i, iG, iF2, iB, iC, iA, iD, iB2, iC2, iA2, eVar4 == null ? -1 : eVar4.d(), c0012b.h);
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA == null) {
                throw th;
            }
            try {
                b72VarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // org.chromium.net.impl.b
    public void c(long j, b.a aVar, b.e eVar, b.c cVar) {
        if (aVar == null || eVar == null || cVar == null) {
            return;
        }
        l(j, aVar, eVar, cVar);
    }

    @Override // org.chromium.net.impl.b
    public void d(long j, b.d dVar) {
        if (dVar == null) {
            return;
        }
        boolean zA = this.b.a();
        AtomicInteger atomicInteger = this.a;
        if (zA) {
            m(j, dVar, atomicInteger.getAndSet(0));
        } else {
            atomicInteger.incrementAndGet();
        }
    }

    public void l(long j, b.a aVar, b.e eVar, b.c cVar) {
        try {
            b72 b72VarA = b72.a("CronetLoggerImpl#writeCronetEngineCreation");
            try {
                id0 id0Var = new id0(aVar.b());
                v30.c(703, j, eVar.b(), eVar.c(), eVar.a(), eVar.d(), h(cVar), aVar.e(), aVar.f(), k(aVar.c()), aVar.h(), aVar.i(), aVar.g(), aVar.d(), id0Var.d(), id0Var.A().f(), id0Var.l(), id0Var.j(), id0Var.h().f(), id0Var.c().f(), id0Var.o().f(), id0Var.n().f(), id0Var.e().f(), id0Var.m(), id0Var.k(), id0Var.g().f(), id0Var.b().f(), id0Var.u().f(), id0Var.t(), id0Var.v(), id0Var.w(), id0Var.s().f(), id0Var.y().f(), id0Var.x(), id0Var.z().f(), id0Var.f().f(), aVar.a(), Process.myUid());
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } finally {
            }
        } catch (Exception e) {
            String str = c;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, String.format("Failed to log CronetEngine:%s creation: %s", Long.valueOf(j), e.getMessage()));
            }
        }
    }

    public void m(long j, b.d dVar, int i) {
        try {
            b72 b72VarA = b72.a("CronetLoggerImpl#writeCronetTrafficReported");
            try {
                v30.b(704, j, km2.b(dVar.q()), km2.a(dVar.p()), km2.d(dVar.s()), km2.c(dVar.r()), dVar.t(), jt0.b(dVar.j()), (int) dVar.g().toMillis(), (int) dVar.z().toMillis(), dVar.B(), dVar.a(), i, i(dVar.u()), dVar.l(), -1L, -1L, dVar.o(), dVar.m(), bn1.e(Boolean.valueOf(dVar.h())).f(), bn1.e(Boolean.valueOf(dVar.f())).f(), dVar.A(), dVar.k(), dVar.n(), e(dVar.b()), j(dVar.e()), bn1.e(Boolean.valueOf(dVar.i())).f(), dVar.d(), g(dVar.c()), dVar.w(), dVar.x(), dVar.v(), dVar.y());
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } finally {
            }
        } catch (Exception e) {
            this.a.addAndGet(i);
            String str = c;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, String.format("Failed to log cronet traffic sample for CronetEngine %s: %s", Long.valueOf(j), e.getMessage()));
            }
        }
    }

    public t30(int i) {
        this(new i02(i));
    }
}
