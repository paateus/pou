package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import defpackage.i81;
import defpackage.lm0;
import defpackage.uv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetIsAdActivity {
    private final g81 activities$delegate;
    private final SessionRepository sessionRepository;

    public AndroidGetIsAdActivity(SessionRepository sessionRepository) {
        sessionRepository.getClass();
        this.sessionRepository = sessionRepository;
        this.activities$delegate = i81.a(new lm0() { // from class: g8
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidGetIsAdActivity.a(this.a);
            }
        });
    }

    public static List a(AndroidGetIsAdActivity androidGetIsAdActivity) {
        List<ByteString> observableAndroidActivitiesList = androidGetIsAdActivity.sessionRepository.getNativeConfiguration().getObservableAndroidActivitiesList();
        observableAndroidActivitiesList.getClass();
        List<ByteString> list = observableAndroidActivitiesList;
        ArrayList arrayList = new ArrayList(uv.w(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            byte[] byteArray = ((ByteString) it.next()).toByteArray();
            arrayList.add(uo.v(Arrays.copyOf(byteArray, byteArray.length)));
        }
        return arrayList;
    }

    private final List<uo> getActivities() {
        return (List) this.activities$delegate.getValue();
    }

    public final boolean invoke(String str) {
        str.getClass();
        return getActivities().contains(uo.f(StringExtensionsKt.getSHA256Hash(str)));
    }
}
