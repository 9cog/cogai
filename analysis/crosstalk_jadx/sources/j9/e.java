package j9;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import f9.r;
import g9.l;
import g9.m;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.List;
import k9.i;
import me.carda.awesome_notifications.core.enumerators.h;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.enumerators.o;
/* loaded from: classes.dex */
public class e extends g<Calendar> {

    /* renamed from: m  reason: collision with root package name */
    public static String f10987m = "NotificationScheduler";

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f10988b;

    /* renamed from: c  reason: collision with root package name */
    private final o f10989c;

    /* renamed from: d  reason: collision with root package name */
    private final k f10990d;

    /* renamed from: e  reason: collision with root package name */
    private l f10991e;

    /* renamed from: f  reason: collision with root package name */
    private final Intent f10992f;

    /* renamed from: g  reason: collision with root package name */
    private Boolean f10993g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f10994h;

    /* renamed from: i  reason: collision with root package name */
    private long f10995i;

    /* renamed from: j  reason: collision with root package name */
    private long f10996j;

    /* renamed from: k  reason: collision with root package name */
    private final Calendar f10997k;

    /* renamed from: l  reason: collision with root package name */
    private final y8.c f10998l;

    private e(Context context, k kVar, o oVar, l lVar, Intent intent, boolean z9, y8.c cVar) {
        Boolean bool = Boolean.FALSE;
        this.f10993g = bool;
        this.f10994h = bool;
        this.f10995i = 0L;
        this.f10996j = 0L;
        this.f10988b = new WeakReference<>(context);
        this.f10994h = Boolean.valueOf(z9);
        this.f10989c = oVar;
        this.f10990d = kVar;
        this.f10991e = lVar;
        this.f10995i = System.nanoTime();
        this.f10992f = intent;
        this.f10998l = cVar;
        this.f10997k = k9.d.g().f(lVar.f9106l.f9109i);
        Integer num = lVar.f9105k.f9071k;
        if (num == null || num.intValue() < 0) {
            lVar.f9105k.f9071k = Integer.valueOf(i.c());
        }
    }

    private static void i(Context context, List<Integer> list) {
        AlarmManager g10 = r.g(context);
        Intent intent = new Intent(context, t8.a.f15589k);
        int i10 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        for (Integer num : list) {
            g10.cancel(PendingIntent.getBroadcast(context, num.intValue(), intent, i10));
        }
    }

    private static void j(Context context, Integer num) {
        r.g(context).cancel(PendingIntent.getBroadcast(context, num.intValue(), new Intent(context, t8.a.f15589k), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728));
    }

    public static void k(Context context) {
        i(context, r.k(context));
        r.b(context);
        r.f(context);
    }

    public static void l(Context context, l lVar) {
        j(context, lVar.f9105k.f9071k);
        r.p(context, lVar);
        r.f(context);
    }

    public static void m(Context context, Integer num) {
        j(context, num);
        r.c(context, num);
        r.f(context);
    }

    public static void n(Context context, String str) {
        i(context, r.l(context, str));
        r.d(context, str);
        r.f(context);
    }

    public static void o(Context context, String str) {
        i(context, r.m(context, str));
        r.e(context, str);
        r.f(context);
    }

    public static boolean q(Context context, Integer num) {
        if (num.intValue() >= 0) {
            return PendingIntent.getBroadcast(context, num.intValue(), new Intent(context, t8.a.f15589k), Build.VERSION.SDK_INT >= 31 ? 570425344 : 536870912) != null;
        }
        throw b9.b.e().c(f10987m, "INVALID_ARGUMENTS", "Scheduled notification Id is invalid", "arguments.invalid.notificationId");
    }

    public static void s(Context context) {
        List<Integer> k10 = r.k(context);
        if (k10.isEmpty()) {
            return;
        }
        for (Integer num : k10) {
            if (!q(context, num)) {
                l h10 = r.h(context, num);
                if (h10 == null) {
                    r.c(context, num);
                } else if (h10.f9106l.U().booleanValue()) {
                    t(context, h10, null, null);
                } else {
                    r.p(context, h10);
                }
            }
        }
    }

    public static void t(Context context, l lVar, Intent intent, y8.c cVar) {
        if (lVar == null) {
            throw b9.b.e().c(f10987m, "INVALID_ARGUMENTS", "Invalid notification content", "arguments.invalid.notificationModel");
        }
        lVar.Q(context);
        new e(context, t8.a.D(), lVar.f9105k.Z, lVar, intent, true, cVar).c(lVar);
    }

    public static void u(Context context, o oVar, l lVar, y8.c cVar) {
        if (lVar == null) {
            throw b9.b.e().c(f10987m, "INVALID_ARGUMENTS", "Invalid notification content", "arguments.invalid.notificationModel");
        }
        lVar.Q(context);
        new e(context, t8.a.D(), oVar, lVar, null, false, cVar).c(lVar);
    }

