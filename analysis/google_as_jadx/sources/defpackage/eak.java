package defpackage;
/* compiled from: PG */
/* renamed from: eak  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class eak implements kza {
    public final /* synthetic */ mnu a;
    private final /* synthetic */ int b;

    public /* synthetic */ eak(mnu mnuVar, int i) {
        this.b = i;
        this.a = mnuVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.b != 0) {
            myz myzVar = (myz) obj;
            mnu mnuVar = this.a;
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            mza mzaVar = (mza) mnuVar.b;
            mza mzaVar2 = mza.a;
            myzVar.getClass();
            mzaVar.e = myzVar;
            mzaVar.b |= 4;
            return (mza) mnuVar.m();
        }
        Void r3 = (Void) obj;
        return (myz) this.a.m();
    }
}
