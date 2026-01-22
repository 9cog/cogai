package defpackage;

import android.content.Context;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: coa  reason: default package */
/* loaded from: classes.dex */
public final class coa implements cnt {
    public static final lph a = flc.a;
    public final nco b;
    public final cpc c;
    public final cpd d;
    public final Context e;
    public final egq f;
    public final fqf g;
    private final cji h;

    public coa(Context context, nco ncoVar, cpc cpcVar, cji cjiVar, cpd cpdVar, fqf fqfVar, egq egqVar) {
        this.e = context;
        this.b = ncoVar;
        this.c = cpcVar;
        this.h = cjiVar;
        this.g = fqfVar;
        this.d = cpdVar;
        this.f = egqVar;
    }

    public static mns F(int i) {
        mns createBuilder = fmr.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fmr fmrVar = (fmr) createBuilder.b;
        fmrVar.c = i - 1;
        fmrVar.b |= 1;
        return createBuilder;
    }

    @Override // defpackage.cnt
    public final void A() {
        dwy.e(new cnz(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void D(String str) {
        boolean z;
        mns F = F(14);
        int hashCode = str.hashCode();
        int i = 1;
        if (hashCode != -1561629405) {
            if (hashCode == 1831139720 && str.equals("android.permission.RECORD_AUDIO")) {
                z = false;
            }
            z = true;
        } else {
            if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                z = true;
            }
            z = true;
        }
        if (z) {
            if (z) {
                i = 3;
            }
        } else {
            i = 2;
        }
        if (!F.b.isMutable()) {
            F.o();
        }
        fmr fmrVar = (fmr) F.b;
        fmr fmrVar2 = fmr.a;
        fmrVar.h = i - 1;
        fmrVar.b |= 32;
        E(F);
    }

    public final void E(mns mnsVar) {
        dwy.e(new cnx(this, mnsVar, 0));
    }

    @Override // defpackage.cnt
    public final void a() {
        E(F(4));
    }

    @Override // defpackage.cnt
    public final void d() {
        E(F(15));
    }

    @Override // defpackage.cnt
    public final void e() {
        E(F(3));
    }

    @Override // defpackage.cnt
    public final void f() {
        E(F(2));
    }

    @Override // defpackage.cnt
    public final void g() {
        E(F(5));
    }

    @Override // defpackage.cnt
    public final void j(cnr cnrVar) {
        mns F = F(8);
        cnrVar.a.ifPresent(new cny(F, 0));
        E(F);
    }

    @Override // defpackage.cnt
    public final void k(cnr cnrVar) {
        mns F = F(9);
        cnrVar.a.ifPresent(new cny(F, 1));
        E(F);
    }

    @Override // defpackage.cnt
    public final void l() {
        E(F(16));
    }

    @Override // defpackage.cnt
    public final void p() {
        E(F(18));
    }

    @Override // defpackage.cnt
    public final void t() {
        E(F(11));
    }

    @Override // defpackage.cnt
    public final void u(cns cnsVar) {
        dwy.e(new cnx(this, cnsVar, 1));
    }

    @Override // defpackage.cnt
    public final void v() {
        E(F(13));
    }

    @Override // defpackage.cnt
    public final void x(String str) {
        if (this.h.ad()) {
            fqf fqfVar = this.g;
            mns F = F(12);
            String c = cnw.c(fqfVar, str);
            if (!F.b.isMutable()) {
                F.o();
            }
            fmr fmrVar = (fmr) F.b;
            fmr fmrVar2 = fmr.a;
            c.getClass();
            fmrVar.b |= 8;
            fmrVar.f = c;
            E(F);
        }
    }

    @Override // defpackage.cnt
    public final void y() {
        E(F(6));
    }

    @Override // defpackage.cnt
    public final void z() {
        dwy.e(new cnz(this, 1));
    }

    @Override // defpackage.cnt
    public final void i() {
    }

    @Override // defpackage.cnt
    public final void m() {
    }

    @Override // defpackage.cnt
    public final void n() {
    }

    @Override // defpackage.cnt
    public final void o() {
    }

    @Override // defpackage.cnt
    public final void q() {
    }

    @Override // defpackage.cnt
    public final void s() {
    }

    @Override // defpackage.cnt
    public final void C(String str) {
    }

    @Override // defpackage.cnt
    public final void b(int i) {
    }

    @Override // defpackage.cnt
    public final void c(int i) {
    }

    @Override // defpackage.cnt
    public final void h(int i) {
    }

    @Override // defpackage.cnt
    public final /* synthetic */ void r(String str) {
    }

    @Override // defpackage.cnt
    public final void B(int i, boolean z) {
    }

    @Override // defpackage.cnt
    public final void w(String str, int i) {
    }
}
