package com.fyber.inneractive.sdk.network;

import android.os.Process;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i0 implements Runnable {
    public final /* synthetic */ l0 a;

    public i0(l0 l0Var) {
        this.a = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0192 A[PHI: r0
      0x0192: PHI (r0v11 com.fyber.inneractive.sdk.network.p0) = 
      (r0v5 com.fyber.inneractive.sdk.network.p0)
      (r0v7 com.fyber.inneractive.sdk.network.p0)
      (r0v10 com.fyber.inneractive.sdk.network.p0)
      (r0v14 com.fyber.inneractive.sdk.network.p0)
     binds: [B:85:0x0142, B:97:0x0163, B:114:0x0190, B:60:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws SecurityException, IllegalArgumentException {
        t0 t0Var;
        l lVarA;
        o0 o0VarA;
        p0 p0Var;
        p0 p0Var2;
        i1 i1Var;
        p0 p0Var3;
        l0 l0Var = this.a;
        l0Var.getClass();
        Process.setThreadPriority(10);
        while (l0Var.b) {
            l lVar = null;
            try {
                t0Var = (t0) l0Var.a.take();
            } catch (InterruptedException unused) {
                if (!l0Var.b) {
                    Thread.currentThread().interrupt();
                }
                t0Var = null;
            }
            if (t0Var != null && !t0Var.a) {
                i1 i1Var2 = i1.RUNNING;
                t0Var.f = i1Var2;
                if (i1Var2 == i1.QUEUED_FOR_RETRY && (p0Var3 = t0Var.d) != null) {
                    p0Var3.a("sdkRequestEndedButWillBeRetried");
                }
                if (t0Var.o) {
                    Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.l) IAConfigManager.Q.N.a(com.fyber.inneractive.sdk.config.global.features.l.class)).c("should_manage_request_watchdog");
                    if (boolC != null ? boolC.booleanValue() : true) {
                    }
                } else {
                    boolean z = t0Var.v();
                    IAlog.a("%s : NetworkExecutorImpl : should enabled watchdog : %s", IAlog.a(l0Var), Boolean.valueOf(z));
                    if (z) {
                        j1 j1Var = l0Var.f;
                        Thread threadCurrentThread = Thread.currentThread();
                        j1Var.getClass();
                        IAlog.a("%s : NetworkRequestWatchdog : register request: %s", IAlog.a(j1Var), t0Var.g);
                        int iS = t0Var.s();
                        l1 l1VarP = t0Var.p();
                        n1 n1Var = new n1(t0Var, threadCurrentThread, l1VarP.a + l1VarP.b + iS);
                        j1Var.a.putIfAbsent(t0Var.g, n1Var);
                        com.fyber.inneractive.sdk.util.r.b.postDelayed(n1Var.d, n1Var.c);
                    }
                    try {
                    } catch (Exception e) {
                        IAlog.a("failed fetching cache data for url: %s msg: %s", t0Var.r(), e.getMessage());
                        if (!t0Var.a) {
                            t0Var.a(null, e, true, null);
                        }
                    }
                    a aVarI = (t0Var.a || t0Var.h() == null) ? null : t0Var.i();
                    if (aVarI != null && aVarI.b != null && !t0Var.a) {
                        t0Var.a(aVarI.b, null, true, null);
                    }
                    try {
                        lVarA = l0Var.a(t0Var, aVarI);
                        try {
                            o0VarA = l0Var.a(t0Var, lVarA);
                            try {
                                l0.a(lVarA, o0VarA, t0Var);
                                l0.b(lVarA, o0VarA, t0Var);
                                try {
                                    t0Var.e();
                                } catch (Exception unused2) {
                                }
                                i1Var = i1.DONE;
                                t0Var.f = i1Var;
                            } catch (t1 unused3) {
                                lVar = lVarA;
                                l0.b(lVar, o0VarA, t0Var);
                                try {
                                    t0Var.e();
                                } catch (Exception unused4) {
                                }
                                i1 i1Var3 = i1.DONE;
                                t0Var.f = i1Var3;
                                if (i1Var3 == i1.QUEUED_FOR_RETRY && (p0Var2 = t0Var.d) != null) {
                                }
                                l0Var.b(t0Var);
                            } catch (Exception e2) {
                                e = e2;
                                if (!t0Var.a) {
                                    t0Var.a(null, e, false, l0.a(lVarA));
                                }
                                l0.b(lVarA, o0VarA, t0Var);
                                try {
                                    t0Var.e();
                                } catch (Exception unused5) {
                                }
                                i1 i1Var4 = i1.DONE;
                                t0Var.f = i1Var4;
                                if (i1Var4 == i1.QUEUED_FOR_RETRY && (p0Var2 = t0Var.d) != null) {
                                }
                                l0Var.b(t0Var);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    if (!t0Var.a) {
                                        t0Var.a(null, new Exception(th), false, l0.a(lVarA));
                                    }
                                    l0.b(lVarA, o0VarA, t0Var);
                                    try {
                                        t0Var.e();
                                    } catch (Exception unused6) {
                                    }
                                    i1 i1Var5 = i1.DONE;
                                    t0Var.f = i1Var5;
                                    if (i1Var5 == i1.QUEUED_FOR_RETRY && (p0Var2 = t0Var.d) != null) {
                                    }
                                    l0Var.b(t0Var);
                                } catch (Throwable th2) {
                                    l0.b(lVarA, o0VarA, t0Var);
                                    try {
                                        t0Var.e();
                                    } catch (Exception unused7) {
                                    }
                                    i1 i1Var6 = i1.DONE;
                                    t0Var.f = i1Var6;
                                    if (i1Var6 == i1.QUEUED_FOR_RETRY && (p0Var = t0Var.d) != null) {
                                        p0Var.a("sdkRequestEndedButWillBeRetried");
                                    }
                                    l0Var.b(t0Var);
                                    throw th2;
                                }
                            }
                        } catch (t1 unused8) {
                            o0VarA = null;
                        } catch (Exception e3) {
                            e = e3;
                            o0VarA = null;
                        } catch (Throwable th3) {
                            th = th3;
                            o0VarA = null;
                        }
                    } catch (t1 unused9) {
                        o0VarA = null;
                    } catch (Exception e4) {
                        e = e4;
                        lVarA = null;
                        o0VarA = null;
                    } catch (Throwable th4) {
                        th = th4;
                        lVarA = null;
                        o0VarA = null;
                    }
                    if (i1Var == i1.QUEUED_FOR_RETRY && (p0Var2 = t0Var.d) != null) {
                        p0Var2.a("sdkRequestEndedButWillBeRetried");
                    }
                    l0Var.b(t0Var);
                }
            }
        }
    }
}
