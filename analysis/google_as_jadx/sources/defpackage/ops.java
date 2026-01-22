package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ops  reason: default package */
/* loaded from: classes.dex */
public final class ops extends oex {
    /* synthetic */ Object a;
    final /* synthetic */ opt b;
    int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ops(opt optVar, oei oeiVar) {
        super(oeiVar);
        this.b = optVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
