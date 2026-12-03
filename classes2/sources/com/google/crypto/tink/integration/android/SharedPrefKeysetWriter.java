package com.google.crypto.tink.integration.android;

import android.content.SharedPreferences;
import com.google.crypto.tink.KeysetWriter;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.subtle.Hex;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SharedPrefKeysetWriter implements KeysetWriter {
    public final SharedPreferences.Editor a;
    public final String b;

    @Override // com.google.crypto.tink.KeysetWriter
    public void a(Keyset keyset) {
        if (this.a.putString(this.b, Hex.b(keyset.i())).commit()) {
            return;
        }
        uq0.a("Failed to write to SharedPreferences");
    }
}
