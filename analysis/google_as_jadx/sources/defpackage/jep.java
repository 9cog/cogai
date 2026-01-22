package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jep  reason: default package */
/* loaded from: classes.dex */
public final class jep extends oex {
    Object a;
    /* synthetic */ Object b;
    final /* synthetic */ jes c;
    int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jep(jes jesVar, oei oeiVar) {
        super(oeiVar);
        this.c = jesVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
