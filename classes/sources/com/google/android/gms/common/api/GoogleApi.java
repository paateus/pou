package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {
    public final Context a;
    public final String b;
    public final Api c;
    public final Api.ApiOptions d;
    public final ApiKey e;
    public final Looper f;
    public final int g;
    public final GoogleApiClient h;
    public final StatusExceptionMapper i;
    public final GoogleApiManager j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Settings {
        public static final Settings c = new Builder().a();
        public final StatusExceptionMapper a;
        public final Looper b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class Builder {
            public StatusExceptionMapper a;
            public Looper b;

            /* JADX WARN: Multi-variable type inference failed */
            public Settings a() {
                if (this.a == null) {
                    this.a = new ApiExceptionMapper();
                }
                if (this.b == null) {
                    this.b = Looper.getMainLooper();
                }
                return new Settings(this.a, this.b);
            }
        }

        public Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.a = statusExceptionMapper;
            this.b = looper;
        }
    }

    public GoogleApi(Context context, Activity activity, Api api, Api.ApiOptions apiOptions, Settings settings) {
        Preconditions.j(context, "Null context is not permitted.");
        Preconditions.j(api, "Api must not be null.");
        Preconditions.j(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) Preconditions.j(context.getApplicationContext(), "The provided context did not have an application context.");
        this.a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : j(context);
        this.b = attributionTag;
        this.c = api;
        this.d = apiOptions;
        this.f = settings.b;
        ApiKey apiKeyA = ApiKey.a(api, apiOptions, attributionTag);
        this.e = apiKeyA;
        this.h = new zabv(this);
        GoogleApiManager googleApiManagerT = GoogleApiManager.t(context2);
        this.j = googleApiManagerT;
        this.g = googleApiManagerT.k();
        this.i = settings.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            zaae.u(activity, googleApiManagerT, apiKeyA);
        }
        googleApiManagerT.G(this);
    }

    public ClientSettings.Builder c() {
        Account accountE;
        GoogleSignInAccount googleSignInAccountD;
        GoogleSignInAccount googleSignInAccountD2;
        ClientSettings.Builder builder = new ClientSettings.Builder();
        Api.ApiOptions apiOptions = this.d;
        if (!(apiOptions instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountD2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions).d()) == null) {
            Api.ApiOptions apiOptions2 = this.d;
            accountE = apiOptions2 instanceof Api.ApiOptions.HasAccountOptions ? ((Api.ApiOptions.HasAccountOptions) apiOptions2).e() : null;
        } else {
            accountE = googleSignInAccountD2.e();
        }
        builder.d(accountE);
        Api.ApiOptions apiOptions3 = this.d;
        Set setN = (!(apiOptions3 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountD = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions3).d()) == null) ? Collections.EMPTY_SET : googleSignInAccountD.n();
        builder.c(setN);
        builder.e(this.a.getClass().getName());
        builder.b(this.a.getPackageName());
        return builder;
    }

    public Task d(TaskApiCall taskApiCall) {
        return r(2, taskApiCall);
    }

    public Task e(TaskApiCall taskApiCall) {
        return r(0, taskApiCall);
    }

    public Task f(RegistrationMethods registrationMethods) {
        Preconditions.i(registrationMethods);
        Preconditions.j(registrationMethods.a.b(), "Listener has already been released.");
        Preconditions.j(registrationMethods.b.a(), "Listener has already been released.");
        return this.j.v(this, registrationMethods.a, registrationMethods.b, registrationMethods.c);
    }

    public Task g(ListenerHolder.ListenerKey listenerKey) {
        return h(listenerKey, 0);
    }

    public Task h(ListenerHolder.ListenerKey listenerKey, int i) {
        Preconditions.j(listenerKey, "Listener key cannot be null.");
        return this.j.w(this, listenerKey, i);
    }

    public BaseImplementation.ApiMethodImpl i(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        q(1, apiMethodImpl);
        return apiMethodImpl;
    }

    public String j(Context context) {
        return null;
    }

    public final ApiKey k() {
        return this.e;
    }

    public String l() {
        return this.b;
    }

    public Looper m() {
        return this.f;
    }

    public final int n() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Api.Client o(Looper looper, zabq zabqVar) {
        ClientSettings clientSettingsA = c().a();
        Api.Client clientB = ((Api.AbstractClientBuilder) Preconditions.i(this.c.a())).b(this.a, looper, clientSettingsA, this.d, zabqVar, zabqVar);
        String strL = l();
        if (strL != null && (clientB instanceof BaseGmsClient)) {
            ((BaseGmsClient) clientB).setAttributionTag(strL);
        }
        if (strL != null && (clientB instanceof NonGmsServiceBrokerClient)) {
            ((NonGmsServiceBrokerClient) clientB).g(strL);
        }
        return clientB;
    }

    public final zact p(Context context, Handler handler) {
        return new zact(context, handler, c().a());
    }

    public final BaseImplementation.ApiMethodImpl q(int i, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        apiMethodImpl.n();
        this.j.B(this, i, apiMethodImpl);
        return apiMethodImpl;
    }

    public final Task r(int i, TaskApiCall taskApiCall) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.j.C(this, i, taskApiCall, taskCompletionSource, this.i);
        return taskCompletionSource.a();
    }

    public GoogleApi(Context context, Api api, Api.ApiOptions apiOptions, Settings settings) {
        this(context, null, api, apiOptions, settings);
    }
}
