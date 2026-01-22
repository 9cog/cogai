package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jeq  reason: default package */
/* loaded from: classes.dex */
public final class jeq extends oex {
    long a;
    long b;
    Object c;
    /* synthetic */ Object d;
    final /* synthetic */ jes e;
    int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jeq(jes jesVar, oei oeiVar) {
        super(oeiVar);
        this.e = jesVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.b(0L, 0L, this);
    }
}
