package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: iuo  reason: default package */
/* loaded from: classes.dex */
public final class iuo implements ivr {
    private final Context a;
    private final Class b;
    private final boolean c;

    public iuo(Context context, Class cls) {
        this.a = context;
        this.b = cls;
        this.c = e(context, cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(Context context, Class cls) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, cls), 128).metaData;
            if (bundle != null) {
                return bundle.getBoolean("com.google.android.libraries.micore.superpacks.scheduling.require_notification", true);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ForegroundTaskScheduler", "readRequireNotificationValue", 98, "ForegroundTaskScheduler.java")).K("Meta-data not found for service '%s' (key: '%s'), will use default of %b", cls.getCanonicalName(), "com.google.android.libraries.micore.superpacks.scheduling.require_notification", true);
        return true;
    }

    private static void f(imh imhVar) {
        if (((ikt) imhVar.a()).b == ((ikt) ((iku) iun.a).a).b && ((ikt) imhVar.a()).a == ((ikt) ((iku) iun.a).a).a) {
            if (imhVar.b()) {
                return;
            }
            throw new IllegalArgumentException("This scheduler only supports running in foreground");
        }
        throw new IllegalArgumentException("This scheduler does not support constraints");
    }

    @Override // defpackage.ivr
    public final void a(imh imhVar) {
        if (!imhVar.b()) {
            return;
        }
        f(imhVar);
        adg.a(this.a).f(new Intent("com.google.android.libraries.micore.superpacks.scheduling.fg_cancel"));
    }

    @Override // defpackage.ivr
    public final void b(imh imhVar) {
        f(imhVar);
        adg.a(this.a).f(new Intent("com.google.android.libraries.micore.superpacks.scheduling.fg_reset_timeout"));
    }

    @Override // defpackage.ivr
    public final void c(imh imhVar, int i) {
        f(imhVar);
        if (i == 0) {
            Intent intent = new Intent(this.a, this.b);
            if (this.c) {
                this.a.startForegroundService(intent);
                return;
            } else {
                this.a.startService(intent);
                return;
            }
        }
        throw new IllegalArgumentException("This scheduler only supports immediate tasks");
    }

    @Override // defpackage.ivr
    public final boolean d(imh imhVar) {
        return imhVar.b();
    }
}
