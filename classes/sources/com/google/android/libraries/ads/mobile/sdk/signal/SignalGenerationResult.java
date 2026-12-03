package com.google.android.libraries.ads.mobile.sdk.signal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface SignalGenerationResult {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Failure implements SignalGenerationResult {
        public final SignalError a;

        public Failure(SignalError signalError) {
            signalError.getClass();
            this.a = signalError;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Success implements SignalGenerationResult {
        public final Signal a;

        public Success(Signal signal) {
            signal.getClass();
            this.a = signal;
        }
    }
}
