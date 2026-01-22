package defpackage;
/* compiled from: PG */
/* renamed from: lay  reason: default package */
/* loaded from: classes.dex */
final class lay extends ldr {
    final /* synthetic */ laz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lay(laz lazVar, lcp lcpVar) {
        super(lcpVar);
        this.a = lazVar;
    }

    @Override // defpackage.ldr
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        lcp f = ((lcp) obj).f();
        if (f == this.a.a) {
            return null;
        }
        return f;
    }
}
