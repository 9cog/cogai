package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: dqm  reason: default package */
/* loaded from: classes.dex */
public final class dqm implements dqg, fvt {
    public static final String b = "dqm";
    public final jfj d;
    public final Set e;
    public final List f;
    private final okh g;
    private final okh h;
    public static final lph a = fld.a;
    public static final Set c = obr.aW(new Class[]{fxa.class, fxk.class, fxo.class, fxr.class, fws.class});

    public dqm(jfj jfjVar, Set set, Set set2, okd okdVar, okd okdVar2, Set set3) {
        ogo.e(jfjVar, "dataStorageCache");
        ogo.e(set, "chronicleLabels");
        ogo.e(set2, "deletionListeners");
        ogo.e(okdVar, "deletionCoroutineDispatcher");
        ogo.e(okdVar2, "listenerCoroutineDispatcher");
        ogo.e(set3, "pecanGraphEntityClasses");
        this.d = jfjVar;
        this.e = set2;
        this.g = ogy.U(okdVar.plus(new okg("PecanDataDeletionTriggerImpl")));
        this.h = ogy.U(okdVar2.plus(new okg("PecanDataDeletionTriggerImpl")));
        ArrayList arrayList = new ArrayList(obr.aC(set));
        lnq it = ((lmi) set).iterator();
        if (!it.hasNext()) {
            this.f = obr.am(arrayList, set3);
        } else {
            dqe dqeVar = (dqe) it.next();
            throw null;
        }
    }

    @Override // defpackage.dqg
    public final void a(Class cls, Instant instant) {
        ogo.e(cls, "labelClass");
        ogo.e(instant, "requestTimestamp");
        a.l().K("[%s] Received removeAllByLabelTypeAsync [labelClass: %s] [requestTimestamp: %s]", b, cls.getName(), instant);
        ogl.s(this.h, null, null, new dqj(this, cls, instant, null), 3);
        ogl.s(this.g, null, null, new dql(this, cls, instant, (oei) null, 1), 3);
    }

    @Override // defpackage.dqg
    public final void b(String str, Instant instant) {
        ogo.e(str, "packageName");
        ogo.e(instant, "requestTimestamp");
        a.l().K("[%s] Received removeAllByPackageAsync [packageName: %s] [requestTimestamp: %s]", b, str, instant);
        ogl.s(this.h, null, null, new dqk(this, str, instant, null), 3);
        ogl.s(this.g, null, null, new dql(this, str, instant, (oei) null, 0), 3);
    }

    @Override // defpackage.fvt
    public final void c(fvs fvsVar) {
        int ordinal = fvsVar.a.ordinal();
        if (ordinal != 5) {
            if (ordinal != 14) {
                return;
            }
            d(fvsVar.b.a);
            return;
        }
        d(fvsVar.c.a);
    }

    public final void d(String str) {
        a.l().G("[%s] Received removeAllByEntityIdAsync [entityId: %s]", b, str);
        ogl.s(this.h, null, null, new dqh(this, str, null), 3);
        ogl.s(this.g, null, null, new dqi(this, str, null), 3);
    }
}
