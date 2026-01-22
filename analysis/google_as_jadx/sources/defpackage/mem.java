package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: mem  reason: default package */
/* loaded from: classes.dex */
public final class mem {
    public final List a = new ArrayList();
    final mpe b;
    public final /* synthetic */ nzn c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List, java.lang.Object] */
    public mem(nzn nznVar, mpe mpeVar) {
        this.c = nznVar;
        this.b = mpeVar;
        synchronized (mpeVar.b) {
            if (mpeVar.b.isEmpty()) {
                Object obj = mpeVar.c;
                Context context = (Context) obj;
                context.registerReceiver((BroadcastReceiver) mpeVar.a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            mpeVar.b.add(this);
        }
    }
}
