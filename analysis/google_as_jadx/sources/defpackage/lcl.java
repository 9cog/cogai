package defpackage;
/* compiled from: PG */
/* renamed from: lcl  reason: default package */
/* loaded from: classes.dex */
final class lcl extends ldr {
    final /* synthetic */ lcm a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcl(lcm lcmVar, lcp lcpVar) {
        super(lcpVar);
        this.a = lcmVar;
    }

    @Override // defpackage.ldr
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        lcp g = ((lcp) obj).g();
        if (g == this.a.a) {
            return null;
        }
        return g;
    }
}
