package v8;

import android.content.Context;
import android.content.Intent;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
/* loaded from: classes.dex */
public abstract class d extends a {

    /* renamed from: a  reason: collision with root package name */
    static String f15801a = "DismissedNotificationReceiver";

    @Override // v8.a
    public void b(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("DISMISSED_NOTIFICATION")) {
            return;
        }
        k D = t8.a.D();
        h9.a aVar = null;
        try {
            aVar = x8.d.n().a(context, intent, D);
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
        if (aVar == null) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.d(f15801a, "The action received do not contain any awesome notification data and was discarded");
                return;
            }
            return;
        }
        aVar.f0(D);
        StatusBarManager.k(context).E(context, aVar.f9071k.intValue());
        w8.a.c().h(context, aVar);
    }
}
