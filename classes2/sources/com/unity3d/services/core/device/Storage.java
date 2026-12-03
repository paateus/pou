package com.unity3d.services.core.device;

import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import defpackage.bw;
import defpackage.d50;
import defpackage.dq2;
import defpackage.mg1;
import defpackage.nm0;
import defpackage.tv;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class Storage extends JsonStorage {
    public static final Companion Companion = new Companion(null);
    private static final mg1 onStorageEventCallbacks = dq2.a(tv.l());
    private final String _targetFileName;
    private final StorageManager.StorageType type;

    public Storage(String str, StorageManager.StorageType storageType) {
        str.getClass();
        storageType.getClass();
        this._targetFileName = str;
        this.type = storageType;
    }

    public synchronized boolean clearStorage() {
        clearData();
        return new File(this._targetFileName).delete();
    }

    public final StorageManager.StorageType getType() {
        return this.type;
    }

    public final synchronized boolean initStorage() {
        readStorage();
        super.initData();
        return true;
    }

    public synchronized boolean readStorage() {
        byte[] fileBytes;
        boolean z = false;
        try {
            try {
                fileBytes = Utilities.readFileBytes(new File(this._targetFileName));
            } catch (FileNotFoundException e) {
                DeviceLog.debug("Storage JSON file not found in local cache:", e);
            }
        } catch (Exception e2) {
            DeviceLog.debug("Failed to read storage JSON file:", e2);
        }
        if (fileBytes == null) {
            return false;
        }
        setData(new JSONObject(new String(fileBytes, zs.b)));
        z = true;
        return z;
    }

    public final synchronized void sendEvent(StorageEvent storageEvent, Object obj) {
        List list = (List) onStorageEventCallbacks.getValue();
        if (list.isEmpty()) {
            return;
        }
        storageEvent.getClass();
        StorageEventInfo storageEventInfo = new StorageEventInfo(storageEvent, this.type, obj);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((nm0) it.next()).invoke(storageEventInfo);
        }
    }

    public final synchronized boolean storageFileExists() {
        return new File(this._targetFileName).exists();
    }

    public synchronized boolean writeStorage() {
        File file = new File(this._targetFileName);
        if (getData() == null) {
            return false;
        }
        return Utilities.writeFile(file, getData().toString());
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final void addStorageEventCallback(nm0 nm0Var) {
            Object value;
            nm0Var.getClass();
            mg1 mg1Var = Storage.onStorageEventCallbacks;
            do {
                value = mg1Var.getValue();
            } while (!mg1Var.a(value, bw.j0((List) value, nm0Var)));
        }

        public final void removeStorageEventCallback(nm0 nm0Var) {
            Object value;
            nm0Var.getClass();
            mg1 mg1Var = Storage.onStorageEventCallbacks;
            do {
                value = mg1Var.getValue();
            } while (!mg1Var.a(value, bw.h0((List) value, nm0Var)));
        }

        private Companion() {
        }
    }
}
