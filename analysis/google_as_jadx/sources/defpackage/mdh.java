package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.IdentityHashMap;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mdh  reason: default package */
/* loaded from: classes.dex */
public final class mdh extends BroadcastReceiver {
    final /* synthetic */ mpe a;

    public mdh(mpe mpeVar) {
        this.a = mpeVar;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List, java.lang.Object] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            synchronized (this.a.b) {
                for (mem memVar : this.a.b) {
                    synchronized (memVar.c.b) {
                        Iterator it = memVar.a.iterator();
                        while (it.hasNext()) {
                            mer merVar = (mer) it.next();
                            if (nzn.e(merVar)) {
                                it.remove();
                                memVar.c.c.execute(merVar);
                            }
                        }
                        if (memVar.a.isEmpty()) {
                            mpe mpeVar = memVar.b;
                            synchronized (mpeVar.b) {
                                mpeVar.b.remove(memVar);
                                if (mpeVar.b.isEmpty()) {
                                    ((Context) mpeVar.c).unregisterReceiver((BroadcastReceiver) mpeVar.a);
                                }
                            }
                            ((IdentityHashMap) memVar.c.b).remove(memVar.b);
                        }
                        if (((IdentityHashMap) memVar.c.b).isEmpty()) {
                            for (pac pacVar : memVar.c.a) {
                                pacVar.l();
                            }
                        }
                    }
                }
            }
        }
    }
}
