package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j13 extends jj3 {
    public final Context f;
    public final Map g;

    public j13(zs zsVar, re4 re4Var, Map map, Context context, ts3 ts3Var) {
        super("MK5HB0RzJr0QfmWzjZukeoRT6jTHxeECoyJyQ7EtPglrcuX6klE2FaowKKUZ16Uv", "iUEJvxPqNpsH5KEgFbTXuwnVvg/2CWGGR6SvekIk2ms=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_RECENT_FOREGROUND_TIME_SIGNALS_TASK));
        this.f = context;
        this.g = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ads_mobile_sdk.jj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Method method, zs zsVar) {
        fh fhVar;
        Long lValueOf;
        Long l = -1L;
        try {
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException unused2) {
        }
        if (Build.VERSION.SDK_INT < 30) {
            ListenableFuture listenableFuture = (ListenableFuture) this.g.get("gs");
            if (listenableFuture != null && listenableFuture.isDone() && (fhVar = (fh) listenableFuture.get()) != null) {
                lValueOf = Long.valueOf(fhVar.z());
            }
            synchronized (zsVar) {
                zsVar.l0(l.longValue());
            }
            return;
        }
        lValueOf = (Long) Preconditions.r((Long) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.f));
        l = lValueOf;
        synchronized (zsVar) {
        }
    }
}
