package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.MonitoringClient;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutableMonitoringRegistry {
    public static final MutableMonitoringRegistry b = new MutableMonitoringRegistry();
    public static final DoNothingClient c = new DoNothingClient();
    public final AtomicReference a = new AtomicReference();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DoNothingClient implements MonitoringClient {
        private DoNothingClient() {
        }

        @Override // com.google.crypto.tink.internal.MonitoringClient
        public MonitoringClient.Logger a(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, String str, String str2) {
            return MonitoringUtil.a;
        }
    }

    public static MutableMonitoringRegistry b() {
        return b;
    }

    public MonitoringClient a() {
        MonitoringClient monitoringClient = (MonitoringClient) this.a.get();
        return monitoringClient == null ? c : monitoringClient;
    }
}
