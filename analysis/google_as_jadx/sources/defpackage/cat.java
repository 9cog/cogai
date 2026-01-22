package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cat  reason: default package */
/* loaded from: classes.dex */
public final class cat {
    public final Map a = new LinkedHashMap();
    public long b;
    public int c;
    public boq d;
    public String e;
    public String f;
    public cah g;
    public boa h;
    public cai i;
    public can j;
    public byte k;
    private int l;
    private cau m;
    private long n;
    private long o;
    private lgy p;

    public final cav a() {
        boq boqVar;
        String str;
        String str2;
        cah cahVar;
        cau cauVar;
        cai caiVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        lgy h = lgy.h(this.a);
        this.p = h;
        boolean z7 = true;
        if (this.k == 31 && (boqVar = this.d) != null && (str = this.e) != null && (str2 = this.f) != null && (cahVar = this.g) != null && (cauVar = this.m) != null && h != null && (caiVar = this.i) != null) {
            cav cavVar = new cav(this.b, this.c, this.l, boqVar, str, str2, cahVar, cauVar, this.n, this.o, this.h, h, caiVar, this.j);
            if (cavVar.a >= 0) {
                z = true;
            } else {
                z = false;
            }
            hgz.am(z);
            long j = cavVar.f;
            if (cavVar.e != cau.NONE) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (j > 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 == z2) {
                z4 = true;
            } else {
                z4 = false;
            }
            hgz.am(z4);
            boa boaVar = cavVar.h;
            if (cavVar.e != cau.SUGGESTION_SELECTED) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (boaVar == null) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6 != z5) {
                z7 = false;
            }
            hgz.am(z7);
            return cavVar;
        }
        StringBuilder sb = new StringBuilder();
        if ((this.k & 1) == 0) {
            sb.append(" requestTimeMs");
        }
        if ((this.k & 2) == 0) {
            sb.append(" modelVersion");
        }
        if ((this.k & 4) == 0) {
            sb.append(" tcVersion");
        }
        if (this.d == null) {
            sb.append(" targetSlot");
        }
        if (this.e == null) {
            sb.append(" deviceLocale");
        }
        if (this.f == null) {
            sb.append(" languageTags");
        }
        if (this.g == null) {
            sb.append(" allCandidateEvaluations");
        }
        if (this.m == null) {
            sb.append(" userAction");
        }
        if ((this.k & 8) == 0) {
            sb.append(" userActionTimeMs");
        }
        if ((this.k & 16) == 0) {
            sb.append(" processingDurationMs");
        }
        if (this.p == null) {
            sb.append(" candidateIdToUserActionMap");
        }
        if (this.i == null) {
            sb.append(" modelStatus");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final lhz b() {
        Optional of;
        cah cahVar = this.g;
        if (cahVar == null) {
            of = Optional.empty();
        } else {
            of = Optional.of(cahVar);
        }
        return (lhz) of.map(new Function() { // from class: cas
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((cah) obj).c();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(lmi.a);
    }

    public final void c(long j) {
        this.o = j;
        this.k = (byte) (this.k | 16);
    }

    public final void d(int i) {
        this.l = i;
        this.k = (byte) (this.k | 4);
    }

    public final void e(cau cauVar) {
        if (cauVar != null) {
            this.m = cauVar;
            return;
        }
        throw new NullPointerException("Null userAction");
    }

    public final void f(long j) {
        this.n = j;
        this.k = (byte) (this.k | 8);
    }
}
