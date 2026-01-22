package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: exz  reason: default package */
/* loaded from: classes.dex */
public final class exz extends oex {
    boolean a;
    /* synthetic */ Object b;
    final /* synthetic */ eya c;
    int d;
    eya e;
    String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exz(eya eyaVar, oei oeiVar) {
        super(oeiVar);
        this.c = eyaVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, false, this);
    }
}
