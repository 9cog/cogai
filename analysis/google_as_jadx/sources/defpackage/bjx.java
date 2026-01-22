package defpackage;

import android.app.Activity;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bjx  reason: default package */
/* loaded from: classes.dex */
public final class bjx implements ncs, ndi, ndw {
    public final Activity a;
    public neh b;
    public neh c;
    public final bkc d;
    private final bjy e;
    private final bjx f;

    public bjx() {
        throw null;
    }

    public final kzi a() {
        return kzi.g(this.a);
    }

    public final Object b() {
        return new dar((cpc) this.d.aA.a());
    }

    public final Object c() {
        return new dau((clx) this.d.aG.a(), (cji) this.d.ay.a());
    }

    public final Set d() {
        ekd ekdVar = (ekd) this.d.cD.a();
        ekd ekdVar2 = (ekd) this.d.cE.a();
        ekd ekdVar3 = (ekd) this.d.cF.a();
        ekd ekdVar4 = (ekd) this.d.cH.a();
        ekd ekdVar5 = (ekd) this.d.cM.a();
        bkc bkcVar = this.d;
        return lhz.N(ekdVar, ekdVar2, ekdVar3, ekdVar4, ekdVar5, bkcVar.f(), (ekd) bkcVar.cN.a(), (ekd) this.d.cO.a(), (ekd) this.d.cQ.a(), (ekd) this.d.cS.a(), (ekd) this.d.cT.a(), (ekd) this.d.dt.a(), (ekd) this.d.dD.a(), (ekd) this.d.eg.a());
    }

    @Override // defpackage.ndi
    public final bkg e() {
        return new bkg(this.d, this.f);
    }

    @Override // defpackage.ncs
    public final par f() {
        return new par((Map) new nef(lgy.k("cyq", true, "cyy", true)), new bpd());
    }

    public bjx(bkc bkcVar, bjy bjyVar, Activity activity) {
        this.f = this;
        this.d = bkcVar;
        this.e = bjyVar;
        this.a = activity;
        this.b = nej.b(new bkf(bkcVar, this, 0));
        this.c = nej.b(new bkf(bkcVar, this, 2));
        neh nehVar = bkm.a;
        nec.c(new bkf(bkcVar, this, 1));
    }
}
