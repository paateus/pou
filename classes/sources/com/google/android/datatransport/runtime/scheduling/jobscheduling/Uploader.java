package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class Uploader {
    public final Context a;
    public final BackendRegistry b;
    public final EventStore c;
    public final WorkScheduler d;
    public final Executor e;
    public final SynchronizationGuard f;
    public final Clock g;
    public final Clock h;
    public final ClientHealthMetricsStore i;

    public Uploader(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        this.a = context;
        this.b = backendRegistry;
        this.c = eventStore;
        this.d = workScheduler;
        this.e = executor;
        this.f = synchronizationGuard;
        this.g = clock;
        this.h = clock2;
        this.i = clientHealthMetricsStore;
    }

    public static /* synthetic */ Object b(Uploader uploader, Iterable iterable, TransportContext transportContext, long j) {
        uploader.c.G0(iterable);
        uploader.c.J(transportContext, uploader.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object c(Uploader uploader) {
        uploader.i.a();
        return null;
    }

    public static /* synthetic */ Object e(Uploader uploader, Iterable iterable) {
        uploader.c.v(iterable);
        return null;
    }

    public static /* synthetic */ Object f(Uploader uploader, TransportContext transportContext, int i) {
        uploader.d.a(transportContext, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(Uploader uploader, TransportContext transportContext, long j) {
        uploader.c.J(transportContext, uploader.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object h(Uploader uploader, Map map) {
        uploader.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            uploader.i.d(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final Uploader uploader, final TransportContext transportContext, final int i, Runnable runnable) {
        uploader.getClass();
        try {
            try {
                SynchronizationGuard synchronizationGuard = uploader.f;
                final EventStore eventStore = uploader.c;
                Objects.requireNonNull(eventStore);
                synchronizationGuard.b(new SynchronizationGuard.CriticalSection() { // from class: n13
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object k() {
                        return Integer.valueOf(eventStore.r());
                    }
                });
                if (uploader.k()) {
                    uploader.l(transportContext, i);
                } else {
                    uploader.f.b(new SynchronizationGuard.CriticalSection() { // from class: o13
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object k() {
                            return Uploader.f(this.a, transportContext, i);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                uploader.d.a(transportContext, i + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public EventInternal j(TransportBackend transportBackend) {
        SynchronizationGuard synchronizationGuard = this.f;
        final ClientHealthMetricsStore clientHealthMetricsStore = this.i;
        Objects.requireNonNull(clientHealthMetricsStore);
        return transportBackend.b(EventInternal.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new EncodedPayload(Encoding.b("proto"), ((ClientMetrics) synchronizationGuard.b(new SynchronizationGuard.CriticalSection() { // from class: m13
            @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
            public final Object k() {
                return clientHealthMetricsStore.c();
            }
        })).f())).d());
    }

    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public BackendResponse l(final TransportContext transportContext, int i) {
        BackendResponse backendResponseA;
        TransportBackend transportBackend = this.b.get(transportContext.b());
        BackendResponse backendResponseE = BackendResponse.e(0L);
        final long j = 0;
        while (true) {
            boolean zBooleanValue = ((Boolean) this.f.b(new SynchronizationGuard.CriticalSection() { // from class: p13
                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object k() {
                    return Boolean.valueOf(this.a.c.D0(transportContext));
                }
            })).booleanValue();
            SynchronizationGuard synchronizationGuard = this.f;
            if (!zBooleanValue) {
                final Uploader uploader = this;
                final TransportContext transportContext2 = transportContext;
                synchronizationGuard.b(new SynchronizationGuard.CriticalSection() { // from class: v13
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object k() {
                        return Uploader.g(this.a, transportContext2, j);
                    }
                });
                return backendResponseE;
            }
            final Iterable iterable = (Iterable) synchronizationGuard.b(new SynchronizationGuard.CriticalSection() { // from class: q13
                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object k() {
                    return this.a.c.F(transportContext);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseE;
            }
            if (transportBackend == null) {
                Logging.b("Uploader", "Unknown backend for %s, deleting event batch for it...", transportContext);
                backendResponseA = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PersistedEvent) it.next()).b());
                }
                if (transportContext.e()) {
                    arrayList.add(this.j(transportBackend));
                }
                backendResponseA = transportBackend.a(BackendRequest.a().b(arrayList).c(transportContext.c()).a());
            }
            backendResponseE = backendResponseA;
            BackendResponse.Status statusC = backendResponseE.c();
            BackendResponse.Status status = BackendResponse.Status.TRANSIENT_ERROR;
            SynchronizationGuard synchronizationGuard2 = this.f;
            if (statusC == status) {
                final Uploader uploader2 = this;
                final TransportContext transportContext3 = transportContext;
                synchronizationGuard2.b(new SynchronizationGuard.CriticalSection() { // from class: r13
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object k() {
                        return Uploader.b(this.a, iterable, transportContext3, j);
                    }
                });
                uploader2.d.b(transportContext3, i + 1, true);
                return backendResponseE;
            }
            final Uploader uploader3 = this;
            TransportContext transportContext4 = transportContext;
            synchronizationGuard2.b(new SynchronizationGuard.CriticalSection() { // from class: s13
                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object k() {
                    return Uploader.e(this.a, iterable);
                }
            });
            if (backendResponseE.c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j, backendResponseE.b());
                if (transportContext4.e()) {
                    uploader3.f.b(new SynchronizationGuard.CriticalSection() { // from class: t13
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object k() {
                            return Uploader.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (backendResponseE.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((PersistedEvent) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                uploader3.f.b(new SynchronizationGuard.CriticalSection() { // from class: u13
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object k() {
                        return Uploader.h(this.a, map);
                    }
                });
            }
            this = uploader3;
            transportContext = transportContext4;
        }
    }

    public void m(final TransportContext transportContext, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: l13
            @Override // java.lang.Runnable
            public final void run() {
                Uploader.i(this.a, transportContext, i, runnable);
            }
        });
    }
}
