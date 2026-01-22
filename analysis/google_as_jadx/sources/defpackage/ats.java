package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ats  reason: default package */
/* loaded from: classes.dex */
public final class ats implements aqt {
    public static final String a = apt.a("SystemAlarmDispatcher");
    final Context b;
    public final ayk c;
    public final arh d;
    public final ask e;
    final ati f;
    final List g;
    Intent h;
    public atq i;
    final anm j;
    public final csx k;
    private final arn l;

    public ats(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        arn g = abo.g();
        this.l = g;
        ask c = ask.c(context);
        this.e = c;
        aaw aawVar = c.c.h;
        this.f = new ati(applicationContext, g);
        this.c = new ayk(c.c.j);
        arh arhVar = c.f;
        this.d = arhVar;
        anm anmVar = c.j;
        this.j = anmVar;
        this.k = new csx(arhVar, anmVar);
        arhVar.a(this);
        this.g = new ArrayList();
        this.h = null;
    }

    public static final void e() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.aqt
    public final void a(awe aweVar, boolean z) {
        String str = ati.a;
        Intent intent = new Intent(this.b, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        ati.f(intent, aweVar);
        this.j.a.execute(new atp(this, intent, 0));
    }

    public final void b() {
        apt.b();
        this.d.b(this);
        this.i = null;
    }

    public final void c() {
        e();
        PowerManager.WakeLock a2 = ayd.a(this.b, "ProcessCommand");
        try {
            a2.acquire();
            this.e.j.n(new ato(this));
        } finally {
            a2.release();
        }
    }

    public final void d(Intent intent, int i) {
        apt.b();
        Objects.toString(intent);
        e();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            apt.b();
            Log.w(a, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            e();
            synchronized (this.g) {
                for (Intent intent2 : this.g) {
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(intent2.getAction())) {
                        return;
                    }
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.g) {
            boolean isEmpty = this.g.isEmpty();
            this.g.add(intent);
            if (isEmpty) {
                c();
            }
        }
    }
}
