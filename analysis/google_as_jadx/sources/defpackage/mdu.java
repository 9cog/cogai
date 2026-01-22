package defpackage;
/* compiled from: PG */
/* renamed from: mdu  reason: default package */
/* loaded from: classes.dex */
final class mdu implements obe {
    final /* synthetic */ obe a;
    final /* synthetic */ mdv b;

    public mdu(mdv mdvVar, obe obeVar) {
        this.a = obeVar;
        this.b = mdvVar;
    }

    @Override // defpackage.obe
    public final void b() {
        this.b.c.j.a("Sending half-close to server");
        this.b.c.f(lvt.STREAM_COMPLETED_SENT);
        this.a.b();
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        this.b.c.j.c(th, "Sending error to server");
        this.b.c.f(lvt.STREAM_ERROR_SENT);
        this.a.c(th);
    }

    @Override // defpackage.obe
    public final /* bridge */ /* synthetic */ void d(Object obj) {
        mfv mfvVar;
        mfz mfzVar = (mfz) obj;
        this.b.c.j.b("Sending message to server: %s", mfw.a(mfzVar.b));
        this.b.c.d.c += mfzVar.getSerializedSize();
        this.a.d(mfzVar);
        mns createBuilder = lvs.a.createBuilder();
        int ordinal = mfw.a(mfzVar.b).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    mns createBuilder2 = lvp.a.createBuilder();
                    if (mfzVar.b == 3) {
                        mfvVar = (mfv) mfzVar.c;
                    } else {
                        mfvVar = mfv.a;
                    }
                    for (mfu mfuVar : mfvVar.b) {
                        mns createBuilder3 = lvo.a.createBuilder();
                        int i = mfuVar.b;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar = createBuilder3.b;
                        lvo lvoVar = (lvo) mnzVar;
                        lvoVar.b |= 1;
                        lvoVar.c = i;
                        int i2 = mfuVar.c;
                        if (!mnzVar.isMutable()) {
                            createBuilder3.o();
                        }
                        lvo lvoVar2 = (lvo) createBuilder3.b;
                        lvoVar2.b |= 2;
                        lvoVar2.d = i2;
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        lvp lvpVar = (lvp) createBuilder2.b;
                        lvo lvoVar3 = (lvo) createBuilder3.m();
                        lvoVar3.getClass();
                        moo mooVar = lvpVar.b;
                        if (!mooVar.c()) {
                            lvpVar.b = mnz.mutableCopy(mooVar);
                        }
                        lvpVar.b.add(lvoVar3);
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    lvs lvsVar = (lvs) createBuilder.b;
                    lvp lvpVar2 = (lvp) createBuilder2.m();
                    lvpVar2.getClass();
                    lvsVar.d = lvpVar2;
                    lvsVar.c = 4;
                }
            } else {
                lvr lvrVar = lvr.a;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                lvs lvsVar2 = (lvs) createBuilder.b;
                lvrVar.getClass();
                lvsVar2.d = lvrVar;
                lvsVar2.c = 3;
            }
        } else {
            lvq lvqVar = lvq.a;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            lvs lvsVar3 = (lvs) createBuilder.b;
            lvqVar.getClass();
            lvsVar3.d = lvqVar;
            lvsVar3.c = 2;
        }
        mns createBuilder4 = lwk.a.createBuilder();
        mns createBuilder5 = lvv.a.createBuilder();
        long serializedSize = mfzVar.getSerializedSize();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lvs lvsVar4 = (lvs) createBuilder.b;
        lvsVar4.b |= 1;
        lvsVar4.e = serializedSize;
        if (!createBuilder5.b.isMutable()) {
            createBuilder5.o();
        }
        lvv lvvVar = (lvv) createBuilder5.b;
        lvs lvsVar5 = (lvs) createBuilder.m();
        lvsVar5.getClass();
        lvvVar.c = lvsVar5;
        lvvVar.b = 1;
        if (!createBuilder4.b.isMutable()) {
            createBuilder4.o();
        }
        mdv mdvVar = this.b;
        lwk lwkVar = (lwk) createBuilder4.b;
        lvv lvvVar2 = (lvv) createBuilder5.m();
        lvvVar2.getClass();
        lwkVar.d = lvvVar2;
        lwkVar.c = 10;
        mdvVar.c.h(createBuilder4);
    }
}
