package defpackage;
/* compiled from: PG */
/* renamed from: jlj  reason: default package */
/* loaded from: classes.dex */
public final class jlj extends ogp implements oft {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlj(Object obj, int i) {
        super(1);
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    mxu mxuVar = (mxu) obj;
                    ogo.e(mxuVar, "it");
                    ogo.e(mxuVar, "value");
                    mns mnsVar = (mns) ((bdy) this.a).a;
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    jno jnoVar = (jno) mnsVar.b;
                    mog mogVar = jno.a;
                    jnoVar.f = mxuVar.m;
                    jnoVar.c |= 4;
                    return ocn.a;
                }
                lgq lgqVar = (lgq) obj;
                lph lphVar = jlp.a;
                ogo.b(lgqVar);
                return jro.k(jro.l(lgqVar, (jno) this.a));
            }
            mxu mxuVar2 = (mxu) obj;
            ogo.e(mxuVar2, "domain");
            if (mxuVar2 != this.a) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        Void r3 = (Void) obj;
        return ((jlp) this.a).a();
    }
}
