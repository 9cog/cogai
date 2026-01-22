package defpackage;
/* compiled from: PG */
/* renamed from: llx  reason: default package */
/* loaded from: classes.dex */
final class llx extends ldr {
    final Comparable a;
    final /* synthetic */ lma b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llx(lma lmaVar, Comparable comparable) {
        super(comparable);
        this.b = lmaVar;
        this.a = lmaVar.first();
    }

    @Override // defpackage.ldr
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (lma.T(comparable, this.a)) {
            return null;
        }
        return this.b.a.b(comparable);
    }
}
