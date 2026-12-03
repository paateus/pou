package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus;
import java.util.HashSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzy {
    public final zzz a;
    public final zzcn b;
    public final zzcr c;
    public int d = 0;
    public ConsentInformation$PrivacyOptionsRequirementStatus e = ConsentInformation$PrivacyOptionsRequirementStatus.UNKNOWN;

    public zzy(zzz zzzVar, zzcn zzcnVar, zzcr zzcrVar) {
        this.a = zzzVar;
        this.b = zzcnVar;
        this.c = zzcrVar;
    }

    public final zzab a() throws zzg {
        String str;
        zzcn zzcnVar = this.b;
        int i = zzcnVar.g;
        boolean z = i == 8;
        zzz zzzVar = this.a;
        zzzVar.c.h(z);
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        switch (i2) {
            case 1:
            case 2:
            case 3:
                this.d = 3;
                break;
            case 4:
                this.d = 2;
                break;
            case 5:
                this.d = 1;
                break;
            case 6:
                throw new zzg(1, "Invalid response from server: ".concat(String.valueOf(zzcnVar.c)));
            case 7:
                throw new zzg(3, "Publisher misconfiguration: ".concat(String.valueOf(zzcnVar.c)));
            default:
                throw new zzg(1, "Invalid response from server.");
        }
        int i3 = zzcnVar.h;
        int i4 = i3 - 1;
        if (i3 == 0) {
            throw null;
        }
        if (i4 == 1) {
            this.e = ConsentInformation$PrivacyOptionsRequirementStatus.REQUIRED;
        } else {
            if (i4 != 2) {
                throw new zzg(1, "Invalid response from server.");
            }
            this.e = ConsentInformation$PrivacyOptionsRequirementStatus.NOT_REQUIRED;
        }
        String str2 = zzcnVar.a;
        zzbs zzbsVar = str2 == null ? null : new zzbs(zzcnVar.b, str2);
        this.c.k(zzcnVar.f);
        zzzVar.c.j(new HashSet(zzcnVar.d));
        for (zzcm zzcmVar : zzcnVar.e) {
            int i5 = zzcmVar.b;
            int i6 = i5 - 1;
            if (i5 == 0) {
                throw null;
            }
            if (i6 == 0) {
                str = null;
            } else if (i6 == 1) {
                str = "write";
            } else {
                if (i6 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                zzzVar.a.b(str, zzcmVar.a, zzzVar.b);
            }
        }
        return new zzab(this.d, this.e, zzbsVar, null);
    }
}
