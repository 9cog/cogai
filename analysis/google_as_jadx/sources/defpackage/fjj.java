package defpackage;

import android.app.usage.UsageEvents;
import android.content.ComponentName;
import android.content.pm.ShortcutInfo;
import j$.time.Instant;
import java.util.List;
/* compiled from: PG */
/* renamed from: fjj  reason: default package */
/* loaded from: classes.dex */
final class fjj extends ofb implements ofx {
    int a;
    final /* synthetic */ fjk b;
    final /* synthetic */ ewq c;
    final /* synthetic */ ewk d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjj(fjk fjkVar, ewq ewqVar, ewk ewkVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = fjkVar;
        this.c = ewqVar;
        this.d = ewkVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fjj) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        List list;
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            fjk fjkVar = this.b;
            this.a = 1;
            if (okl.e(fjkVar.l, this) == oeqVar) {
                return oeqVar;
            }
        }
        ((lpe) fli.a.f()).s("SharesheetManagerImpl#queryShortcutInvocation");
        ewq ewqVar = this.c;
        fjk fjkVar2 = this.b;
        long epochMilli = ewqVar.g.toEpochMilli();
        UsageEvents queryEvents = fjkVar2.f.queryEvents(epochMilli, fjkVar2.l + epochMilli);
        while (true) {
            if (!queryEvents.hasNextEvent()) {
                break;
            }
            UsageEvents.Event event = new UsageEvents.Event();
            queryEvents.getNextEvent(event);
            if (event.getEventType() == 8 && ogo.i(event.getPackageName(), this.d.c.b)) {
                ((lpe) fli.a.f()).v("SharesheetManagerImpl#queryShortcutInvocation found packageName: %s", event.getPackageName());
                fjk fjkVar3 = this.b;
                ewq ewqVar2 = this.c;
                String shortcutId = event.getShortcutId();
                ogo.d(shortcutId, "getShortcutId(...)");
                evx evxVar = evx.c;
                ShortcutInfo.Builder builder = new ShortcutInfo.Builder(fjkVar3.c, shortcutId);
                ewi ewiVar = ewqVar2.b;
                ShortcutInfo build = builder.setActivity(new ComponentName(ewiVar.b, ewiVar.c)).build();
                int i2 = ewiVar.d;
                ewi ewiVar2 = new ewi(evxVar, ewiVar.b, ewiVar.c, i2, build, 0.0f, 32);
                if (((Boolean) ogy.d(fjkVar3.h, false)).booleanValue()) {
                    list = ewqVar2.d;
                } else {
                    list = odc.a;
                }
                String str = ewqVar2.c;
                eyv eyvVar = fjkVar3.d;
                odc odcVar = odc.a;
                ewz ewzVar = ewz.b;
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                eyvVar.e(new ewq(ewiVar2, str, list, odcVar, ewzVar, now));
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fjj(this.b, this.c, this.d, oeiVar);
    }
}
