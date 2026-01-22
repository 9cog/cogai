package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: enp  reason: default package */
/* loaded from: classes.dex */
public final class enp extends oex {
    /* synthetic */ Object a;
    final /* synthetic */ enr b;
    int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enp(enr enrVar, oei oeiVar) {
        super(oeiVar);
        this.b = enrVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
