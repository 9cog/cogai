package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: luq  reason: default package */
/* loaded from: classes.dex */
public class luq implements AutoCloseable {
    public final Stream b;
    public final Function c;
    public final Function d;

    public luq() {
        throw null;
    }

    public static luq e(Map map) {
        return f(Collection.EL.stream(map.entrySet()));
    }

    public static luq f(Stream stream) {
        return new lun(stream, new Function() { // from class: lug
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                if (r1 != 0) {
                    return ((Map.Entry) obj).getKey();
                }
                return ((Map.Entry) obj).getValue();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }, new Function() { // from class: lug
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                if (r1 != 0) {
                    return ((Map.Entry) obj).getKey();
                }
                return ((Map.Entry) obj).getValue();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }, stream);
    }

    public static Stream h(Stream stream) {
        if (stream == null) {
            return Stream.CC.empty();
        }
        return stream;
    }

    public Stream a() {
        return i(new lui(0));
    }

    public final luq b(final BiPredicate biPredicate) {
        return f(a().filter(new Predicate() { // from class: lum
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                return BiPredicate.this.test(entry.getKey(), entry.getValue());
            }
        }));
    }

    public final luq c(Predicate predicate) {
        hgz.at(predicate);
        return b(new lul(predicate, 1));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    public final luq d(Predicate predicate) {
        return b(new lul(predicate, 0));
    }

    public final Stream g(BiFunction biFunction) {
        return i(biFunction).flatMap(Function$CC.identity());
    }

    public final Stream i(BiFunction biFunction) {
        return this.b.map(new lup(this, biFunction));
    }

    public final Object j(lue lueVar) {
        Function function = this.c;
        Objects.requireNonNull(function);
        luj lujVar = new luj(function, 2);
        Function function2 = this.d;
        Objects.requireNonNull(function2);
        return this.b.collect(lueVar.a(lujVar, new luj(function2, 2)));
    }

    public luq(Stream stream, Function function, Function function2) {
        hgz.at(stream);
        this.b = stream;
        hgz.at(function);
        this.c = function;
        hgz.at(function2);
        this.d = function2;
    }
}
