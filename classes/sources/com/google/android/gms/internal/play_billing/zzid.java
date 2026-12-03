package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzid extends zzii {
    public zzid() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzii
    public final void a() {
        if (!k()) {
            for (int i = 0; i < d(); i++) {
                Map.Entry entryH = h(i);
                if (((zzie) entryH).d().g()) {
                    entryH.setValue(Collections.unmodifiableList((List) entryH.getValue()));
                }
            }
            for (Map.Entry entry : e()) {
                if (((zzgg) entry.getKey()).g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
