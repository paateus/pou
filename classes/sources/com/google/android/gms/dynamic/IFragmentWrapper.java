package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zzc;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface IFragmentWrapper extends IInterface {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        public final boolean x0(int i, Parcel parcel, Parcel parcel2, int i2) {
            switch (i) {
                case 2:
                    IObjectWrapper iObjectWrapperL = l();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iObjectWrapperL);
                    return true;
                case 3:
                    Bundle bundleM = m();
                    parcel2.writeNoException();
                    zzc.d(parcel2, bundleM);
                    return true;
                case 4:
                    int iH = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 5:
                    IFragmentWrapper iFragmentWrapperG = g();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iFragmentWrapperG);
                    return true;
                case 6:
                    IObjectWrapper iObjectWrapperU = u();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iObjectWrapperU);
                    return true;
                case 7:
                    boolean zS0 = s0();
                    parcel2.writeNoException();
                    ClassLoader classLoader = zzc.a;
                    parcel2.writeInt(zS0 ? 1 : 0);
                    return true;
                case 8:
                    String strZ = z();
                    parcel2.writeNoException();
                    parcel2.writeString(strZ);
                    return true;
                case 9:
                    IFragmentWrapper iFragmentWrapperQ = Q();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iFragmentWrapperQ);
                    return true;
                case 10:
                    int iW = w();
                    parcel2.writeNoException();
                    parcel2.writeInt(iW);
                    return true;
                case 11:
                    boolean zO = o();
                    parcel2.writeNoException();
                    ClassLoader classLoader2 = zzc.a;
                    parcel2.writeInt(zO ? 1 : 0);
                    return true;
                case 12:
                    IObjectWrapper iObjectWrapperR = r();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iObjectWrapperR);
                    return true;
                case 13:
                    boolean zV = v();
                    parcel2.writeNoException();
                    ClassLoader classLoader3 = zzc.a;
                    parcel2.writeInt(zV ? 1 : 0);
                    return true;
                case 14:
                    boolean zP = p();
                    parcel2.writeNoException();
                    ClassLoader classLoader4 = zzc.a;
                    parcel2.writeInt(zP ? 1 : 0);
                    return true;
                case 15:
                    boolean zQ = q();
                    parcel2.writeNoException();
                    ClassLoader classLoader5 = zzc.a;
                    parcel2.writeInt(zQ ? 1 : 0);
                    return true;
                case 16:
                    boolean zX = x();
                    parcel2.writeNoException();
                    ClassLoader classLoader6 = zzc.a;
                    parcel2.writeInt(zX ? 1 : 0);
                    return true;
                case 17:
                    boolean zS = s();
                    parcel2.writeNoException();
                    ClassLoader classLoader7 = zzc.a;
                    parcel2.writeInt(zS ? 1 : 0);
                    return true;
                case 18:
                    boolean zT = t();
                    parcel2.writeNoException();
                    ClassLoader classLoader8 = zzc.a;
                    parcel2.writeInt(zT ? 1 : 0);
                    return true;
                case 19:
                    boolean zP1 = p1();
                    parcel2.writeNoException();
                    ClassLoader classLoader9 = zzc.a;
                    parcel2.writeInt(zP1 ? 1 : 0);
                    return true;
                case 20:
                    IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcel.readStrongBinder());
                    zzc.f(parcel);
                    t1(iObjectWrapperJ1);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    boolean zA = zzc.a(parcel);
                    zzc.f(parcel);
                    y(zA);
                    parcel2.writeNoException();
                    return true;
                case 22:
                    boolean zA2 = zzc.a(parcel);
                    zzc.f(parcel);
                    G(zA2);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    boolean zA3 = zzc.a(parcel);
                    zzc.f(parcel);
                    i1(zA3);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    boolean zA4 = zzc.a(parcel);
                    zzc.f(parcel);
                    y1(zA4);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    Intent intent = (Intent) zzc.b(parcel, Intent.CREATOR);
                    zzc.f(parcel);
                    c1(intent);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Intent intent2 = (Intent) zzc.b(parcel, Intent.CREATOR);
                    int i3 = parcel.readInt();
                    zzc.f(parcel);
                    l0(intent2, i3);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    IObjectWrapper iObjectWrapperJ12 = IObjectWrapper.Stub.J1(parcel.readStrongBinder());
                    zzc.f(parcel);
                    u1(iObjectWrapperJ12);
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    void G(boolean z);

    IFragmentWrapper Q();

    void c1(Intent intent);

    IFragmentWrapper g();

    int h();

    void i1(boolean z);

    IObjectWrapper l();

    void l0(Intent intent, int i);

    Bundle m();

    boolean o();

    boolean p();

    boolean p1();

    boolean q();

    IObjectWrapper r();

    boolean s();

    boolean s0();

    boolean t();

    void t1(IObjectWrapper iObjectWrapper);

    IObjectWrapper u();

    void u1(IObjectWrapper iObjectWrapper);

    boolean v();

    int w();

    boolean x();

    void y(boolean z);

    void y1(boolean z);

    String z();
}
