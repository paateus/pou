package com.google.android.libraries.ads.mobile.sdk.initialization;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface AdapterStatus {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InitializationState {
        public static final InitializationState b;
        public static final InitializationState c;
        public static final InitializationState d;
        public static final InitializationState e;
        public static final InitializationState f;
        public static final /* synthetic */ InitializationState[] g;
        public final int a;

        static {
            InitializationState initializationState = new InitializationState("NOT_STARTED", 0, 0);
            b = initializationState;
            InitializationState initializationState2 = new InitializationState("INITIALIZING", 1, 1);
            c = initializationState2;
            InitializationState initializationState3 = new InitializationState("COMPLETE", 2, 2);
            d = initializationState3;
            InitializationState initializationState4 = new InitializationState("TIMED_OUT", 3, 3);
            e = initializationState4;
            InitializationState initializationState5 = new InitializationState("FAILED", 4, 4);
            f = initializationState5;
            InitializationState[] initializationStateArr = {initializationState, initializationState2, initializationState3, initializationState4, initializationState5};
            g = initializationStateArr;
            jc0.a(initializationStateArr);
        }

        public InitializationState(String str, int i, int i2) {
            this.a = i2;
        }

        public static InitializationState[] values() {
            return (InitializationState[]) g.clone();
        }
    }

    String getDescription();

    InitializationState getInitializationState();

    int getLatency();
}
