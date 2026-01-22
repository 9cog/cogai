package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: iaa  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iaa implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ iaa(iac iacVar, hvs hvsVar, hvj hvjVar, int i) {
        this.d = i;
        this.a = iacVar;
        this.b = hvsVar;
        this.c = hvjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Comparator] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                ?? r0 = this.a;
                Object obj2 = this.b;
                return ((iac) this.c).p((igi) obj2, (igi) obj, r0, 1092);
            }
            ?? r02 = this.a;
            Object obj3 = this.b;
            return ((iac) this.c).p((igi) obj3, (igi) obj, r02, 1093);
        }
        iac iacVar = (iac) this.a;
        return knj.D(iacVar.n(iacVar.a.l((hvs) this.b, (hvj) this.c)), new hzx(iacVar, (igi) obj, 7), iacVar.b);
    }

    public /* synthetic */ iaa(iac iacVar, igi igiVar, Comparator comparator, int i) {
        this.d = i;
        this.c = iacVar;
        this.b = igiVar;
        this.a = comparator;
    }
}
