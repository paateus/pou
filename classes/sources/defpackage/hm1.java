package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class hm1 {
    private final CopyOnWriteArrayList<wp> cancellables = new CopyOnWriteArrayList<>();
    private lm0 enabledChangedCallback;
    private boolean isEnabled;

    public hm1(boolean z) {
        this.isEnabled = z;
    }

    public final void addCancellable(wp wpVar) {
        wpVar.getClass();
        this.cancellables.add(wpVar);
    }

    public final lm0 getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(zj zjVar) {
        zjVar.getClass();
    }

    public void handleOnBackStarted(zj zjVar) {
        zjVar.getClass();
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((wp) it.next()).cancel();
        }
    }

    public final void removeCancellable(wp wpVar) {
        wpVar.getClass();
        this.cancellables.remove(wpVar);
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        lm0 lm0Var = this.enabledChangedCallback;
        if (lm0Var != null) {
            lm0Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(lm0 lm0Var) {
        this.enabledChangedCallback = lm0Var;
    }

    public void handleOnBackCancelled() {
    }
}
