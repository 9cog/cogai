package defpackage;

import j$.util.function.Function$CC;
import java.util.Map;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: boi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class boi implements Function {
    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (boa) ((Map.Entry) obj).getKey();
    }

    public final /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
