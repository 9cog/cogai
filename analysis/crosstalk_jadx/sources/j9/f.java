package j9;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import f9.r;
import g9.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import k9.i;
import me.carda.awesome_notifications.core.enumerators.j;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.enumerators.o;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
/* loaded from: classes.dex */
public class f extends g<h9.b> {

    /* renamed from: n  reason: collision with root package name */
    public static String f10999n = "NotificationSender";

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f11000b;

    /* renamed from: c  reason: collision with root package name */
    private final x8.d f11001c;

    /* renamed from: d  reason: collision with root package name */
    private final o f11002d;

    /* renamed from: e  reason: collision with root package name */
    private final k f11003e;

    /* renamed from: f  reason: collision with root package name */
    private final Intent f11004f;

    /* renamed from: g  reason: collision with root package name */
    private l f11005g;

    /* renamed from: h  reason: collision with root package name */
    private final y8.c f11006h;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f11007i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f11008j;

    /* renamed from: k  reason: collision with root package name */
    private long f11009k;

    /* renamed from: l  reason: collision with root package name */
    private long f11010l;

    /* renamed from: m  reason: collision with root package name */
    private final k9.o f11011m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11012a;

        static {
            int[] iArr = new int[k.values().length];
            f11012a = iArr;
            try {
                iArr[k.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11012a[k.Foreground.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private f(Context context, k9.o oVar, x8.d dVar, k kVar, o oVar2, l lVar, Intent intent, y8.c cVar) {
        Boolean bool = Boolean.FALSE;
        this.f11007i = bool;
        this.f11008j = bool;
        this.f11009k = 0L;
        this.f11010l = 0L;
        this.f11000b = new WeakReference<>(context);
        this.f11001c = dVar;
        this.f11002d = oVar2;
        this.f11003e = kVar;
        this.f11005g = lVar;
        this.f11004f = intent;
        this.f11006h = cVar;
        this.f11009k = System.nanoTime();
        this.f11011m = oVar;
    }

    private l i(l lVar) {
        l R = this.f11005g.R();
        R.f9105k.f9071k = Integer.valueOf(i.c());
        g9.g gVar = R.f9105k;
        gVar.Y = j.Default;
        gVar.f9083w = null;
        gVar.f9085y = null;
        R.f9103i = true;
        return R;
    }

    public static void l(Context context, x8.d dVar, k kVar, l lVar, y8.c cVar) {
        m(context, dVar, lVar.f9105k.Z, kVar, lVar, null, cVar);
    }

    public static void m(Context context, x8.d dVar, o oVar, k kVar, l lVar, Intent intent, y8.c cVar) {
        if (lVar == null) {
            throw b9.b.e().c(f10999n, "INVALID_ARGUMENTS", "Notification cannot be empty or null", "arguments.invalid.sender.notificationModel");
        }
        new f(context, k9.o.c(), dVar, kVar, oVar, lVar, intent, cVar).c(lVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: j */
    public h9.b a() {
        l lVar = this.f11005g;
        if (lVar != null) {
            this.f11007i = Boolean.valueOf(lVar.f9105k.V(this.f11003e, this.f11002d));
            if (!this.f11011m.e(this.f11005g.f9105k.f9073m).booleanValue() || !this.f11011m.e(this.f11005g.f9105k.f9074n).booleanValue()) {
                this.f11008j = Boolean.valueOf(this.f11005g.f9105k.W(this.f11003e));
                this.f11005g = n(this.f11000b.get(), this.f11005g, this.f11004f);
            }
            if (this.f11005g != null) {
                return new h9.b(this.f11005g.f9105k, this.f11004f);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: k */
    public h9.b e(h9.b bVar) {
        if (bVar != null) {
            if (this.f11007i.booleanValue()) {
                r.c(this.f11000b.get(), bVar.f9071k);
                w8.a.c().g(this.f11000b.get(), bVar);
            }
            if (this.f11008j.booleanValue()) {
                w8.a.c().i(this.f11000b.get(), bVar);
            }
        }
        if (this.f11010l == 0) {
            this.f11010l = System.nanoTime();
        }
        if (t8.a.f15586h.booleanValue()) {
            long j10 = (this.f11010l - this.f11009k) / 1000000;
            ArrayList arrayList = new ArrayList();
            if (this.f11007i.booleanValue()) {
                arrayList.add("created");
            }
            if (this.f11008j.booleanValue()) {
                arrayList.add("displayed");
            }
            String str = f10999n;
            e9.a.a(str, "Notification " + this.f11011m.f(arrayList.iterator(), " and ") + " in " + j10 + "ms");
        }
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l n(Context context, l lVar, Intent intent) {
        Boolean bool;
        int i10 = a.f11012a[t8.a.D().ordinal()];
        boolean z9 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                bool = lVar.f9105k.D;
            }
            if (z9) {
                Notification e10 = this.f11001c.e(context, intent, lVar);
                if (Build.VERSION.SDK_INT >= 24 && lVar.f9105k.Y == j.Default && StatusBarManager.k(context).n(lVar.f9105k.f9079s)) {
                    l i11 = i(lVar);
                    StatusBarManager.k(context).B(context, i11, this.f11001c.e(context, intent, i11));
                }
                StatusBarManager.k(context).B(context, lVar, e10);
            }
            return lVar;
        }
        bool = lVar.f9105k.E;
        z9 = bool.booleanValue();
        if (z9) {
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: o */
    public void h(h9.b bVar, b9.a aVar) {
        y8.c cVar = this.f11006h;
        if (cVar != null) {
            cVar.a(bVar != null, aVar);
        }
    }
}
