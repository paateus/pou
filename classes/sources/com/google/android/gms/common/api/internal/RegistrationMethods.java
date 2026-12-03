package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class RegistrationMethods<A extends Api.AnyClient, L> {
    public final RegisterListenerMethod a;
    public final UnregisterListenerMethod b;
    public final Runnable c;

    public /* synthetic */ RegistrationMethods(RegisterListenerMethod registerListenerMethod, UnregisterListenerMethod unregisterListenerMethod, Runnable runnable, zacn zacnVar) {
        this.a = registerListenerMethod;
        this.b = unregisterListenerMethod;
        this.c = runnable;
    }

    public static Builder a() {
        return new Builder(null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder<A extends Api.AnyClient, L> {
        public RemoteCall a;
        public RemoteCall b;
        public ListenerHolder d;
        public Feature[] e;
        public int g;
        public Runnable c = zacj.a;
        public boolean f = true;

        private Builder() {
        }

        public RegistrationMethods a() {
            Preconditions.b(this.a != null, "Must set register function");
            Preconditions.b(this.b != null, "Must set unregister function");
            Preconditions.b(this.d != null, "Must set holder");
            return new RegistrationMethods(new zack(this, this.d, this.e, this.f, this.g), new zacl(this, (ListenerHolder.ListenerKey) Preconditions.j(this.d.b(), "Key must not be null")), this.c, null);
        }

        public Builder b(RemoteCall remoteCall) {
            this.a = remoteCall;
            return this;
        }

        public Builder c(int i) {
            this.g = i;
            return this;
        }

        public Builder d(RemoteCall remoteCall) {
            this.b = remoteCall;
            return this;
        }

        public Builder e(ListenerHolder listenerHolder) {
            this.d = listenerHolder;
            return this;
        }

        public /* synthetic */ Builder(zacm zacmVar) {
        }
    }
}
