package defpackage;
/* renamed from: jeh  reason: default package */
/* loaded from: classes.dex */
public final class jeh extends oex {
    /* synthetic */ Object a;
    int b;
    final /* synthetic */ jei c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jeh(jei jeiVar, oei oeiVar) {
        super(oeiVar);
        this.c = jeiVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
