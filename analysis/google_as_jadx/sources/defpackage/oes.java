package defpackage;
/* compiled from: PG */
/* renamed from: oes  reason: default package */
/* loaded from: classes.dex */
public final class oes extends oex {
    final /* synthetic */ ofx a;
    final /* synthetic */ Object b;
    private int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oes(oei oeiVar, oeo oeoVar, ofx ofxVar, Object obj) {
        super(oeiVar, oeoVar);
        this.a = ofxVar;
        this.b = obj;
    }

    @Override // defpackage.oev
    protected final Object b(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i == 1) {
                this.c = 2;
                obr.k(obj);
                return obj;
            }
            throw new IllegalStateException("This coroutine had already completed");
        }
        this.c = 1;
        obr.k(obj);
        ofx ofxVar = this.a;
        ogy.c(ofxVar, 2);
        return ofxVar.a(this.b, this);
    }
}
