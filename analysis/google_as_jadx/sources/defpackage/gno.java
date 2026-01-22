package defpackage;
/* compiled from: PG */
/* renamed from: gno  reason: default package */
/* loaded from: classes.dex */
public final class gno implements gnk {
    private static final lph a = fmf.a;
    private final hdy b;
    private lgy c = lmh.a;

    public gno(hdy hdyVar) {
        this.b = hdyVar;
        hdyVar.g(new hel() { // from class: gnn
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gnm gnmVar = (gnm) obj;
                gnm gnmVar2 = (gnm) obj2;
                gno.this.b();
            }
        });
        b();
    }

    @Override // defpackage.gnk
    public final lgy a() {
        return this.c;
    }

    public final void b() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/config/impl/CutoffProviderImpl", "updateFlags", 57, "CutoffProviderImpl.java")).s("Updating text classifier flags in CutoffProvider.");
        gnm gnmVar = (gnm) this.b.f();
        lgu lguVar = new lgu();
        lguVar.h("address", Double.valueOf(gnmVar.c));
        lguVar.h("email", Double.valueOf(gnmVar.d));
        lguVar.h("phone_number", Double.valueOf(gnmVar.e));
        lguVar.h("web_url", Double.valueOf(gnmVar.f));
        lguVar.h("date_time", Double.valueOf(gnmVar.g));
        lguVar.h("date", Double.valueOf(gnmVar.h));
        lguVar.h("flight_number", Double.valueOf(gnmVar.i));
        lguVar.b();
        lgu lguVar2 = new lgu();
        lguVar2.h("address", Double.valueOf(gnmVar.j));
        lguVar2.h("email", Double.valueOf(gnmVar.k));
        lguVar2.h("phone_number", Double.valueOf(gnmVar.l));
        lguVar2.h("web_url", Double.valueOf(gnmVar.m));
        lguVar2.h("date_time", Double.valueOf(gnmVar.n));
        lguVar2.h("date", Double.valueOf(gnmVar.o));
        lguVar2.h("flight_number", Double.valueOf(gnmVar.p));
        lguVar2.b();
        lgu lguVar3 = new lgu();
        lguVar3.h("address", Double.valueOf(gnmVar.q));
        lguVar3.h("email", Double.valueOf(gnmVar.r));
        lguVar3.h("phone_number", Double.valueOf(gnmVar.s));
        lguVar3.h("web_url", Double.valueOf(gnmVar.t));
        lguVar3.h("date_time", Double.valueOf(gnmVar.u));
        lguVar3.h("date", Double.valueOf(gnmVar.v));
        lguVar3.h("flight_number", Double.valueOf(gnmVar.w));
        this.c = lguVar3.b();
    }
}
