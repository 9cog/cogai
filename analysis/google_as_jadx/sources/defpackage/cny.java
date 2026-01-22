package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cny  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cny implements Consumer {
    public final /* synthetic */ mns a;
    private final /* synthetic */ int b;

    public /* synthetic */ cny(mns mnsVar, int i) {
        this.b = i;
        this.a = mnsVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            lph lphVar = coa.a;
            int w = dor.w(((Long) obj).longValue());
            mns mnsVar = this.a;
            if (!mnsVar.b.isMutable()) {
                mnsVar.o();
            }
            fmr fmrVar = (fmr) mnsVar.b;
            fmr fmrVar2 = fmr.a;
            fmrVar.d = w - 1;
            fmrVar.b |= 2;
            return;
        }
        lph lphVar2 = coa.a;
        int w2 = dor.w(((Long) obj).longValue());
        mns mnsVar2 = this.a;
        if (!mnsVar2.b.isMutable()) {
            mnsVar2.o();
        }
        fmr fmrVar3 = (fmr) mnsVar2.b;
        fmr fmrVar4 = fmr.a;
        fmrVar3.d = w2 - 1;
        fmrVar3.b |= 2;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
