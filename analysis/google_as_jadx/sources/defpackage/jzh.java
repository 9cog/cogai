package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: jzh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzh implements lzc {
    public final /* synthetic */ jzi a;
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;
    private final /* synthetic */ int d;

    public /* synthetic */ jzh(jzi jziVar, int i, List list, int i2) {
        this.d = i2;
        this.a = jziVar;
        this.b = i;
        this.c = list;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        man M;
        if (this.d != 0) {
            final mpk mpkVar = (mpk) obj;
            final List list = this.c;
            final int i = this.b;
            ngw S = mgb.S(list);
            final jzi jziVar = this.a;
            return S.b(kwy.b(new lzb() { // from class: jzg
                @Override // defpackage.lzb
                public final man a() {
                    man I = mgb.I(mpkVar);
                    for (int i2 = 0; i2 < i; i2++) {
                        if (((Boolean) mgb.P((Future) list.get(i2))).booleanValue()) {
                            final kac kacVar = (kac) jzi.this.a.get(i2);
                            I = lys.h(I, kwy.c(new lzc() { // from class: jzf
                                /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, kab] */
                                @Override // defpackage.lzc
                                public final man a(Object obj2) {
                                    kac kacVar2 = kac.this;
                                    bdy bdyVar = new bdy(kacVar2.e, (byte[]) null);
                                    return mgb.I(kacVar2.f.a.a(bdyVar, (mpk) obj2));
                                }
                            }), lzj.a);
                        }
                    }
                    return I;
                }
            }), jziVar.b);
        }
        int i2 = this.b;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            if (((Boolean) mgb.P((Future) this.c.get(i3))).booleanValue()) {
                kac kacVar = (kac) this.a.a.get(i3);
                if (((Boolean) kacVar.d.a()).booleanValue()) {
                    M = mai.a;
                } else {
                    M = mgb.M(new jzy(kacVar, 1), kacVar.b);
                }
                arrayList.add(M);
            }
        }
        return mgb.U(arrayList).a(new Callable() { // from class: lzd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return null;
            }
        }, lzj.a);
    }

    public /* synthetic */ jzh(jzi jziVar, List list, int i, int i2) {
        this.d = i2;
        this.a = jziVar;
        this.c = list;
        this.b = i;
    }
}
