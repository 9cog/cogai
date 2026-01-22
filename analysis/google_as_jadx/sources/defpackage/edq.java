package defpackage;
/* compiled from: PG */
/* renamed from: edq  reason: default package */
/* loaded from: classes.dex */
public final class edq extends hdv {
    public final ekz a;
    public final edn b;
    private final edk c;

    public edq(ekz ekzVar, edn ednVar, edk edkVar) {
        this.a = ekzVar;
        this.b = ednVar;
        this.c = edkVar;
    }

    @Override // defpackage.hdv
    public final synchronized Object a() {
        edn ednVar;
        ednVar = this.b;
        return this.c.a(this.a.d(), ednVar.f());
    }
}
