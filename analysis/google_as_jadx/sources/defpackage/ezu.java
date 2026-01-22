package defpackage;

import android.app.usage.UsageEvents;
import android.os.Process;
import j$.time.Duration;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ezu  reason: default package */
/* loaded from: classes.dex */
final class ezu extends ofb implements ofx {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ezy e;
    private /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezu(ezy ezyVar, oei oeiVar) {
        super(2, oeiVar);
        this.e = ezyVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezu) c((oob) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0098 -> B:5:0x0015). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x009a -> B:5:0x0015). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ff -> B:5:0x0015). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x010f -> B:5:0x0015). Please submit an issue!!! */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        oob oobVar;
        Object event;
        Object obj2;
        Object obj3;
        UsageEvents usageEvents;
        boolean z;
        ewi c;
        ewk ewkVar;
        oeq oeqVar = oeq.a;
        if (this.d != 0) {
            event = this.c;
            obj3 = this.b;
            obj2 = this.a;
            oobVar = (oob) this.f;
            obr.k(obj);
            Object obj4 = obj3;
            obj3 = event;
            event = obj4;
            obj2 = obj2;
            usageEvents = (UsageEvents) obj2;
            if (usageEvents.hasNextEvent()) {
                UsageEvents.Event event2 = (UsageEvents.Event) obj3;
                usageEvents.getNextEvent(event2);
                ogo.e(obj3, "<this>");
                ogo.e(event, "priorEvent");
                boolean z2 = false;
                if (ogo.i(((UsageEvents.Event) event).getPackageName(), "com.google.android.apps.nexuslauncher") && !ogo.i(event2.getPackageName(), "com.google.android.apps.nexuslauncher")) {
                    z = true;
                } else {
                    z = false;
                }
                if (event2.getEventType() == 1 || event2.getEventType() == 8) {
                    z2 = true;
                }
                if (z && z2) {
                    ezy ezyVar = this.e;
                    String str = ewe.e.s;
                    Duration duration = ezy.a;
                    if (event2.getShortcutId() != null) {
                        evx evxVar = evx.c;
                        String packageName = event2.getPackageName();
                        ogo.d(packageName, "getPackageName(...)");
                        String shortcutId = event2.getShortcutId();
                        ogo.d(shortcutId, "getShortcutId(...)");
                        c = new ewi(evxVar, packageName, shortcutId, Process.myUserHandle().getIdentifier(), null, 0.0f, 48);
                    } else {
                        fjp fjpVar = ezyVar.f;
                        String packageName2 = event2.getPackageName();
                        ogo.d(packageName2, "getPackageName(...)");
                        c = fjpVar.c(packageName2, Process.myUserHandle().getIdentifier(), 0.0f);
                    }
                    if (c == null) {
                        ewkVar = null;
                    } else {
                        Instant ofEpochMilli = Instant.ofEpochMilli(event2.getTimeStamp());
                        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
                        ewkVar = new ewk(1, c, str, ofEpochMilli);
                    }
                    if (ewkVar != null) {
                        this.f = oobVar;
                        this.a = obj2;
                        this.b = obj3;
                        this.c = event;
                        this.d = 1;
                        if (oobVar.a(ewkVar, this) == oeqVar) {
                            return oeqVar;
                        }
                    }
                }
                Object obj42 = obj3;
                obj3 = event;
                event = obj42;
                obj2 = obj2;
                usageEvents = (UsageEvents) obj2;
                if (usageEvents.hasNextEvent()) {
                    fli.a.l().s("Fetched events from UsageStatsManager");
                    return ocn.a;
                }
            }
        } else {
            obr.k(obj);
            Duration duration2 = ezy.a;
            long epochMilli = Instant.now().toEpochMilli();
            Object queryEvents = this.e.e.queryEvents(epochMilli - ews.APP_TARGET.u.toMillis(), epochMilli);
            Object event3 = new UsageEvents.Event();
            oobVar = (oob) this.f;
            event = new UsageEvents.Event();
            obj2 = queryEvents;
            obj3 = event3;
            usageEvents = (UsageEvents) obj2;
            if (usageEvents.hasNextEvent()) {
            }
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ezu ezuVar = new ezu(this.e, oeiVar);
        ezuVar.f = obj;
        return ezuVar;
    }
}
