package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jmu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmu implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ jmu(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return lhz.G(new moh(((mde) obj).d, mde.a));
            }
            mxu b = mxu.b(((Integer) obj).intValue());
            hgz.at(b);
            return b;
        }
        mxo b2 = mxo.b(((mde) obj).c);
        if (b2 == null) {
            return mxo.NORMAL;
        }
        return b2;
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
