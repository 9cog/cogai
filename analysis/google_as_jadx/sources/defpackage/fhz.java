package defpackage;
/* compiled from: PG */
/* renamed from: fhz  reason: default package */
/* loaded from: classes.dex */
final class fhz extends ogp implements ofi {
    final /* synthetic */ fhy a;
    final /* synthetic */ ofi b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhz(fhy fhyVar, ofi ofiVar) {
        super(0);
        this.a = fhyVar;
        this.b = ofiVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        boolean z = false;
        if (this.a.g() && this.a.f("hotseat") && ((Number) this.b.a()).intValue() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
