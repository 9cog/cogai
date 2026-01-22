package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: mei  reason: default package */
/* loaded from: classes.dex */
public final class mei extends mer {
    public final mbc a;
    public final lai b;
    public final mdm c;
    public final mef d;
    private final AtomicInteger m;
    private final AtomicBoolean n;

    public mei(mdf mdfVar) {
        super(mdfVar);
        hgz.at(mdfVar.b);
        lai laiVar = mdfVar.a;
        hgz.at(laiVar);
        this.b = laiVar;
        AtomicInteger atomicInteger = new AtomicInteger();
        this.m = atomicInteger;
        mef mefVar = new mef(this, laiVar);
        this.d = mefVar;
        this.a = new mbc();
        this.c = new mdm(this.j, new meh(this));
        this.n = new AtomicBoolean(false);
        men menVar = this.g;
        meu meuVar = this.f;
        String str = meuVar.e;
        String str2 = meuVar.f;
        long j = this.h;
        mns createBuilder = lwk.a.createBuilder();
        lwj lwjVar = lwj.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwk lwkVar = (lwk) createBuilder.b;
        lwjVar.getClass();
        lwkVar.d = lwjVar;
        lwkVar.c = 6;
        i(menVar, str, str2, j, atomicInteger, mefVar, createBuilder);
        if (mew.a.a(this.j)) {
            return;
        }
        nqj nqjVar = new nqj();
        nqjVar.a = "Could not initialize PIR library.";
        nqjVar.c = lwf.INTERNAL_ERROR;
        throw new mel(nqjVar);
    }

    private static void i(men menVar, String str, String str2, long j, AtomicInteger atomicInteger, mef mefVar, mns mnsVar) {
        mns createBuilder = lwl.a.createBuilder();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwk lwkVar = (lwk) mnsVar.b;
        lwk lwkVar2 = lwk.a;
        lwkVar.b |= 1;
        lwkVar.e = str;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar = mnsVar.b;
        lwk lwkVar3 = (lwk) mnzVar;
        lwkVar3.b |= 2;
        lwkVar3.f = str2;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        lwk lwkVar4 = (lwk) mnsVar.b;
        lwkVar4.b |= 4;
        lwkVar4.g = j;
        long a = mefVar.a.a(TimeUnit.MILLISECONDS);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwk lwkVar5 = (lwk) mnsVar.b;
        lwkVar5.b |= 16;
        lwkVar5.i = a;
        long andIncrement = atomicInteger.getAndIncrement();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwk lwkVar6 = (lwk) mnsVar.b;
        lwkVar6.b |= 8;
        lwkVar6.h = andIncrement;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwl lwlVar = (lwl) createBuilder.b;
        lwk lwkVar7 = (lwk) mnsVar.m();
        lwkVar7.getClass();
        lwlVar.c = lwkVar7;
        lwlVar.b = 1;
        menVar.c((lwl) createBuilder.m());
    }

    @Override // defpackage.mer
    public final man a() {
        return this.a;
    }

    @Override // defpackage.mer
    public final void b() {
        this.n.set(true);
        this.c.a(new mdr());
    }

    @Override // defpackage.mer
    public final boolean c() {
        return this.n.get();
    }

    @Override // defpackage.mer
    public final mpe d() {
        return this.k;
    }

    public final void e() {
        mpe mpeVar = this.k;
        if (mpeVar != null && !mpeVar.a()) {
            b();
        }
    }

    public final void f(lvt lvtVar) {
        mns createBuilder = lwk.a.createBuilder();
        mns createBuilder2 = lvv.a.createBuilder();
        mns createBuilder3 = lvu.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        lvu lvuVar = (lvu) createBuilder3.b;
        lvuVar.c = lvtVar.f;
        lvuVar.b |= 1;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lvv lvvVar = (lvv) createBuilder2.b;
        lvu lvuVar2 = (lvu) createBuilder3.m();
        lvuVar2.getClass();
        lvvVar.c = lvuVar2;
        lvvVar.b = 3;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwk lwkVar = (lwk) createBuilder.b;
        lvv lvvVar2 = (lvv) createBuilder2.m();
        lvvVar2.getClass();
        lwkVar.d = lvvVar2;
        lwkVar.c = 10;
        h(createBuilder);
    }

    public final void g(mns mnsVar, kzz kzzVar) {
        mns createBuilder = lwk.a.createBuilder();
        long a = kzzVar.a(TimeUnit.MILLISECONDS);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lvz lvzVar = (lvz) mnsVar.b;
        lvz lvzVar2 = lvz.a;
        lvzVar.b |= 1;
        lvzVar.e = a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwk lwkVar = (lwk) createBuilder.b;
        lvz lvzVar3 = (lvz) mnsVar.m();
        lvzVar3.getClass();
        lwkVar.d = lvzVar3;
        lwkVar.c = 9;
        h(createBuilder);
    }

    public final void h(mns mnsVar) {
        men menVar = this.g;
        meu meuVar = this.f;
        i(menVar, meuVar.e, meuVar.f, this.h, this.m, this.d, mnsVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.b("PirDownloadTask running; uri=%s", this.f);
        this.c.run();
    }
}
