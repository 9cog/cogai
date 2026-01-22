package defpackage;

import j$.util.function.BiFunction$CC;
import java.io.IOException;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: pam  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class pam implements BiFunction {
    public static final /* synthetic */ int a = 0;
    private final /* synthetic */ int b;

    public final /* synthetic */ BiFunction andThen(Function function) {
        if (this.b != 0) {
            return BiFunction$CC.$default$andThen(this, function);
        }
        throw null;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        if (this.b != 0) {
            return new ozp(((Integer) obj).intValue(), (IOException) obj2);
        }
        throw null;
    }
}
