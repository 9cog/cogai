package s8;

import android.content.Context;
import me.carda.awesome_notifications.DartBackgroundService;
import me.carda.awesome_notifications.DartDismissedNotificationReceiver;
import me.carda.awesome_notifications.DartNotificationActionReceiver;
import me.carda.awesome_notifications.DartScheduledNotificationReceiver;
/* loaded from: classes.dex */
public class a extends t8.b {
    public static void b() {
        if (t8.a.f15592n != null) {
            return;
        }
        t8.a.f15587i = DartNotificationActionReceiver.class;
        t8.a.f15588j = DartDismissedNotificationReceiver.class;
        t8.a.f15589k = DartScheduledNotificationReceiver.class;
        t8.a.f15590l = DartBackgroundService.class;
        t8.a.f15592n = new a();
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsFlutterExtension", "Flutter extensions attached to Awesome Notification's core.");
        }
    }

    @Override // t8.b
    public void a(Context context) {
        d.o();
        u8.a.d(c.class);
    }
}
