package defpackage;
/* compiled from: PG */
/* renamed from: agg  reason: default package */
/* loaded from: classes.dex */
public final class agg extends oex {
    public /* synthetic */ Object a;
    public int b;
    final /* synthetic */ bdx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agg(bdx bdxVar, oei oeiVar) {
        super(oeiVar);
        this.c = bdxVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.n(null, this);
    }
}
