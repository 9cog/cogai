package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: gkf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gkf implements lzc {
    public final /* synthetic */ gkj a;
    private final /* synthetic */ int b;

    public /* synthetic */ gkf(gkj gkjVar, int i) {
        this.b = i;
        this.a = gkjVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            ict ictVar = (ict) obj;
            bjs b = bjs.b(((bjt) ictVar.a).c);
            if (b == null) {
                b = bjs.ENQUEUE_STATUS_FAIL;
            }
            int ordinal = b.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1 && ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            return mgb.I(gjv.DOWNLOAD_FAILED);
                        }
                        return mgb.I(gjv.DOWNLOAD_SUCCESSFUL);
                    }
                } else {
                    return knj.C((man) ((kzi) ictVar.b).b(), new kza() { // from class: gkh
                        @Override // defpackage.kza
                        public final Object a(Object obj2) {
                            jkw jkwVar = (jkw) obj2;
                            lph lphVar = gkj.a;
                            return gjv.DOWNLOAD_SUCCESSFUL;
                        }
                    }, this.a.c);
                }
            }
            return mgb.I(gjv.DOWNLOAD_ENQUEUE_FAILED);
        }
        jlg jlgVar = (jlg) obj;
        lgq lgqVar = jlgVar.a;
        lph lphVar = jlp.a;
        lhz k = jro.k(lgqVar);
        gkj gkjVar = this.a;
        final man g = gkjVar.g(k);
        final man g2 = gkjVar.g(jlgVar.b);
        final man g3 = gkjVar.g(jro.k(jlgVar.c));
        return knj.L(g, g2, g3).m(new Callable() { // from class: gkc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                lph lphVar2 = gkj.a;
                mns createBuilder = gkm.a.createBuilder();
                Iterable iterable = (Iterable) mgb.P(man.this);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                gkm gkmVar = (gkm) createBuilder.b;
                moo mooVar = gkmVar.b;
                if (!mooVar.c()) {
                    gkmVar.b = mnz.mutableCopy(mooVar);
                }
                man manVar = g2;
                mmh.addAll(iterable, gkmVar.b);
                Iterable iterable2 = (Iterable) mgb.P(manVar);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                gkm gkmVar2 = (gkm) createBuilder.b;
                moo mooVar2 = gkmVar2.c;
                if (!mooVar2.c()) {
                    gkmVar2.c = mnz.mutableCopy(mooVar2);
                }
                man manVar2 = g3;
                mmh.addAll(iterable2, gkmVar2.c);
                Iterable iterable3 = (Iterable) mgb.P(manVar2);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                gkm gkmVar3 = (gkm) createBuilder.b;
                moo mooVar3 = gkmVar3.d;
                if (!mooVar3.c()) {
                    gkmVar3.d = mnz.mutableCopy(mooVar3);
                }
                mmh.addAll(iterable3, gkmVar3.d);
                return (gkm) createBuilder.m();
            }
        }, gkjVar.c);
    }
}
