package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fzl  reason: default package */
/* loaded from: classes.dex */
public final class fzl implements fyn, jad {
    public static final lph a;
    public static final String b;
    public final fyl c;
    public List d;
    public final dpe e;
    public final nzn f;
    private final fze g;
    private final Set h;
    private final okh i;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        ogo.d("fzl", "getSimpleName(...)");
        b = "fzl";
    }

    public fzl(fyl fylVar, fze fzeVar, final fzo fzoVar, nzn nznVar, iys iysVar, lxu lxuVar) {
        ogo.e(fylVar, "storage");
        ogo.e(fzoVar, "labelerProvider");
        ogo.e(nznVar, "diagnosticsLogger");
        ogo.e(iysVar, "chronicle");
        ogo.e(lxuVar, "timeSource");
        this.c = fylVar;
        this.g = fzeVar;
        this.f = nznVar;
        this.d = odc.a;
        this.h = obr.y(dpe.class);
        this.e = (dpe) iysVar.a(new iyx(dpe.class, this, null));
        oms omsVar = efh.a;
        this.i = ogy.U(efh.h.plus(new okg("LabelingPipelineImpl")));
        final fzh fzhVar = new fzh(this);
        fzoVar.b.g(new hel() { // from class: fzm
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                fvw fvwVar = (fvw) obj;
                fvw fvwVar2 = (fvw) obj2;
                oft.this.a(fzoVar.a());
            }
        });
        lnq it = ((lmi) fzoVar.b.a).iterator();
        while (it.hasNext()) {
            ((fvx) it.next()).b();
        }
        fzoVar.a.c().a(new fzn(fzhVar, fzoVar));
        fzhVar.a(fzoVar.a());
    }

    @Override // defpackage.fyn
    public final void a(fyk fykVar) {
        String str = "labeling with " + this.d.size() + " labelers";
        long epochMilli = Instant.now().toEpochMilli();
        a.l().G("[%s] Start Labeling ConversationEntities :\n [%s].", b, fykVar);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            fxi fxiVar = (fxi) it.next();
            String valueOf = String.valueOf(fye.h(fxiVar));
            String b2 = fxiVar.b();
            fww fwwVar = fykVar.a;
            long epochMilli2 = Instant.now().toEpochMilli();
            fze fzeVar = this.g;
            ogo.e(fxiVar, "labeler");
            fxh a2 = fzeVar.a(fykVar.a, fxiVar);
            lph lphVar = fyr.a;
            fxf e = fxiVar.e();
            String str2 = b;
            fxf a3 = fyr.a("labelConversationFragment", fxiVar, e, str2);
            fww fwwVar2 = (fww) a2.a;
            Iterator it2 = it;
            String str3 = str;
            long j = epochMilli;
            fzeVar.b(fwwVar2.a.a, fwwVar2.i, fwwVar2.b.a, fxiVar, a3);
            a2.a(fxiVar.c(), a3);
            fxh a4 = fzeVar.a(fykVar.b, fxiVar);
            fxf a5 = fyr.a("labelConversationThread", fxiVar, fxiVar.f(), str2);
            fxa fxaVar = (fxa) a4.a;
            fzeVar.b(fxaVar.a.a, fxaVar.e, fxaVar.b.a, fxiVar, a5);
            a4.a(fxiVar.c(), a5);
            Collection<fxk> collection = fykVar.c;
            ArrayList<fxh> arrayList = new ArrayList(obr.aC(collection));
            for (fxk fxkVar : collection) {
                arrayList.add(fzeVar.a(fxkVar, fxiVar));
            }
            ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
            for (fxh fxhVar : arrayList) {
                fxk fxkVar2 = (fxk) fxhVar.a;
                fxf a6 = fyr.a("labelParticipant", fxiVar, fxiVar.g(), b);
                fzeVar.b(fxkVar2.a.a, fxkVar2.e, fxkVar2.c.a, fxiVar, a6);
                arrayList2.add(fxhVar.a(fxiVar.c(), a6));
            }
            fvu fvuVar = fwwVar.b;
            String concat = "Labeler ".concat(valueOf);
            lph lphVar2 = a;
            loq l = lphVar2.l();
            String str4 = b;
            Long valueOf2 = Long.valueOf(epochMilli2);
            l.K("[%s] %s begins at time: %d", str4, concat, valueOf2);
            long epochMilli3 = Instant.now().toEpochMilli();
            lphVar2.l().L("[%s] %s ends at time: %d (took %dms)", concat, str4, valueOf2, Long.valueOf(epochMilli3 - epochMilli2));
            ogl.s(this.i, null, null, new fzi(this, fvuVar.a, epochMilli3, epochMilli2, b2, null), 3);
            this.f.F(new fzk(fxiVar, 1));
            str = str3;
            it = it2;
            epochMilli = j;
        }
        String str5 = str;
        long j2 = epochMilli;
        fww fwwVar3 = fykVar.a;
        lph lphVar3 = a;
        loq l2 = lphVar3.l();
        String str6 = b;
        Long valueOf3 = Long.valueOf(j2);
        l2.K("[%s] %s begins at time: %d", str6, str5, valueOf3);
        long epochMilli4 = Instant.now().toEpochMilli();
        lphVar3.l().L("[%s] %s ends at time: %d (took %dms)", str5, str6, valueOf3, Long.valueOf(epochMilli4 - j2));
        ogl.s(this.i, null, null, new fzi(this, fwwVar3.b.a, epochMilli4, j2, "LabelingPipelineImpl", null), 3);
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.h;
    }
}
