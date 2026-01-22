package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.SpannedString;
import com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobDatabase;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mpe  reason: default package */
/* loaded from: classes.dex */
public final class mpe {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mpe(Context context, String str, eqc eqcVar, String str2) {
        this.d = context;
        this.b = str;
        this.a = eqcVar;
        this.c = str2;
    }

    public final boolean a() {
        NetworkCapabilities networkCapabilities;
        BitSet bitSet = (BitSet) this.a;
        boolean isEmpty = bitSet.isEmpty();
        Object obj = this.b;
        Object obj2 = this.c;
        if (isEmpty && ((BitSet) obj).isEmpty() && ((BitSet) obj2).isEmpty()) {
            return true;
        }
        mpe mpeVar = (mpe) this.d;
        if (tx.b((Context) mpeVar.c, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            Network activeNetwork = ((ConnectivityManager) mpeVar.d).getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = ((ConnectivityManager) mpeVar.d).getNetworkCapabilities(activeNetwork)) != null) {
                int nextSetBit = bitSet.nextSetBit(0);
                while (true) {
                    if (nextSetBit >= 0) {
                        if (!networkCapabilities.hasCapability(nextSetBit)) {
                            break;
                        }
                        nextSetBit = bitSet.nextSetBit(nextSetBit + 1);
                    } else {
                        BitSet bitSet2 = (BitSet) obj;
                        int nextSetBit2 = bitSet2.nextSetBit(0);
                        while (true) {
                            if (nextSetBit2 >= 0) {
                                if (networkCapabilities.hasCapability(nextSetBit2)) {
                                    break;
                                }
                                nextSetBit2 = bitSet2.nextSetBit(nextSetBit2 + 1);
                            } else {
                                BitSet bitSet3 = (BitSet) obj2;
                                if (bitSet3.isEmpty()) {
                                    return true;
                                }
                                for (int nextSetBit3 = bitSet3.nextSetBit(0); nextSetBit3 >= 0; nextSetBit3 = bitSet3.nextSetBit(nextSetBit3 + 1)) {
                                    if (networkCapabilities.hasTransport(nextSetBit3)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        throw new IllegalStateException("Attempting to determine connectivity without the ACCESS_NETWORK_STATE permission.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final nim b(nko nkoVar, ogl oglVar, nkq nkqVar, nkz nkzVar, nkv nkvVar, kzi kziVar) {
        hgz.ab(true, "Cross-User channel must not be used with the current UserHandle.");
        nha nhaVar = new nha(nkoVar, (Context) this.d, oglVar);
        nld nldVar = nhaVar.b;
        ?? r5 = this.c;
        a.x(r5, "mainThreadExecutor");
        nldVar.c = r5;
        nld nldVar2 = nhaVar.b;
        Object obj = this.b;
        a.x(obj, "scheduledExecutorService");
        nldVar2.d = new nqu(obj);
        nhaVar.a.c(this.b);
        nhaVar.a.d(this.a);
        nhaVar.b.f = nkqVar;
        nhaVar.f(nkzVar);
        nhaVar.e(nkvVar);
        nhaVar.h(new ngx());
        nhaVar.g(ngg.a());
        nhaVar.d(1L, TimeUnit.MINUTES);
        if (kziVar.e()) {
            nhaVar.d(((Long) kziVar.b()).longValue(), TimeUnit.SECONDS);
        }
        return nhaVar.a();
    }

    public mpe(Context context, Executor executor, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        this.d = context;
        this.c = executor;
        this.b = scheduledExecutorService;
        this.a = scheduledExecutorService2;
    }

    public mpe(mqr mqrVar, Object obj, mqr mqrVar2, Object obj2) {
        this.c = mqrVar;
        this.a = obj;
        this.d = mqrVar2;
        this.b = obj2;
    }

    public mpe(Context context, byte[] bArr) {
        ogo.e(context, "context");
        BlobDatabase blobDatabase = (BlobDatabase) xf.f(context, BlobDatabase.class, "ChronicleBlobStore").a();
        this.c = blobDatabase;
        jeu z = blobDatabase.z();
        this.a = z;
        ico icoVar = new ico((char[]) null, (byte[]) null);
        this.b = icoVar;
        this.d = new jes(obr.aW(new jeo[]{new jfh(z), new jfe(icoVar)}));
    }

    public mpe(mdi mdiVar) {
        mpe mpeVar = mdiVar.d;
        hgz.at(mpeVar);
        this.d = mpeVar;
        BitSet bitSet = new BitSet(mdiVar.a.size());
        this.a = bitSet;
        bitSet.or(mdiVar.a);
        BitSet bitSet2 = new BitSet(mdiVar.b.size());
        this.b = bitSet2;
        bitSet2.or(mdiVar.b);
        BitSet bitSet3 = new BitSet(mdiVar.c.size());
        this.c = bitSet3;
        bitSet3.or(mdiVar.c);
    }

    public mpe(Context context) {
        this.b = new ArrayList();
        this.a = new mdh(this);
        this.c = context;
        this.d = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public mpe(CharSequence charSequence, uu uuVar, mkc mkcVar, Bundle bundle) {
        this.b = SpannedString.valueOf(charSequence);
        this.c = uuVar;
        this.d = mkcVar == null ? new mkc(null, null, true) : mkcVar;
        this.a = bundle;
    }
}
