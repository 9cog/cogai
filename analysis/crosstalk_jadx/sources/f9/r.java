package f9;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private static final p<g9.l> f8937a = new p<>(k9.o.c(), "ScheduleManager", g9.l.class, "NotificationModel");

    private static z8.h a(Context context) {
        z8.h c10 = z8.h.c(context);
        try {
            p<g9.l> pVar = f8937a;
            List<g9.l> d10 = pVar.d(context, "schedules");
            if (!d10.isEmpty()) {
                o(context, c10, d10);
                pVar.g(context, "schedules");
            }
            return c10;
        } catch (b9.a e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void b(Context context) {
        z8.h a10 = a(context);
        try {
            a10.p(context);
            a10.close();
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void c(Context context, Integer num) {
        z8.h a10 = a(context);
        try {
            a10.r(context, num);
            a10.close();
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void d(Context context, String str) {
        z8.h a10 = a(context);
        try {
            a10.t(context, str);
            a10.close();
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void e(Context context, String str) {
        z8.h a10 = a(context);
        try {
            a10.u(context, str);
            a10.close();
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void f(Context context) {
        z8.h a10 = a(context);
        try {
            a10.a(context);
            a10.close();
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static AlarmManager g(Context context) {
        return (AlarmManager) context.getSystemService("alarm");
    }

    public static g9.l h(Context context, Integer num) {
        z8.h a10 = a(context);
        try {
            Iterator<String> it = a10.h(context, num).values().iterator();
            if (!it.hasNext()) {
                a10.close();
                return null;
            }
            g9.l c10 = new g9.l().c(it.next());
            a10.close();
            return c10;
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean i(AlarmManager alarmManager) {
        boolean canScheduleExactAlarms;
        if (Build.VERSION.SDK_INT >= 31) {
            canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
            return canScheduleExactAlarms;
        }
        return true;
    }

    public static boolean j(Context context) {
        return i(g(context));
    }

    public static List<Integer> k(Context context) {
        z8.h a10 = a(context);
        try {
            Map<Integer, String> b10 = a10.b(context);
            a10.close();
            return new ArrayList(b10.keySet());
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static List<Integer> l(Context context, String str) {
        z8.h a10 = a(context);
        try {
            Map<Integer, String> i10 = a10.i(context, str);
            a10.close();
            return new ArrayList(i10.keySet());
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static List<Integer> m(Context context, String str) {
        z8.h a10 = a(context);
        try {
            ArrayList arrayList = new ArrayList(a10.l(context, str).keySet());
            a10.close();
            return arrayList;
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static List<g9.l> n(Context context) {
        ArrayList arrayList = new ArrayList();
        z8.h a10 = a(context);
        try {
            for (String str : a10.b(context).values()) {
                arrayList.add(new g9.l().c(str));
            }
            a10.close();
            return arrayList;
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static void o(Context context, z8.h hVar, List<g9.l> list) {
        for (g9.l lVar : list) {
            g9.g gVar = lVar.f9105k;
            hVar.v(context, gVar.f9071k, gVar.f9072l, gVar.f9079s, lVar.O());
        }
    }

    public static Boolean p(Context context, g9.l lVar) {
        z8.h a10 = a(context);
        try {
            a10.r(context, lVar.f9105k.f9071k);
            a10.close();
            return Boolean.TRUE;
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static Boolean q(Context context, g9.l lVar) {
        z8.h a10 = a(context);
        try {
            g9.g gVar = lVar.f9105k;
            a10.v(context, gVar.f9071k, gVar.f9072l, gVar.f9079s, lVar.O());
            a10.close();
            return Boolean.TRUE;
        } catch (Throwable th) {
            if (a10 != null) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
