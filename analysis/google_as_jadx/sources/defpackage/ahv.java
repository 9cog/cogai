package defpackage;
/* compiled from: PG */
/* renamed from: ahv  reason: default package */
/* loaded from: classes.dex */
public final class ahv extends oex {
    /* synthetic */ Object a;
    int b;
    Object c;
    final /* synthetic */ ahw d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahv(ahw ahwVar, oei oeiVar) {
        super(oeiVar);
        this.d = ahwVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.d.a(null, this);
    }
}
