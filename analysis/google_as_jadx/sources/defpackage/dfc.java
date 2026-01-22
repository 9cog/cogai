package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.List;
import j$.util.Map;
import j$.util.Objects;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
/* compiled from: PG */
/* renamed from: dfc  reason: default package */
/* loaded from: classes.dex */
public final class dfc implements cpa {
    public static final lph a = flc.a;
    private static final HashMap i = (HashMap) DesugarArrays.stream(new String[][]{new String[]{"thats", "that is"}, new String[]{"im", "I am"}, new String[]{"its", "it's"}, new String[]{"youre", "you are"}, new String[]{"dont", "don't"}, new String[]{"didnt", "didn't"}, new String[]{" i ", " I "}, new String[]{"hows", "how is"}, new String[]{"whats", "what is"}, new String[]{"havent", "haven't"}, new String[]{"hasnt", "hasn't"}, new String[]{"cant", "can't"}, new String[]{"thatll", "that will"}, new String[]{"shouldnt", "should not"}, new String[]{"well make", "We will make"}, new String[]{"theyll", "they will"}, new String[]{"id", "I would"}, new String[]{"ill", "I will"}}).collect(Collectors.toMap(new dew(0), new dew(2), new BinaryOperator() { // from class: dex
        public final /* synthetic */ BiFunction andThen(Function function) {
            return BiFunction$CC.$default$andThen(this, function);
        }

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            String str = (String) obj;
            String str2 = (String) obj2;
            lph lphVar = dfc.a;
            return str;
        }
    }, new dey(0)));
    public final maq b;
    public final Context c;
    public TextClassifierLibImpl d;
    Queue e;
    public final Locale f;
    public final crk g;
    public final String h;
    private final ihp j;

    public dfc(Context context, maq maqVar, crk crkVar, Locale locale) {
        String format = String.format("%s%s%s", "predictions_", locale.toLanguageTag(), ".tflite");
        this.j = ihp.a(getClass());
        this.c = context;
        this.b = maqVar;
        this.g = crkVar;
        this.f = locale;
        this.h = format;
    }

    @Override // defpackage.cpa
    public final void a() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "destroy", 252, "PredictionsManagerImpl.java")).s("PredictionsManagerImpl::destroy().");
        d();
        this.j.d();
        TextClassifierLibImpl textClassifierLibImpl = this.d;
        if (textClassifierLibImpl != null) {
            synchronized (textClassifierLibImpl.q) {
                hgz.am(!textClassifierLibImpl.r);
                textClassifierLibImpl.r = true;
            }
            lys.g(textClassifierLibImpl.e.a(), new mkj(1), lzj.a);
        }
    }

    @Override // defpackage.cpa
    public final void b() {
        mgb.Q(this.j.b(new lab() { // from class: dez
            @Override // defpackage.lab
            public final Object a() {
                final dfc dfcVar = dfc.this;
                return lys.h(lxz.h(maf.q(dfcVar.g.d(dfcVar.f)), IOException.class, new lzc() { // from class: dev
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        if (r2 != 0) {
                            return mgb.H(new IllegalStateException(String.format("Failed to load Smart Reply model %s for the given locale", dfcVar.h), (IOException) obj));
                        }
                        String str = File.separator;
                        dfc dfcVar2 = dfcVar;
                        String format = String.format("%s%s%s", (String) obj, str, dfcVar2.h);
                        ((lpe) ((lpe) dfc.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "localInitialize", 173, "PredictionsManagerImpl.java")).v("PredictionsManagerImpl::localInitialize() fullPath: %s", format);
                        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) Objects.requireNonNull(gpd.a(format), String.format("Prediction model could not be loaded from %s", format));
                        ((lpe) ((lpe) dfc.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "createTextClassifierForMultiReplyModel", 263, "PredictionsManagerImpl.java")).v("PredictionsManagerImpl::createTextClassifierForMultiReplyModel(): modelFd %s", assetFileDescriptor);
                        mkp a2 = mkr.a();
                        a2.c(mju.b(assetFileDescriptor));
                        a2.b(lgq.m(dfcVar2.f));
                        mkr a3 = a2.a();
                        lgq lgqVar = TextClassifierLibImpl.a;
                        Context context = dfcVar2.c;
                        dfcVar2.d = new TextClassifierLibImpl(context, a3, new nzl(context, (byte[]) null), kyi.a);
                        dfcVar2.e = new lfn();
                        return dfcVar2.d.d;
                    }
                }, dfcVar.b), new lzc() { // from class: dev
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        if (r2 != 0) {
                            return mgb.H(new IllegalStateException(String.format("Failed to load Smart Reply model %s for the given locale", dfcVar.h), (IOException) obj));
                        }
                        String str = File.separator;
                        dfc dfcVar2 = dfcVar;
                        String format = String.format("%s%s%s", (String) obj, str, dfcVar2.h);
                        ((lpe) ((lpe) dfc.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "localInitialize", 173, "PredictionsManagerImpl.java")).v("PredictionsManagerImpl::localInitialize() fullPath: %s", format);
                        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) Objects.requireNonNull(gpd.a(format), String.format("Prediction model could not be loaded from %s", format));
                        ((lpe) ((lpe) dfc.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "createTextClassifierForMultiReplyModel", 263, "PredictionsManagerImpl.java")).v("PredictionsManagerImpl::createTextClassifierForMultiReplyModel(): modelFd %s", assetFileDescriptor);
                        mkp a2 = mkr.a();
                        a2.c(mju.b(assetFileDescriptor));
                        a2.b(lgq.m(dfcVar2.f));
                        mkr a3 = a2.a();
                        lgq lgqVar = TextClassifierLibImpl.a;
                        Context context = dfcVar2.c;
                        dfcVar2.d = new TextClassifierLibImpl(context, a3, new nzl(context, (byte[]) null), kyi.a);
                        dfcVar2.e = new lfn();
                        return dfcVar2.d.d;
                    }
                }, dfcVar.b);
            }
        }), new dfb(), this.b);
    }

    @Override // defpackage.cpa
    public final void c(chu chuVar, Consumer consumer) {
        if (chu.i(chuVar) && e()) {
            d();
            String str = ((chp) chuVar).a;
            hgz.an(e(), "PredictionsManagerImpl::addUserMessageToQueue() - not initialized.");
            hgz.ab(!str.trim().isEmpty(), "PredictionsManagerImpl::addUserMessageToQueue() - message is empty.");
            this.e.add(mgb.v(mik.b, Long.valueOf(hnd.K().toEpochMilli()), str, null));
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "maybeGenerateSmartReplySuggestions", 193, "PredictionsManagerImpl.java")).v("PredictionsManagerImpl::maybeGenerateSmartReplySuggestions() lastCaption: %s", chuVar);
            hgz.an(e(), "PredictionsManagerImpl::buildConversationActionRequest() - not initialized.");
            mim mimVar = new mim(new ArrayList(this.e));
            mimVar.b(5);
            final List list = (List) Collection.EL.stream(this.d.c(mimVar.a()).a).filter(new Predicate() { // from class: det
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    if (r1 != 0) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    if (r1 != 0) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    if (r1 != 0) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if (r1 != 0) {
                        lph lphVar = dfc.a;
                        if (((mii) obj).b != null) {
                            return true;
                        }
                        return false;
                    }
                    lph lphVar2 = dfc.a;
                    if (!((String) obj).isEmpty()) {
                        return true;
                    }
                    return false;
                }
            }).map(new dew(1)).collect(Collectors.toCollection(new dey(1)));
            if (Objects.equals(this.f, Locale.US)) {
                List.EL.replaceAll(list, new UnaryOperator() { // from class: deu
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
                            return knj.s((String) obj);
                        }
                        String str2 = (String) obj;
                        lph lphVar = dfc.a;
                        return String.valueOf(knj.t(str2.substring(0, 1))).concat(String.valueOf(str2.substring(1)));
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                });
                Map.EL.forEach(i, new BiConsumer() { // from class: des
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        final String str2 = (String) obj;
                        final String str3 = (String) obj2;
                        lph lphVar = dfc.a;
                        List.EL.replaceAll(list, new UnaryOperator() { // from class: dfa
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                lph lphVar2 = dfc.a;
                                return ((String) obj3).replaceAll(str2, str3);
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                    }

                    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                        return BiConsumer$CC.$default$andThen(this, biConsumer);
                    }
                });
                list = (java.util.List) Collection.EL.stream(list).filter(new Predicate() { // from class: det
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        if (r1 != 0) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        if (r1 != 0) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        if (r1 != 0) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        if (r1 != 0) {
                            lph lphVar = dfc.a;
                            if (((mii) obj).b != null) {
                                return true;
                            }
                            return false;
                        }
                        lph lphVar2 = dfc.a;
                        if (!((String) obj).isEmpty()) {
                            return true;
                        }
                        return false;
                    }
                }).collect(Collectors.toList());
                List.EL.replaceAll(list, new UnaryOperator() { // from class: deu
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
                            return knj.s((String) obj);
                        }
                        String str2 = (String) obj;
                        lph lphVar = dfc.a;
                        return String.valueOf(knj.t(str2.substring(0, 1))).concat(String.valueOf(str2.substring(1)));
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                });
            }
            lgq j = lgq.j(list);
            if (!j.isEmpty()) {
                consumer.accept(j);
            }
        }
    }

    public final void d() {
        Queue queue = this.e;
        if (queue != null) {
            queue.clear();
        }
    }

    public final boolean e() {
        return this.j.f();
    }
}
