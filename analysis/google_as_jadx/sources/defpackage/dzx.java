package defpackage;

import android.content.Context;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: dzx  reason: default package */
/* loaded from: classes.dex */
public final class dzx implements dzd {
    public static final /* synthetic */ int b = 0;
    private static final lph c = flc.a;
    public final bdy a;
    private volatile eae d;
    private final Optional e;
    private final Optional f;
    private final Optional g;
    private final mar h;
    private final Context i;

    public dzx(bdy bdyVar, Optional optional, Optional optional2, Optional optional3, mar marVar, Context context) {
        this.a = bdyVar;
        this.e = optional;
        this.f = optional2;
        this.g = optional3;
        this.h = marVar;
        this.i = context;
    }

    @Override // defpackage.dzd
    public final synchronized dze a(InputStream inputStream, dza dzaVar, final dzo dzoVar, final dzc dzcVar) {
        if (this.d != null && !this.d.m && !this.d.g.get()) {
            throw new dzl("Asr session already in progress", 15);
        }
        ((lpe) ((lpe) c.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrRunnerImpl", "startAsrRecognizer", 85, "AsrRunnerImpl.java")).s("startAsrRecognizer(): Starting");
        man j = dzoVar.j(dzcVar.a);
        Optional map = this.e.map(new Function() { // from class: dzt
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
                    return mgb.I((nbo) obj);
                }
                return (nbo) ((dzp) obj).a();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        });
        Optional.empty();
        Function function = new Function() { // from class: dzu
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [java.util.concurrent.Executor, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v3, types: [java.util.concurrent.Executor, java.lang.Object] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                man I;
                final dzn dznVar = (dzn) obj;
                String str = dznVar.a;
                final mnu b2 = hql.b(str, null, str, 1);
                final dzo dzoVar2 = dzoVar;
                final dzc dzcVar2 = dzcVar;
                if (dzcVar2.f) {
                    I = dzoVar2.l();
                } else {
                    I = mgb.I(Optional.empty());
                }
                dzx dzxVar = dzx.this;
                maf q = maf.q(I);
                final bdy bdyVar = dzxVar.a;
                return lys.g(lys.h(q, new lzc() { // from class: eaf
                    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.concurrent.Executor, java.lang.Object] */
                    @Override // defpackage.lzc
                    public final man a(Object obj2) {
                        Optional optional = (Optional) obj2;
                        myz myzVar = ((mza) b2.b).e;
                        if (myzVar == null) {
                            myzVar = myz.a;
                        }
                        dzc dzcVar3 = dzcVar2;
                        final mnu mnuVar = (mnu) myzVar.toBuilder();
                        if (dzcVar3.i) {
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            myz myzVar2 = (myz) mnuVar.b;
                            myzVar2.c |= 256;
                            myzVar2.s = true;
                        }
                        dzn dznVar2 = dznVar;
                        if (dzcVar3.g && dznVar2.c) {
                            mxu mxuVar = mxu.AMBIENT_CONTINUOUS;
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            myz myzVar3 = (myz) mnuVar.b;
                            myzVar3.k = mxuVar.m;
                            myzVar3.b |= 4194304;
                        }
                        if (dzcVar3.h && dznVar2.b) {
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            myz.a((myz) mnuVar.b);
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            myz myzVar4 = (myz) mnuVar.b;
                            myzVar4.b |= 268435456;
                            myzVar4.o = true;
                            myy myyVar = myy.OPTIMIZE_LATENCY;
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            myz myzVar5 = (myz) mnuVar.b;
                            myzVar5.n = myyVar.c;
                            myzVar5.b |= 134217728;
                        }
                        if (dzcVar3.f && optional.isPresent()) {
                            mns createBuilder = myt.a.createBuilder();
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myt.a((myt) createBuilder.b);
                            String str2 = ((dzn) optional.get()).a;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myt mytVar = (myt) createBuilder.b;
                            str2.getClass();
                            mytVar.b |= 2;
                            mytVar.c = str2;
                            Stream map2 = Collection.EL.stream(dzcVar3.c).map(new Function() { // from class: eag
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function2) {
                                    return Function$CC.$default$andThen(this, function2);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    return ((Locale) obj3).toLanguageTag();
                                }

                                public final /* synthetic */ Function compose(Function function2) {
                                    return Function$CC.$default$compose(this, function2);
                                }
                            });
                            int i = lgq.d;
                            createBuilder.ag((Iterable) map2.collect(led.a));
                            myt mytVar2 = (myt) createBuilder.m();
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            final dzo dzoVar3 = dzoVar2;
                            final bdy bdyVar2 = bdy.this;
                            myz myzVar6 = (myz) mnuVar.b;
                            mytVar2.getClass();
                            myzVar6.l = mytVar2;
                            myzVar6.b |= 8388608;
                            return lys.g(lys.h(lys.h(lys.g(maf.q(dzcVar3.b), new kza() { // from class: eah
                                @Override // defpackage.kza
                                public final Object a(Object obj3) {
                                    return lgq.j((Set) obj3);
                                }
                            }, bdyVar2.a), new lzc() { // from class: eai
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
                                @Override // defpackage.lzc
                                public final man a(Object obj3) {
                                    final lgq lgqVar = (lgq) obj3;
                                    Stream stream = Collection.EL.stream(lgqVar);
                                    final dzo dzoVar4 = dzoVar3;
                                    Objects.requireNonNull(dzoVar4);
                                    final man E = mgb.E((Iterable) stream.map(new Function() { // from class: eal
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function2) {
                                            return Function$CC.$default$andThen(this, function2);
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj4) {
                                            return dzo.this.k((Locale) obj4);
                                        }

                                        public final /* synthetic */ Function compose(Function function2) {
                                            return Function$CC.$default$compose(this, function2);
                                        }
                                    }).collect(Collectors.toCollection(new Supplier() { // from class: eam
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return new ArrayList();
                                        }
                                    })));
                                    return mgb.V(E).a(new Callable() { // from class: ean
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            List list = (List) mgb.P(man.this);
                                            HashMap hashMap = new HashMap();
                                            int i2 = 0;
                                            while (true) {
                                                List list2 = lgqVar;
                                                if (i2 < list2.size()) {
                                                    hashMap.put(((Locale) list2.get(i2)).toLanguageTag(), (String) list.get(i2));
                                                    i2++;
                                                } else {
                                                    return hashMap;
                                                }
                                            }
                                        }
                                    }, bdy.this.a);
                                }
                            }, bdyVar2.a), new lzc() { // from class: eaj
                                @Override // defpackage.lzc
                                public final man a(Object obj3) {
                                    Map map3 = (Map) obj3;
                                    mns createBuilder2 = myx.a.createBuilder();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnu mnuVar2 = mnu.this;
                                    ((myx) createBuilder2.b).a().putAll(map3);
                                    myx myxVar = (myx) createBuilder2.m();
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    myz myzVar7 = (myz) mnuVar2.b;
                                    myz myzVar8 = myz.a;
                                    myxVar.getClass();
                                    myzVar7.m = myxVar;
                                    myzVar7.b |= 16777216;
                                    return mai.a;
                                }
                            }, bdyVar2.a), new eak(mnuVar, 0), bdyVar2.a);
                        }
                        return mgb.I((myz) mnuVar.m());
                    }
                }, bdyVar.a), new eak(b2, 1), bdyVar.a);
            }

            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        man g = lys.g(maf.q(j), new kza() { // from class: dzv
            @Override // defpackage.kza
            public final Object a(Object obj) {
                dzn dznVar = (dzn) obj;
                int i = dzx.b;
                boolean z = false;
                if (dzc.this.h && dznVar.b) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, this.h);
        Function function2 = new Function() { // from class: dzw
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function3) {
                return Function$CC.$default$andThen(this, function3);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                mnu mnuVar = (mnu) obj;
                int i = dzx.b;
                if (!mnuVar.b.isMutable()) {
                    mnuVar.o();
                }
                dzc dzcVar2 = dzc.this;
                nbd nbdVar = (nbd) mnuVar.b;
                nbd nbdVar2 = nbd.a;
                nbdVar.b |= 1024;
                nbdVar.h = dzcVar2.e;
                return null;
            }

            public final /* synthetic */ Function compose(Function function3) {
                return Function$CC.$default$compose(this, function3);
            }
        };
        dzcVar.d.isPresent();
        Optional map2 = map.map(new Function() { // from class: dzt
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function3) {
                if (r1 != 0) {
                    return Function$CC.$default$andThen(this, function3);
                }
                return Function$CC.$default$andThen(this, function3);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                if (r1 != 0) {
                    return mgb.I((nbo) obj);
                }
                return (nbo) ((dzp) obj).a();
            }

            public final /* synthetic */ Function compose(Function function3) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function3);
                }
                return Function$CC.$default$compose(this, function3);
            }
        });
        if (map2 != null) {
            this.d = new eae(new dzr(inputStream), dzaVar, new eao(j, g, this.h, function, function2, map2), dzcVar, this.g, this.f, this.i);
            eae eaeVar = this.d;
            eaeVar.d.execute(new eab(eaeVar, 0));
            if (dzcVar.f) {
                dzaVar.c(new dzj(dzcVar.a, dzi.SWITCH_SUCCEEDED));
            }
        } else {
            throw new NullPointerException("Null recognitionContext");
        }
        return this.d;
    }
}
