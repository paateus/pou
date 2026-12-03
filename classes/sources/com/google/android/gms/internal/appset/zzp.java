package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzp extends GoogleApi<Api.ApiOptions.NoOptions> implements AppSetIdClient {
    public static final Api.ClientKey m;
    public static final Api.AbstractClientBuilder n;
    public static final Api o;
    public final Context k;
    public final GoogleApiAvailabilityLight l;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        m = clientKey;
        zzn zznVar = new zzn();
        n = zznVar;
        o = new Api("AppSet.API", zznVar, clientKey);
    }

    public zzp(Context context, GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        super(context, o, Api.ApiOptions.To, GoogleApi.Settings.c);
        this.k = context;
        this.l = googleApiAvailabilityLight;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task a() {
        return this.l.i(this.k, 212800000) == 0 ? e(TaskApiCall.a().d(com.google.android.gms.appset.zze.a).b(new RemoteCall() { // from class: com.google.android.gms.internal.appset.zzm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) {
                ((zzg) ((zzd) obj).getService()).K1(new com.google.android.gms.appset.zza(null, null), new zzo(this.a, (TaskCompletionSource) obj2));
            }
        }).c(false).e(27601).a()) : Tasks.a(new ApiException(new Status(17)));
    }
}
