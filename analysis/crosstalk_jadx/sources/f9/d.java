package f9;

import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final p<g9.e> f8888a = new p<>(k9.o.c(), "ChannelGroupManager", g9.e.class, "NotificationChannelGroup");

    public static g9.e a(Context context, String str) {
        return f8888a.c(context, "channelGroup", str);
    }

    public static void b(Context context, g9.e eVar) {
        try {
            eVar.Q(context);
            if (Build.VERSION.SDK_INT >= 26) {
                c(context, eVar);
            }
            f8888a.h(context, "channelGroup", eVar.f9045j, eVar);
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
    }

    public static void c(Context context, g9.e eVar) {
        ((NotificationManager) context.getSystemService("notification")).createNotificationChannelGroup(new NotificationChannelGroup(eVar.f9045j, eVar.f9044i));
    }
}
