package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface f04 {
    default void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    void onActivityDestroyed(Activity activity);

    void onActivityPaused(Activity activity);

    void onActivityResumed(Activity activity);

    default void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    default void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    default void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
