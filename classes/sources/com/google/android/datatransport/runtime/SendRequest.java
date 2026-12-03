package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.runtime.AutoValue_SendRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class SendRequest {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Builder {
        public abstract SendRequest a();

        public abstract Builder b(Encoding encoding);

        public abstract Builder c(Event event);

        public abstract Builder d(Transformer transformer);

        public abstract Builder e(TransportContext transportContext);

        public abstract Builder f(String str);
    }

    public static Builder a() {
        return new AutoValue_SendRequest.Builder();
    }

    public abstract Encoding b();

    public abstract Event c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    public abstract Transformer e();

    public abstract TransportContext f();

    public abstract String g();
}
