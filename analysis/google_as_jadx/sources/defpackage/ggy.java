package defpackage;

import j$.lang.Iterable$EL;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import j$.util.stream.StreamSupport;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ggy  reason: default package */
/* loaded from: classes.dex */
final class ggy {
    public static final /* synthetic */ int a = 0;
    private static final mjx b;
    private static final mjx c;

    static {
        new kze(";");
        b = mjx.f(";");
        new kze("|");
        c = mjx.f("|");
    }

    public static lgq a(String str) {
        if (hgz.ay(str)) {
            int i = lgq.d;
            return lmc.a;
        }
        final lgl lglVar = new lgl();
        try {
            mjx mjxVar = b;
            mjx f = mjx.f("=");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str2 : mjxVar.a(str)) {
                Iterator b2 = f.b(str2);
                hgz.af(b2.hasNext(), "Chunk [%s] is not a valid entry", str2);
                String str3 = (String) b2.next();
                hgz.af(!linkedHashMap.containsKey(str3), "Duplicate key [%s] found.", str3);
                hgz.af(b2.hasNext(), "Chunk [%s] is not a valid entry", str2);
                linkedHashMap.put(str3, (String) b2.next());
                hgz.af(true ^ b2.hasNext(), "Chunk [%s] is not a valid entry", str2);
            }
            Collection.EL.stream(DesugarCollections.unmodifiableMap(linkedHashMap).entrySet()).filter(new ggx(1)).forEach(new Consumer() { // from class: ggv
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Map.Entry entry = (Map.Entry) obj;
                    int i2 = ggy.a;
                    lgl.this.h(new fhr((String) entry.getKey(), Integer.parseInt((String) entry.getValue())));
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return lglVar.f();
        } catch (NumberFormatException unused) {
            ((lpe) ((lpe) fli.a.h()).j("com/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/DbTypeConverters", "disassembleBreakpointIndexInfo", 99, "DbTypeConverters.java")).v("EchoSearch: DbTypeConverter found non-integer index for token info:[%s].", str);
            int i2 = lgq.d;
            return lmc.a;
        }
    }

    public static lgq b(String str) {
        if (str.isEmpty()) {
            int i = lgq.d;
            return lmc.a;
        }
        return lgq.i(b.a(str));
    }

    public static void c(String str) {
        if (hgz.ay(str)) {
            int i = lgq.d;
            lgq lgqVar = lmc.a;
            return;
        }
        Stream filter = StreamSupport.stream(Iterable$EL.spliterator(c.a(str)), false).map(new Function() { // from class: ggw
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ggy.a((String) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new ggx(0));
        int i2 = lgq.d;
        lgq lgqVar2 = (lgq) filter.collect(led.a);
    }
}
