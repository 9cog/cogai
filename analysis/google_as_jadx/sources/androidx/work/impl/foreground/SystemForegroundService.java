package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import java.util.UUID;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SystemForegroundService extends abe implements avo {
    public static final String a = apt.a("SystemFgService");
    avp b;
    NotificationManager c;
    private boolean d;

    private final void e() {
        this.c = (NotificationManager) getApplicationContext().getSystemService("notification");
        avp avpVar = new avp(getApplicationContext());
        this.b = avpVar;
        if (avpVar.h != null) {
            apt.b();
            Log.e(avp.a, "A callback already exists.");
            return;
        }
        avpVar.h = this;
    }

    @Override // defpackage.avo
    public final void a(int i) {
        this.c.cancel(i);
    }

    @Override // defpackage.avo
    public final void b(int i, Notification notification) {
        this.c.notify(i, notification);
    }

    @Override // defpackage.avo
    public final void c(int i, int i2, Notification notification) {
        wn.Q(this, i, notification, i2);
    }

    @Override // defpackage.avo
    public final void d() {
        this.d = true;
        apt.b();
        stopForeground(true);
        stopSelf();
    }

    @Override // defpackage.abe, android.app.Service
    public final void onCreate() {
        super.onCreate();
        e();
    }

    @Override // defpackage.abe, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.b.c();
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.d) {
            apt.b();
            Log.i(a, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.b.c();
            e();
            this.d = false;
        }
        if (intent != null) {
            avp avpVar = this.b;
            String action = intent.getAction();
            if ("ACTION_START_FOREGROUND".equals(action)) {
                apt.b();
                String str = avp.a;
                Objects.toString(intent);
                Log.i(str, "Started foreground service ".concat(intent.toString()));
                avpVar.i.n(new avn(avpVar, intent.getStringExtra("KEY_WORKSPEC_ID")));
                avpVar.b(intent);
                return 3;
            } else if ("ACTION_NOTIFY".equals(action)) {
                avpVar.b(intent);
                return 3;
            } else if ("ACTION_CANCEL_WORK".equals(action)) {
                apt.b();
                String str2 = avp.a;
                Objects.toString(intent);
                Log.i(str2, "Stopping foreground work for ".concat(intent.toString()));
                String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
                    ask askVar = avpVar.b;
                    UUID fromString = UUID.fromString(stringExtra);
                    ogo.e(fromString, "id");
                    xm xmVar = askVar.c.i;
                    ?? r5 = askVar.j.d;
                    ogo.d(r5, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
                    aaw.f(xmVar, "CancelWorkById", r5, new axp(askVar, fromString, 1));
                    return 3;
                }
                return 3;
            } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
                apt.b();
                Log.i(avp.a, "Stopping foreground service");
                avo avoVar = avpVar.h;
                if (avoVar != null) {
                    avoVar.d();
                    return 3;
                }
                return 3;
            } else {
                return 3;
            }
        }
        return 3;
    }

    public final void onTimeout(int i) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.b.d(2048);
    }

    public final void onTimeout(int i, int i2) {
        this.b.d(i2);
    }
}
