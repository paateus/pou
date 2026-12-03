package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzm extends zzj {
    public static final WeakReference c = new WeakReference(null);
    public WeakReference b;

    public zzm(byte[] bArr) {
        super(bArr);
        this.b = c;
    }

    @Override // com.google.android.gms.common.zzj
    public final byte[] K1() {
        byte[] bArrM1;
        synchronized (this) {
            try {
                bArrM1 = (byte[]) this.b.get();
                if (bArrM1 == null) {
                    bArrM1 = M1();
                    this.b = new WeakReference(bArrM1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrM1;
    }

    public abstract byte[] M1();
}
