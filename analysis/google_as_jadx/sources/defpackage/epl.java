package defpackage;

import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.List;
/* compiled from: PG */
/* renamed from: epl  reason: default package */
/* loaded from: classes.dex */
public final class epl implements ivg, iki {
    private final egr a;

    public epl(egr egrVar) {
        this.a = egrVar;
    }

    private static final mns y(itt ittVar, inc incVar, String str) {
        mns createBuilder = bgu.a.createBuilder();
        msj msjVar = (msj) epk.c.a(ittVar);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgu bguVar = (bgu) createBuilder.b;
        bguVar.c = msjVar.s;
        bguVar.b |= 1;
        if (str != null && !str.isEmpty()) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar2 = (bgu) createBuilder.b;
            bguVar2.b |= 4;
            bguVar2.e = str;
        }
        if (incVar == null) {
            return createBuilder;
        }
        if (!incVar.b().isEmpty()) {
            String b = incVar.b();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar3 = (bgu) createBuilder.b;
            bguVar3.b |= 2;
            bguVar3.d = b;
        }
        int a = incVar.a();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgu bguVar4 = (bgu) createBuilder.b;
        bguVar4.b |= 8;
        bguVar4.f = a;
        return createBuilder;
    }

    @Override // defpackage.iki
    public final void d(String str) {
        mns createBuilder = bgu.a.createBuilder();
        msj msjVar = (msj) epk.c.a(itt.SUPERPACK_CANCELLED);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgu bguVar = (bgu) mnzVar;
        bguVar.c = msjVar.s;
        bguVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        egr egrVar = this.a;
        bgu bguVar2 = (bgu) createBuilder.b;
        str.getClass();
        bguVar2.b |= 2;
        bguVar2.d = str;
        egrVar.x((bgu) createBuilder.m());
    }

    @Override // defpackage.ioc
    public final void e(Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns createBuilder = bgu.a.createBuilder();
            msj msjVar = (msj) epk.c.a(itt.UNKNOWN);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar = (bgu) createBuilder.b;
            bguVar.c = msjVar.s;
            bguVar.b |= 1;
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgu bguVar2 = (bgu) mnzVar;
            bguVar2.j = mscVar.A;
            bguVar2.b |= 128;
            long j = lvgVar.c;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar3 = (bgu) createBuilder.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) createBuilder.m());
        }
    }

    @Override // defpackage.irj
    public final void g(ily ilyVar, String str, inc incVar, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns y = y(itt.DOWNLOAD_FAILED, incVar, str);
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar = (bgu) y.b;
            bgu bguVar2 = bgu.a;
            bguVar.j = mscVar.A;
            bguVar.b |= 128;
            long j = lvgVar.c;
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar3 = (bgu) y.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) y.m());
        }
    }

    @Override // defpackage.irj
    public final void h(ily ilyVar, String str, inc incVar, long j, imf imfVar) {
        mns y = y(itt.DOWNLOAD_STARTED, incVar, str);
        if (!y.b.isMutable()) {
            y.o();
        }
        egr egrVar = this.a;
        bgu bguVar = (bgu) y.b;
        bgu bguVar2 = bgu.a;
        bguVar.b |= 16;
        bguVar.g = j;
        egrVar.x((bgu) y.m());
    }

    @Override // defpackage.irj
    public final void i(ily ilyVar, String str, inc incVar, long j) {
        mns y = y(itt.DOWNLOAD_COMPLETED, incVar, str);
        if (!y.b.isMutable()) {
            y.o();
        }
        egr egrVar = this.a;
        bgu bguVar = (bgu) y.b;
        bgu bguVar2 = bgu.a;
        bguVar.b |= 16;
        bguVar.g = j;
        egrVar.x((bgu) y.m());
    }

    @Override // defpackage.ipl
    public final void j(ily ilyVar, inc incVar, String str, its itsVar) {
        mns y = y(itt.PACK_DELETED, incVar, str);
        mse mseVar = (mse) epk.b.a(itsVar);
        if (!y.b.isMutable()) {
            y.o();
        }
        egr egrVar = this.a;
        bgu bguVar = (bgu) y.b;
        bgu bguVar2 = bgu.a;
        bguVar.h = mseVar.m;
        bguVar.b |= 32;
        egrVar.x((bgu) y.m());
    }

    @Override // defpackage.iki
    public final void l(inc incVar, String str, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns y = y(itt.MANIFEST_PARSING_FAILURE, incVar, str);
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar = (bgu) y.b;
            bgu bguVar2 = bgu.a;
            bguVar.j = mscVar.A;
            bguVar.b |= 128;
            long j = lvgVar.c;
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar3 = (bgu) y.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) y.m());
        }
    }

    @Override // defpackage.iki
    public final void n(String str, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns createBuilder = bgu.a.createBuilder();
            msj msjVar = (msj) epk.c.a(itt.SUPERPACK_RELEASE_FAILURE);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgu bguVar = (bgu) mnzVar;
            bguVar.c = msjVar.s;
            bguVar.b |= 1;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar2 = (bgu) createBuilder.b;
            str.getClass();
            bguVar2.b |= 2;
            bguVar2.d = str;
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            bgu bguVar3 = (bgu) mnzVar2;
            bguVar3.j = mscVar.A;
            bguVar3.b |= 128;
            long j = lvgVar.c;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar4 = (bgu) createBuilder.b;
            bguVar4.b |= 256;
            bguVar4.k = j;
            egrVar.x((bgu) createBuilder.m());
        }
    }

    @Override // defpackage.iki
    public final void o(String str) {
        mns createBuilder = bgu.a.createBuilder();
        msj msjVar = (msj) epk.c.a(itt.SUPERPACK_RELEASED);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgu bguVar = (bgu) mnzVar;
        bguVar.c = msjVar.s;
        bguVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        egr egrVar = this.a;
        bgu bguVar2 = (bgu) createBuilder.b;
        str.getClass();
        bguVar2.b |= 2;
        bguVar2.d = str;
        egrVar.x((bgu) createBuilder.m());
    }

    @Override // defpackage.ipl
    public final void p(String str, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns createBuilder = bgu.a.createBuilder();
            msj msjVar = (msj) epk.c.a(itt.UNKNOWN);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgu bguVar = (bgu) mnzVar;
            bguVar.c = msjVar.s;
            bguVar.b |= 1;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar2 = (bgu) createBuilder.b;
            bguVar2.b |= 2;
            bguVar2.d = str;
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            bgu bguVar3 = (bgu) mnzVar2;
            bguVar3.j = mscVar.A;
            bguVar3.b |= 128;
            long j = lvgVar.c;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar4 = (bgu) createBuilder.b;
            bguVar4.b |= 256;
            bguVar4.k = j;
            egrVar.x((bgu) createBuilder.m());
        }
    }

    @Override // defpackage.ivg
    public final void q(Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns createBuilder = bgu.a.createBuilder();
            msj msjVar = (msj) epk.c.a(itt.DOWNLOAD_SCHEDULING_FAILURE);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar = (bgu) createBuilder.b;
            bguVar.c = msjVar.s;
            bguVar.b |= 1;
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgu bguVar2 = (bgu) mnzVar;
            bguVar2.j = mscVar.A;
            bguVar2.b |= 128;
            long j = lvgVar.c;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            bgu bguVar3 = (bgu) createBuilder.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) createBuilder.m());
        }
    }

    @Override // defpackage.irv
    public final void r(ily ilyVar, inc incVar, String str, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns y = y(itt.UNPACKING_FAILURE, incVar, str);
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar = (bgu) y.b;
            bgu bguVar2 = bgu.a;
            bguVar.j = mscVar.A;
            bguVar.b |= 128;
            long j = lvgVar.c;
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar3 = (bgu) y.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) y.m());
        }
    }

    @Override // defpackage.irv
    public final void s(ily ilyVar, inc incVar, String str, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns y = y(itt.VALIDATION_FAILURE, incVar, str);
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar = (bgu) y.b;
            bgu bguVar2 = bgu.a;
            bguVar.j = mscVar.A;
            bguVar.b |= 128;
            long j = lvgVar.c;
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar3 = (bgu) y.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) y.m());
        }
    }

    @Override // defpackage.ivg
    public final void u(List list, inc incVar) {
        this.a.x((bgu) y(itt.DOWNLOAD_STARTED, incVar, (String) Collection.EL.stream(list).collect(Collectors.joining(", "))).m());
    }

    @Override // defpackage.ivg
    public final void v(List list, inc incVar) {
        this.a.x((bgu) y(itt.DOWNLOAD_SCHEDULED, incVar, (String) Collection.EL.stream(list).collect(Collectors.joining(", "))).m());
    }

    @Override // defpackage.ivg
    public final void w(List list, inc incVar, Throwable th) {
        for (lvg lvgVar : iqi.c(th)) {
            egr egrVar = this.a;
            mns y = y(itt.DOWNLOAD_SCHEDULING_FAILURE, incVar, (String) Collection.EL.stream(list).collect(Collectors.joining(", ")));
            epk epkVar = epk.d;
            itr b = itr.b(lvgVar.b);
            if (b == null) {
                b = itr.UNRECOGNIZED;
            }
            msc mscVar = (msc) epkVar.a(b);
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar = (bgu) y.b;
            bgu bguVar2 = bgu.a;
            bguVar.j = mscVar.A;
            bguVar.b |= 128;
            long j = lvgVar.c;
            if (!y.b.isMutable()) {
                y.o();
            }
            bgu bguVar3 = (bgu) y.b;
            bguVar3.b |= 256;
            bguVar3.k = j;
            egrVar.x((bgu) y.m());
        }
    }

    @Override // defpackage.irj
    public final void x(String str, inc incVar, itq itqVar, long j) {
        mns y = y(itt.DOWNLOAD_PAUSED, incVar, str);
        if (!y.b.isMutable()) {
            y.o();
        }
        bgu bguVar = (bgu) y.b;
        bgu bguVar2 = bgu.a;
        bguVar.b |= 16;
        bguVar.g = j;
        msa msaVar = (msa) epk.a.a(itqVar);
        if (!y.b.isMutable()) {
            y.o();
        }
        egr egrVar = this.a;
        bgu bguVar3 = (bgu) y.b;
        bguVar3.i = msaVar.f;
        bguVar3.b |= 64;
        egrVar.x((bgu) y.m());
    }

    @Override // defpackage.ivg
    public final void b() {
    }

    @Override // defpackage.iki
    public final void c(String str, Throwable th) {
    }

    @Override // defpackage.ipl
    public final void k(ily ilyVar, int i) {
    }

    @Override // defpackage.irj
    public final void t(ily ilyVar, boolean z) {
    }

    @Override // defpackage.irj
    public final void f(ily ilyVar, String str, inc incVar, long j) {
    }

    @Override // defpackage.iki
    public final void m(ily ilyVar, inc incVar, String str, boolean z) {
    }

    @Override // defpackage.irj
    public final void a(ily ilyVar, String str, inc incVar, long j, long j2) {
    }
}
