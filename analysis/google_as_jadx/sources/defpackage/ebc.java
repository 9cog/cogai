package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ebc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ebc implements Consumer {
    public final /* synthetic */ mns a;
    private final /* synthetic */ int b;

    public /* synthetic */ ebc(mns mnsVar, int i) {
        this.b = i;
        this.a = mnsVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            String str = (String) obj;
            mns mnsVar = this.a;
            if (!mnsVar.b.isMutable()) {
                mnsVar.o();
            }
            jcn jcnVar = (jcn) mnsVar.b;
            jcn jcnVar2 = jcn.a;
            str.getClass();
            jcnVar.b |= 4;
            jcnVar.e = str;
            return;
        }
        String str2 = (String) obj;
        mns mnsVar2 = this.a;
        if (!mnsVar2.b.isMutable()) {
            mnsVar2.o();
        }
        jcn jcnVar3 = (jcn) mnsVar2.b;
        jcn jcnVar4 = jcn.a;
        str2.getClass();
        jcnVar3.b |= 2;
        jcnVar3.d = str2;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
