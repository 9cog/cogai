package defpackage;
/* compiled from: PG */
/* renamed from: oqn  reason: default package */
/* loaded from: classes.dex */
public final class oqn extends ogp implements oft {
    final /* synthetic */ oqj a;
    final /* synthetic */ okn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqn(oqj oqjVar, okn oknVar) {
        super(1);
        this.a = oqjVar;
        this.b = oknVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Throwable th = (Throwable) obj;
        if (th == null) {
            this.a.a(this.b.bO());
        } else {
            this.a.b(th);
        }
        return ocn.a;
    }
}