    private l v(Context context, l lVar, Calendar calendar) {
        if (calendar != null) {
            String O = lVar.O();
            Intent intent = new Intent(context, t8.a.f15589k);
            intent.setFlags(32);
            intent.putExtra("id", lVar.f9105k.f9071k);
            intent.putExtra("notificationJson", O);
            w(context, lVar, calendar, PendingIntent.getBroadcast(context, lVar.f9105k.f9071k.intValue(), intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728));
            return lVar;
        }
        return null;
    }

    private void w(Context context, l lVar, Calendar calendar, PendingIntent pendingIntent) {
        if (lVar.f9106l == null) {
            return;
        }
        AlarmManager g10 = r.g(context);
        long timeInMillis = calendar.getTimeInMillis();
        if (k9.c.a().b(lVar.f9106l.f9113m) && r.i(g10)) {
            if (lVar.f9105k.f9068e0 == h.Alarm) {
                g10.setAlarmClock(new AlarmManager.AlarmClockInfo(timeInMillis, pendingIntent), pendingIntent);
                return;
            } else if (!k9.c.a().b(lVar.f9106l.f9112l) || Build.VERSION.SDK_INT < 23) {
                g10.setExact(0, timeInMillis, pendingIntent);
                return;
            } else {
                g10.setExactAndAllowWhileIdle(0, timeInMillis, pendingIntent);
                return;
            }
        }
        m mVar = lVar.f9106l;
        if (mVar.f9114n == null) {
            mVar.f9114n = 0;
        }
        if (!k9.c.a().b(lVar.f9106l.f9112l) || Build.VERSION.SDK_INT < 23) {
            g10.setWindow(1, timeInMillis, lVar.f9106l.f9114n.intValue(), pendingIntent);
        } else {
            g10.setAndAllowWhileIdle(0, timeInMillis, pendingIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: p */
    public Calendar a() {
        if (this.f10991e != null) {
            if (!f9.e.h().i(this.f10988b.get(), this.f10991e.f9105k.f9072l)) {
                throw b9.b.e().c(f10987m, "INVALID_ARGUMENTS", "Channel '" + this.f10991e.f9105k.f9072l + "' do not exist or is disabled", "insufficientPermissions.channel." + this.f10991e.f9105k.f9072l);
            }
            l lVar = this.f10991e;
            if (lVar.f9106l == null) {
                return null;
            }
            this.f10993g = Boolean.valueOf(lVar.f9105k.V(this.f10990d, this.f10989c));
            Calendar S = this.f10991e.f9106l.S(this.f10997k);
            if (S != null) {
                l v9 = v(this.f10988b.get(), this.f10991e, S);
                this.f10991e = v9;
                if (v9 != null) {
                    this.f10993g = Boolean.TRUE;
                }
                return S;
            }
            l(this.f10988b.get(), this.f10991e);
            e9.a.a(f10987m, "Date is not more valid. (" + k9.d.g().j() + ")");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: r */
    public Calendar e(Calendar calendar) {
        if (this.f10991e != null) {
            if (calendar != null && this.f10993g.booleanValue()) {
                r.q(this.f10988b.get(), this.f10991e);
                if (!this.f10994h.booleanValue()) {
                    w8.a.c().g(this.f10988b.get(), new h9.b(this.f10991e.f9105k, this.f10992f));
                    e9.a.a(f10987m, "Scheduled created");
                }
                r.f(this.f10988b.get());
                if (this.f10996j == 0) {
                    this.f10996j = System.nanoTime();
                }
                if (t8.a.f15586h.booleanValue()) {
                    long j10 = (this.f10996j - this.f10995i) / 1000000;
                    String str = f10987m;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Notification ");
                    sb.append(this.f10994h.booleanValue() ? "rescheduled" : "scheduled");
                    sb.append(" in ");
                    sb.append(j10);
                    sb.append("ms");
                    e9.a.a(str, sb.toString());
                }
                return calendar;
            }
            r.p(this.f10988b.get(), this.f10991e);
            j(this.f10988b.get(), this.f10991e.f9105k.f9071k);
            e9.a.a(f10987m, "Scheduled removed");
            r.f(this.f10988b.get());
        }
        if (this.f10996j == 0) {
            this.f10996j = System.nanoTime();
        }
        if (t8.a.f15586h.booleanValue()) {
            String str2 = f10987m;
            e9.a.a(str2, "Notification schedule removed in " + ((this.f10996j - this.f10995i) / 1000000) + "ms");
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: x */
    public void h(Calendar calendar, b9.a aVar) {
        y8.c cVar = this.f10998l;
        if (cVar != null) {
            cVar.a(aVar != null, aVar);
        }
    }
}
