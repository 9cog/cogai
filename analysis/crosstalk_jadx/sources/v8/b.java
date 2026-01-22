package v8;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import k9.o;
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    public static String f15792b = "AwesomeEventsReceiver";

    /* renamed from: c  reason: collision with root package name */
    private static boolean f15793c = false;

    /* renamed from: d  reason: collision with root package name */
    private static b f15794d;

    /* renamed from: e  reason: collision with root package name */
    static List<d9.e> f15795e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    static List<d9.a> f15796f = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    protected final o f15797a;

    private b(o oVar) {
        this.f15797a = oVar;
    }

    public static b c() {
        if (f15794d == null) {
            f15794d = new b(o.c());
        }
        return f15794d;
    }

    private void f(String str, h9.a aVar) {
        boolean z9;
        if (t8.a.f15586h.booleanValue() && f15795e.isEmpty()) {
            String str2 = f15792b;
            e9.a.e(str2, "New event " + str + " ignored, as there is no listeners waiting for new action events");
        }
        loop0: while (true) {
            for (d9.a aVar2 : f15796f) {
                z9 = z9 || aVar2.a(str, aVar);
            }
        }
        if (z9) {
            return;
        }
        for (d9.a aVar3 : f15796f) {
            aVar3.d(str, aVar);
        }
    }

    private void g(String str, h9.b bVar) {
        if (t8.a.f15586h.booleanValue() && f15795e.isEmpty()) {
            String str2 = f15792b;
            e9.a.e(str2, "New event " + str + " ignored, as there is no listeners waiting for new notification events");
        }
        for (d9.e eVar : f15795e) {
            eVar.c(str, bVar);
        }
    }

    private void h(Context context, h9.a aVar) {
        try {
            aVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New background silent action event");
            }
            f("silentAction", aVar);
        } catch (Exception e10) {
            throw b9.b.e().b(f15792b, "EVENT_EXCEPTION", "unexpectedError", e10);
        }
    }

    private void i(Context context, h9.a aVar) {
        try {
            aVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New notification action event");
            }
            f("defaultAction", aVar);
        } catch (Exception e10) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, String.format("%s", e10.getMessage()));
            }
            e10.printStackTrace();
        }
    }

    private void j(Context context, h9.b bVar) {
        try {
            bVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New notification creation event");
            }
            g("notificationCreated", bVar);
        } catch (Exception e10) {
            throw b9.b.e().b(f15792b, "EVENT_EXCEPTION", "unexpectedError", e10);
        }
    }

    private void k(Context context, h9.a aVar) {
        try {
            aVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New notification dismiss event");
            }
            f("notificationDismissed", aVar);
        } catch (Exception e10) {
            throw b9.b.e().b(f15792b, "EVENT_EXCEPTION", "unexpectedError", e10);
        }
    }

    private void l(Context context, h9.b bVar) {
        try {
            bVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New notification display event");
            }
            g("notificationDisplayed", bVar);
        } catch (Exception e10) {
            throw b9.b.e().b(f15792b, "EVENT_EXCEPTION", "unexpectedError", e10);
        }
    }

    private void m(Context context, h9.a aVar) {
        try {
            aVar.Q(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, "New silent action event");
            }
            f("silentAction", aVar);
        } catch (Exception e10) {
            throw b9.b.e().b(f15792b, "EVENT_EXCEPTION", "unexpectedError", e10);
        }
    }

    public void a(Context context, String str, h9.a aVar) {
        if (f15795e.isEmpty()) {
            if (t8.a.f15586h.booleanValue()) {
                String str2 = f15792b;
                e9.a.e(str2, "New event " + str + " ignored, as there is no listeners waiting for new action events");
                return;
            }
            return;
        }
        char c10 = 65535;
        try {
            switch (str.hashCode()) {
                case -1368808637:
                    if (str.equals("broadcast.awesome_notifications.DEFAULT_ACTION")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 168712976:
                    if (str.equals("broadcast.awesome_notifications.DISMISSED_NOTIFICATION")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 189222616:
                    if (str.equals("broadcast.awesome_notifications.BACKGROUND_ACTION")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1577246289:
                    if (str.equals("broadcast.awesome_notifications.SILENT_ACTION")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            if (c10 == 0) {
                i(context, aVar);
            } else if (c10 == 1) {
                k(context, aVar);
            } else if (c10 == 2) {
                m(context, aVar);
            } else if (c10 == 3) {
                h(context, aVar);
            } else if (t8.a.f15586h.booleanValue()) {
                String str3 = f15792b;
                StringBuilder sb = new StringBuilder();
                sb.append("Received unknown action event: ");
                if (this.f15797a.e(str).booleanValue()) {
                    str = "empty";
                }
                sb.append(str);
                e9.a.a(str3, sb.toString());
            }
        } catch (Exception e10) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, String.format("%s", e10.getMessage()));
            }
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
        if (r0 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (t8.a.f15586h.booleanValue() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
        r6 = v8.b.f15792b;
        r8 = new java.lang.StringBuilder();
        r8.append("Received unknown notification event: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
        if (r5.f15797a.e(r7).booleanValue() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        r7 = "empty";
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        r8.append(r7);
        e9.a.a(r6, r8.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
        l(r6, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, String str, h9.b bVar) {
        if (f15795e.isEmpty()) {
            if (t8.a.f15586h.booleanValue()) {
                String str2 = f15792b;
                e9.a.e(str2, "New event " + str + " ignored, as there is no listeners waiting for new notification events");
                return;
            }
            return;
        }
        char c10 = 65535;
        try {
            int hashCode = str.hashCode();
            if (hashCode != 1581039064) {
                if (hashCode == 1645069041 && str.equals("broadcast.awesome_notifications.CREATED_NOTIFICATION")) {
                    c10 = 0;
                }
            } else if (str.equals("broadcast.awesome_notifications.DISPLAYED_NOTIFICATION")) {
                c10 = 1;
            }
            j(context, bVar);
        } catch (Exception e10) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a(f15792b, String.format("%s", e10.getMessage()));
            }
            e10.printStackTrace();
        }
    }

    public boolean d() {
        return f15796f.isEmpty();
    }

    public boolean e() {
        return f15793c;
    }

    public b n(d9.a aVar) {
        f15796f.add(aVar);
        if (t8.a.f15586h.booleanValue()) {
            String str = f15792b;
            e9.a.a(str, aVar.getClass().getSimpleName() + " subscribed to receive action events");
        }
        return this;
    }

    public b o(d9.e eVar) {
        f15795e.add(eVar);
        if (eVar instanceof t8.a) {
            f15793c = true;
        }
        if (t8.a.f15586h.booleanValue()) {
            String str = f15792b;
            e9.a.a(str, eVar.getClass().getSimpleName() + " subscribed to receive notification events");
        }
        return this;
    }

    public b p(d9.a aVar) {
        f15796f.remove(aVar);
        if (t8.a.f15586h.booleanValue()) {
            String str = f15792b;
            e9.a.a(str, aVar.getClass().getSimpleName() + " unsubscribed from action events");
        }
        return this;
    }

    public b q(d9.e eVar) {
        f15795e.remove(eVar);
        if (eVar instanceof t8.a) {
            boolean z9 = false;
            for (d9.e eVar2 : f15795e) {
                if (eVar2 instanceof t8.a) {
                    z9 = true;
                }
            }
            f15793c = z9;
        }
        if (t8.a.f15586h.booleanValue()) {
            String str = f15792b;
            e9.a.a(str, eVar.getClass().getSimpleName() + " unsubscribed from notification events");
        }
        return this;
    }
}
