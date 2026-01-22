package defpackage;

import android.graphics.Rect;
import j$.util.function.Function$CC;
import java.util.Map;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hah  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hah implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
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
                if (i != 2) {
                    if (i != 3) {
                        return ((hal) obj).a();
                    }
                    Rect rect = ((hal) obj).e;
                    lph lphVar = hao.a;
                    return new han(mft.UNKNOWN_VIEW, rect);
                }
                return ((hal) obj).f;
            }
            return (ham) ((Map.Entry) obj).getKey();
        }
        return (hal) ((Map.Entry) obj).getValue();
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
