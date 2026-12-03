package com.google.android.datatransport.cct.internal;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class AutoValue_BatchedLogRequest extends BatchedLogRequest {
    public final List a;

    public AutoValue_BatchedLogRequest(List list) {
        if (list != null) {
            this.a = list;
        } else {
            vo.a("Null logRequests");
            throw null;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.BatchedLogRequest
    public List c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BatchedLogRequest) {
            return this.a.equals(((BatchedLogRequest) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.a + "}";
    }
}
