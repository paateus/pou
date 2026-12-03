package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface zae extends IInterface {
    void D0(Status status, ModuleInstallResponse moduleInstallResponse);

    void F0(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse);

    void X(Status status, ModuleInstallIntentResponse moduleInstallIntentResponse);

    void l1(Status status);
}
