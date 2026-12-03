package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zacd implements OnCompleteListener {
    public final GoogleApiManager a;
    public final int b;
    public final ApiKey c;
    public final long d;
    public final long e;

    public zacd(GoogleApiManager googleApiManager, int i, ApiKey apiKey, long j, long j2, String str, String str2) {
        this.a = googleApiManager;
        this.b = i;
        this.c = apiKey;
        this.d = j;
        this.e = j2;
    }

    public static zacd a(GoogleApiManager googleApiManager, int i, ApiKey apiKey) {
        boolean zJ;
        if (!googleApiManager.d()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
        if (rootTelemetryConfigurationA == null) {
            zJ = true;
        } else {
            if (!rootTelemetryConfigurationA.h()) {
                return null;
            }
            zJ = rootTelemetryConfigurationA.j();
            zabq zabqVarS = googleApiManager.s(apiKey);
            if (zabqVarS != null) {
                if (!(zabqVarS.t() instanceof BaseGmsClient)) {
                    return null;
                }
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarS.t();
                if (baseGmsClient.hasConnectionInfo() && !baseGmsClient.isConnecting()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(zabqVarS, baseGmsClient, i);
                    if (connectionTelemetryConfigurationB == null) {
                        return null;
                    }
                    zabqVarS.E();
                    zJ = connectionTelemetryConfigurationB.k();
                }
            }
        }
        return new zacd(googleApiManager, i, apiKey, zJ ? System.currentTimeMillis() : 0L, zJ ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    public static ConnectionTelemetryConfiguration b(zabq zabqVar, BaseGmsClient baseGmsClient, int i) {
        int[] iArrG;
        int[] iArrH;
        ConnectionTelemetryConfiguration telemetryConfiguration = baseGmsClient.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.j() || ((iArrG = telemetryConfiguration.g()) != null ? !ArrayUtils.a(iArrG, i) : !((iArrH = telemetryConfiguration.h()) == null || !ArrayUtils.a(iArrH, i))) || zabqVar.q() >= telemetryConfiguration.f()) {
            return null;
        }
        return telemetryConfiguration;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        zabq zabqVarS;
        int iK;
        int i;
        int i2;
        int iG;
        long j;
        long j2;
        if (this.a.d()) {
            RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
            if ((rootTelemetryConfigurationA == null || rootTelemetryConfigurationA.h()) && (zabqVarS = this.a.s(this.c)) != null && (zabqVarS.t() instanceof BaseGmsClient)) {
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarS.t();
                int i3 = 0;
                boolean zJ = this.d > 0;
                int gCoreServiceId = baseGmsClient.getGCoreServiceId();
                int iG2 = 100;
                if (rootTelemetryConfigurationA != null) {
                    zJ &= rootTelemetryConfigurationA.j();
                    int iF = rootTelemetryConfigurationA.f();
                    int iG3 = rootTelemetryConfigurationA.g();
                    iK = rootTelemetryConfigurationA.k();
                    if (baseGmsClient.hasConnectionInfo() && !baseGmsClient.isConnecting()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(zabqVarS, baseGmsClient, this.b);
                        if (connectionTelemetryConfigurationB == null) {
                            return;
                        }
                        boolean z = connectionTelemetryConfigurationB.k() && this.d > 0;
                        iG3 = connectionTelemetryConfigurationB.f();
                        zJ = z;
                    }
                    i2 = iF;
                    i = iG3;
                } else {
                    iK = 0;
                    i = 100;
                    i2 = 5000;
                }
                GoogleApiManager googleApiManager = this.a;
                int iElapsedRealtime = -1;
                if (task.p()) {
                    iG = 0;
                } else if (task.n()) {
                    i3 = iG2;
                    iG = -1;
                } else {
                    Exception excL = task.l();
                    if (excL instanceof ApiException) {
                        Status statusA = ((ApiException) excL).a();
                        iG2 = statusA.g();
                        ConnectionResult connectionResultF = statusA.f();
                        if (connectionResultF != null) {
                            iG = connectionResultF.g();
                            i3 = iG2;
                        }
                        i3 = iG2;
                        iG = -1;
                    } else {
                        i3 = 101;
                        iG = -1;
                    }
                }
                if (zJ) {
                    long j3 = this.d;
                    long j4 = this.e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                    j2 = jCurrentTimeMillis;
                    j = j3;
                } else {
                    j = 0;
                    j2 = 0;
                }
                googleApiManager.D(new MethodInvocation(this.b, i3, iG, j, j2, null, null, gCoreServiceId, iElapsedRealtime), iK, i2, i);
            }
        }
    }
}
