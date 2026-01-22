package defpackage;
/* compiled from: PG */
/* renamed from: mdt  reason: default package */
/* loaded from: classes.dex */
final class mdt implements obe {
    final /* synthetic */ mdv a;

    public mdt(mdv mdvVar) {
        this.a = mdvVar;
    }

    @Override // defpackage.obe
    public final void b() {
        this.a.c.j.a("Received half-close from server");
        this.a.c.f(lvt.STREAM_COMPLETED_RECEIVED);
        this.a.c.c.a(new med());
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        this.a.c.j.c(th, "Received error from server");
        this.a.c.f(lvt.STREAM_ERROR_RECEIVED);
        this.a.c.c.a(new mec(th));
    }

    @Override // defpackage.obe
    public final /* bridge */ /* synthetic */ void d(Object obj) {
        mgk mgkVar;
        mgj mgjVar;
        mgu mguVar = (mgu) obj;
        this.a.c.j.b("Received message from server: %s", mgl.a(mguVar.b));
        this.a.c.d.d += mguVar.getSerializedSize();
        mns createBuilder = lvn.a.createBuilder();
        int ordinal = mgl.a(mguVar.b).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        lvi lviVar = lvi.a;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        lvn lvnVar = (lvn) createBuilder.b;
                        lviVar.getClass();
                        lvnVar.d = lviVar;
                        lvnVar.c = 5;
                    }
                } else {
                    mns createBuilder2 = lvk.a.createBuilder();
                    if (mguVar.b == 3) {
                        mgkVar = (mgk) mguVar.c;
                    } else {
                        mgkVar = mgk.a;
                    }
                    if (mgkVar.b == 1) {
                        mgjVar = (mgj) mgkVar.c;
                    } else {
                        mgjVar = mgj.a;
                    }
                    for (mgi mgiVar : mgjVar.b) {
                        mns createBuilder3 = lvj.a.createBuilder();
                        int i = mgiVar.b;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        lvj lvjVar = (lvj) createBuilder3.b;
                        lvjVar.b |= 1;
                        lvjVar.c = i;
                        int size = mgiVar.c.size();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        lvj lvjVar2 = (lvj) createBuilder3.b;
                        lvjVar2.b |= 2;
                        lvjVar2.d = size;
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        lvk lvkVar = (lvk) createBuilder2.b;
                        lvj lvjVar3 = (lvj) createBuilder3.m();
                        lvjVar3.getClass();
                        moo mooVar = lvkVar.b;
                        if (!mooVar.c()) {
                            lvkVar.b = mnz.mutableCopy(mooVar);
                        }
                        lvkVar.b.add(lvjVar3);
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    lvn lvnVar2 = (lvn) createBuilder.b;
                    lvk lvkVar2 = (lvk) createBuilder2.m();
                    lvkVar2.getClass();
                    lvnVar2.d = lvkVar2;
                    lvnVar2.c = 4;
                }
            } else {
                lvm lvmVar = lvm.a;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                lvn lvnVar3 = (lvn) createBuilder.b;
                lvmVar.getClass();
                lvnVar3.d = lvmVar;
                lvnVar3.c = 3;
            }
        } else {
            lvl lvlVar = lvl.a;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            lvn lvnVar4 = (lvn) createBuilder.b;
            lvlVar.getClass();
            lvnVar4.d = lvlVar;
            lvnVar4.c = 2;
        }
        mns createBuilder4 = lwk.a.createBuilder();
        mns createBuilder5 = lvv.a.createBuilder();
        long serializedSize = mguVar.getSerializedSize();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lvn lvnVar5 = (lvn) createBuilder.b;
        lvnVar5.b = 1 | lvnVar5.b;
        lvnVar5.e = serializedSize;
        if (!createBuilder5.b.isMutable()) {
            createBuilder5.o();
        }
        lvv lvvVar = (lvv) createBuilder5.b;
        lvn lvnVar6 = (lvn) createBuilder.m();
        lvnVar6.getClass();
        lvvVar.c = lvnVar6;
        lvvVar.b = 2;
        if (!createBuilder4.b.isMutable()) {
            createBuilder4.o();
        }
        mdv mdvVar = this.a;
        lwk lwkVar = (lwk) createBuilder4.b;
        lvv lvvVar2 = (lvv) createBuilder5.m();
        lvvVar2.getClass();
        lwkVar.d = lvvVar2;
        lwkVar.c = 10;
        mdvVar.c.h(createBuilder4);
        mei meiVar = this.a.c;
        meiVar.c.a(new mee(meiVar.j, mguVar));
    }
}
