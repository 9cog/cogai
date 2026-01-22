package defpackage;

import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: bvd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bvd implements Function {
    public static final /* synthetic */ int a = 0;
    private final /* synthetic */ int b;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        throw null;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.b != 0) {
            String str = (String) obj;
            return new ArrayList();
        }
        throw null;
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.b != 0) {
            return Function$CC.$default$compose(this, function);
        }
        throw null;
    }
}
