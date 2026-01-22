package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: elz  reason: default package */
/* loaded from: classes.dex */
public final class elz extends oex {
    /* synthetic */ Object a;
    int b;
    final /* synthetic */ elm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elz(elm elmVar, oei oeiVar) {
        super(oeiVar);
        this.c = elmVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
