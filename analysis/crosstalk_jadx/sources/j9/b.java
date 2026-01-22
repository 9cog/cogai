package j9;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.os.Build;
import g9.l;
import java.lang.ref.WeakReference;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.enumerators.o;
import me.carda.awesome_notifications.core.services.ForegroundService;
/* loaded from: classes.dex */
public class b extends g<l> {

    /* renamed from: k  reason: collision with root package name */
    public static String f10977k = "NotificationSender";

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f10978b;

    /* renamed from: c  reason: collision with root package name */
    private final x8.d f10979c;

    /* renamed from: d  reason: collision with root package name */
    private final ForegroundService.b f10980d;

    /* renamed from: e  reason: collision with root package name */
    private final o f10981e;

    /* renamed from: f  reason: collision with root package name */
    private final k f10982f;

    /* renamed from: g  reason: collision with root package name */
    private final y8.c f10983g;

    /* renamed from: h  reason: collision with root package name */
    private long f10984h;

    /* renamed from: i  reason: collision with root package name */
    private long f10985i = 0;

    /* renamed from: j  reason: collision with root package name */
    private final k9.o f10986j;

    private b(Context context, k9.o oVar, ForegroundService.b bVar, x8.d dVar, k kVar, y8.c cVar) {
        this.f10984h = 0L;
        if (bVar == null) {
            throw b9.b.e().c(f10977k, "INVALID_ARGUMENTS", "Foreground service intent is invalid", "arguments.invalid.foreground.intent");
        }
        this.f10978b = new WeakReference<>(context);
        this.f10980d = bVar;
        this.f10983g = cVar;
        this.f10979c = dVar;
        this.f10982f = kVar;
        this.f10981e = o.ForegroundService;
        this.f10984h = System.nanoTime();
        this.f10986j = oVar;
    }

    public static void l(Context context, x8.d dVar, ForegroundService.b bVar, k kVar, y8.c cVar) {
        l lVar = bVar.f11838e;
        if (lVar == null) {
            throw b9.b.e().c(f10977k, "INVALID_ARGUMENTS", "Notification model is required", "arguments.invalid.foreground.notificationModel");
        }
        lVar.Q(context);
        new b(context, k9.o.c(), bVar, dVar, kVar, cVar).c(bVar.f11838e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: i */
    public l a() {
        l lVar = this.f10980d.f11838e;
        lVar.f9105k.V(this.f10982f, this.f10981e);
        lVar.f9105k.W(this.f10982f);
        if (this.f10986j.e(lVar.f9105k.f9073m).booleanValue() && this.f10986j.e(lVar.f9105k.f9074n).booleanValue()) {
            throw b9.b.e().c(f10977k, "INVALID_ARGUMENTS", "A foreground service requires at least the title or body", "arguments.invalid.foreground.intent");
        }
        return k(this.f10978b.get(), lVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: j */
    public l e(l lVar) {
        if (lVar != null) {
            h9.b bVar = new h9.b(lVar.f9105k, null);
            k kVar = bVar.f9066c0;
            if (kVar == null) {
                kVar = this.f10982f;
            }
            bVar.f9066c0 = kVar;
            w8.a.c().g(this.f10978b.get(), bVar);
            w8.a.c().i(this.f10978b.get(), bVar);
        }
        if (this.f10985i == 0) {
            this.f10985i = System.nanoTime();
        }
        if (t8.a.f15586h.booleanValue()) {
            String str = f10977k;
            e9.a.a(str, "Notification displayed in " + ((this.f10985i - this.f10984h) / 1000000) + "ms");
        }
        return lVar;
    }

    public l k(Context context, l lVar) {
        try {
            k D = t8.a.D();
            if (D == k.Terminated || ((D == k.Foreground && lVar.f9105k.D.booleanValue()) || (D == k.Background && lVar.f9105k.E.booleanValue()))) {
                Notification e10 = this.f10979c.e(context, null, lVar);
                if (e10 == null || Build.VERSION.SDK_INT < 29 || this.f10980d.f11840g == me.carda.awesome_notifications.core.enumerators.c.none) {
                    ((Service) context).startForeground(lVar.f9105k.f9071k.intValue(), e10);
                } else {
                    ((Service) context).startForeground(lVar.f9105k.f9071k.intValue(), e10, this.f10980d.f11840g.k());
                }
            }
            return lVar;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: m */
    public void h(l lVar, b9.a aVar) {
        y8.c cVar = this.f10983g;
        if (cVar != null) {
            cVar.a(lVar != null, aVar);
        }
    }
}
