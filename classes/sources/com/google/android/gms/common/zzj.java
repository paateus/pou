package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzj extends com.google.android.gms.common.internal.zzw {
    public final int a;

    public zzj(byte[] bArr) {
        Preconditions.a(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] L1(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            mn.a(e);
            return null;
        }
    }

    public abstract byte[] K1();

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperH;
        if (!(obj instanceof com.google.android.gms.common.internal.zzx)) {
            return false;
        }
        try {
            com.google.android.gms.common.internal.zzx zzxVar = (com.google.android.gms.common.internal.zzx) obj;
            if (zzxVar.g() == this.a && (iObjectWrapperH = zzxVar.h()) != null) {
                return Arrays.equals(K1(), (byte[]) ObjectWrapper.K1(iObjectWrapperH));
            }
            return false;
        } catch (RemoteException e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int g() {
        return this.a;
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper h() {
        return ObjectWrapper.L1(K1());
    }

    public final int hashCode() {
        return this.a;
    }
}
