package defpackage;
/* compiled from: PG */
/* renamed from: qu  reason: default package */
/* loaded from: classes.dex */
public final class qu extends ogp implements oft {
    final /* synthetic */ man a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu(man manVar) {
        super(1);
        this.a = manVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Throwable th = (Throwable) obj;
        this.a.cancel(false);
        return ocn.a;
    }
}
