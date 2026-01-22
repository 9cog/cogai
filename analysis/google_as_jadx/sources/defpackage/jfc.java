package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jfc  reason: default package */
/* loaded from: classes.dex */
public final class jfc extends oex {
    Object a;
    long b;
    long c;
    int d;
    /* synthetic */ Object e;
    final /* synthetic */ jfe f;
    int g;
    jfe h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfc(jfe jfeVar, oei oeiVar) {
        super(oeiVar);
        this.f = jfeVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.b(0L, 0L, this);
    }
}
