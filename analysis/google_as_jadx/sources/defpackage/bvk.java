package defpackage;

import java.util.Collection;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: bvk  reason: default package */
/* loaded from: classes.dex */
public final class bvk implements ecz {
    final /* synthetic */ edc a;
    final /* synthetic */ efw b;

    public bvk(edc edcVar, efw efwVar) {
        this.a = edcVar;
        this.b = efwVar;
    }

    @Override // defpackage.ecz
    public final int a() {
        return this.a.a() + this.b.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15, types: [lhz] */
    @Override // defpackage.ecz
    public final /* synthetic */ Object b(Object obj) {
        lmy lmyVar;
        Collection collection;
        Pattern pattern;
        gav gavVar = (gav) obj;
        ogo.e(gavVar, "model");
        gaw gawVar = gavVar.c;
        if (gawVar == null) {
            gawVar = gaw.a;
        }
        gaw gawVar2 = gawVar;
        moo mooVar = gavVar.f;
        edc edcVar = this.a;
        efw efwVar = this.b;
        ede b = edcVar.b();
        efu b2 = efwVar.b();
        Pattern pattern2 = bvx.a;
        efu efuVar = bvc.a;
        if (mooVar != null && !mooVar.isEmpty()) {
            lmyVar = lhz.G(mooVar);
        } else {
            lmyVar = new lmy(bvc.a.b());
        }
        if (lmyVar.contains(b2.a)) {
            collection = gawVar2.c;
        } else {
            int i = lgq.d;
            collection = lmc.a;
        }
        osh oshVar = new osh(collection, b, b2);
        mnj mnjVar = gawVar2.d;
        if (mnjVar == null) {
            mnjVar = mnj.a;
        }
        mra.c(mnjVar);
        long ag = mgb.ag(mgb.ah(mnjVar.b, 1000L), mnjVar.c / 1000000);
        byq byqVar = new byq();
        if (gawVar2.f.size() > 0) {
            pattern = bvx.a(gawVar2.f);
        } else {
            pattern = bvx.a;
        }
        Pattern pattern3 = pattern;
        if (gawVar2 != null) {
            if (pattern3 != null) {
                if (lmyVar != null) {
                    return new bvx(gawVar2, ag, oshVar, byqVar, pattern3, lmyVar);
                }
                throw new NullPointerException("Null supportedLocales");
            }
            throw new NullPointerException("Null ignoredPackages");
        }
        throw new NullPointerException("Null screenModel");
    }
}
