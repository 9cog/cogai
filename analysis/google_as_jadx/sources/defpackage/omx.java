package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: omx  reason: default package */
/* loaded from: classes.dex */
public final class omx extends oex {
    /* synthetic */ Object a;
    final /* synthetic */ omz b;
    int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omx(omz omzVar, oei oeiVar) {
        super(oeiVar);
        this.b = omzVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object e = omz.e(this.b, this);
        if (e == oeq.a) {
            return e;
        }
        return new onh(e);
    }
}
