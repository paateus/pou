package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multiset;
import com.google.common.collect.SetMultimap;
import com.google.common.util.concurrent.ListenerCallQueue;
import com.google.common.util.concurrent.Monitor;
import com.google.common.util.concurrent.Service;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class ServiceManager implements ServiceManagerBridge {
    public static final Logger b = Logger.getLogger(ServiceManager.class.getName());
    public static final ListenerCallQueue.Event c = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.1
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Listener listener) {
            listener.b();
        }

        public String toString() {
            return "healthy()";
        }
    };
    public static final ListenerCallQueue.Event d = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.2
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Listener listener) {
            listener.c();
        }

        public String toString() {
            return "stopped()";
        }
    };
    public final ImmutableList a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class EmptyServiceManagerWarning extends Throwable {
        private EmptyServiceManagerWarning() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NoOpService extends AbstractService {
        private NoOpService() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ServiceListener extends Service.Listener {
        public final Service a;
        public final WeakReference b;

        @Override // com.google.common.util.concurrent.Service.Listener
        public void a(Service.State state, Throwable th) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                if (!(this.a instanceof NoOpService)) {
                    ServiceManager.b.log(Level.SEVERE, "Service " + this.a + " has failed in the " + state + " state.", th);
                }
                serviceManagerState.e(this.a, state, Service.State.FAILED);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void b() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.e(this.a, Service.State.STARTING, Service.State.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void c() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.e(this.a, Service.State.NEW, Service.State.STARTING);
                if (this.a instanceof NoOpService) {
                    return;
                }
                ServiceManager.b.log(Level.FINE, "Starting {0}.", this.a);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void d(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.e(this.a, state, Service.State.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void e(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                if (!(this.a instanceof NoOpService)) {
                    ServiceManager.b.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.a, state});
                }
                serviceManagerState.e(this.a, state, Service.State.TERMINATED);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ServiceManagerState {
        public final Monitor a;
        public final SetMultimap b;
        public final Multiset c;
        public final Map d;
        public boolean e;
        public boolean f;
        public final int g;
        public final ListenerCallQueue h;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.util.concurrent.ServiceManager$ServiceManagerState$1, reason: invalid class name */
        class AnonymousClass1 implements Function<Map.Entry<Service, Long>, Long> {
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long apply(Map.Entry entry) {
                return (Long) entry.getValue();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public final class AwaitHealthGuard extends Monitor.Guard {
            public final /* synthetic */ ServiceManagerState e;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            public boolean a() {
                int iJ0 = this.e.c.j0(Service.State.RUNNING);
                ServiceManagerState serviceManagerState = this.e;
                return iJ0 == serviceManagerState.g || serviceManagerState.c.contains(Service.State.STOPPING) || this.e.c.contains(Service.State.TERMINATED) || this.e.c.contains(Service.State.FAILED);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public final class StoppedGuard extends Monitor.Guard {
            public final /* synthetic */ ServiceManagerState e;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            public boolean a() {
                return this.e.c.j0(Service.State.TERMINATED) + this.e.c.j0(Service.State.FAILED) == this.e.g;
            }
        }

        public void a() {
            Preconditions.y(!this.a.c(), "It is incorrect to execute listeners with the monitor held.");
            this.h.b();
        }

        public void b(final Service service) {
            this.h.c(new ListenerCallQueue.Event<Listener>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.2
                @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public void a(Listener listener) {
                    listener.a(service);
                }

                public String toString() {
                    return "failed({service=" + service + "})";
                }
            });
        }

        public void c() {
            this.h.c(ServiceManager.c);
        }

        public void d() {
            this.h.c(ServiceManager.d);
        }

        public void e(Service service, Service.State state, Service.State state2) {
            Preconditions.r(service);
            Preconditions.d(state != state2);
            this.a.b();
            try {
                this.f = true;
                if (this.e) {
                    Preconditions.D(this.b.remove(state, service), "Service %s not at the expected location in the state map %s", service, state);
                    Preconditions.D(this.b.put(state2, service), "Service %s in the state map unexpectedly at %s", service, state2);
                    Stopwatch stopwatchC = (Stopwatch) this.d.get(service);
                    if (stopwatchC == null) {
                        stopwatchC = Stopwatch.c();
                        this.d.put(service, stopwatchC);
                    }
                    Service.State state3 = Service.State.RUNNING;
                    if (state2.compareTo(state3) >= 0 && stopwatchC.g()) {
                        stopwatchC.i();
                        if (!(service instanceof NoOpService)) {
                            ServiceManager.b.log(Level.FINE, "Started {0} in {1}.", new Object[]{service, stopwatchC});
                        }
                    }
                    Service.State state4 = Service.State.FAILED;
                    if (state2 == state4) {
                        b(service);
                    }
                    if (this.c.j0(state3) == this.g) {
                        c();
                    } else if (this.c.j0(Service.State.TERMINATED) + this.c.j0(state4) == this.g) {
                        d();
                    }
                }
                this.a.e();
                a();
            } catch (Throwable th) {
                this.a.e();
                a();
                throw th;
            }
        }
    }

    public String toString() {
        return MoreObjects.b(ServiceManager.class).d("services", Collections2.d(this.a, Predicates.j(Predicates.h(NoOpService.class)))).toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Listener {
        public void b() {
        }

        public void c() {
        }

        public void a(Service service) {
        }
    }
}
