package f2;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.c1;
import androidx.core.app.w;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8739a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f8740b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8741c;

    /* renamed from: d  reason: collision with root package name */
    private w.e f8742d;

    public b(Context context, String str, Integer num, d dVar) {
        this.f8739a = context;
        this.f8740b = num;
        this.f8741c = str;
        this.f8742d = new w.e(context, str).A(1);
        e(dVar, false);
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    private PendingIntent b() {
        Intent launchIntentForPackage = this.f8739a.getPackageManager().getLaunchIntentForPackage(this.f8739a.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            return PendingIntent.getActivity(this.f8739a, 0, launchIntentForPackage, Build.VERSION.SDK_INT > 23 ? 201326592 : 134217728);
        }
        return null;
    }

    private int c(String str, String str2) {
        return this.f8739a.getResources().getIdentifier(str, str2, this.f8739a.getPackageName());
    }

    private void e(d dVar, boolean z9) {
        int c10 = c(dVar.c().b(), dVar.c().a());
        if (c10 == 0) {
            c("ic_launcher.png", "mipmap");
        }
        this.f8742d = this.f8742d.n(dVar.e()).E(c10).m(dVar.d()).l(b()).y(dVar.h());
        Integer a10 = dVar.a();
        if (a10 != null) {
            this.f8742d = this.f8742d.j(a10.intValue());
        }
        if (z9) {
            c1.f(this.f8739a).h(this.f8740b.intValue(), this.f8742d.c());
        }
    }

    public Notification a() {
        return this.f8742d.c();
    }

    public void d(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            c1 f10 = c1.f(this.f8739a);
            NotificationChannel notificationChannel = new NotificationChannel(this.f8741c, str, 0);
            notificationChannel.setLockscreenVisibility(0);
            f10.e(notificationChannel);
        }
    }

    public void f(d dVar, boolean z9) {
        e(dVar, z9);
    }
}
