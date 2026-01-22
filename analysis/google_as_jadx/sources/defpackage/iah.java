package defpackage;

import java.util.Comparator;
import java.util.List;
/* compiled from: PG */
/* renamed from: iah  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iah implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ iah(ial ialVar, hvw hvwVar, hvy hvyVar, int i) {
        this.d = i;
        this.c = ialVar;
        this.a = hvwVar;
        this.b = hvyVar;
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, java.util.Comparator] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                ial ialVar = (ial) this.c;
                return knj.D(ialVar.b(ialVar.c.h((hvw) this.a, (hvy) this.b)), new iae(ialVar, (igi) obj, 1), ialVar.d);
            }
            ial ialVar2 = (ial) this.c;
            return knj.C(ialVar2.c.h((hvw) this.a, (hvy) this.b), new iag((Boolean) obj, 1), ialVar2.d);
        }
        ial ialVar3 = (ial) this.a;
        igi igiVar = (igi) obj;
        ialVar3.e.D();
        Object obj2 = this.b;
        if (iey.b(10000L)) {
            if (igi.d((igi) obj2, igiVar, this.c)) {
                ialVar3.a.p(1106);
            } else {
                ialVar3.a.p(1103);
            }
        }
        igi igiVar2 = (igi) obj2;
        if (igiVar2.a) {
            List list = (List) igiVar2.a();
            hgz.at(list);
            return mgb.I(list);
        }
        Object b = igiVar2.b();
        hgz.at(b);
        return mgb.H((Throwable) b);
    }

    public /* synthetic */ iah(ial ialVar, igi igiVar, Comparator comparator, int i) {
        this.d = i;
        this.a = ialVar;
        this.b = igiVar;
        this.c = comparator;
    }
}
