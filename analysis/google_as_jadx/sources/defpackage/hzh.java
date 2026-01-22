package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hzh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzh implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ hzh(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Stream stream = Collection.EL.stream((List) obj);
                    Function function = new Function() { // from class: hyo
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return (hvh) obj2;
                        }

                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    };
                    final hvj hvjVar = (hvj) this.a;
                    return (lgy) stream.collect(led.a(function, new Function() { // from class: hyp
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            hvh hvhVar = (hvh) obj2;
                            int C = a.C(hvj.this.j);
                            if (C == 0) {
                                C = 1;
                            }
                            return hgz.c(hvhVar, C);
                        }

                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    }));
                }
                Iterator it = ((List) obj).iterator();
                while (true) {
                    Object obj2 = this.a;
                    if (it.hasNext()) {
                        hvj hvjVar2 = ((icm) it.next()).b;
                        for (hvh hvhVar : hvjVar2.o) {
                            int C = a.C(hvjVar2.j);
                            if (C == 0) {
                                C = 1;
                            }
                            ((lhx) obj2).c(hgz.c(hvhVar, C));
                        }
                    } else {
                        return ((lhx) obj2).f();
                    }
                }
            } else {
                Void r7 = (Void) obj;
                return this.a;
            }
        } else {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj3 = this.a;
            hvi hviVar = ((hvj) obj3).c;
            if (hviVar == null) {
                hviVar = hvi.a;
            }
            mns builder = hviVar.toBuilder();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            hvi hviVar2 = (hvi) builder.b;
            hviVar2.b |= 64;
            hviVar2.i = booleanValue;
            hvi hviVar3 = (hvi) builder.m();
            mns builder2 = ((mnz) obj3).toBuilder();
            if (!builder2.b.isMutable()) {
                builder2.o();
            }
            hvj hvjVar3 = (hvj) builder2.b;
            hviVar3.getClass();
            hvjVar3.c = hviVar3;
            hvjVar3.b |= 1;
            return (hvj) builder2.m();
        }
    }
}
