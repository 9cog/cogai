package defpackage;
/* compiled from: PG */
/* renamed from: oqo  reason: default package */
/* loaded from: classes.dex */
public final class oqo extends ogp implements oft {
    final /* synthetic */ man a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqo(man manVar, int i) {
        super(1);
        this.b = i;
        this.a = manVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
            Throwable th = (Throwable) obj;
            this.a.cancel(false);
            return ocn.a;
        }
        Throwable th2 = (Throwable) obj;
        this.a.cancel(false);
        return ocn.a;
    }
}
