package defpackage;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fbc  reason: default package */
/* loaded from: classes.dex */
public final class fbc implements eis {
    public static final Duration a;
    public final okh b;
    public final hel c;
    public final ond d;
    public final erq e;
    private final Optional f;
    private final Optional g;
    private final Set h;
    private final Optional i;
    private final fjv j;
    private final fjp k;
    private final fau l;

    static {
        Duration ofMillis = Duration.ofMillis(500L);
        ogo.d(ofMillis, "ofMillis(...)");
        a = ofMillis;
    }

    public fbc(lxu lxuVar, Optional optional, Optional optional2, fjv fjvVar, hdy hdyVar, Optional optional3, fjp fjpVar, Set set, okh okhVar, fau fauVar, Optional optional4, erq erqVar) {
        ogo.e(lxuVar, "timeSource");
        ogo.e(optional, "peopleNotificationProcessor");
        ogo.e(optional2, "peopleModuleState");
        ogo.e(fjvVar, "trainingManager");
        ogo.e(hdyVar, "configReader");
        ogo.e(optional3, "isRefractionPresent");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(set, "echoNotificationListenerSet");
        ogo.e(okhVar, "echoScope");
        ogo.e(fauVar, "stringInterner");
        ogo.e(optional4, "peopleConfigReader");
        ogo.e(erqVar, "notificationCell");
        this.f = optional;
        this.g = optional2;
        this.j = fjvVar;
        this.k = fjpVar;
        this.h = set;
        this.b = okhVar;
        this.l = fauVar;
        this.i = optional4;
        this.e = erqVar;
        this.c = new hel() { // from class: fav
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (((gaa) obj).a != ((gaa) obj2).a) {
                    fbc fbcVar = fbc.this;
                    if (!fbcVar.e()) {
                        ogl.s(fbcVar.b, null, null, new fbb(fbcVar, null), 3);
                    }
                }
            }
        };
        this.d = ogo.B(200, 2, 4);
        final fay fayVar = new fay(this);
        optional4.ifPresent(new Consumer() { // from class: faw
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Duration duration = fbc.a;
                oft.this.a(obj);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        ogl.s(okhVar, null, null, new faz(this, null), 3);
    }

    private final ewi f(StatusBarNotification statusBarNotification) {
        String packageName = statusBarNotification.getPackageName();
        ogo.d(packageName, "getPackageName(...)");
        return this.k.c(this.l.f(packageName), statusBarNotification.getUser().getIdentifier(), 0.0f);
    }

    private final void g(ond ondVar, ewv ewvVar, ewi ewiVar, StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
        NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
        rankingMap.getRanking(statusBarNotification.getKey(), ranking);
        int importance = ranking.getImportance();
        ewf h = h();
        Instant now = Instant.now();
        ogo.d(now, "instant(...)");
        if (!onh.b(ondVar.h(new ewo(ewiVar, ewvVar, importance, i, h, now)))) {
            ((lpe) fli.a.g()).s("Failed to send NotificationEvent to the channel");
        }
    }

    private final ewf h() {
        Optional map = this.f.map(new fax(new fba(1), 1));
        ogo.d(map, "map(...)");
        return (ewf) ogy.e(map);
    }

    @Override // defpackage.eis
    public final void c(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        fzy fzyVar;
        ogo.e(statusBarNotification, "statusBarNotification");
        ogo.e(rankingMap, "rankingMap");
        if (!ogo.i(statusBarNotification.getPackageName(), "com.android.systemui")) {
            lnq it = ((lmi) this.h).iterator();
            while (it.hasNext()) {
                eya eyaVar = (eya) it.next();
                ogo.e(statusBarNotification, "statusBarNotification");
                if (((fjw) eyaVar.g.f()).d && ((exb) eyaVar.e.f()).C && (fzyVar = (fzy) ogy.e(eyaVar.f)) != null && fzyVar.a()) {
                    new exy(eyaVar).a("hotseat");
                }
            }
            ewi f = f(statusBarNotification);
            if (f != null) {
                g(this.d, ewv.b, f, statusBarNotification, rankingMap, -1);
            }
        }
    }

    @Override // defpackage.eis
    public final void d(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
        int i2;
        ogo.e(statusBarNotification, "statusBarNotification");
        ogo.e(rankingMap, "rankingMap");
        if (!ogo.i(statusBarNotification.getPackageName(), "com.android.systemui")) {
            lnq it = ((lmi) this.h).iterator();
            while (it.hasNext()) {
                eya eyaVar = (eya) it.next();
                ogo.e(statusBarNotification, "statusBarNotification");
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 8) {
                        return;
                    }
                } else {
                    ewi f = f(statusBarNotification);
                    if (f != null) {
                        g(this.d, ewv.c, f, statusBarNotification, rankingMap, i);
                        return;
                    }
                    return;
                }
            }
            ewi f2 = f(statusBarNotification);
            if (f2 != null) {
                if (i == 1) {
                    String str = ewe.q.s;
                    Instant now = Instant.now();
                    ogo.d(now, "instant(...)");
                    this.j.a("notification", new ewk(1, f2, str, now));
                    i2 = 1;
                } else {
                    i2 = i;
                }
                if (h() != null) {
                    g(this.d, ewv.c, f2, statusBarNotification, rankingMap, i2);
                }
            }
        }
    }

    public final boolean e() {
        Optional map = this.g.map(new fax(fba.a, 0));
        ogo.d(map, "map(...)");
        if (((Boolean) ogy.d(map, false)).booleanValue()) {
            Optional map2 = this.i.map(new fax(fba.b, 2));
            ogo.d(map2, "map(...)");
            if (((Boolean) ogy.d(map2, false)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.eis
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.eis
    public final /* synthetic */ void b() {
    }
}
