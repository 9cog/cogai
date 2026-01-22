package me.carda.awesome_notifications.core.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import g9.l;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import me.carda.awesome_notifications.core.enumerators.d;
import me.carda.awesome_notifications.core.managers.LifeCycleManager;
import y8.c;
/* loaded from: classes.dex */
public class ForegroundService extends Service {

    /* renamed from: e  reason: collision with root package name */
    private static final Map<Integer, ForegroundService> f11834e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private static final Map<Integer, b> f11835f = new HashMap();

    /* loaded from: classes.dex */
    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f11836a;

        a(int i10) {
            this.f11836a = i10;
        }

        @Override // y8.c
        public void a(boolean z9, b9.a aVar) {
            if (z9) {
                return;
            }
            ForegroundService.f11834e.remove(Integer.valueOf(this.f11836a));
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Serializable {

        /* renamed from: e  reason: collision with root package name */
        public final l f11838e;

        /* renamed from: f  reason: collision with root package name */
        public final d f11839f;

        /* renamed from: g  reason: collision with root package name */
        public final me.carda.awesome_notifications.core.enumerators.c f11840g;

        public b(l lVar, d dVar, me.carda.awesome_notifications.core.enumerators.c cVar) {
            this.f11838e = lVar;
            this.f11839f = dVar;
            this.f11840g = cVar;
        }

        public String toString() {
            return "StartParameter{notification=" + this.f11838e + ", startMode=" + this.f11839f + ", foregroundServiceType=" + this.f11840g + '}';
        }
    }

    public static void b(Context context, l lVar, d dVar, me.carda.awesome_notifications.core.enumerators.c cVar) {
        b bVar = new b(lVar, dVar, cVar);
        int intValue = lVar.f9105k.f9071k.intValue();
        f11835f.put(Integer.valueOf(intValue), bVar);
        Intent intent = new Intent(context, ForegroundService.class);
        intent.putExtra("me.carda.awesome_notifications.notifications.system.services.ForegroundService$StartParameter", intValue);
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    public static void c(Integer num) {
        StringBuilder sb;
        String str;
        ForegroundService remove = f11834e.remove(num);
        if (remove != null) {
            remove.stopSelf();
            if (!t8.a.f15586h.booleanValue()) {
                return;
            }
            sb = new StringBuilder();
            sb.append("Foreground service ");
            sb.append(num);
            str = " id stopped";
        } else if (!t8.a.f15586h.booleanValue()) {
            return;
        } else {
            sb = new StringBuilder();
            sb.append("Foreground service ");
            sb.append(num);
            str = " id not found";
        }
        sb.append(str);
        e9.a.a("ForegroundService", sb.toString());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        int intExtra = intent.getIntExtra("me.carda.awesome_notifications.notifications.system.services.ForegroundService$StartParameter", -1);
        b remove = f11835f.remove(Integer.valueOf(intExtra));
        if (intExtra != -1 && remove != null) {
            int intValue = remove.f11838e.f9105k.f9071k.intValue();
            Map<Integer, ForegroundService> map = f11834e;
            ForegroundService remove2 = map.remove(Integer.valueOf(intValue));
            if (remove2 != null) {
                remove2.stopSelf();
            }
            map.put(Integer.valueOf(intValue), this);
            try {
                j9.b.l(this, x8.d.n(), remove, LifeCycleManager.a(), new a(intValue));
                return remove.f11839f.k();
            } catch (b9.a unused) {
            }
        }
        stopSelf();
        return d.notStick.k();
    }
}
