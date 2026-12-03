package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ao1;
import defpackage.by0;
import defpackage.c30;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OmidOptions {
    private final c30 creativeType;
    private final String customReferenceData;
    private final ao1 impressionOwner;
    private final by0 impressionType;
    private final boolean isolateVerificationScripts;
    private final ao1 mediaEventsOwner;
    private final ao1 videoEventsOwner;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ OmidOptions(boolean r2, defpackage.ao1 r3, defpackage.ao1 r4, java.lang.String r5, defpackage.by0 r6, defpackage.c30 r7, defpackage.ao1 r8, int r9, defpackage.d50 r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L5
            r2 = 0
        L5:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            if (r10 == 0) goto L10
            r4 = r0
        L10:
            r10 = r9 & 8
            if (r10 == 0) goto L15
            r5 = r0
        L15:
            r10 = r9 & 16
            if (r10 == 0) goto L1a
            r6 = r0
        L1a:
            r10 = r9 & 32
            if (r10 == 0) goto L1f
            r7 = r0
        L1f:
            r9 = r9 & 64
            if (r9 == 0) goto L2c
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L34
        L2c:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L34:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.model.OmidOptions.<init>(boolean, ao1, ao1, java.lang.String, by0, c30, ao1, int, d50):void");
    }

    public static /* synthetic */ OmidOptions copy$default(OmidOptions omidOptions, boolean z, ao1 ao1Var, ao1 ao1Var2, String str, by0 by0Var, c30 c30Var, ao1 ao1Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = omidOptions.isolateVerificationScripts;
        }
        if ((i & 2) != 0) {
            ao1Var = omidOptions.impressionOwner;
        }
        if ((i & 4) != 0) {
            ao1Var2 = omidOptions.videoEventsOwner;
        }
        if ((i & 8) != 0) {
            str = omidOptions.customReferenceData;
        }
        if ((i & 16) != 0) {
            by0Var = omidOptions.impressionType;
        }
        if ((i & 32) != 0) {
            c30Var = omidOptions.creativeType;
        }
        if ((i & 64) != 0) {
            ao1Var3 = omidOptions.mediaEventsOwner;
        }
        c30 c30Var2 = c30Var;
        ao1 ao1Var4 = ao1Var3;
        by0 by0Var2 = by0Var;
        ao1 ao1Var5 = ao1Var2;
        return omidOptions.copy(z, ao1Var, ao1Var5, str, by0Var2, c30Var2, ao1Var4);
    }

    public final boolean component1() {
        return this.isolateVerificationScripts;
    }

    public final ao1 component2() {
        return this.impressionOwner;
    }

    public final ao1 component3() {
        return this.videoEventsOwner;
    }

    public final String component4() {
        return this.customReferenceData;
    }

    public final by0 component5() {
        return this.impressionType;
    }

    public final c30 component6() {
        return this.creativeType;
    }

    public final ao1 component7() {
        return this.mediaEventsOwner;
    }

    public final OmidOptions copy(boolean z, ao1 ao1Var, ao1 ao1Var2, String str, by0 by0Var, c30 c30Var, ao1 ao1Var3) {
        return new OmidOptions(z, ao1Var, ao1Var2, str, by0Var, c30Var, ao1Var3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OmidOptions)) {
            return false;
        }
        OmidOptions omidOptions = (OmidOptions) obj;
        return this.isolateVerificationScripts == omidOptions.isolateVerificationScripts && this.impressionOwner == omidOptions.impressionOwner && this.videoEventsOwner == omidOptions.videoEventsOwner && vz0.a(this.customReferenceData, omidOptions.customReferenceData) && this.impressionType == omidOptions.impressionType && this.creativeType == omidOptions.creativeType && this.mediaEventsOwner == omidOptions.mediaEventsOwner;
    }

    public final c30 getCreativeType() {
        return this.creativeType;
    }

    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public final ao1 getImpressionOwner() {
        return this.impressionOwner;
    }

    public final by0 getImpressionType() {
        return this.impressionType;
    }

    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    public final ao1 getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final ao1 getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isolateVerificationScripts) * 31;
        ao1 ao1Var = this.impressionOwner;
        int iHashCode2 = (iHashCode + (ao1Var == null ? 0 : ao1Var.hashCode())) * 31;
        ao1 ao1Var2 = this.videoEventsOwner;
        int iHashCode3 = (iHashCode2 + (ao1Var2 == null ? 0 : ao1Var2.hashCode())) * 31;
        String str = this.customReferenceData;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        by0 by0Var = this.impressionType;
        int iHashCode5 = (iHashCode4 + (by0Var == null ? 0 : by0Var.hashCode())) * 31;
        c30 c30Var = this.creativeType;
        int iHashCode6 = (iHashCode5 + (c30Var == null ? 0 : c30Var.hashCode())) * 31;
        ao1 ao1Var3 = this.mediaEventsOwner;
        return iHashCode6 + (ao1Var3 != null ? ao1Var3.hashCode() : 0);
    }

    public String toString() {
        return "OmidOptions(isolateVerificationScripts=" + this.isolateVerificationScripts + ", impressionOwner=" + this.impressionOwner + ", videoEventsOwner=" + this.videoEventsOwner + ", customReferenceData=" + this.customReferenceData + ", impressionType=" + this.impressionType + ", creativeType=" + this.creativeType + ", mediaEventsOwner=" + this.mediaEventsOwner + ')';
    }

    public OmidOptions(boolean z, ao1 ao1Var, ao1 ao1Var2, String str, by0 by0Var, c30 c30Var, ao1 ao1Var3) {
        this.isolateVerificationScripts = z;
        this.impressionOwner = ao1Var;
        this.videoEventsOwner = ao1Var2;
        this.customReferenceData = str;
        this.impressionType = by0Var;
        this.creativeType = c30Var;
        this.mediaEventsOwner = ao1Var3;
    }

    public OmidOptions() {
        this(false, null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE, null);
    }
}
