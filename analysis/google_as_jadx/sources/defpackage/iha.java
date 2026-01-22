package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: iha  reason: default package */
/* loaded from: classes.dex */
public final class iha implements jyj {
    public final hvn a;
    private final Context b;
    private final iez c;
    private final AtomicLong d = new AtomicLong();
    private final AtomicLong e = new AtomicLong();

    public iha(Context context, iez iezVar, hvn hvnVar) {
        this.b = context;
        this.c = iezVar;
        this.a = hvnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // defpackage.jyj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j) {
        ConnectivityManager connectivityManager;
        hvs hvsVar;
        NetworkInfo networkInfo = null;
        try {
            connectivityManager = (ConnectivityManager) this.b.getSystemService("connectivity");
        } catch (SecurityException unused) {
            iey.d("%s: Couldn't retrieve ConnectivityManager.", "NetworkUsageMonitor");
            connectivityManager = null;
        }
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        }
        if (networkInfo == null) {
            iey.d("%s: Fail to get network type ", "NetworkUsageMonitor");
        } else if (networkInfo.getType() != 1 && networkInfo.getType() != 9 && networkInfo.getType() != 17) {
            this.e.getAndAdd(j);
            hvsVar = this.a.c;
            if (hvsVar == null) {
                hvsVar = hvs.a;
            }
            String str = hvsVar.c;
            this.d.get();
            this.e.get();
            int i = iey.a;
        }
        this.d.getAndAdd(j);
        hvsVar = this.a.c;
        if (hvsVar == null) {
        }
        String str2 = hvsVar.c;
        this.d.get();
        this.e.get();
        int i2 = iey.a;
    }

    @Override // defpackage.jyj
    public final void b() {
        AtomicLong atomicLong = this.e;
        mns builder = this.a.toBuilder();
        long andSet = atomicLong.getAndSet(0L);
        if (!builder.b.isMutable()) {
            builder.o();
        }
        hvn hvnVar = (hvn) builder.b;
        hvnVar.b |= 16;
        hvnVar.g = andSet;
        long andSet2 = this.d.getAndSet(0L);
        if (!builder.b.isMutable()) {
            builder.o();
        }
        iez iezVar = this.c;
        hvn hvnVar2 = (hvn) builder.b;
        hvnVar2.b |= 32;
        hvnVar2.h = andSet2;
        knj.E(iezVar.e((hvn) builder.m()), new igz(this), lzj.a);
    }
}
