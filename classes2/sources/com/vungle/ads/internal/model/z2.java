package com.vungle.ads.internal.model;

import com.google.protobuf.CodedOutputStream;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.an;
import defpackage.co;
import defpackage.fh0;
import defpackage.gb1;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class z2 implements hp0 {
    public static final z2 a;
    public static final /* synthetic */ ns1 b;

    static {
        z2 z2Var = new z2();
        a = z2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.DeviceNode.VungleExt", z2Var, 23);
        ns1Var.k("is_google_play_services_available", true);
        ns1Var.k("app_set_id", true);
        ns1Var.k("app_set_id_scope", true);
        ns1Var.k("battery_level", true);
        ns1Var.k("battery_state", true);
        ns1Var.k("battery_saver_enabled", true);
        ns1Var.k("connection_type", true);
        ns1Var.k("connection_type_detail", true);
        ns1Var.k("locale", true);
        ns1Var.k("language", true);
        ns1Var.k("time_zone", true);
        ns1Var.k("volume_level", true);
        ns1Var.k("sound_enabled", true);
        ns1Var.k("is_tv", true);
        ns1Var.k("sd_card_available", true);
        ns1Var.k("is_sideload_enabled", true);
        ns1Var.k("gaid", true);
        ns1Var.k("amazon_advertising_id", true);
        ns1Var.k("sit", true);
        ns1Var.k("oit", true);
        ns1Var.k("ort", true);
        ns1Var.k("obt", true);
        ns1Var.k("gp_version", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        y61 y61VarS = co.s(nr2Var);
        rz0 rz0Var = rz0.a;
        y61 y61VarS2 = co.s(rz0Var);
        y61 y61VarS3 = co.s(nr2Var);
        y61 y61VarS4 = co.s(nr2Var);
        y61 y61VarS5 = co.s(nr2Var);
        y61 y61VarS6 = co.s(nr2Var);
        y61 y61VarS7 = co.s(nr2Var);
        y61 y61VarS8 = co.s(nr2Var);
        y61 y61VarS9 = co.s(nr2Var);
        y61 y61VarS10 = co.s(nr2Var);
        gb1 gb1Var = gb1.a;
        y61 y61VarS11 = co.s(gb1Var);
        y61 y61VarS12 = co.s(gb1Var);
        y61 y61VarS13 = co.s(gb1Var);
        y61 y61VarS14 = co.s(gb1Var);
        y61 y61VarS15 = co.s(nr2Var);
        an anVar = an.a;
        fh0 fh0Var = fh0.a;
        return new y61[]{anVar, y61VarS, y61VarS2, fh0Var, y61VarS3, rz0Var, y61VarS4, y61VarS5, y61VarS6, y61VarS7, y61VarS8, fh0Var, rz0Var, anVar, rz0Var, anVar, y61VarS9, y61VarS10, y61VarS11, y61VarS12, y61VarS13, y61VarS14, y61VarS15};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        Object objU6;
        Object objU7;
        Object objU8;
        Object objU9;
        boolean z;
        int i;
        Object objU10;
        Object objU11;
        int i2;
        float f;
        int i3;
        float f2;
        Object obj;
        Object objU12;
        boolean z2;
        int i4;
        Object objU13;
        boolean z3;
        Object objU14;
        Object obj2;
        Object objU15;
        Object objU16;
        Object objU17;
        int i5;
        int i6;
        int i7;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i8 = 10;
        char c = '\t';
        if (xxVarC.y()) {
            boolean z4 = xxVarC.z(ns1Var, 0);
            nr2 nr2Var = nr2.a;
            Object objU18 = xxVarC.u(ns1Var, 1, nr2Var, null);
            objU10 = xxVarC.u(ns1Var, 2, rz0.a, null);
            float fH = xxVarC.h(ns1Var, 3);
            objU9 = xxVarC.u(ns1Var, 4, nr2Var, null);
            int iS = xxVarC.s(ns1Var, 5);
            objU12 = xxVarC.u(ns1Var, 6, nr2Var, null);
            Object objU19 = xxVarC.u(ns1Var, 7, nr2Var, null);
            objU14 = xxVarC.u(ns1Var, 8, nr2Var, null);
            objU11 = xxVarC.u(ns1Var, 9, nr2Var, null);
            objU13 = xxVarC.u(ns1Var, 10, nr2Var, null);
            float fH2 = xxVarC.h(ns1Var, 11);
            int iS2 = xxVarC.s(ns1Var, 12);
            boolean z5 = xxVarC.z(ns1Var, 13);
            int iS3 = xxVarC.s(ns1Var, 14);
            boolean z6 = xxVarC.z(ns1Var, 15);
            objU6 = xxVarC.u(ns1Var, 16, nr2Var, null);
            objU5 = xxVarC.u(ns1Var, 17, nr2Var, null);
            gb1 gb1Var = gb1.a;
            objU3 = xxVarC.u(ns1Var, 18, gb1Var, null);
            objU2 = xxVarC.u(ns1Var, 19, gb1Var, null);
            objU4 = xxVarC.u(ns1Var, 20, gb1Var, null);
            objU8 = xxVarC.u(ns1Var, 21, gb1Var, null);
            objU7 = xxVarC.u(ns1Var, 22, nr2Var, null);
            i2 = iS;
            f = fH;
            i4 = 8388607;
            i3 = iS2;
            f2 = fH2;
            obj = objU18;
            z3 = z6;
            i = iS3;
            z = z5;
            z2 = z4;
            objU = objU19;
        } else {
            Object objU20 = null;
            int i9 = 22;
            Object objU21 = null;
            Object objU22 = null;
            objU = null;
            Object objU23 = null;
            Object objU24 = null;
            Object objU25 = null;
            Object objU26 = null;
            Object obj3 = null;
            Object obj4 = null;
            Object obj5 = null;
            Object objU27 = null;
            boolean z7 = false;
            boolean z8 = false;
            int iS4 = 0;
            boolean z9 = false;
            int iS5 = 0;
            int i10 = 0;
            int iS6 = 0;
            boolean z10 = true;
            float fH3 = 0.0f;
            float fH4 = 0.0f;
            Object objU28 = null;
            Object objU29 = null;
            Object objU30 = null;
            while (z10) {
                int i11 = xxVarC.i(ns1Var);
                switch (i11) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        obj2 = objU21;
                        z10 = false;
                        objU22 = objU22;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 0:
                        obj2 = objU21;
                        objU15 = obj3;
                        z7 = xxVarC.z(ns1Var, 0);
                        objU22 = objU22;
                        objU16 = obj5;
                        objU17 = obj4;
                        i5 = 1;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 1:
                        obj2 = objU21;
                        objU15 = obj3;
                        objU27 = xxVarC.u(ns1Var, 1, nr2.a, objU27);
                        objU22 = objU22;
                        objU16 = obj5;
                        objU17 = obj4;
                        i5 = 2;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 2:
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU22 = objU22;
                        objU16 = xxVarC.u(ns1Var, 2, rz0.a, obj5);
                        i5 = 4;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 3:
                        obj2 = objU21;
                        objU15 = obj3;
                        fH3 = xxVarC.h(ns1Var, 3);
                        objU17 = obj4;
                        objU16 = obj5;
                        i5 = 8;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 4:
                        objU15 = obj3;
                        obj2 = objU21;
                        objU17 = xxVarC.u(ns1Var, 4, nr2.a, obj4);
                        objU16 = obj5;
                        i5 = 16;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 5:
                        objU15 = obj3;
                        iS5 = xxVarC.s(ns1Var, 5);
                        obj2 = objU21;
                        i5 = 32;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 6:
                        obj2 = objU21;
                        i5 = 64;
                        objU17 = obj4;
                        objU16 = obj5;
                        objU15 = xxVarC.u(ns1Var, 6, nr2.a, obj3);
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 7:
                        objU = xxVarC.u(ns1Var, 7, nr2.a, objU);
                        i6 = Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE;
                        i5 = i6;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 8:
                        objU22 = xxVarC.u(ns1Var, 8, nr2.a, objU22);
                        i6 = 256;
                        i5 = i6;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 9:
                        objU21 = xxVarC.u(ns1Var, 9, nr2.a, objU21);
                        i6 = 512;
                        i5 = i6;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 10:
                        objU25 = xxVarC.u(ns1Var, i8, nr2.a, objU25);
                        i6 = 1024;
                        i5 = i6;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 11:
                        fH4 = xxVarC.h(ns1Var, 11);
                        i7 = 2048;
                        obj2 = objU21;
                        i5 = i7;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 12:
                        iS6 = xxVarC.s(ns1Var, 12);
                        i7 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
                        obj2 = objU21;
                        i5 = i7;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 13:
                        z8 = xxVarC.z(ns1Var, 13);
                        i7 = 8192;
                        obj2 = objU21;
                        i5 = i7;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 14:
                        iS4 = xxVarC.s(ns1Var, 14);
                        i7 = 16384;
                        obj2 = objU21;
                        i5 = i7;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 15:
                        z9 = xxVarC.z(ns1Var, 15);
                        i7 = 32768;
                        obj2 = objU21;
                        i5 = i7;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 16:
                        objU28 = xxVarC.u(ns1Var, 16, nr2.a, objU28);
                        i5 = 65536;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 17:
                        objU20 = xxVarC.u(ns1Var, 17, nr2.a, objU20);
                        i5 = 131072;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 18:
                        objU24 = xxVarC.u(ns1Var, 18, gb1.a, objU24);
                        i5 = 262144;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 19:
                        objU23 = xxVarC.u(ns1Var, 19, gb1.a, objU23);
                        i5 = 524288;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 20:
                        objU26 = xxVarC.u(ns1Var, 20, gb1.a, objU26);
                        i5 = 1048576;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 21:
                        objU30 = xxVarC.u(ns1Var, 21, gb1.a, objU30);
                        i5 = 2097152;
                        obj2 = objU21;
                        objU15 = obj3;
                        objU17 = obj4;
                        objU16 = obj5;
                        i10 |= i5;
                        obj3 = objU15;
                        obj4 = objU17;
                        obj5 = objU16;
                        objU21 = obj2;
                        i9 = 22;
                        i8 = 10;
                        c = '\t';
                    case 22:
                        objU29 = xxVarC.u(ns1Var, i9, nr2.a, objU29);
                        i10 |= 4194304;
                        c = '\t';
                    default:
                        nh3.a(i11);
                        return null;
                }
            }
            Object obj6 = objU21;
            Object obj7 = objU22;
            Object obj8 = obj5;
            Object obj9 = objU27;
            objU2 = objU23;
            objU3 = objU24;
            objU4 = objU26;
            objU5 = objU20;
            objU6 = objU28;
            objU7 = objU29;
            objU8 = objU30;
            objU9 = obj4;
            z = z8;
            i = iS4;
            objU10 = obj8;
            objU11 = obj6;
            i2 = iS5;
            f = fH3;
            i3 = iS6;
            f2 = fH4;
            obj = obj9;
            objU12 = obj3;
            z2 = z7;
            i4 = i10;
            objU13 = objU25;
            z3 = z9;
            objU14 = obj7;
        }
        xxVarC.b(ns1Var);
        return new b3(i4, z2, (String) obj, (Integer) objU10, f, (String) objU9, i2, (String) objU12, (String) objU, (String) objU14, (String) objU11, (String) objU13, f2, i3, z, i, z3, (String) objU6, (String) objU5, (Long) objU3, (Long) objU2, (Long) objU4, (Long) objU8, (String) objU7);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        b3 b3Var = (b3) obj;
        yb0Var.getClass();
        b3Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        b3.a(b3Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
