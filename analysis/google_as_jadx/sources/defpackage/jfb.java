package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jfb  reason: default package */
/* loaded from: classes.dex */
public final class jfb extends oex {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ jfe d;
    int e;
    jfe f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfb(jfe jfeVar, oei oeiVar) {
        super(oeiVar);
        this.d = jfeVar;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(this);
    }
}
