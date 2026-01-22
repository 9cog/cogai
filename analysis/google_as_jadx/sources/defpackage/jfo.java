package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jfo  reason: default package */
/* loaded from: classes.dex */
public final class jfo extends oex {
    Object a;
    Object b;
    /* synthetic */ Object c;
    final /* synthetic */ jfp d;
    int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfo(jfp jfpVar, oei oeiVar) {
        super(oeiVar);
        this.d = jfpVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(null, this);
    }
}
