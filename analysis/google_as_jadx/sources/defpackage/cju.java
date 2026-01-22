package defpackage;

import android.text.TextUtils;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cju  reason: default package */
/* loaded from: classes.dex */
public final class cju {
    public static final lph a = flc.a;

    public static lhz a(String str) {
        return lhz.H(TextUtils.split(str, ";"));
    }

    public static lhz b(String str) {
        return (lhz) DesugarArrays.stream(TextUtils.split(str, ";")).map(new Function() { // from class: cjt
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Locale.forLanguageTag((String) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.b);
    }
}
