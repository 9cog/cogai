package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.Objects;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ath  reason: default package */
/* loaded from: classes.dex */
final class ath {
    public static final /* synthetic */ int a = 0;

    static {
        apt.a("Alarms");
    }

    public static void a(Context context, awe aweVar, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, ati.c(context, aweVar), 603979776);
        if (service != null && alarmManager != null) {
            apt.b();
            Objects.toString(aweVar);
            alarmManager.cancel(service);
        }
    }

    public static void b(Context context, WorkDatabase workDatabase, awe aweVar, long j) {
        avz B = workDatabase.B();
        avy h = ann.h(B, aweVar);
        if (h != null) {
            a(context, aweVar, h.c);
            c(context, aweVar, h.c, j);
            return;
        }
        final bdx bdxVar = new bdx(workDatabase, (byte[]) null);
        Object f = ((agp) bdxVar.a).f(new Callable() { // from class: axt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(wo.s((WorkDatabase) bdx.this.a, "next_alarm_manager_id"));
            }
        });
        ogo.d(f, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        int intValue = ((Number) f).intValue();
        B.a(ann.g(aweVar, intValue));
        c(context, aweVar, intValue, j);
    }

    private static void c(Context context, awe aweVar, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, ati.c(context, aweVar), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
