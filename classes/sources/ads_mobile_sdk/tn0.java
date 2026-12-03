package ads_mobile_sdk;

import android.content.Context;
import com.google.common.base.Strings;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tn0 implements defpackage.x24 {
    public final Context a;
    public final hl3 b;
    public final ts3 c;
    public final String d;
    public final long e;
    public final long f;

    public tn0(Context context, na naVar, hl3 hl3Var, ts3 ts3Var) {
        this.a = context;
        this.d = naVar.M();
        this.e = naVar.K();
        this.f = naVar.O();
        this.b = hl3Var;
        this.c = ts3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(HashMap map) throws Throwable {
        String strW;
        String strW2;
        String strA;
        Long lValueOf;
        ListenableFuture listenableFuture;
        String str;
        String str2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        map.put("v", this.d);
        map.put("t", new Throwable());
        long jV = -1;
        try {
            listenableFuture = (ListenableFuture) map.get("gs");
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            strW = "E";
            strW2 = null;
            strA = null;
            lValueOf = null;
        } catch (TimeoutException unused3) {
            strW = "E";
            strW2 = null;
            strA = null;
            lValueOf = null;
        }
        if (listenableFuture != null) {
            try {
                qr3 qr3VarA = this.c.a(lq0.EVENT_ID_DG_ENGINE_COMPOSE_GASS_SIGNAL_STATE);
                try {
                    qr3VarA.b();
                    fh fhVar = (fh) listenableFuture.get(this.e, timeUnit);
                    if (fhVar != null) {
                        if (fhVar.C()) {
                            xh xhVarY = fhVar.y();
                            if (xhVarY.y()) {
                                byte[] bArrI = xhVarY.v().i();
                                try {
                                    strA = xhVarY.v().a(StandardCharsets.ISO_8859_1);
                                    str = bArrI;
                                } catch (Throwable th) {
                                    th = th;
                                    str2 = bArrI;
                                    throw th;
                                }
                            } else {
                                str = null;
                                strA = null;
                            }
                            try {
                                lValueOf = xhVarY.A() ? Long.valueOf(xhVarY.x()) : null;
                                try {
                                    strW2 = xhVarY.z() ? xhVarY.w() : null;
                                    str = str;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str2 = str;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = str;
                            }
                        } else {
                            strW2 = null;
                            strA = null;
                            lValueOf = null;
                        }
                        try {
                            strW = (fhVar.w().length() <= 1 || fhVar.w().equals("0000000000000000000000000000000000000000000000000000000000000000")) ? "E" : fhVar.w();
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                        try {
                            if (fhVar.A()) {
                                jV = fhVar.v();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            throw th;
                        }
                    } else {
                        strW = "E";
                        strW2 = null;
                        strA = null;
                        lValueOf = null;
                    }
                    qr3VarA.a();
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.c.b(lq0.EVENT_ID_DG_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT);
            }
        } else {
            strW = "E";
            strW2 = null;
            strA = null;
            lValueOf = null;
        }
        if (strW.equals("E")) {
            try {
                try {
                    ListenableFuture listenableFuture2 = (ListenableFuture) map.get("ai");
                    if (listenableFuture2 != null) {
                        qr3 qr3VarA2 = this.c.a(lq0.EVENT_ID_DG_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_STATE);
                        try {
                            qr3VarA2.b();
                            String str3 = (String) listenableFuture2.get(this.f, timeUnit);
                            if (!Strings.b(str3)) {
                                strW = str3;
                            }
                            qr3VarA2.a();
                        } finally {
                            qr3VarA2.a();
                        }
                    }
                } catch (ClassCastException | ExecutionException unused7) {
                }
            } catch (InterruptedException unused8) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused9) {
                this.c.b(lq0.EVENT_ID_DG_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_TIMEOUT);
            }
        }
        map.put("int", strW);
        if (str != null) {
            map.put("attb", str);
        }
        if (strA != null) {
            map.put("att", strA);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strW2 != null) {
            map.put("attkid", strW2);
        }
        map.put("gv", Long.valueOf(jV));
    }
}
