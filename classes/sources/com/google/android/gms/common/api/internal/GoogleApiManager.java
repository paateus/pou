package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.hj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class GoogleApiManager implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status q = new Status(4, "The user must be signed in to make this API call.");
    public static final Object r = new Object();
    public static GoogleApiManager s;
    public TelemetryData c;
    public TelemetryLoggingClient d;
    public final Context e;
    public final GoogleApiAvailability f;
    public final com.google.android.gms.common.internal.zal g;
    public final Handler n;
    public volatile boolean o;
    public long a = 10000;
    public boolean b = false;
    public final AtomicInteger h = new AtomicInteger(1);
    public final AtomicInteger i = new AtomicInteger(0);
    public final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    public zaae k = null;
    public final Set l = new hj();
    public final Set m = new hj();

    public GoogleApiManager(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.o = true;
        this.e = context;
        com.google.android.gms.internal.base.zau zauVar = new com.google.android.gms.internal.base.zau(looper, this);
        this.n = zauVar;
        this.f = googleApiAvailability;
        this.g = new com.google.android.gms.common.internal.zal(googleApiAvailability);
        if (DeviceProperties.a(context)) {
            this.o = false;
        }
        zauVar.sendMessage(zauVar.obtainMessage(6));
    }

    public static Status f(ApiKey apiKey, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + apiKey.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    public static GoogleApiManager t(Context context) {
        GoogleApiManager googleApiManager;
        synchronized (r) {
            try {
                if (s == null) {
                    s = new GoogleApiManager(context.getApplicationContext(), GmsClientSupervisor.c().getLooper(), GoogleApiAvailability.p());
                }
                googleApiManager = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return googleApiManager;
    }

    public final void B(GoogleApi googleApi, int i, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        this.n.sendMessage(this.n.obtainMessage(4, new zach(new zae(i, apiMethodImpl), this.i.get(), googleApi)));
    }

    public final void C(GoogleApi googleApi, int i, TaskApiCall taskApiCall, TaskCompletionSource taskCompletionSource, StatusExceptionMapper statusExceptionMapper) {
        j(taskCompletionSource, taskApiCall.d(), googleApi);
        this.n.sendMessage(this.n.obtainMessage(4, new zach(new zag(i, taskApiCall, taskCompletionSource, statusExceptionMapper), this.i.get(), googleApi)));
    }

    public final void D(MethodInvocation methodInvocation, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new zace(methodInvocation, i, j, i2)));
    }

    public final void E(ConnectionResult connectionResult, int i) {
        if (e(connectionResult, i)) {
            return;
        }
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void F() {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void G(GoogleApi googleApi) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, googleApi));
    }

    public final void a(zaae zaaeVar) {
        synchronized (r) {
            try {
                if (this.k != zaaeVar) {
                    this.k = zaaeVar;
                    this.l.clear();
                }
                this.l.addAll(zaaeVar.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(zaae zaaeVar) {
        synchronized (r) {
            try {
                if (this.k == zaaeVar) {
                    this.k = null;
                    this.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
        if (rootTelemetryConfigurationA != null && !rootTelemetryConfigurationA.h()) {
            return false;
        }
        int iA = this.g.a(this.e, 203400000);
        return iA == -1 || iA == 0;
    }

    public final boolean e(ConnectionResult connectionResult, int i) throws Resources.NotFoundException {
        return this.f.z(this.e, connectionResult, i);
    }

    public final zabq g(GoogleApi googleApi) {
        Map map = this.j;
        ApiKey apiKeyK = googleApi.k();
        zabq zabqVar = (zabq) map.get(apiKeyK);
        if (zabqVar == null) {
            zabqVar = new zabq(this, googleApi);
            this.j.put(apiKeyK, zabqVar);
        }
        if (zabqVar.a()) {
            this.m.add(apiKeyK);
        }
        zabqVar.C();
        return zabqVar;
    }

    public final TelemetryLoggingClient h() {
        if (this.d == null) {
            this.d = TelemetryLogging.a(this.e);
        }
        return this.d;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        zabq zabqVar = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.n.removeMessages(12);
                for (ApiKey apiKey : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, apiKey), this.a);
                }
                return true;
            case 2:
                zal zalVar = (zal) message.obj;
                Iterator it = zalVar.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ApiKey apiKey2 = (ApiKey) it.next();
                        zabq zabqVar2 = (zabq) this.j.get(apiKey2);
                        if (zabqVar2 == null) {
                            zalVar.b(apiKey2, new ConnectionResult(13), null);
                        } else if (zabqVar2.N()) {
                            zalVar.b(apiKey2, ConnectionResult.k, zabqVar2.t().getEndpointPackageName());
                        } else {
                            ConnectionResult connectionResultR = zabqVar2.r();
                            if (connectionResultR != null) {
                                zalVar.b(apiKey2, connectionResultR, null);
                            } else {
                                zabqVar2.H(zalVar);
                                zabqVar2.C();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (zabq zabqVar3 : this.j.values()) {
                    zabqVar3.B();
                    zabqVar3.C();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zach zachVar = (zach) message.obj;
                zabq zabqVarG = (zabq) this.j.get(zachVar.c.k());
                if (zabqVarG == null) {
                    zabqVarG = g(zachVar.c);
                }
                if (!zabqVarG.a() || this.i.get() == zachVar.b) {
                    zabqVarG.D(zachVar.a);
                } else {
                    zachVar.a.a(p);
                    zabqVarG.J();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it2 = this.j.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zabq zabqVar4 = (zabq) it2.next();
                        if (zabqVar4.p() == i2) {
                            zabqVar = zabqVar4;
                        }
                    }
                }
                if (zabqVar == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.g() == 13) {
                    zabqVar.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.f(connectionResult.g()) + ": " + connectionResult.h()));
                } else {
                    zabqVar.e(f(zabqVar.c, connectionResult));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    BackgroundDetector.c((Application) this.e.getApplicationContext());
                    BackgroundDetector.b().a(new zabl(this));
                    if (!BackgroundDetector.b().e(true)) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                g((GoogleApi) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((zabq) this.j.get(message.obj)).I();
                }
                return true;
            case 10:
                Iterator it3 = this.m.iterator();
                while (it3.hasNext()) {
                    zabq zabqVar5 = (zabq) this.j.remove((ApiKey) it3.next());
                    if (zabqVar5 != null) {
                        zabqVar5.J();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((zabq) this.j.get(message.obj)).K();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((zabq) this.j.get(message.obj)).b();
                }
                return true;
            case 14:
                zaaf zaafVar = (zaaf) message.obj;
                ApiKey apiKeyA = zaafVar.a();
                if (this.j.containsKey(apiKeyA)) {
                    zaafVar.b().c(Boolean.valueOf(((zabq) this.j.get(apiKeyA)).o(false)));
                } else {
                    zaafVar.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                zabs zabsVar = (zabs) message.obj;
                if (this.j.containsKey(zabsVar.a)) {
                    zabq.z((zabq) this.j.get(zabsVar.a), zabsVar);
                }
                return true;
            case 16:
                zabs zabsVar2 = (zabs) message.obj;
                if (this.j.containsKey(zabsVar2.a)) {
                    zabq.A((zabq) this.j.get(zabsVar2.a), zabsVar2);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                zace zaceVar = (zace) message.obj;
                if (zaceVar.c == 0) {
                    h().b(new TelemetryData(zaceVar.b, Arrays.asList(zaceVar.a)));
                } else {
                    TelemetryData telemetryData = this.c;
                    if (telemetryData != null) {
                        List listG = telemetryData.g();
                        if (telemetryData.f() != zaceVar.b || (listG != null && listG.size() >= zaceVar.d)) {
                            this.n.removeMessages(17);
                            i();
                        } else {
                            this.c.h(zaceVar.a);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(zaceVar.a);
                        this.c = new TelemetryData(zaceVar.b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), zaceVar.c);
                    }
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final void i() {
        TelemetryData telemetryData = this.c;
        if (telemetryData != null) {
            if (telemetryData.f() > 0 || d()) {
                h().b(telemetryData);
            }
            this.c = null;
        }
    }

    public final void j(TaskCompletionSource taskCompletionSource, int i, GoogleApi googleApi) {
        zacd zacdVarA;
        if (i == 0 || (zacdVarA = zacd.a(this, i, googleApi.k())) == null) {
            return;
        }
        Task taskA = taskCompletionSource.a();
        final Handler handler = this.n;
        handler.getClass();
        taskA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.zabk
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, zacdVarA);
    }

    public final int k() {
        return this.h.getAndIncrement();
    }

    public final zabq s(ApiKey apiKey) {
        return (zabq) this.j.get(apiKey);
    }

    public final Task v(GoogleApi googleApi, RegisterListenerMethod registerListenerMethod, UnregisterListenerMethod unregisterListenerMethod, Runnable runnable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j(taskCompletionSource, registerListenerMethod.e(), googleApi);
        this.n.sendMessage(this.n.obtainMessage(8, new zach(new zaf(new zaci(registerListenerMethod, unregisterListenerMethod, runnable), taskCompletionSource), this.i.get(), googleApi)));
        return taskCompletionSource.a();
    }

    public final Task w(GoogleApi googleApi, ListenerHolder.ListenerKey listenerKey, int i) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j(taskCompletionSource, i, googleApi);
        this.n.sendMessage(this.n.obtainMessage(13, new zach(new zah(listenerKey, taskCompletionSource), this.i.get(), googleApi)));
        return taskCompletionSource.a();
    }
}
