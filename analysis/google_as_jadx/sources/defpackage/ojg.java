package defpackage;

import java.util.ArrayList;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: ojg  reason: default package */
/* loaded from: classes.dex */
public final class ojg extends olq {
    public oku a;
    public final ojc b = new ojc(null, ojd.a);
    final /* synthetic */ par c;
    private final CancellableContinuationImpl h;

    public ojg(par parVar, CancellableContinuationImpl cancellableContinuationImpl) {
        this.c = parVar;
        this.h = cancellableContinuationImpl;
    }

    @Override // defpackage.olq
    public final void a(Throwable th) {
        if (th != null) {
            if (this.h.E(new ojv(th)) != null) {
                this.h.B();
                ojh ojhVar = (ojh) this.b.a;
                if (ojhVar != null) {
                    ojhVar.a();
                }
            }
        } else if (((oja) this.c.a).a() == 0) {
            CancellableContinuationImpl cancellableContinuationImpl = this.h;
            okn[] oknVarArr = (okn[]) this.c.b;
            ArrayList arrayList = new ArrayList(oknVarArr.length);
            for (okn oknVar : oknVarArr) {
                arrayList.add(oknVar.bO());
            }
            cancellableContinuationImpl.bN(arrayList);
        }
    }

    @Override // defpackage.olq
    public final boolean b() {
        return false;
    }
}
