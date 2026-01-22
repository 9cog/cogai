package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: omy  reason: default package */
/* loaded from: classes.dex */
public final class omy extends oex {
    /* synthetic */ Object a;
    final /* synthetic */ omz b;
    int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omy(omz omzVar, oei oeiVar) {
        super(oeiVar);
        this.b = omzVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object x = this.b.x(null, 0, 0L, this);
        if (x == oeq.a) {
            return x;
        }
        return new onh(x);
    }
}
