package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: lbg  reason: default package */
/* loaded from: classes.dex */
public class lbg {
    public static final lbg a;
    public static final lbg b;
    public static final lbg c;
    public static final lbg d;
    public static final lbg e;
    public static final lbg f;
    public static final lbg g;
    public static final lbg h;
    static final lbg[] i;
    private static final /* synthetic */ lbg[] j;

    static {
        lbg lbgVar = new lbg("STRONG", 0);
        a = lbgVar;
        lbg lbgVar2 = new lbg() { // from class: lba
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                c(lcpVar, a2);
                return a2;
            }
        };
        b = lbgVar2;
        lbg lbgVar3 = new lbg() { // from class: lbb
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                d(lcpVar, a2);
                return a2;
            }
        };
        c = lbgVar3;
        lbg lbgVar4 = new lbg() { // from class: lbc
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                c(lcpVar, a2);
                d(lcpVar, a2);
                return a2;
            }
        };
        d = lbgVar4;
        lbg lbgVar5 = new lbg("WEAK", 4);
        e = lbgVar5;
        lbg lbgVar6 = new lbg() { // from class: lbd
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                c(lcpVar, a2);
                return a2;
            }
        };
        f = lbgVar6;
        lbg lbgVar7 = new lbg() { // from class: lbe
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                d(lcpVar, a2);
                return a2;
            }
        };
        g = lbgVar7;
        lbg lbgVar8 = new lbg() { // from class: lbf
            @Override // defpackage.lbg
            public final lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
                lcp a2 = super.a(lbuVar, lcpVar, lcpVar2, obj);
                c(lcpVar, a2);
                d(lcpVar, a2);
                return a2;
            }
        };
        h = lbgVar8;
        j = new lbg[]{lbgVar, lbgVar2, lbgVar3, lbgVar4, lbgVar5, lbgVar6, lbgVar7, lbgVar8};
        i = new lbg[]{lbgVar, lbgVar2, lbgVar3, lbgVar4, lbgVar5, lbgVar6, lbgVar7, lbgVar8};
    }

    public lbg(String str, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void c(lcp lcpVar, lcp lcpVar2) {
        lcpVar2.k(lcpVar.b());
        lco.c(lcpVar.h(), lcpVar2);
        lco.c(lcpVar2, lcpVar.f());
        lco.e(lcpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void d(lcp lcpVar, lcp lcpVar2) {
        lcpVar2.q(lcpVar.c());
        lco.d(lcpVar.i(), lcpVar2);
        lco.d(lcpVar2, lcpVar.g());
        lco.f(lcpVar);
    }

    public static lbg[] values() {
        return (lbg[]) j.clone();
    }

    public lcp a(lbu lbuVar, lcp lcpVar, lcp lcpVar2, Object obj) {
        return b(lbuVar, obj, lcpVar.a(), lcpVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lcp b(lbu lbuVar, Object obj, int i2, lcp lcpVar) {
        switch (ordinal()) {
            case 0:
                return new lbz(obj, i2, lcpVar);
            case 1:
                return new lbx(obj, i2, lcpVar);
            case 2:
                return new lcb(obj, i2, lcpVar);
            case 3:
                return new lby(obj, i2, lcpVar);
            case 4:
                return new lch(lbuVar.h, obj, i2, lcpVar);
            case Barcode.PRODUCT /* 5 */:
                return new lcf(lbuVar.h, obj, i2, lcpVar);
            case Barcode.SMS /* 6 */:
                return new lcj(lbuVar.h, obj, i2, lcpVar);
            case Barcode.TEXT /* 7 */:
                return new lcg(lbuVar.h, obj, i2, lcpVar);
            default:
                throw null;
        }
    }
}
