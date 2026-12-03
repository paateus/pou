package defpackage;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzkw;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rh4 {
    public boolean a;
    public Transport b;

    public rh4(Context context) {
        try {
            TransportRuntime.f(context);
            this.b = TransportRuntime.c().g(CCTDestination.g).a("PLAY_BILLING_LIBRARY", zzkw.class, Encoding.b("proto"), new Transformer() { // from class: com.android.billingclient.api.zzds
                @Override // com.google.android.datatransport.Transformer
                public final Object apply(Object obj) {
                    return ((zzkw) obj).a();
                }
            });
        } catch (Throwable unused) {
            this.a = true;
        }
    }

    public final void a(zzkw zzkwVar) {
        if (this.a) {
            zzc.n("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.b.a(Event.d(zzkwVar));
        } catch (Throwable unused) {
            zzc.n("BillingLogger", "logging failed.");
        }
    }
}
