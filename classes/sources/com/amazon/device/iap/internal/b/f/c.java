package com.amazon.device.iap.internal.b.f;

import com.amazon.device.iap.internal.b.e;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends a {
    public c(e eVar, boolean z) {
        super(eVar, "2.0");
        a("receiptDelivered", Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // com.amazon.device.iap.internal.b.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a_() {
        Object objA = b().d().a("notifyListenerResult");
        if (objA != null) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(objA)) {
                a("notifyListenerSucceeded", bool);
            } else {
                a("notifyListenerSucceeded", Boolean.FALSE);
            }
        }
        super.a_();
    }
}
