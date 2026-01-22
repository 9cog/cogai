package defpackage;

import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cgx  reason: default package */
/* loaded from: classes.dex */
public final class cgx implements ekd {
    public static final lph a = flc.a;
    public final crf b;
    public final cnt c;
    public final cic d;
    public final cot e;
    public final cpe f;
    private final maq g;

    public cgx(crf crfVar, cnt cntVar, cic cicVar, cot cotVar, cpe cpeVar, maq maqVar) {
        this.b = crfVar;
        this.c = cntVar;
        this.d = cicVar;
        this.e = cotVar;
        this.f = cpeVar;
        this.g = maqVar;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return lxz.g(lys.g(lys.h(maf.q(mgb.N(new lzb() { // from class: cgw
            @Override // defpackage.lzb
            public final man a() {
                cgx cgxVar = cgx.this;
                cgxVar.d.g(2);
                cgxVar.e.h("Model was deleted");
                cgxVar.f.a();
                return mai.a;
            }
        }, this.g)), new lzc() { // from class: cgt
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r1 = (Void) obj;
                return cgx.this.b.b();
            }
        }, this.g), new kza() { // from class: cgu
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r4 = (Void) obj;
                cgx.this.c.t();
                ((lpe) ((lpe) cgx.a.f()).j("com/google/android/apps/miphone/aiai/captions/cleardata/CaptionsClearDataDelegate", "clearAllData", 75, "CaptionsClearDataDelegate.java")).s("clearAllData(): Resources were deleted.");
                return true;
            }
        }, this.g), Throwable.class, new kza() { // from class: cgv
            @Override // defpackage.kza
            public final Object a(Object obj) {
                ((lpe) ((lpe) ((lpe) cgx.a.g()).i((Throwable) obj)).j("com/google/android/apps/miphone/aiai/captions/cleardata/CaptionsClearDataDelegate", "clearAllData", 82, "CaptionsClearDataDelegate.java")).s("clearAllData(): Error deleting resources.");
                return false;
            }
        }, this.g);
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return mgb.I(true);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        if (i == 3) {
            return true;
        }
        return false;
    }
}
