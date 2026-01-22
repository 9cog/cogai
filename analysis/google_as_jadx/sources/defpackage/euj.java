package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: euj  reason: default package */
/* loaded from: classes.dex */
public final class euj implements euc {
    public final agp a;
    public final afr b = new eud();
    public final afp c = new eue();

    public euj(agp agpVar) {
        this.a = agpVar;
    }

    @Override // defpackage.euc
    public final /* synthetic */ Object a(oft oftVar, oei oeiVar) {
        return dph.i(this, oftVar, oeiVar);
    }

    @Override // defpackage.euc
    public final Object b(oei oeiVar) {
        return wl.o(this.a, true, true, new eug(), oeiVar);
    }

    @Override // defpackage.euc
    public final Object c(List list, int i, oei oeiVar) {
        oek oekVar = null;
        eui euiVar = new eui(this, list, i, null);
        agp agpVar = this.a;
        if (agpVar.t()) {
            ags agsVar = new ags(new aim(agpVar, euiVar, null), null);
            aha ahaVar = (aha) oeiVar.e().get(aha.c);
            if (ahaVar != null) {
                oekVar = ahaVar.a;
            }
            if (oekVar != null) {
                return ogo.u(oekVar, agsVar, oeiVar);
            }
            return xm.b(agpVar, oeiVar.e(), agsVar, oeiVar);
        }
        return ogo.u(((oqt) agpVar.m()).a, new aip(agpVar, euiVar, null), oeiVar);
    }
}
