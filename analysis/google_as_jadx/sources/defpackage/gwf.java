package defpackage;

import android.os.Build;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gwf  reason: default package */
/* loaded from: classes.dex */
public final class gwf implements ecz {
    public final hdy a;
    public final edc b;
    public final AtomicInteger c = new AtomicInteger(0);

    public gwf(hdy hdyVar, edc edcVar) {
        this.a = hdyVar;
        this.b = edcVar;
    }

    @Override // defpackage.ecz
    public final int a() {
        return this.b.a() + this.c.get();
    }

    @Override // defpackage.ecz
    public final /* synthetic */ Object b(Object obj) {
        final lhz lhzVar = ((gvy) this.a.f()).a;
        mfq mfqVar = (mfq) obj;
        Stream map = Collection.EL.stream(mfqVar.b).map(new Function() { // from class: gwk
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                mfp mfpVar = (mfp) obj2;
                String str = mfpVar.d;
                if (str != null) {
                    return new gwe(str, mfpVar.e, mfpVar.f, mfpVar.g);
                }
                throw new NullPointerException("Null packageName");
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        final lhz lhzVar2 = (lhz) Collection.EL.stream((lgq) map.collect(led.a)).filter(new Predicate() { // from class: gwd
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r2 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                if (r2 != 0) {
                    gwe gweVar = (gwe) obj2;
                    return edd.a(((gwf) this).b.b(), gweVar.a, gweVar.b, gweVar.c);
                }
                if (!((lhz) this).contains((String) obj2)) {
                    return true;
                }
                return false;
            }
        }).filter(new Predicate() { // from class: gwb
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
            public final boolean test(Object obj2) {
                int i2 = ((gwe) obj2).d;
                if (i2 != 0 && i2 > Build.VERSION.SDK_INT) {
                    return false;
                }
                return true;
            }
        }).map(new Function() { // from class: gwc
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return ((gwe) obj2).a;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: gwd
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r2 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                if (r2 != 0) {
                    gwe gweVar = (gwe) obj2;
                    return edd.a(((gwf) lhzVar).b.b(), gweVar.a, gweVar.b, gweVar.c);
                }
                if (!((lhz) lhzVar).contains((String) obj2)) {
                    return true;
                }
                return false;
            }
        }).collect(led.b);
        mns createBuilder = mfq.a.createBuilder();
        Iterable iterable = (Iterable) Collection.EL.stream(mfqVar.b).filter(new Predicate() { // from class: gwl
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
            public final boolean test(Object obj2) {
                return lhzVar2.contains(((mfp) obj2).d);
            }
        }).collect(led.a);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mfq mfqVar2 = (mfq) createBuilder.b;
        moo mooVar = mfqVar2.b;
        if (!mooVar.c()) {
            mfqVar2.b = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, mfqVar2.b);
        mfq mfqVar3 = (mfq) createBuilder.m();
        if (mfqVar3 != null) {
            if (lhzVar2 != null) {
                return new gvx(mfqVar3, lhzVar2);
            }
            throw new NullPointerException("Null packages");
        }
        throw new NullPointerException("Null rules");
    }
}
