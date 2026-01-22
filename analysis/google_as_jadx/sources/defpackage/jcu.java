package defpackage;
/* renamed from: jcu  reason: default package */
/* loaded from: classes.dex */
public final class jcu extends oex {
    /* synthetic */ Object a;
    int b;
    final /* synthetic */ jcv c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcu(jcv jcvVar, oei oeiVar) {
        super(oeiVar);
        this.c = jcvVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
