package defpackage;

import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collector;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: llg  reason: default package */
/* loaded from: classes.dex */
public final class llg {
    public static final Collector a = Collector.CC.of(new Supplier() { // from class: llc
        @Override // java.util.function.Supplier
        public final Object get() {
            return new nfq();
        }
    }, new BiConsumer() { // from class: lle
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            if (r1 != 0) {
                ((nfq) obj).d(obj2);
                return;
            }
            nfq nfqVar = (nfq) obj;
            Collector collector = llg.a;
            if (obj2 == null) {
                obj2 = llg.b;
            }
            nfqVar.d(obj2);
        }

        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
            if (r1 != 0) {
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
            return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }, new BinaryOperator() { // from class: lld
        public final /* synthetic */ BiFunction andThen(Function function) {
            return BiFunction$CC.$default$andThen(this, function);
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List, java.lang.Object] */
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            nfq nfqVar = (nfq) obj;
            nfq nfqVar2 = (nfq) obj2;
            if (nfqVar.a == null) {
                return nfqVar2;
            }
            if (nfqVar2.a != null) {
                if (nfqVar.b.isEmpty()) {
                    nfqVar.b = new ArrayList();
                }
                nfqVar.b.add(nfqVar2.a);
                nfqVar.b.addAll(nfqVar2.b);
                if (nfqVar.b.size() > 4) {
                    ?? r1 = nfqVar.b;
                    r1.subList(4, r1.size()).clear();
                    throw nfqVar.c(true);
                }
                return nfqVar;
            }
            return nfqVar;
        }
    }, new Function() { // from class: llf
        @Override // java.util.function.Function
        /* renamed from: andThen */
        public final /* synthetic */ Function mo39andThen(Function function) {
            if (r1 != 0) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }

        /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.lang.Object] */
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            if (r1 != 0) {
                nfq nfqVar = (nfq) obj;
                if (nfqVar.b.isEmpty()) {
                    return Optional.ofNullable(nfqVar.a);
                }
                throw nfqVar.c(false);
            }
            nfq nfqVar2 = (nfq) obj;
            Collector collector = llg.a;
            if (nfqVar2.a != null) {
                if (nfqVar2.b.isEmpty()) {
                    Object obj2 = nfqVar2.a;
                    if (obj2 == llg.b) {
                        return null;
                    }
                    return obj2;
                }
                throw nfqVar2.c(false);
            }
            throw new NoSuchElementException();
        }

        public final /* synthetic */ Function compose(Function function) {
            if (r1 != 0) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
    }, Collector.Characteristics.UNORDERED);
    public static final Object b = new Object();
    public static final Collector c = Collector.CC.of(new Supplier() { // from class: llc
        @Override // java.util.function.Supplier
        public final Object get() {
            return new nfq();
        }
    }, new BiConsumer() { // from class: lle
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            if (r1 != 0) {
                ((nfq) obj).d(obj2);
                return;
            }
            nfq nfqVar = (nfq) obj;
            Collector collector = llg.a;
            if (obj2 == null) {
                obj2 = llg.b;
            }
            nfqVar.d(obj2);
        }

        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
            if (r1 != 0) {
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
            return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }, new BinaryOperator() { // from class: lld
        public final /* synthetic */ BiFunction andThen(Function function) {
            return BiFunction$CC.$default$andThen(this, function);
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List, java.lang.Object] */
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            nfq nfqVar = (nfq) obj;
            nfq nfqVar2 = (nfq) obj2;
            if (nfqVar.a == null) {
                return nfqVar2;
            }
            if (nfqVar2.a != null) {
                if (nfqVar.b.isEmpty()) {
                    nfqVar.b = new ArrayList();
                }
                nfqVar.b.add(nfqVar2.a);
                nfqVar.b.addAll(nfqVar2.b);
                if (nfqVar.b.size() > 4) {
                    ?? r1 = nfqVar.b;
                    r1.subList(4, r1.size()).clear();
                    throw nfqVar.c(true);
                }
                return nfqVar;
            }
            return nfqVar;
        }
    }, new Function() { // from class: llf
        @Override // java.util.function.Function
        /* renamed from: andThen */
        public final /* synthetic */ Function mo39andThen(Function function) {
            if (r1 != 0) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }

        /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.lang.Object] */
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            if (r1 != 0) {
                nfq nfqVar = (nfq) obj;
                if (nfqVar.b.isEmpty()) {
                    return Optional.ofNullable(nfqVar.a);
                }
                throw nfqVar.c(false);
            }
            nfq nfqVar2 = (nfq) obj;
            Collector collector = llg.a;
            if (nfqVar2.a != null) {
                if (nfqVar2.b.isEmpty()) {
                    Object obj2 = nfqVar2.a;
                    if (obj2 == llg.b) {
                        return null;
                    }
                    return obj2;
                }
                throw nfqVar2.c(false);
            }
            throw new NoSuchElementException();
        }

        public final /* synthetic */ Function compose(Function function) {
            if (r1 != 0) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
    }, Collector.Characteristics.UNORDERED);
}
