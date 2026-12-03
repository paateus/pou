package com.google.android.libraries.ads.mobile.sdk.signal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface SignalGenerationCallback {
    default void a(Signal signal) {
        signal.getClass();
    }

    default void b(SignalError signalError) {
        signalError.getClass();
    }
}
