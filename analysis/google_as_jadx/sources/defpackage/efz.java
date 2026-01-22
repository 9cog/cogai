package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: efz  reason: default package */
/* loaded from: classes.dex */
public final class efz extends BroadcastReceiver implements efw {
    private static final lph b = flo.a;
    public final Context a;
    private efu d;
    private final List c = new ArrayList();
    private int e = 0;

    public efz(Context context) {
        this.a = context;
    }

    @Override // defpackage.efw
    public final synchronized int a() {
        return this.e;
    }

    @Override // defpackage.efw
    public final synchronized efu b() {
        return this.d;
    }

    @Override // defpackage.efw
    public final synchronized void c(efv efvVar) {
        if (!this.c.contains(efvVar)) {
            this.c.add(efvVar);
        }
    }

    @Override // defpackage.efw
    public final synchronized void d(efv efvVar) {
        this.c.remove(efvVar);
    }

    public final synchronized void e() {
        String b2;
        efu a = efu.a(Locale.getDefault());
        if (a.equals(this.d)) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/common/locale/impl/LocaleTrackerImpl", "updateLocale", 59, "LocaleTrackerImpl.java")).s("Non-default locale(s) changed");
            for (efv efvVar : this.c) {
                efvVar.b();
            }
        } else {
            lpe lpeVar = (lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/common/locale/impl/LocaleTrackerImpl", "updateLocale", 66, "LocaleTrackerImpl.java");
            efu efuVar = this.d;
            if (efuVar == null) {
                b2 = "null";
            } else {
                b2 = efuVar.b();
            }
            lpeVar.G("Locale changed: %s -> %s", b2, a.b());
            this.d = a;
            this.e++;
            for (efv efvVar2 : this.c) {
                efvVar2.a(this.d);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction())) {
            dwy.e(new Runnable() { // from class: efy
                @Override // java.lang.Runnable
                public final void run() {
                    efz.this.e();
                }
            });
        }
    }
}
