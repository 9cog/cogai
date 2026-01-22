package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SystemAlarmService extends abe implements atq {
    private static final String a = apt.a("SystemAlarmService");
    private ats b;
    private boolean c;

    private final void b() {
        ats atsVar = new ats(this);
        this.b = atsVar;
        if (atsVar.i != null) {
            apt.b();
            Log.e(ats.a, "A completion listener for SystemAlarmDispatcher already exists.");
            return;
        }
        atsVar.i = this;
    }

    @Override // defpackage.atq
    public final void a() {
        this.c = true;
        apt.b();
        String str = ayd.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (aye.a) {
            linkedHashMap.putAll(aye.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                apt.b();
                Log.w(ayd.a, "WakeLock held for ".concat(String.valueOf(str2)));
            }
        }
        stopSelf();
    }

    @Override // defpackage.abe, android.app.Service
    public final void onCreate() {
        super.onCreate();
        b();
        this.c = false;
    }

    @Override // defpackage.abe, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.b();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.c) {
            apt.b();
            Log.i(a, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.b.b();
            b();
            this.c = false;
        }
        if (intent != null) {
            this.b.d(intent, i2);
            return 3;
        }
        return 3;
    }
}
