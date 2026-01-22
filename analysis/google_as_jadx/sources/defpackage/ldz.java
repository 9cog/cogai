package defpackage;

import j$.util.function.Function$CC;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ldz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ldz implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ ldz(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        lir lirVar;
        ley leyVar;
        ley leyVar2;
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return lgy.h((LinkedHashMap) obj);
                        }
                        return ((lia) obj).a();
                    }
                    return ((lgu) obj).b();
                }
                return ((lhx) obj).f();
            }
            bdy bdyVar = (bdy) obj;
            lgl lglVar = new lgl(bdyVar.a.size());
            ?? r1 = bdyVar.a;
            llu lluVar = llu.a;
            Collections.sort(r1, llt.a);
            Iterator it = bdyVar.a.iterator();
            if (it instanceof lir) {
                lirVar = (lir) it;
            } else {
                lirVar = new lir(it);
            }
            while (lirVar.hasNext()) {
                llu lluVar2 = (llu) lirVar.next();
                while (lirVar.hasNext()) {
                    if (!lirVar.b) {
                        lirVar.c = lirVar.a.next();
                        lirVar.b = true;
                    }
                    llu lluVar3 = (llu) lirVar.c;
                    if (lluVar2.g(lluVar3)) {
                        hgz.ak(lluVar2.e(lluVar3).h(), "Overlapping ranges not permitted but found %s overlapping %s", lluVar2, lluVar3);
                        llu lluVar4 = (llu) lirVar.next();
                        int compareTo = lluVar2.b.compareTo(lluVar4.b);
                        int compareTo2 = lluVar2.c.compareTo(lluVar4.c);
                        if (compareTo > 0 || compareTo2 < 0) {
                            if (compareTo < 0 || compareTo2 > 0) {
                                if (compareTo <= 0) {
                                    leyVar = lluVar2.b;
                                } else {
                                    leyVar = lluVar4.b;
                                }
                                if (compareTo2 >= 0) {
                                    leyVar2 = lluVar2.c;
                                } else {
                                    leyVar2 = lluVar4.c;
                                }
                                lluVar4 = new llu(leyVar, leyVar2);
                            }
                            lluVar2 = lluVar4;
                        }
                    }
                }
                lglVar.h(lluVar2);
            }
            lgq f = lglVar.f();
            if (f.isEmpty()) {
                return lhw.a;
            }
            if (((lmc) f).c == 1 && ((llu) hgz.w(f)).equals(llu.a)) {
                return lhw.b;
            }
            return new lhw(f);
        }
        return ((lgl) obj).f();
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
