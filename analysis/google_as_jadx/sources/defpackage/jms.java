package defpackage;

import j$.util.Collection;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jms  reason: default package */
/* loaded from: classes.dex */
public final class jms {
    public static final lph a = lph.o("LanguageDisplayNames");
    public final maq b;
    public final man c;

    public jms(jsr jsrVar, maq maqVar) {
        this.b = maqVar;
        this.c = knj.C(jsrVar.b(), new kza() { // from class: jmo
            @Override // defpackage.kza
            public final Object a(Object obj) {
                lph lphVar = jms.a;
                return (lgy) Collection.EL.stream(lgq.j(((jsn) obj).b)).collect(led.b(new Function() { // from class: jmq
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        if (r1 != 0) {
                            return ((jsm) obj2).c;
                        }
                        return ((jsm) obj2).b;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: jmq
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        if (r1 != 0) {
                            return ((jsm) obj2).c;
                        }
                        return ((jsm) obj2).b;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }, new BinaryOperator() { // from class: jmr
                    public final /* synthetic */ BiFunction andThen(Function function) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj2, Object obj3) {
                        String str = (String) obj2;
                        ((lpe) ((lpe) jms.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/displaynames/LanguageDisplayNames", "createDisplayNamesMap", 73, "LanguageDisplayNames.java")).K("Language display name config has duplicate locales: '%s' and '%s'. Choosing %s arbitrarily, but config may have an error.", str, (String) obj3, str);
                        return str;
                    }
                }));
            }
        }, maqVar);
    }
}
