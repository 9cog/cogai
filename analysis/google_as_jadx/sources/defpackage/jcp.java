package defpackage;
/* renamed from: jcp  reason: default package */
/* loaded from: classes.dex */
public final class jcp extends oex {
    /* synthetic */ Object a;
    int b;
    final /* synthetic */ jcq c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcp(jcq jcqVar, oei oeiVar) {
        super(oeiVar);
        this.c = jcqVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
