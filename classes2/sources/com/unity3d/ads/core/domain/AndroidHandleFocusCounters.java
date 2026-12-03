package com.unity3d.ads.core.domain;

import android.app.Activity;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.FocusState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import defpackage.at2;
import defpackage.bn0;
import defpackage.d50;
import defpackage.dq2;
import defpackage.g12;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s80;
import defpackage.vz0;
import defpackage.xw;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zv2;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHandleFocusCounters {
    private final i20 coroutineExceptionHandler;
    private final h20 defaultDispatcher;
    private final FocusRepository focusRepository;
    private final ConcurrentHashMap<String, xw> focusTimesPerActivity;
    private final AndroidGetIsAdActivity isAdActivity;
    private volatile String latestKnownActivityResumed;
    private final Logger logger;
    private final mg1 previousFocusState;
    private final SessionRepository sessionRepository;
    private final zv2 timeSource;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1", f = "AndroidHandleFocusCounters.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = AndroidHandleFocusCounters.this.new AnonymousClass1(r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(FocusState focusState, r10 r10Var) {
            return ((AnonymousClass1) create(focusState, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strA;
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            FocusState focusState = (FocusState) this.L$0;
            AndroidHandleFocusCounters.this.onFocusStateChange(focusState);
            Activity activity = focusState.getActivity().get();
            if (activity == null || (strA = g12.b(activity.getClass()).a()) == null) {
                strA = "unknown_activity_name";
            }
            if (!AndroidHandleFocusCounters.this.isAdActivity.invoke(strA)) {
                return j03.a;
            }
            AndroidHandleFocusCounters.this.sessionRepository.incrementGlobalAdsFocusChangeCount();
            if (focusState instanceof FocusState.Focused) {
                AndroidHandleFocusCounters.this.onResume(strA);
            } else {
                if (!(focusState instanceof FocusState.Unfocused)) {
                    iq3.a();
                    return null;
                }
                AndroidHandleFocusCounters.this.onPause(strA);
            }
            return j03.a;
        }
    }

    public AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity androidGetIsAdActivity, h20 h20Var, Logger logger, zv2 zv2Var) {
        sessionRepository.getClass();
        focusRepository.getClass();
        androidGetIsAdActivity.getClass();
        h20Var.getClass();
        logger.getClass();
        zv2Var.getClass();
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.isAdActivity = androidGetIsAdActivity;
        this.defaultDispatcher = h20Var;
        this.logger = logger;
        this.timeSource = zv2Var;
        this.focusTimesPerActivity = new ConcurrentHashMap<>();
        this.previousFocusState = dq2.a(null);
        this.coroutineExceptionHandler = new AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1(i20.Ro, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFocusStateChange(FocusState focusState) {
        Object value;
        FocusState focusState2;
        mg1 mg1Var = this.previousFocusState;
        do {
            value = mg1Var.getValue();
            focusState2 = (FocusState) value;
        } while (!mg1Var.a(value, focusState));
        if (focusState2 == null || focusState.getClass() == focusState2.getClass()) {
            return;
        }
        this.sessionRepository.incrementFocusChangeCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPause(String str) {
        String str2 = this.latestKnownActivityResumed;
        if (str2 == null || vz0.a(str2, str)) {
            xw xwVarRemove = this.focusTimesPerActivity.remove(str);
            if (xwVarRemove == null) {
                xwVarRemove = this.timeSource.a();
            }
            this.sessionRepository.addTimeToGlobalAdsFocusTime((int) s80.y(xwVarRemove.d()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onResume(String str) {
        this.latestKnownActivityResumed = str;
        this.focusTimesPerActivity.put(str, this.timeSource.a());
    }

    public final String getLatestKnownActivityResumed() {
        return this.latestKnownActivityResumed;
    }

    public final void invoke() {
        rh0.x(rh0.C(this.focusRepository.getFocusState(), new AnonymousClass1(null)), p20.a(at2.b(null, 1, null).plus(this.defaultDispatcher).plus(this.coroutineExceptionHandler)));
    }

    public final void setLatestKnownActivityResumed(String str) {
        this.latestKnownActivityResumed = str;
    }

    public static /* synthetic */ void getLatestKnownActivityResumed$annotations() {
    }

    public /* synthetic */ AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity androidGetIsAdActivity, h20 h20Var, Logger logger, zv2 zv2Var, int i, d50 d50Var) {
        this(sessionRepository, focusRepository, androidGetIsAdActivity, h20Var, logger, (i & 32) != 0 ? yv2.a : zv2Var);
    }
}
