package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: edx  reason: default package */
/* loaded from: classes.dex */
public final class edx extends BroadcastReceiver implements edc {
    public static final lph a = flf.a;
    public final Context d;
    public final List b = new CopyOnWriteArrayList();
    public final AtomicInteger c = new AtomicInteger(0);
    private final ede e = new edw(this);

    public edx(Context context) {
        this.d = context;
    }

    @Override // defpackage.edc
    public final int a() {
        return this.c.get();
    }

    @Override // defpackage.edc
    public final ede b() {
        return this.e;
    }

    @Override // defpackage.edc
    public final synchronized void c(edb edbVar) {
        if (!this.b.contains(edbVar)) {
            if (this.b.isEmpty()) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addDataScheme("package");
                this.d.registerReceiver(this, intentFilter);
            }
            this.b.add(edbVar);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, final Intent intent) {
        dwy.e(new Runnable() { // from class: edv
            @Override // java.lang.Runnable
            public final void run() {
                edx edxVar = edx.this;
                edxVar.c.incrementAndGet();
                Intent intent2 = intent;
                ((lpe) edx.a.m().j("com/google/android/apps/miphone/aiai/common/config/impl/PackageInfoManagerImpl", "notifyListeners", 86, "PackageInfoManagerImpl.java")).G("Package update: %s %s", intent2.getAction(), intent2.getDataString());
                for (edb edbVar : edxVar.b) {
                    edbVar.a();
                }
            }
        });
    }
}
