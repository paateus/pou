package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzez;
import com.google.android.gms.internal.play_billing.zzfa;
import defpackage.se3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzfa<MessageType extends zzfa<MessageType, BuilderType>, BuilderType extends zzez<MessageType, BuilderType>> implements zzhr {
    protected transient int zza = 0;

    public static void e(Iterable iterable, List list) {
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof zzhz) {
            ((zzhz) list).f(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            Object obj = list2.get(i);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        vo.a(str);
                        return;
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public final byte[] a() {
        try {
            int iP = p();
            byte[] bArr = new byte[iP];
            zzfu zzfuVar = new zzfu(bArr, 0, iP);
            d(zzfuVar);
            zzfuVar.a();
            return bArr;
        } catch (IOException e) {
            se3.a("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen).", e);
            return null;
        }
    }

    public int b(zzib zzibVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final zzfp w() {
        try {
            int iP = p();
            zzfp zzfpVar = zzfp.b;
            byte[] bArr = new byte[iP];
            zzfu zzfuVar = new zzfu(bArr, 0, iP);
            d(zzfuVar);
            return zzfl.a(zzfuVar, bArr);
        } catch (IOException e) {
            se3.a("Serializing ", this.getClass().getName(), " to a ByteString threw an IOException (should never happen).", e);
            return null;
        }
    }
}
