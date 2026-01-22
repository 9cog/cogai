package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: dff  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dff implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.a != 0) {
            ced cedVar = (ced) obj;
            chz chzVar = cedVar.a;
            lgq lgqVar = dfh.a;
            return String.format("Label: %s, Score: %s", chzVar, Float.valueOf(cedVar.b));
        }
        mmy mmyVar = ((cdk) obj).a;
        int d = mmyVar.d();
        lgq lgqVar2 = dfh.a;
        mms mmsVar = new mms(mmyVar);
        int i = 0;
        while (mmsVar.hasNext()) {
            if (mmsVar.a() == 0) {
                i++;
            }
        }
        return new dfg(d, i);
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
