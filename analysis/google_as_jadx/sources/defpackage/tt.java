package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: tt  reason: default package */
/* loaded from: classes.dex */
public final class tt {
    public static String b;
    private static ts f;
    public final NotificationManager d;
    private final Context g;
    public static final Object a = new Object();
    public static Set c = new HashSet();
    private static final Object e = new Object();

    public tt(Context context) {
        this.g = context;
        this.d = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(int i, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle != null && bundle.getBoolean("android.support.useSideChannel")) {
            tq tqVar = new tq(this.g.getPackageName(), i, notification);
            synchronized (e) {
                if (f == null) {
                    f = new ts(this.g.getApplicationContext());
                }
                f.a.obtainMessage(0, tqVar).sendToTarget();
            }
            this.d.cancel(null, i);
            return;
        }
        this.d.notify(null, i, notification);
    }
}
