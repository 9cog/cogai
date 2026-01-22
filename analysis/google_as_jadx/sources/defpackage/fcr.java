package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fcr  reason: default package */
/* loaded from: classes.dex */
public final class fcr implements fck {
    public final agp a;
    public final afr b = new fcl();
    public final afp c = new fcm();

    public fcr(agp agpVar) {
        this.a = agpVar;
    }

    @Override // defpackage.fck
    public final Object a(oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fcp(1, (byte[]) null), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }

    @Override // defpackage.fck
    public final /* synthetic */ Object b(oft oftVar, oei oeiVar) {
        return fha.h(this, oftVar, oeiVar);
    }

    @Override // defpackage.fck
    public final Object c(int i, long j, oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fcn(j, i), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }

    @Override // defpackage.fck
    public final Object d(long j, long j2, oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fco(j, j2), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }

    @Override // defpackage.fck
    public final Object e(oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fcp(0), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }

    @Override // defpackage.fck
    public final Object f(oei oeiVar) {
        return wl.o(this.a, true, true, new fcp(2, (char[]) null), oeiVar);
    }

    @Override // defpackage.fck
    public final Object g(fcs fcsVar, oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fcq(this, fcsVar, 0), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }

    @Override // defpackage.fck
    public final Object h(List list, oei oeiVar) {
        Object o = wl.o(this.a, false, true, new fcq(this, list, 2), oeiVar);
        if (o == oeq.a) {
            return o;
        }
        return ocn.a;
    }
}
