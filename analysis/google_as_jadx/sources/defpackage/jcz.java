package defpackage;
/* renamed from: jcz  reason: default package */
/* loaded from: classes.dex */
public final class jcz extends oex {
    /* synthetic */ Object a;
    int b;
    final /* synthetic */ jda c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcz(jda jdaVar, oei oeiVar) {
        super(oeiVar);
        this.c = jdaVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
