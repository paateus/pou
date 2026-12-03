package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import defpackage.zr3;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l {
    public final File a;
    public final j b;
    public final i d;
    public a f;
    public final HashMap c = new HashMap();
    public final HashMap e = new HashMap();

    public l(File file, j jVar) {
        this.a = file;
        this.b = jVar;
        this.d = new i(file);
        ConditionVariable conditionVariable = new ConditionVariable();
        new k(this, conditionVariable).start();
        conditionVariable.block();
    }

    public final synchronized m a(String str, long j) {
        String str2;
        m mVarA;
        try {
            a aVar = this.f;
            if (aVar != null) {
                throw aVar;
            }
            h hVar = (h) this.d.a.get(str);
            if (hVar == null) {
                str2 = str;
                mVarA = new m(str2, j, -1L, -9223372036854775807L, null);
            } else {
                str2 = str;
                while (true) {
                    mVarA = hVar.a(j);
                    if (!mVarA.d || mVarA.e.length() == mVarA.c) {
                        break;
                    }
                    a();
                }
            }
            if (!mVarA.d) {
                if (this.c.containsKey(str2)) {
                    return null;
                }
                this.c.put(str2, mVarA);
                return mVarA;
            }
            h hVar2 = (h) this.d.a.get(str2);
            if (!hVar2.c.remove(mVarA)) {
                throw new IllegalStateException();
            }
            int i = hVar2.a;
            if (!mVarA.d) {
                throw new IllegalStateException();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            File parentFile = mVarA.e.getParentFile();
            long j2 = mVarA.b;
            Pattern pattern = m.g;
            File file = new File(parentFile, i + "." + j2 + "." + jCurrentTimeMillis + ".v3.exo");
            m mVar = new m(mVarA.a, mVarA.b, mVarA.c, jCurrentTimeMillis, file);
            if (!mVarA.e.renameTo(file)) {
                throw new a("Renaming of " + mVarA.e + " to " + file + " failed.");
            }
            hVar2.c.add(mVar);
            ArrayList arrayList = (ArrayList) this.e.get(mVarA.a);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    j jVar = (j) arrayList.get(size);
                    jVar.a.remove(mVarA);
                    jVar.b -= mVarA.c;
                    jVar.a.add(mVar);
                    jVar.b += mVar.c;
                    jVar.a(this, 0L);
                }
            }
            j jVar2 = this.b;
            jVar2.a.remove(mVarA);
            jVar2.b -= mVarA.c;
            jVar2.a.add(mVar);
            jVar2.b += mVar.c;
            jVar2.a(this, 0L);
            return mVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(m mVar) {
        if (mVar != this.c.remove(mVar.a)) {
            throw new IllegalStateException();
        }
        notifyAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(l lVar) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2;
        File[] fileArrListFiles;
        BufferedInputStream bufferedInputStream;
        if (!lVar.a.exists()) {
            lVar.a.mkdirs();
            return;
        }
        i iVar = lVar.d;
        if (!iVar.f) {
            DataInputStream dataInputStream3 = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(iVar.c.a());
                    dataInputStream = new DataInputStream(bufferedInputStream);
                    try {
                    } catch (FileNotFoundException unused) {
                        if (dataInputStream != null) {
                            z.a(dataInputStream);
                        }
                        com.fyber.inneractive.sdk.player.exoplayer2.util.c cVar = iVar.c;
                        cVar.a.delete();
                        cVar.b.delete();
                        iVar.a.clear();
                        iVar.b.clear();
                        fileArrListFiles = lVar.a.listFiles();
                        if (fileArrListFiles == null) {
                        }
                    } catch (IOException e) {
                        e = e;
                        Log.e("CachedContentIndex", "Error reading cache content index file.", e);
                        if (dataInputStream != null) {
                            z.a(dataInputStream);
                        }
                        com.fyber.inneractive.sdk.player.exoplayer2.util.c cVar2 = iVar.c;
                        cVar2.a.delete();
                        cVar2.b.delete();
                        iVar.a.clear();
                        iVar.b.clear();
                        fileArrListFiles = lVar.a.listFiles();
                        if (fileArrListFiles == null) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (dataInputStream2 != null) {
                        z.a(dataInputStream2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
                dataInputStream = null;
            } catch (IOException e2) {
                e = e2;
                dataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (dataInputStream.readInt() == 1) {
                int i = dataInputStream.readInt() & 1;
                Cipher cipher = iVar.d;
                if (i != 0) {
                    if (cipher != null) {
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            iVar.d.init(2, iVar.e, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, iVar.d));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e4) {
                            e = e4;
                            throw new IllegalStateException(e);
                        }
                    }
                } else if (cipher != null) {
                    iVar.f = true;
                }
                try {
                    int i2 = dataInputStream.readInt();
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        int i5 = dataInputStream.readInt();
                        String utf = dataInputStream.readUTF();
                        h hVar = new h(i5, utf, dataInputStream.readLong());
                        iVar.a.put(utf, hVar);
                        iVar.b.put(i5, utf);
                        int iHashCode = utf.hashCode();
                        long j = hVar.d;
                        i3 += ((iHashCode + (i5 * 31)) * 31) + ((int) (j ^ (j >>> 32)));
                    }
                    if (dataInputStream.readInt() == i3) {
                        z.a(dataInputStream);
                        fileArrListFiles = lVar.a.listFiles();
                        if (fileArrListFiles == null) {
                            return;
                        }
                        for (File file : fileArrListFiles) {
                            if (!file.getName().equals("cached_content_index.exi")) {
                                m mVarA = file.length() > 0 ? m.a(file, lVar.d) : null;
                                if (mVarA != null) {
                                    lVar.a(mVarA);
                                } else {
                                    file.delete();
                                }
                            }
                        }
                        lVar.d.a();
                        lVar.d.b();
                        return;
                    }
                    z.a(dataInputStream);
                    com.fyber.inneractive.sdk.player.exoplayer2.util.c cVar22 = iVar.c;
                    cVar22.a.delete();
                    cVar22.b.delete();
                    iVar.a.clear();
                    iVar.b.clear();
                    fileArrListFiles = lVar.a.listFiles();
                    if (fileArrListFiles == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataInputStream3 = dataInputStream;
                    dataInputStream2 = dataInputStream3;
                    if (dataInputStream2 != null) {
                    }
                    throw th;
                }
            }
            z.a(dataInputStream);
            com.fyber.inneractive.sdk.player.exoplayer2.util.c cVar222 = iVar.c;
            cVar222.a.delete();
            cVar222.b.delete();
            iVar.a.clear();
            iVar.b.clear();
            fileArrListFiles = lVar.a.listFiles();
            if (fileArrListFiles == null) {
            }
        } else {
            zr3.a();
        }
    }

    public final void a(m mVar) {
        i iVar = this.d;
        String str = mVar.a;
        h hVarA = (h) iVar.a.get(str);
        if (hVarA == null) {
            hVarA = iVar.a(str, -1L);
        }
        hVarA.c.add(mVar);
        ArrayList arrayList = (ArrayList) this.e.get(mVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j jVar = (j) arrayList.get(size);
                jVar.a.add(mVar);
                jVar.b += mVar.c;
                jVar.a(this, 0L);
            }
        }
        j jVar2 = this.b;
        jVar2.a.add(mVar);
        jVar2.b += mVar.c;
        jVar2.a(this, 0L);
    }

    public final void a(g gVar, boolean z) throws Throwable {
        h hVar = (h) this.d.a.get(gVar.a);
        if (hVar == null || !hVar.c.remove(gVar)) {
            return;
        }
        gVar.e.delete();
        if (z && hVar.c.isEmpty()) {
            i iVar = this.d;
            h hVar2 = (h) iVar.a.remove(hVar.b);
            if (hVar2 != null) {
                if (hVar2.c.isEmpty()) {
                    iVar.b.remove(hVar2.a);
                    iVar.f = true;
                } else {
                    zr3.a();
                    return;
                }
            }
            this.d.b();
        }
        ArrayList arrayList = (ArrayList) this.e.get(gVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j jVar = (j) arrayList.get(size);
                jVar.a.remove(gVar);
                jVar.b -= gVar.c;
            }
        }
        j jVar2 = this.b;
        jVar2.a.remove(gVar);
        jVar2.b -= gVar.c;
    }

    public final void a() throws Throwable {
        LinkedList linkedList = new LinkedList();
        Iterator it = this.d.a.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((h) it.next()).c.iterator();
            while (it2.hasNext()) {
                g gVar = (g) it2.next();
                if (gVar.e.length() != gVar.c) {
                    linkedList.add(gVar);
                }
            }
        }
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            a((g) it3.next(), false);
        }
        this.d.a();
        this.d.b();
    }

    public final synchronized long a(String str) {
        h hVar;
        hVar = (h) this.d.a.get(str);
        return hVar == null ? -1L : hVar.d;
    }
}
