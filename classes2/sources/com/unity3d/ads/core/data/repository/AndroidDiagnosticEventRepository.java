package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.services.core.log.DeviceLog;
import defpackage.bn0;
import defpackage.bo;
import defpackage.bw;
import defpackage.dq2;
import defpackage.fk2;
import defpackage.h20;
import defpackage.hk2;
import defpackage.i20;
import defpackage.j03;
import defpackage.kg1;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.m20;
import defpackage.mg1;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.tv;
import defpackage.x82;
import defpackage.xz0;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidDiagnosticEventRepository implements DiagnosticEventRepository {
    private final kg1 _diagnosticEvents;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEvents;
    private final mg1 batch;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEvents;
    private final mg1 configured;
    private final o20 coroutineScope;
    private final fk2 diagnosticEvents;
    private final mg1 enabled;
    private final CoroutineTimer flushTimer;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private int maxBatchSize;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2", f = "AndroidDiagnosticEventRepository.kt", l = {71}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ List<DiagnosticEventRequestOuterClass.DiagnosticEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, r10 r10Var) {
            super(2, r10Var);
            this.$events = list;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidDiagnosticEventRepository.this.new AnonymousClass2(this.$events, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                kg1 kg1Var = AndroidDiagnosticEventRepository.this._diagnosticEvents;
                List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list = this.$events;
                this.label = 1;
                if (kg1Var.emit(list, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    public AndroidDiagnosticEventRepository(CoroutineTimer coroutineTimer, GetDiagnosticEventRequest getDiagnosticEventRequest, h20 h20Var) {
        coroutineTimer.getClass();
        getDiagnosticEventRequest.getClass();
        h20Var.getClass();
        this.flushTimer = coroutineTimer;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.coroutineScope = p20.h(p20.h(p20.a(h20Var), new m20("DiagnosticEventRepository")), new AndroidDiagnosticEventRepository$special$$inlined$CoroutineExceptionHandler$1(i20.Ro));
        this.batch = dq2.a(tv.l());
        this.maxBatchSize = Integer.MAX_VALUE;
        this.allowedEvents = Collections.synchronizedSet(new LinkedHashSet());
        this.blockedEvents = Collections.synchronizedSet(new LinkedHashSet());
        Boolean bool = Boolean.FALSE;
        this.enabled = dq2.a(bool);
        this.configured = dq2.a(bool);
        kg1 kg1VarB = hk2.b(100, 0, null, 6, null);
        this._diagnosticEvents = kg1VarB;
        this.diagnosticEvents = rh0.a(kg1VarB);
    }

    public static String a(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, List list) {
        return "Unity Ads Sending diagnostic batch enabled: " + ((Boolean) androidDiagnosticEventRepository.enabled.getValue()).booleanValue() + " size: " + list.size() + " :: " + list;
    }

    public static j03 b(AndroidDiagnosticEventRepository androidDiagnosticEventRepository) {
        androidDiagnosticEventRepository.flush();
        return j03.a;
    }

    public static boolean c(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        diagnosticEvent.getClass();
        return androidDiagnosticEventRepository.allowedEvents.isEmpty() || androidDiagnosticEventRepository.allowedEvents.contains(diagnosticEvent.getEventType());
    }

    public static DiagnosticEventRequestOuterClass.DiagnosticEvent d(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        return diagnosticEvent == null ? androidDiagnosticEventRepository.getDiagnosticEventRequest.invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM, "null_diagnostic_event", null, null, null, null, null, null, null, null, (1024 & 1024) != 0 ? null : null) : diagnosticEvent;
    }

    public static boolean e(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        diagnosticEvent.getClass();
        return !androidDiagnosticEventRepository.blockedEvents.contains(diagnosticEvent.getEventType());
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void addDiagnosticEvent(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        Object value;
        Object value2;
        diagnosticEvent.getClass();
        if (!((Boolean) this.configured.getValue()).booleanValue()) {
            mg1 mg1Var = this.batch;
            do {
                value2 = mg1Var.getValue();
            } while (!mg1Var.a(value2, bw.j0((List) value2, diagnosticEvent)));
        } else if (((Boolean) this.enabled.getValue()).booleanValue()) {
            mg1 mg1Var2 = this.batch;
            do {
                value = mg1Var2.getValue();
            } while (!mg1Var2.a(value, bw.j0((List) value, diagnosticEvent)));
            if (((List) this.batch.getValue()).size() >= this.maxBatchSize) {
                flush();
            }
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void clear() {
        Object value;
        mg1 mg1Var = this.batch;
        do {
            value = mg1Var.getValue();
        } while (!mg1Var.a(value, tv.l()));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void configure(NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEventsConfiguration) {
        diagnosticEventsConfiguration.getClass();
        this.configured.setValue(Boolean.TRUE);
        this.enabled.setValue(Boolean.valueOf(diagnosticEventsConfiguration.getEnabled()));
        if (!((Boolean) this.enabled.getValue()).booleanValue()) {
            clear();
            return;
        }
        this.maxBatchSize = diagnosticEventsConfiguration.getMaxBatchSize();
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set = this.allowedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEventsList = diagnosticEventsConfiguration.getAllowedEventsList();
        allowedEventsList.getClass();
        set.addAll(allowedEventsList);
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set2 = this.blockedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEventsList = diagnosticEventsConfiguration.getBlockedEventsList();
        blockedEventsList.getClass();
        set2.addAll(blockedEventsList);
        this.flushTimer.start(0L, diagnosticEventsConfiguration.getMaxBatchIntervalMs(), new lm0() { // from class: u7
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidDiagnosticEventRepository.b(this.a);
            }
        });
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void flush() {
        Object value;
        if (((Boolean) this.enabled.getValue()).booleanValue()) {
            mg1 mg1Var = this.batch;
            do {
                value = mg1Var.getValue();
            } while (!mg1Var.a(value, tv.l()));
            final List listT = x82.t(x82.k(x82.k(x82.o(bw.M((Iterable) value), new nm0() { // from class: v7
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return AndroidDiagnosticEventRepository.d(this.a, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj);
                }
            }), new nm0() { // from class: w7
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AndroidDiagnosticEventRepository.c(this.a, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                }
            }), new nm0() { // from class: x7
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AndroidDiagnosticEventRepository.e(this.a, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                }
            }));
            if (listT.isEmpty()) {
                return;
            }
            DeviceLog.debug((Callable<String>) new Callable() { // from class: y7
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return AndroidDiagnosticEventRepository.a(this.a, listT);
                }
            });
            bo.d(this.coroutineScope, null, null, new AnonymousClass2(listT, null), 3, null);
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public fk2 getDiagnosticEvents() {
        return this.diagnosticEvents;
    }
}
