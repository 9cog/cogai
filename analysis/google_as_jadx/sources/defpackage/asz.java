package defpackage;
/* compiled from: PG */
/* renamed from: asz  reason: default package */
/* loaded from: classes.dex */
final class asz extends ogp implements oft {
    final /* synthetic */ aps a;
    final /* synthetic */ man b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asz(aps apsVar, man manVar) {
        super(1);
        this.a = apsVar;
        this.b = manVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof asm) {
            this.a.e(((asm) th).a);
        }
        this.b.cancel(false);
        return ocn.a;
    }
}
