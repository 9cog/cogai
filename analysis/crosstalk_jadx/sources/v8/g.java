package v8;

import android.content.Context;
import android.content.Intent;
import g9.l;
import k9.o;
/* loaded from: classes.dex */
public abstract class g extends a {

    /* renamed from: a  reason: collision with root package name */
    static String f15804a = "ScheduledNotificationReceiver";

    @Override // v8.a
    public void b(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("notificationJson");
        if (o.c().e(stringExtra).booleanValue()) {
            return;
        }
        try {
            l c10 = new l().c(stringExtra);
            if (c10 == null) {
                return;
            }
            j9.f.l(context, x8.d.n(), t8.a.D(), c10, null);
            if (c10.f9106l.f9111k.booleanValue()) {
                j9.e.t(context, c10, intent, null);
            } else {
                j9.e.l(context, c10);
                if (t8.a.f15586h.booleanValue()) {
                    String str = f15804a;
                    e9.a.a(str, "Schedule " + c10.f9105k.f9071k.toString() + " finished since repeat option is off");
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
