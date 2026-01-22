package defpackage;

import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextParams;
import android.content.Intent;
import android.os.Process;
import android.os.RemoteException;
import android.speech.ModelDownloadListener;
import android.speech.RecognitionService;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gir  reason: default package */
/* loaded from: classes.dex */
public final class gir implements gim {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmb.a;
    private final jvv c;
    private final hdy d;
    private final hdy e;
    private final Optional f;
    private final jqy g;
    private final jvn h;
    private final Optional i;
    private final Optional j;
    private final jlp k;

    public gir(jvv jvvVar, hdy hdyVar, hdy hdyVar2, Optional optional, jqy jqyVar, jvn jvnVar, Optional optional2, Optional optional3, jlp jlpVar) {
        this.c = jvvVar;
        this.d = hdyVar;
        this.e = hdyVar2;
        this.f = optional;
        this.g = jqyVar;
        this.h = jvnVar;
        this.i = optional2;
        this.j = optional3;
        this.k = jlpVar;
    }

    private final boolean i(Intent intent, int i) {
        if (!((git) this.d.f()).f.contains(this.h.b(intent, i))) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "isSmartDictation", 129, "SodaRecognitionServiceConnector.java")).s("Calling app is not whitelisted for Smart Dictation.");
            return false;
        } else if (!"smart_dictation".equals(intent.getStringExtra("android.speech.extra.LANGUAGE_MODEL"))) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "isSmartDictation", 135, "SodaRecognitionServiceConnector.java")).s("Language model is not Smart Dictation.");
            return false;
        } else {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "isSmartDictation", 139, "SodaRecognitionServiceConnector.java")).s("Intent is from Smart Dictation.");
            return true;
        }
    }

    @Override // defpackage.gim
    public final int a() {
        return ((git) this.d.f()).w;
    }

    @Override // defpackage.gim
    public final void b(PrintWriter printWriter) {
        try {
            printWriter.println(a.am((String) Collection.EL.stream((lhz) this.k.b(jno.b).get()).map(new Function() { // from class: gin
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((jkw) obj).b();
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.joining(", ")), "Installed Languagepacks: [", "]"));
        } catch (Exception e) {
            ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "dump", (char) 298, "SodaRecognitionServiceConnector.java")).s("Failed to get installed Languagepacks");
            printWriter.println("Failed to get installed Languagepacks: ".concat(String.valueOf(e.getMessage())));
        }
    }

    @Override // defpackage.gim
    public final void c(RecognitionService.Callback callback) {
        if (!((git) this.d.f()).h) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onCancel", 160, "SodaRecognitionServiceConnector.java")).s("RecognitionService is not available");
            try {
                callback.error(5);
                return;
            } catch (RemoteException e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onCancel", 164, "SodaRecognitionServiceConnector.java")).q();
                return;
            }
        }
        jvv jvvVar = this.c;
        kbj kbjVar = (kbj) jvvVar.b.remove(callback);
        if (kbjVar != null) {
            jvm jvmVar = jvvVar.c;
            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl", "onCancel", 144, "RecognitionServiceImpl.java")).s("RecognitionService#onCancel");
            jto jtoVar = (jto) jvmVar.d.remove(kbjVar);
            if (jtoVar != null) {
                jtoVar.a();
            }
        }
    }

    @Override // defpackage.gim
    public final void d(Intent intent, int i, RecognitionService.SupportCallback supportCallback) {
        lph lphVar = b;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onCheckRecognitionSupport", 184, "SodaRecognitionServiceConnector.java")).s("#onCheckRecognitionSupport");
        intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
        jut a2 = this.h.a(intent, i, true).a();
        String str = jro.c().c;
        lhx lhxVar = new lhx();
        if (!a2.r.isEmpty()) {
            lhxVar.c(msv.FEATURE_BIASING_PHRASES);
        }
        if (a2.s) {
            lhxVar.c(msv.FEATURE_UNSPECIFIED);
        }
        if (a2.l.isPresent()) {
            lhxVar.h(msv.FEATURE_UNSPOKEN_PUNCTUATION, msv.FEATURE_CAPITALIZATION);
        }
        if (a2.m) {
            lhxVar.h(msv.FEATURE_UNSPOKEN_PUNCTUATION, msv.FEATURE_CAPITALIZATION);
        }
        if (a2.k) {
            lhxVar.c(msv.FEATURE_OFFENSIVE_WORD_MASKING);
        }
        if (a2.p.isPresent()) {
            int C = a.C(((myq) a2.p.get()).c);
            if (C == 0) {
                C = 1;
            }
            int i2 = C - 1;
            if (i2 != 1) {
                if (i2 == 2) {
                    lhxVar.c(msv.FEATURE_SPEAKER_TURNS);
                }
            } else {
                lhxVar.c(msv.FEATURE_DIARIZATION);
            }
        }
        if (a2.t.isPresent()) {
            lhxVar.c(msv.FEATURE_LANG_ID);
        }
        if (a2.v) {
            lhxVar.c(msv.FEATURE_WORD_TIMING);
        }
        lhz f = lhxVar.f();
        this.i.ifPresent(new gio(str, a2, 1));
        if (!((gjm) this.e.f()).i) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onCheckRecognitionSupport", 209, "SodaRecognitionServiceConnector.java")).s("SpeechRecognizer#onCheckRecognitionSupport disabled via flag. Returning unsupported operation.");
            this.i.ifPresent(new giq(str, 1));
            supportCallback.onError(14);
            return;
        }
        jqy jqyVar = this.g;
        mxu mxuVar = a2.d;
        ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "onCheckRecognitionSupport", 132, "ModelManagerImpl.java")).s("#onCheckRecognitionSupport");
        ((lnz) ((lnz) jqy.a.b().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getRecognitionSupport", 79, "ModelManagerImpl.java")).K("#getRecognitionSupport: %s, %s, %s", str, mxuVar, f);
        final man a3 = jqyVar.b.a(kzi.h(mxuVar), f, Optional.of(str));
        Optional of = Optional.of(str);
        jqb jqbVar = jqyVar.b;
        jqbVar.d.isPresent();
        of.isPresent();
        jqbVar.d.ifPresent(new jqa(of, 1));
        ((lpe) ((lpe) jqb.a.b()).j("com/google/android/libraries/speech/modelmanager/languagepack/LanguagePackChooser", "getPendingPacks", 89, "LanguagePackChooser.java")).s("#getPendingPacks");
        jlp jlpVar = jqbVar.b;
        final man C2 = knj.C(knj.C(jlpVar.b.f(), new jld(jln.b, 2), jlpVar.e), new jpz(jqbVar, of, 1), jqbVar.c);
        Optional of2 = Optional.of(str);
        jqb jqbVar2 = jqyVar.b;
        jqbVar2.d.isPresent();
        of2.isPresent();
        jqbVar2.d.get();
        of2.get();
        ((lpe) ((lpe) jqb.a.b()).j("com/google/android/libraries/speech/modelmanager/languagepack/LanguagePackChooser", "getInstalledPacks", 110, "LanguagePackChooser.java")).v("#getInstalledPacks %s", mxuVar);
        mns createBuilder = jno.b.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        jlp jlpVar2 = jqbVar2.b;
        jno jnoVar = (jno) createBuilder.b;
        jnoVar.f = mxuVar.m;
        jnoVar.c |= 4;
        createBuilder.Y(f);
        final man C3 = knj.C(jlpVar2.b((jno) createBuilder.m()), new jpz(jqbVar2, of2, 0), jqbVar2.c);
        knj.E(knj.L(a3, C2, C3).m(new Callable() { // from class: jql
            @Override // java.util.concurrent.Callable
            public final Object call() {
                lhz lhzVar;
                lhz lhzVar2 = (lhz) mgb.P(man.this);
                lhz lhzVar3 = (lhz) mgb.P(a3);
                if (lhzVar3.isEmpty()) {
                    lhzVar = lhzVar2;
                } else {
                    lhzVar = (lhz) Collection.EL.stream(lhzVar3).filter(new jqo(lhzVar2, 3)).collect(led.b);
                }
                lhz lhzVar4 = (lhz) mgb.P(C2);
                ((lnz) ((lnz) jqy.a.b().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getRecognitionSupport", 105, "ModelManagerImpl.java")).v("ModelManager has raw support for: [%s]", jqy.b(lhzVar3));
                ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getRecognitionSupport", 107, "ModelManagerImpl.java")).v("ModelManager has support for: [%s]", jqy.b(lhzVar));
                ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getRecognitionSupport", 109, "ModelManagerImpl.java")).v("ModelManager pending download for: [%s]", jqy.b(lhzVar4));
                ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getRecognitionSupport", 111, "ModelManagerImpl.java")).v("ModelManager has installed: [%s]", jqy.b(lhzVar2));
                return new nzn(lhzVar, lhzVar4, lhzVar2);
            }
        }, jqyVar.d), new jqx(str, supportCallback, jqyVar.e), jqyVar.d);
    }

    @Override // defpackage.gim
    public final void e() {
        if (!((git) this.d.f()).h) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onDestroy", 174, "SodaRecognitionServiceConnector.java")).s("RecognitionService is not available");
            return;
        }
        jvv jvvVar = this.c;
        ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl", "onDestroy", 160, "RecognitionServiceImpl.java")).s("RecognitionService#onDestroy");
        jvm jvmVar = jvvVar.c;
        for (jto jtoVar : jvmVar.d.values()) {
            jtoVar.a();
        }
        jvmVar.d.clear();
        jvmVar.f.ifPresent(new jve(1));
        jvvVar.b.clear();
    }

    /* JADX WARN: Type inference failed for: r1v30, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [obt, java.lang.Object] */
    @Override // defpackage.gim
    public final void f(Context context, Intent intent, RecognitionService.Callback callback) {
        String str;
        String str2;
        int i;
        int i2;
        if (!((git) this.d.f()).h) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onStartListening", 96, "SodaRecognitionServiceConnector.java")).s("RecognitionService is not available");
            try {
                callback.error(5);
                return;
            } catch (RemoteException e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onStartListening", 100, "SodaRecognitionServiceConnector.java")).q();
                return;
            }
        }
        ((lpe) ((lpe) b.c()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onStartListening", 107, "SodaRecognitionServiceConnector.java")).s("Create attribution context");
        context.createContext(new ContextParams.Builder().setNextAttributionSource(callback.getCallingAttributionSource()).build());
        intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
        if (i(intent, callback.getCallingUid())) {
            this.f.ifPresent(new giq(intent, 0));
        }
        jvv jvvVar = this.c;
        kbj kbjVar = new kbj(jvvVar, callback, intent);
        jvvVar.b.put(callback, kbjVar);
        int callingUid = callback.getCallingUid();
        ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl", "onStartListening", 116, "RecognitionServiceImpl.java")).s("RecognitionService#onStartListening");
        jvm jvmVar = jvvVar.c;
        jus a2 = jvmVar.b.a(intent, callingUid, false);
        AttributionSource callingAttributionSource = ((RecognitionService.Callback) kbjVar.a).getCallingAttributionSource();
        if (callingAttributionSource != null) {
            Optional of = Optional.of(callingAttributionSource);
            if (of != null) {
                a2.c = of;
            } else {
                throw new NullPointerException("Null attributionSource");
            }
        }
        jut a3 = a2.a();
        jro jroVar = jvmVar.g;
        String str3 = jro.c().c;
        ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl", "startListening", 174, "RecognitionServiceImpl.java")).G("RecognitionService#logStartListening: callingApp: %s, locale: %s", a3.c, a3.a);
        jtt jttVar = new jtt();
        jttVar.b(-1);
        jttVar.a("");
        jttVar.f("");
        jttVar.h(1);
        jttVar.d(false);
        jttVar.c();
        jttVar.e(false);
        jttVar.i = 1;
        jttVar.g(false);
        jttVar.i = 3;
        jttVar.b(callingUid);
        jttVar.a(a3.b);
        jttVar.f(a3.a);
        jttVar.h(a3.B);
        jttVar.g(a3.e);
        jttVar.c();
        jttVar.d(a3.h.isPresent());
        jttVar.e(a3.q.equals("smart_dictation"));
        if (jttVar.g == 31 && (str = jttVar.b) != null && (str2 = jttVar.c) != null && (i = jttVar.h) != 0 && (i2 = jttVar.i) != 0) {
            jvmVar.f.ifPresent(new jvg(str3, new jtu(jttVar.a, str, str2, i, jttVar.d, jttVar.e, i2, jttVar.f), 1));
            jvf jvfVar = new jvf(jvmVar, kbjVar);
            jvl jvlVar = new jvl(jvmVar, kbjVar, str3, a3);
            osh oshVar = jvmVar.h;
            icq icqVar = (icq) oshVar.e.a();
            icqVar.getClass();
            ((hnd) oshVar.d.a()).getClass();
            mar marVar = (mar) oshVar.c.a();
            marVar.getClass();
            bdy bdyVar = (bdy) oshVar.b.a();
            bdyVar.getClass();
            nzn nznVar = (nzn) oshVar.a.a();
            nznVar.getClass();
            jto jtoVar = new jto(icqVar, marVar, bdyVar, nznVar, a3, jvfVar, jvlVar);
            jvmVar.d.put(kbjVar, jtoVar);
            ((lnz) ((lnz) jto.a.f()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient", "startListening", 76, "RecognitionClient.java")).s("#startListening");
            jtoVar.f.e();
            juq juqVar = jtoVar.g;
            final juu juuVar = jtoVar.f;
            Objects.requireNonNull(juuVar);
            final Supplier supplier = new Supplier() { // from class: jti
                @Override // java.util.function.Supplier
                public final Object get() {
                    return juu.this.c();
                }
            };
            juu juuVar2 = jtoVar.f;
            final int b2 = juuVar2.b();
            final int bitCount = Integer.bitCount(juuVar2.a());
            final juo juoVar = (juo) juqVar;
            juo.b(juoVar.y.p(new lzb() { // from class: jub
                @Override // defpackage.lzb
                public final man a() {
                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startListening", 225, "SodaSpeechRecognizer.java")).s("Offline recognizer - start listening");
                    final juo juoVar2 = juo.this;
                    if (juoVar2.w != null) {
                        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startListening", 229, "SodaSpeechRecognizer.java")).s("Recognizer already starts listening.");
                        return mai.a;
                    }
                    final int i3 = bitCount;
                    final int i4 = b2;
                    final Supplier supplier2 = supplier;
                    jut jutVar = juoVar2.k;
                    final mxu mxuVar = jutVar.d;
                    String str4 = jutVar.a;
                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startListening", 235, "SodaSpeechRecognizer.java")).G("Initialize Soda [locale: %s], [applicationDomain: %s]", str4, mxuVar.name());
                    return kxc.d(juoVar2.b.d(str4, juoVar2.k.u.isPresent(), mxuVar)).f(new lzc() { // from class: juh
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            lob lobVar = juo.a;
                            return mgb.I((lgy) obj);
                        }
                    }, juoVar2.c).f(new lzc() { // from class: jui
                        /* JADX WARN: Code restructure failed: missing block: B:25:0x00cc, code lost:
                            if (true != r6.e) goto L20;
                         */
                        /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, hdy] */
                        /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Object, hdy] */
                        /* JADX WARN: Type inference failed for: r0v67, types: [java.lang.Object, hdy] */
                        /* JADX WARN: Type inference failed for: r0v72, types: [java.lang.Object, hdy] */
                        /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.Object, hdy] */
                        @Override // defpackage.lzc
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final man a(Object obj) {
                            int i5;
                            Set<String> set;
                            Optional of2;
                            String str5;
                            String str6;
                            String str7;
                            mxu mxuVar2;
                            mmy mmyVar;
                            String str8;
                            String str9;
                            String str10;
                            Optional empty;
                            final juo juoVar3 = juo.this;
                            lgy lgyVar = (lgy) obj;
                            final juw juwVar = (juw) lgyVar.get(juoVar3.k.a);
                            hgz.at(juwVar);
                            String str11 = juwVar.d;
                            ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "initializeSodaDetectionHandler", 463, "SodaSpeechRecognizer.java")).s("Initialize Soda with language pack directory");
                            mns createBuilder = mxy.a.createBuilder();
                            juo.d(juoVar3.k);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            mxy mxyVar = (mxy) createBuilder.b;
                            mxyVar.c = 20;
                            mxyVar.b |= 1;
                            int i6 = juoVar3.k.A;
                            if (i6 != 0) {
                                int i7 = i6 - 1;
                                int i8 = 3;
                                if (i7 == 1) {
                                    i5 = 5;
                                } else if (i7 != 2) {
                                    ((lnz) ((lnz) juo.a.g()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "getIntegrationFlavor", 604, "SodaSpeechRecognizer.java")).s("Entrypoint unidentified");
                                    i5 = 1;
                                } else {
                                    i5 = 3;
                                }
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mxy mxyVar2 = (mxy) createBuilder.b;
                                mxyVar2.d = i5 - 1;
                                mxyVar2.b |= 2;
                                jut jutVar2 = juoVar3.k;
                                int i9 = jutVar2.B;
                                int i10 = i9 - 1;
                                if (i9 != 0) {
                                    if (i10 != 0) {
                                        if (i10 != 1) {
                                            if (i10 != 2) {
                                                ((lnz) ((lnz) juo.a.g()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "getIntegrationPreference", 626, "SodaSpeechRecognizer.java")).s("RecognizerMode unidentified");
                                                i8 = 1;
                                            }
                                        }
                                        i8 = 4;
                                    }
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    mnz mnzVar = createBuilder.b;
                                    mxy mxyVar3 = (mxy) mnzVar;
                                    mxyVar3.e = i8 - 1;
                                    mxyVar3.b |= 4;
                                    jut jutVar3 = juoVar3.k;
                                    if (!mnzVar.isMutable()) {
                                        createBuilder.o();
                                    }
                                    String str12 = jutVar3.c;
                                    mxy mxyVar4 = (mxy) createBuilder.b;
                                    str12.getClass();
                                    mxyVar4.b |= 8;
                                    mxyVar4.f = str12;
                                    mxy mxyVar5 = (mxy) createBuilder.m();
                                    kzi kziVar = juoVar3.o;
                                    mxv a4 = kziVar.e() ? ((jtw) kziVar.b()).a() : null;
                                    juoVar3.u = juwVar.c;
                                    ((lnz) ((lnz) juo.a.c()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "initializeSodaDetectionHandler", 476, "SodaSpeechRecognizer.java")).E("Language pack directory: %s version: %d", str11, juoVar3.u);
                                    final jux juxVar = (jux) juoVar3.q.a(new jue(1)).c(jux.a);
                                    String str13 = (juxVar.b & 2) != 0 ? juxVar.d : "";
                                    jvl jvlVar2 = (jvl) ((jtn) juoVar3.l).f.e;
                                    final String str14 = jvlVar2.a;
                                    jvlVar2.c.f.ifPresent(new Consumer() { // from class: jvj
                                        @Override // java.util.function.Consumer
                                        public final void accept(Object obj2) {
                                            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onInitializeRecognizer", 403, "RecognitionServiceImpl.java")).s("Log languagePackInfo and personalizationInfo to westWorld logger.");
                                            ((jts) obj2).e(str14, juwVar, juxVar);
                                        }

                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    boolean z = juoVar3.h;
                                    myn mynVar = myn.a;
                                    if (z) {
                                        File file = new File(juoVar3.t.getFilesDir(), "transcription");
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            ((lnz) ((lnz) juo.a.g()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "createAndGetTranscriptionDir", 1067, "SodaSpeechRecognizer.java")).s("Transcription directory not created");
                                        }
                                        String path = file.getPath();
                                        mns createBuilder2 = myn.a.createBuilder();
                                        boolean z2 = juoVar3.h;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        mnz mnzVar2 = createBuilder2.b;
                                        myn mynVar2 = (myn) mnzVar2;
                                        mynVar2.b |= 1;
                                        mynVar2.c = z2;
                                        if (!mnzVar2.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        mnz mnzVar3 = createBuilder2.b;
                                        myn mynVar3 = (myn) mnzVar3;
                                        path.getClass();
                                        mynVar3.b |= 2;
                                        mynVar3.d = path;
                                        jut jutVar4 = juoVar3.k;
                                        if (!mnzVar3.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        String str15 = jutVar4.c;
                                        myn mynVar4 = (myn) createBuilder2.b;
                                        mynVar4.b |= 4;
                                        mynVar4.e = "speech_service_".concat(String.valueOf(str15));
                                        mynVar = (myn) createBuilder2.m();
                                        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "initializeSodaDetectionHandler", 501, "SodaSpeechRecognizer.java")).v("soda_audio_dump_to_disk_enable audio path: %s", path);
                                    }
                                    hqb hqbVar = new hqb();
                                    hqbVar.b = "";
                                    hqbVar.y |= 63;
                                    hqbVar.g(true);
                                    hqbVar.c(false);
                                    mmy mmyVar2 = mmy.b;
                                    if (mmyVar2 != null) {
                                        hqbVar.j = mmyVar2;
                                        hqbVar.e(false);
                                        hqbVar.y |= 1536;
                                        hqbVar.a(mxu.DEFAULT_ONESHOT);
                                        hqbVar.i = 1;
                                        hqbVar.y |= 6144;
                                        hqbVar.f("");
                                        hqbVar.u = "";
                                        hqbVar.y |= 8192;
                                        hqbVar.h("");
                                        hqbVar.b(false);
                                        hqbVar.d(false);
                                        hqbVar.i();
                                        if (str11 != null) {
                                            hqbVar.a = str11;
                                            hqbVar.g(juoVar3.k.k);
                                            jut jutVar5 = juoVar3.k;
                                            boolean z3 = juo.c(jutVar5) ? false : jutVar5.i;
                                            mxu mxuVar3 = mxuVar;
                                            hqbVar.c(z3);
                                            hqbVar.f = (myy) juoVar3.k.l.orElse(null);
                                            hqbVar.e(juoVar3.k.m);
                                            hqbVar.a(mxuVar3);
                                            hqbVar.k = juoVar3.k.a;
                                            hqbVar.l = new jun(juoVar3, juoVar3.p);
                                            hqbVar.n = mxyVar5;
                                            hqbVar.o = (myq) juoVar3.k.p.orElse(null);
                                            hqbVar.p = (myt) juoVar3.k.t.orElse(null);
                                            if (juoVar3.k.u.isEmpty()) {
                                                of2 = Optional.empty();
                                            } else {
                                                Object obj2 = juoVar3.k.u.get();
                                                mns createBuilder3 = myx.a.createBuilder();
                                                jth jthVar = (jth) obj2;
                                                int C = a.C(jthVar.c);
                                                if (C == 0) {
                                                    C = 1;
                                                }
                                                if (!createBuilder3.b.isMutable()) {
                                                    createBuilder3.o();
                                                }
                                                mnz mnzVar4 = createBuilder3.b;
                                                myx myxVar = (myx) mnzVar4;
                                                myxVar.f = C - 1;
                                                myxVar.b |= 4;
                                                if (!mnzVar4.isMutable()) {
                                                    createBuilder3.o();
                                                }
                                                mnz mnzVar5 = createBuilder3.b;
                                                myx myxVar2 = (myx) mnzVar5;
                                                myxVar2.b |= 1;
                                                myxVar2.d = true;
                                                int A = a.A(jthVar.g);
                                                if (A == 0) {
                                                    A = 1;
                                                }
                                                if (!mnzVar5.isMutable()) {
                                                    createBuilder3.o();
                                                }
                                                mnz mnzVar6 = createBuilder3.b;
                                                myx myxVar3 = (myx) mnzVar6;
                                                myxVar3.i = A - 1;
                                                myxVar3.b |= 32;
                                                int i11 = jthVar.e;
                                                if (i11 > 0) {
                                                    if (!mnzVar6.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar4 = (myx) createBuilder3.b;
                                                    myxVar4.b |= 8;
                                                    myxVar4.g = i11;
                                                }
                                                int i12 = jthVar.f;
                                                if (i12 > 0) {
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar5 = (myx) createBuilder3.b;
                                                    myxVar5.b |= 16;
                                                    myxVar5.h = i12;
                                                }
                                                boolean z4 = jthVar.h;
                                                if (!createBuilder3.b.isMutable()) {
                                                    createBuilder3.o();
                                                }
                                                myx myxVar6 = (myx) createBuilder3.b;
                                                myxVar6.b |= 128;
                                                myxVar6.k = z4;
                                                int A2 = a.A(myxVar6.i);
                                                if ((A2 == 0 || A2 == 1) && myxVar6.g == 1) {
                                                    boolean z5 = ((git) juoVar3.x.a.f()).x;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar7 = (myx) createBuilder3.b;
                                                    myxVar7.b |= 2;
                                                    myxVar7.e = z5;
                                                }
                                                if (juoVar3.k.q.equals("smart_dictation")) {
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar8 = (myx) createBuilder3.b;
                                                    myxVar8.i = 1;
                                                    myxVar8.b |= 32;
                                                    int i13 = ((git) juoVar3.x.a.f()).p;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar9 = (myx) createBuilder3.b;
                                                    myxVar9.b |= 8;
                                                    myxVar9.g = i13;
                                                    int i14 = ((git) juoVar3.x.a.f()).q;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar10 = (myx) createBuilder3.b;
                                                    myxVar10.b |= 16;
                                                    myxVar10.h = i14;
                                                    boolean z6 = ((git) juoVar3.x.a.f()).s;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar11 = (myx) createBuilder3.b;
                                                    myxVar11.b |= 64;
                                                    myxVar11.j = z6;
                                                    boolean z7 = ((git) juoVar3.x.a.f()).r;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    myx myxVar12 = (myx) createBuilder3.b;
                                                    myxVar12.b |= 128;
                                                    myxVar12.k = z7;
                                                }
                                                moo mooVar = ((myt) juoVar3.k.t.get()).d;
                                                moo mooVar2 = ((jth) juoVar3.k.u.get()).d;
                                                if (mooVar.isEmpty() && mooVar2.isEmpty()) {
                                                    lnq it = lgyVar.entrySet().iterator();
                                                    while (it.hasNext()) {
                                                        Map.Entry entry = (Map.Entry) it.next();
                                                        if (!((String) entry.getKey()).equals("ag-AG")) {
                                                            createBuilder3.ah((String) entry.getKey(), ((juw) entry.getValue()).d);
                                                        }
                                                    }
                                                    of2 = Optional.of((myx) createBuilder3.m());
                                                } else {
                                                    if (mooVar.isEmpty()) {
                                                        set = new HashSet(mooVar2);
                                                    } else if (mooVar2.isEmpty()) {
                                                        set = new HashSet(mooVar);
                                                    } else {
                                                        final HashSet hashSet = new HashSet(mooVar);
                                                        Stream stream = Collection.EL.stream(mooVar2);
                                                        Objects.requireNonNull(hashSet);
                                                        set = (Set) stream.filter(new Predicate() { // from class: juf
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
                                                            public final boolean test(Object obj3) {
                                                                return hashSet.contains((String) obj3);
                                                            }
                                                        }).collect(Collectors.toCollection(new Supplier() { // from class: jug
                                                            @Override // java.util.function.Supplier
                                                            public final Object get() {
                                                                return new HashSet();
                                                            }
                                                        }));
                                                    }
                                                    set.add(juoVar3.k.a);
                                                    for (String str16 : set) {
                                                        if (lgyVar.containsKey(str16)) {
                                                            createBuilder3.ah(str16, ((juw) Objects.requireNonNull((juw) lgyVar.get(str16))).d);
                                                        }
                                                    }
                                                    of2 = Optional.of((myx) createBuilder3.m());
                                                }
                                            }
                                            hqbVar.r = (myx) of2.orElse(null);
                                            hqbVar.s = a4;
                                            hqbVar.f(juoVar3.k.q);
                                            hqbVar.h(str13);
                                            hqbVar.q = mynVar;
                                            hqbVar.b(juoVar3.x.a() > 1);
                                            hqbVar.d(juoVar3.k.z);
                                            if (juoVar3.k.h.isPresent()) {
                                                juoVar3.k.h.get();
                                            }
                                            hqbVar.i();
                                            hqbVar.m = (hqn) juoVar3.r.d();
                                            hqe hqeVar = juoVar3.e;
                                            String str17 = hqbVar.c;
                                            if (!(str17 == null ? kyi.a : kzi.h(str17)).e()) {
                                                if ((hqbVar.y & 2) == 0) {
                                                    throw new IllegalStateException("Property \"requireHotword\" has not been set");
                                                }
                                                hqbVar.c = "";
                                            }
                                            if (hqbVar.y == 131071 && (str5 = hqbVar.a) != null && (str6 = hqbVar.b) != null && (str7 = hqbVar.c) != null && (mxuVar2 = hqbVar.h) != null && (mmyVar = hqbVar.j) != null && (str8 = hqbVar.t) != null && (str9 = hqbVar.u) != null && (str10 = hqbVar.v) != null) {
                                                hqc hqcVar = new hqc(str5, str6, str7, hqbVar.d, hqbVar.e, hqbVar.f, hqbVar.g, mxuVar2, hqbVar.i, mmyVar, hqbVar.k, hqbVar.l, hqbVar.m, hqbVar.n, hqbVar.o, hqbVar.p, hqbVar.q, hqbVar.r, hqbVar.s, str8, str9, str10, hqbVar.w, hqbVar.x);
                                                ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler$SodaParams$Builder", "build", 954, "SodaDetectionHandler.java")).v("sodaParams - %s", hqcVar);
                                                obt obtVar = hqeVar.a;
                                                obt obtVar2 = hqeVar.b;
                                                Map map = (Map) ((nee) obtVar).a;
                                                kzi kziVar2 = (kzi) ((nee) obtVar2).a;
                                                kzi kziVar3 = (kzi) hqeVar.c.a();
                                                kziVar3.getClass();
                                                hpp hppVar = (hpp) hqeVar.d.a();
                                                hppVar.getClass();
                                                mar marVar2 = (mar) hqeVar.e.a();
                                                marVar2.getClass();
                                                ((maq) hqeVar.f.a()).getClass();
                                                final hqd hqdVar = new hqd(hqcVar, map, kziVar3, hppVar, marVar2);
                                                String str18 = mxyVar5.f;
                                                if (hqdVar.e) {
                                                    hpp hppVar2 = hqdVar.g;
                                                    synchronized (hppVar2.h) {
                                                        man manVar = (man) hppVar2.j.get(str18);
                                                        if (manVar == null) {
                                                            empty = Optional.empty();
                                                        } else if (manVar.isDone()) {
                                                            hppVar2.k.remove(str18);
                                                            man manVar2 = (man) hppVar2.j.remove(str18);
                                                            empty = Optional.empty();
                                                        } else {
                                                            empty = Optional.of(manVar);
                                                        }
                                                    }
                                                } else {
                                                    empty = Optional.empty();
                                                }
                                                if (empty.isPresent()) {
                                                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "initializeSodaDetectionHandler", 547, "SodaSpeechRecognizer.java")).v("#initializeSodaDetectionHandler: waiting existing soda stopped for client %s.", mxyVar5.f);
                                                }
                                                return knj.D((man) empty.orElse(mai.a), new lzc() { // from class: juc
                                                    @Override // defpackage.lzc
                                                    public final man a(Object obj3) {
                                                        nat b3;
                                                        Void r6 = (Void) obj3;
                                                        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "initializeSodaDetectionHandler", 556, "SodaSpeechRecognizer.java")).s("SodaDetectionHandler.blockingReconnect");
                                                        hqd hqdVar2 = hqdVar;
                                                        if (hqdVar2.e) {
                                                            b3 = hqdVar2.b();
                                                        } else {
                                                            if (hqdVar2.g()) {
                                                                try {
                                                                    ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingReconnect", 333, "SodaDetectionHandler.java")).s("Trying to stop SODA if it is running");
                                                                    ((hqi) hqdVar2.f.b()).n();
                                                                } catch (IllegalStateException e2) {
                                                                    ((lnz) ((lnz) ((lnz) hqd.a.g()).i(e2)).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingReconnect", 336, "SodaDetectionHandler.java")).s("SODA failed to stop capturing; simply deleting SODA");
                                                                    ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingReconnect", 337, "SodaDetectionHandler.java")).s("Deleting SODA due to failure in stopping capture.");
                                                                    ((hqi) hqdVar2.f.b()).k();
                                                                }
                                                            }
                                                            if (hqdVar2.g() && !((hqi) hqdVar2.f.b()).s(hqdVar2.a())) {
                                                                if (hqdVar2.c != null) {
                                                                    ((hqi) hqdVar2.f.b()).m(hqdVar2.c);
                                                                } else {
                                                                    ((lnz) ((lnz) hqd.a.h()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingReconnect", 348, "SodaDetectionHandler.java")).s("No soda callback provided. Events will not be reported back");
                                                                }
                                                                b3 = nat.NO_ERROR;
                                                            } else {
                                                                ((lnz) ((lnz) hqd.a.f()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingDisconnect", 307, "SodaDetectionHandler.java")).s("#blockingDisconnect");
                                                                if (hqdVar2.e) {
                                                                    hqdVar2.g.e(hqdVar2.c(), hqdVar2.c);
                                                                } else if (hqdVar2.g()) {
                                                                    ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "blockingDisconnect", 314, "SodaDetectionHandler.java")).s("Deleting SODA");
                                                                    ((hqi) hqdVar2.f.b()).k();
                                                                }
                                                                b3 = hqdVar2.b();
                                                            }
                                                        }
                                                        if (b3 != nat.NO_ERROR) {
                                                            return mgb.H(new jsh(b3));
                                                        }
                                                        mnj mnjVar = juo.this.g;
                                                        if (mnjVar.b == -1) {
                                                            hqdVar2.d();
                                                        } else {
                                                            hqdVar2.e(mnjVar);
                                                        }
                                                        return mgb.I(hqdVar2);
                                                    }
                                                }, juoVar3.c);
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            if (hqbVar.a == null) {
                                                sb.append(" sodaResourcesDir");
                                            }
                                            if (hqbVar.b == null) {
                                                sb.append(" sodaCacheDir");
                                            }
                                            if (hqbVar.c == null) {
                                                sb.append(" hotwordModelPath");
                                            }
                                            if ((hqbVar.y & 1) == 0) {
                                                sb.append(" expectAsrAfterHotword");
                                            }
                                            if ((hqbVar.y & 2) == 0) {
                                                sb.append(" requireHotword");
                                            }
                                            if ((hqbVar.y & 4) == 0) {
                                                sb.append(" addHotwordBuffer");
                                            }
                                            if ((hqbVar.y & 8) == 0) {
                                                sb.append(" resetOnFinalResult");
                                            }
                                            if ((hqbVar.y & 16) == 0) {
                                                sb.append(" attachQueryAudio");
                                            }
                                            if ((hqbVar.y & 32) == 0) {
                                                sb.append(" uploadAudiosToServer");
                                            }
                                            if ((hqbVar.y & 64) == 0) {
                                                sb.append(" maskOffensiveWords");
                                            }
                                            if ((hqbVar.y & 128) == 0) {
                                                sb.append(" enableLongform");
                                            }
                                            if ((hqbVar.y & 256) == 0) {
                                                sb.append(" hidePartialTrailingPunctuation");
                                            }
                                            if ((hqbVar.y & 512) == 0) {
                                                sb.append(" forceDisableOpenMic");
                                            }
                                            if ((hqbVar.y & 1024) == 0) {
                                                sb.append(" forceDisableSpeakerVerification");
                                            }
                                            if (hqbVar.h == null) {
                                                sb.append(" applicationDomain");
                                            }
                                            if ((hqbVar.y & 2048) == 0) {
                                                sb.append(" channelCount");
                                            }
                                            if ((hqbVar.y & 4096) == 0) {
                                                sb.append(" boostRecognizerPriority");
                                            }
                                            if (hqbVar.j == null) {
                                                sb.append(" hotwordModel");
                                            }
                                            if (hqbVar.t == null) {
                                                sb.append(" languageModel");
                                            }
                                            if (hqbVar.u == null) {
                                                sb.append(" tisidModelPath");
                                            }
                                            if ((hqbVar.y & 8192) == 0) {
                                                sb.append(" tisidStandaloneRuntimePreferred");
                                            }
                                            if (hqbVar.v == null) {
                                                sb.append(" personalizedResourcesDir");
                                            }
                                            if ((hqbVar.y & 16384) == 0) {
                                                sb.append(" enableConcurrency");
                                            }
                                            if ((hqbVar.y & 32768) == 0) {
                                                sb.append(" enablePartialAlignments");
                                            }
                                            if ((hqbVar.y & 65536) == 0) {
                                                sb.append(" enabledFasterAudioTranscription");
                                            }
                                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                        }
                                        throw new NullPointerException("Null sodaResourcesDir");
                                    }
                                    throw new NullPointerException("Null hotwordModel");
                                }
                                throw null;
                            }
                            throw null;
                        }
                    }, juoVar2.c).f(new lzc() { // from class: juj
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            juo juoVar3 = juo.this;
                            juoVar3.w = (hqd) obj;
                            AtomicBoolean atomicBoolean = juoVar3.v;
                            final hqd hqdVar = juoVar3.w;
                            if (atomicBoolean.get()) {
                                ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startDetection", 345, "SodaSpeechRecognizer.java")).s("Transcription already cancelled - not start detection");
                                juoVar3.b.g();
                                hqdVar.f();
                                return mai.a;
                            } else if (hqdVar.g() && ((hqi) hqdVar.f.b()).r()) {
                                ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startDetection", 353, "SodaSpeechRecognizer.java")).s("Soda already running!");
                                juoVar3.b.g();
                                juoVar3.l.e(new jsi(2));
                                return mai.a;
                            } else {
                                ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "startDetection", 359, "SodaSpeechRecognizer.java")).s("Offline recognizer - start detection");
                                juoVar3.k.y.isPresent();
                                mnu mnuVar = (mnu) nbo.a.createBuilder();
                                mns createBuilder = nbl.a.createBuilder();
                                kzi kziVar = juoVar3.n;
                                if (kziVar.e()) {
                                    gkb gkbVar = (gkb) kziVar.b();
                                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "getRecognitionContext", 732, "SodaSpeechRecognizer.java")).v("Adding device context biasing for %s", "ANDROID_SPEECH_API");
                                    mns createBuilder2 = nbj.a.createBuilder();
                                    mns createBuilder3 = nbe.a.createBuilder();
                                    mmy s = mmy.s("ANDROID_SPEECH_API");
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    nbe nbeVar = (nbe) createBuilder3.b;
                                    nbeVar.a();
                                    nbeVar.b.add(s);
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    nbj nbjVar = (nbj) createBuilder2.b;
                                    nbe nbeVar2 = (nbe) createBuilder3.m();
                                    nbeVar2.getClass();
                                    nbjVar.c = nbeVar2;
                                    nbjVar.b = 1;
                                    createBuilder.ai("client-id", (nbj) createBuilder2.m());
                                    mnuVar.aq(lgq.m("enhanced-voice-dictation-commands"));
                                }
                                mxj mxjVar = juoVar3.j.b;
                                if (mxjVar == null) {
                                    mxjVar = mxj.a;
                                }
                                if (!mxjVar.b.isEmpty()) {
                                    mns createBuilder4 = nbj.a.createBuilder();
                                    mns createBuilder5 = nbe.a.createBuilder();
                                    mxj mxjVar2 = juoVar3.j.b;
                                    if (mxjVar2 == null) {
                                        mxjVar2 = mxj.a;
                                    }
                                    Stream map = Collection.EL.stream(mxjVar2.b).map(new jud(1));
                                    int i5 = lgq.d;
                                    Iterable iterable = (Iterable) map.collect(led.a);
                                    if (!createBuilder5.b.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    nbe nbeVar3 = (nbe) createBuilder5.b;
                                    nbeVar3.a();
                                    mmh.addAll(iterable, nbeVar3.b);
                                    if (!createBuilder4.b.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    nbj nbjVar2 = (nbj) createBuilder4.b;
                                    nbe nbeVar4 = (nbe) createBuilder5.m();
                                    nbeVar4.getClass();
                                    nbjVar2.c = nbeVar4;
                                    nbjVar2.b = 1;
                                    createBuilder.ai("experiment-labels", (nbj) createBuilder4.m());
                                }
                                lnq it = juoVar3.m.iterator();
                                while (it.hasNext()) {
                                    hqm hqmVar = (hqm) it.next();
                                    nbi b3 = hqmVar.b();
                                    if (!mnuVar.b.isMutable()) {
                                        mnuVar.o();
                                    }
                                    nbo nboVar = (nbo) mnuVar.b;
                                    b3.getClass();
                                    nboVar.a();
                                    nboVar.c.add(b3);
                                    lgy a4 = hqmVar.a();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    ((nbl) createBuilder.b).a().putAll(a4);
                                }
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                nbo nboVar2 = (nbo) mnuVar.b;
                                nbl nblVar = (nbl) createBuilder.m();
                                nblVar.getClass();
                                nboVar2.d = nblVar;
                                nboVar2.b |= 1;
                                mxj mxjVar3 = juoVar3.j.b;
                                if (mxjVar3 == null) {
                                    mxjVar3 = mxj.a;
                                }
                                mxl mxlVar = mxjVar3.d;
                                if (mxlVar == null) {
                                    mxlVar = mxl.a;
                                }
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                nbo nboVar3 = (nbo) mnuVar.b;
                                mxlVar.getClass();
                                nboVar3.f = mxlVar;
                                nboVar3.b |= 4;
                                mxj mxjVar4 = juoVar3.j.b;
                                if (mxjVar4 == null) {
                                    mxjVar4 = mxj.a;
                                }
                                if (!mxjVar4.c.isEmpty()) {
                                    mxj mxjVar5 = juoVar3.j.b;
                                    if (mxjVar5 == null) {
                                        mxjVar5 = mxj.a;
                                    }
                                    mnuVar.aq(mxjVar5.c);
                                }
                                if (!juoVar3.k.r.isEmpty()) {
                                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "getRecognitionContext", 777, "SodaSpeechRecognizer.java")).s("Adding phrases biasing...");
                                    mns createBuilder6 = nbh.a.createBuilder();
                                    lgq lgqVar = juoVar3.k.r;
                                    int size = lgqVar.size();
                                    for (int i6 = 0; i6 < size; i6++) {
                                        String str5 = (String) lgqVar.get(i6);
                                        mns createBuilder7 = nbg.a.createBuilder();
                                        if (!createBuilder7.b.isMutable()) {
                                            createBuilder7.o();
                                        }
                                        nbg nbgVar = (nbg) createBuilder7.b;
                                        str5.getClass();
                                        nbgVar.b |= 1;
                                        nbgVar.c = str5;
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        nbh nbhVar = (nbh) createBuilder6.b;
                                        nbg nbgVar2 = (nbg) createBuilder7.m();
                                        nbgVar2.getClass();
                                        moo mooVar = nbhVar.b;
                                        if (!mooVar.c()) {
                                            nbhVar.b = mnz.mutableCopy(mooVar);
                                        }
                                        nbhVar.b.add(nbgVar2);
                                    }
                                    mns createBuilder8 = nbi.a.createBuilder();
                                    if (!createBuilder8.b.isMutable()) {
                                        createBuilder8.o();
                                    }
                                    mnz mnzVar = createBuilder8.b;
                                    nbi nbiVar = (nbi) mnzVar;
                                    nbiVar.b |= 1;
                                    nbiVar.e = "android-speech-api-generic-phrases";
                                    if (!mnzVar.isMutable()) {
                                        createBuilder8.o();
                                    }
                                    nbi nbiVar2 = (nbi) createBuilder8.b;
                                    nbh nbhVar2 = (nbh) createBuilder6.m();
                                    nbhVar2.getClass();
                                    nbiVar2.d = nbhVar2;
                                    nbiVar2.c = 2;
                                    if (!mnuVar.b.isMutable()) {
                                        mnuVar.o();
                                    }
                                    nbo nboVar4 = (nbo) mnuVar.b;
                                    nbi nbiVar3 = (nbi) createBuilder8.m();
                                    nbiVar3.getClass();
                                    nboVar4.a();
                                    nboVar4.c.add(nbiVar3);
                                }
                                boolean z = juoVar3.j.c;
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                nbo nboVar5 = (nbo) mnuVar.b;
                                nboVar5.b |= 16;
                                nboVar5.g = z;
                                final kzi h = kzi.h((nbo) mnuVar.m());
                                kzi kziVar2 = juoVar3.p;
                                if (kziVar2.e() && ((jtx) kziVar2.b()).e()) {
                                    ((jtx) juoVar3.p.b()).f();
                                }
                                final int i7 = i3;
                                final int i8 = i4;
                                final InputStream inputStream = (InputStream) supplier2.get();
                                final kyi kyiVar = kyi.a;
                                knj.E(knj.B(new lzb() { // from class: hpz
                                    @Override // defpackage.lzb
                                    public final man a() {
                                        int threadPriority;
                                        man H;
                                        man H2;
                                        Boolean bool = false;
                                        kyiVar.c(bool);
                                        bool.getClass();
                                        ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "getStreamingSodaConfig", 722, "SodaDetectionHandler.java")).s("#getStreamingSodaConfig");
                                        mnu mnuVar2 = (mnu) nbd.a.createBuilder();
                                        hql.a(mnuVar2, i8, i7);
                                        boolean isMutable = mnuVar2.b.isMutable();
                                        kzi kziVar3 = kyiVar;
                                        if (!isMutable) {
                                            mnuVar2.o();
                                        }
                                        nbd.a((nbd) mnuVar2.b);
                                        if (!mnuVar2.b.isMutable()) {
                                            mnuVar2.o();
                                        }
                                        nbd nbdVar = (nbd) mnuVar2.b;
                                        nbdVar.b |= 128;
                                        nbdVar.f = 0;
                                        if (!mnuVar2.b.isMutable()) {
                                            mnuVar2.o();
                                        }
                                        kzi kziVar4 = h;
                                        nbd.d((nbd) mnuVar2.b);
                                        if (!mnuVar2.b.isMutable()) {
                                            mnuVar2.o();
                                        }
                                        Object obj2 = ((kzm) kziVar4).a;
                                        hqd hqdVar2 = hqd.this;
                                        nbd nbdVar2 = (nbd) mnuVar2.b;
                                        nbdVar2.e = (nbo) obj2;
                                        nbdVar2.b |= 32;
                                        mxv mxvVar = hqdVar2.d;
                                        if (mxvVar != null) {
                                            if (!mnuVar2.b.isMutable()) {
                                                mnuVar2.o();
                                            }
                                            nbd nbdVar3 = (nbd) mnuVar2.b;
                                            nbdVar3.g = mxvVar;
                                            nbdVar3.b |= 256;
                                        }
                                        InputStream inputStream2 = inputStream;
                                        nbd nbdVar4 = (nbd) mnuVar2.m();
                                        if (hqdVar2.e) {
                                            hpp hppVar = hqdVar2.g;
                                            String c = hqdVar2.c();
                                            hpw hpwVar = hqdVar2.c;
                                            Optional ofNullable = Optional.ofNullable(null);
                                            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "startDetection", 374, "ConcurrentSodaManager.java")).s("#startDetection with input stream");
                                            synchronized (hppVar.h) {
                                                hqi b4 = hppVar.b(c, hpwVar);
                                                if (b4 != null && b4.q()) {
                                                    if (b4.r()) {
                                                        return mgb.H(new IllegalStateException("SODA is not ready for startCapture"));
                                                    }
                                                    threadPriority = Process.getThreadPriority(0);
                                                    ((lnz) ((lnz) hpp.a.c()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "startDetection", 389, "ConcurrentSodaManager.java")).s("Starting SODA");
                                                    try {
                                                        Process.setThreadPriority(threadPriority);
                                                        H2 = b4.e(nbdVar4, inputStream2, kzi.g(ofNullable.orElse(null)));
                                                    } catch (IllegalStateException unused) {
                                                        H2 = mgb.H(new IllegalStateException("SODA failed to start capturing"));
                                                    }
                                                    return H2;
                                                }
                                                return mgb.H(new IllegalStateException("SODA is not initialized for this client"));
                                            }
                                        } else if (hqdVar2.g() && !((hqi) hqdVar2.f.b()).r()) {
                                            threadPriority = Process.getThreadPriority(0);
                                            ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "startDetectionInternal", 566, "SodaDetectionHandler.java")).s("Starting SODA");
                                            try {
                                                try {
                                                    Process.setThreadPriority(threadPriority);
                                                    H = ((hqi) hqdVar2.f.b()).e(nbdVar4, inputStream2, kziVar3);
                                                } catch (IllegalStateException e2) {
                                                    ((lnz) ((lnz) ((lnz) hqd.a.g()).i(e2)).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "startDetectionInternal", 571, "SodaDetectionHandler.java")).s("SODA failed to start capturing.");
                                                    H = mgb.H(new IllegalStateException("SODA failed to start capturing"));
                                                }
                                                return H;
                                            } finally {
                                                Process.setThreadPriority(threadPriority);
                                            }
                                        } else {
                                            return mgb.H(new IllegalStateException("SODA is not ready for startCapture"));
                                        }
                                    }
                                }, hqdVar.h), new juk(juoVar3), juoVar3.d);
                                return mai.a;
                            }
                        }
                    }, juoVar2.d).b(Throwable.class, new lzc() { // from class: jua
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            Throwable th = (Throwable) obj;
                            juo juoVar3 = juo.this;
                            juoVar3.b.g();
                            if (th instanceof jsf) {
                                jsf jsfVar = (jsf) th;
                                ((lnz) ((lnz) juo.a.g()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleStartListeningError", 394, "SodaSpeechRecognizer.java")).t("Failed to get language pack of required locale: error %d", jsfVar.b.a);
                                juoVar3.l.e(jsfVar);
                            } else if (th instanceof jsh) {
                                jsh jshVar = (jsh) th;
                                ((lnz) ((lnz) juo.a.g()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleStartListeningError", 399, "SodaSpeechRecognizer.java")).t("Soda recognizer failed to initialize: ConfigStatus %d!", jshVar.b.a);
                                juoVar3.l.e(jshVar);
                            } else {
                                ((lnz) ((lnz) ((lnz) juo.a.g()).i(th)).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleStartListeningError", 404, "SodaSpeechRecognizer.java")).s("Soda recognizer failed to initialize: ConfigStatus UNKNOWN_FAILURE!");
                                juoVar3.l.e(new jsh(nat.UNKNOWN_FAILURE));
                            }
                            return mai.a;
                        }
                    }, juoVar2.d);
                }
            }, juoVar.c), "Failed call #startListening", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((jttVar.g & 1) == 0) {
            sb.append(" callingUid");
        }
        if (jttVar.b == null) {
            sb.append(" callingPackageName");
        }
        if (jttVar.c == null) {
            sb.append(" locale");
        }
        if (jttVar.h == 0) {
            sb.append(" recognizerMode");
        }
        if ((jttVar.g & 2) == 0) {
            sb.append(" isExternalAudioSource");
        }
        if ((jttVar.g & 4) == 0) {
            sb.append(" isSmartDictation");
        }
        if ((jttVar.g & 8) == 0) {
            sb.append(" enableIncognitoMode");
        }
        if (jttVar.i == 0) {
            sb.append(" clientType");
        }
        if ((jttVar.g & 16) == 0) {
            sb.append(" preferOffline");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // defpackage.gim
    public final void g(RecognitionService.Callback callback) {
        if (!((git) this.d.f()).h) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onStopListening", 146, "SodaRecognitionServiceConnector.java")).s("RecognitionService is not available");
            try {
                callback.error(5);
                return;
            } catch (RemoteException e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onStopListening", 150, "SodaRecognitionServiceConnector.java")).q();
                return;
            }
        }
        jvv jvvVar = this.c;
        kbj kbjVar = (kbj) jvvVar.b.get(callback);
        if (kbjVar != null) {
            jvm jvmVar = jvvVar.c;
            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl", "onStopListening", 152, "RecognitionServiceImpl.java")).s("RecognitionService#onStopListening");
            jto jtoVar = (jto) jvmVar.d.get(kbjVar);
            if (jtoVar != null) {
                ((lnz) ((lnz) jto.a.f()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient", "stopListening", 85, "RecognitionClient.java")).s("#stopListening");
                jtoVar.f.d();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, hdy] */
    @Override // defpackage.gim
    public final void h(Intent intent, int i, Optional optional) {
        final boolean z;
        Optional optional2;
        Optional empty;
        kzi h;
        lph lphVar = b;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onTriggerModelDownload", 228, "SodaRecognitionServiceConnector.java")).s("#onTriggerModelDownload");
        jut a2 = this.h.a(intent, i, true).a();
        final String str = jro.c().c;
        this.j.ifPresent(new gio(a2, optional, 0));
        String str2 = a2.a;
        if (str2 == null) {
            int i2 = us.a;
            optional.ifPresent(new Consumer() { // from class: gip
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            int i4 = gir.a;
                            ((jrf) obj).b(myf.ERRORTYPE_MDD_NOT_SUPPORTED);
                            return;
                        }
                        int i5 = gir.a;
                        ((ModelDownloadListener) obj).onError(12);
                        return;
                    }
                    int i6 = gir.a;
                    ((jrf) obj).b(myf.ERRORTYPE_LOCALE_NOT_FOUND);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onTriggerModelDownload", 251, "SodaRecognitionServiceConnector.java")).s("onTriggerModelDownload did not specify a locale. Ignoring request.");
            this.j.ifPresent(new Consumer() { // from class: gip
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            int i4 = gir.a;
                            ((jrf) obj).b(myf.ERRORTYPE_MDD_NOT_SUPPORTED);
                            return;
                        }
                        int i5 = gir.a;
                        ((ModelDownloadListener) obj).onError(12);
                        return;
                    }
                    int i6 = gir.a;
                    ((jrf) obj).b(myf.ERRORTYPE_LOCALE_NOT_FOUND);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        } else if (!((gjm) this.e.f()).i) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/connector/impl/SodaRecognitionServiceConnector", "onTriggerModelDownload", 260, "SodaRecognitionServiceConnector.java")).s("SpeechRecognizer#onTriggerModelDownload disabled via flag. Noop.");
            this.j.ifPresent(new Consumer() { // from class: gip
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            int i4 = gir.a;
                            ((jrf) obj).b(myf.ERRORTYPE_MDD_NOT_SUPPORTED);
                            return;
                        }
                        int i5 = gir.a;
                        ((ModelDownloadListener) obj).onError(12);
                        return;
                    }
                    int i6 = gir.a;
                    ((jrf) obj).b(myf.ERRORTYPE_LOCALE_NOT_FOUND);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        } else {
            final jqy jqyVar = this.g;
            if (((git) this.d.f()).o && i(intent, -1)) {
                z = true;
            } else {
                z = false;
            }
            final mxu mxuVar = a2.d;
            if (!((git) jqyVar.i.a.f()).v) {
                int i3 = us.a;
                optional.ifPresent(new jqp(1));
                optional2 = Optional.empty();
            } else {
                optional2 = optional;
            }
            final Locale forLanguageTag = Locale.forLanguageTag(str2);
            if (optional2.isPresent()) {
                int i4 = us.a;
                empty = Optional.of(new bdy(optional2, (byte[]) null));
            } else {
                empty = Optional.empty();
            }
            ((lnz) ((lnz) jqy.a.b().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "triggerModelDownload", 155, "ModelManagerImpl.java")).L("#triggerModelDownload: %s, skipUserConfirmation: %s, useDownloadListener: %s, application Domain: %s", forLanguageTag, Boolean.valueOf(z), empty, mxuVar);
            jqyVar.f.ifPresent(new jqp(3));
            jqb jqbVar = jqyVar.b;
            if (mxuVar.equals(mxu.UNKNOWN)) {
                h = kyi.a;
            } else {
                h = kzi.h(mxuVar);
            }
            final man D = knj.D(jqbVar.a(h, lmi.a, Optional.of(str)), new lzc() { // from class: jqr
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    Stream stream = Collection.EL.stream((lhz) obj);
                    final Locale locale = forLanguageTag;
                    Stream filter = stream.filter(new jqo(locale, 1));
                    int i5 = lgq.d;
                    lgq lgqVar = (lgq) filter.collect(led.a);
                    if (lgqVar.isEmpty()) {
                        if (mxuVar.equals(mxu.HIGH_QUALITY_CONTINUOUS)) {
                            String str3 = str;
                            jqy jqyVar2 = jqy.this;
                            ((lnz) ((lnz) jqy.a.b().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getMatchingPack", 256, "ModelManagerImpl.java")).s("Client requested application domain with no matching pack. Fallback to DEFAULT_CONTINUOUS.");
                            return knj.C(jqyVar2.b.a(kzi.h(mxu.DEFAULT_CONTINUOUS), lmi.a, Optional.of(str3)), new kza() { // from class: jqn
                                @Override // defpackage.kza
                                public final Object a(Object obj2) {
                                    Stream filter2 = Collection.EL.stream((lhz) obj2).filter(new jqo(locale, 2));
                                    int i6 = lgq.d;
                                    lgq lgqVar2 = (lgq) filter2.collect(led.a);
                                    if (lgqVar2.isEmpty()) {
                                        ((lnz) ((lnz) jqy.a.h().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getMatchingPack", 274, "ModelManagerImpl.java")).s("Client requested applicationDomain fallback with no matching pack. Ignoring request.");
                                        return Optional.empty();
                                    }
                                    if (lgqVar2.size() > 1) {
                                        ((lnz) ((lnz) jqy.a.g().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getMatchingPack", 279, "ModelManagerImpl.java")).s("Client requested locale, applicationDomain and multiple matches were returned from LanguagePackChooser. This should be impossible, but proceeding with an arbitrarily-selected pack.");
                                    }
                                    return Optional.of((jkw) lgqVar2.get(0));
                                }
                            }, jqyVar2.d);
                        }
                        return mgb.I(Optional.empty());
                    }
                    if (lgqVar.size() > 1) {
                        ((lnz) ((lnz) jqy.a.g().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "getMatchingPack", 290, "ModelManagerImpl.java")).s("Client requested locale, applicationDomain and multiple matches were returned from LanguagePackChooser. This should be impossible, but proceeding with an arbitrarily-selected pack.");
                    }
                    return mgb.I(Optional.of((jkw) lgqVar.get(0)));
                }
            }, jqyVar.d);
            final man a3 = jqyVar.c.a(forLanguageTag.toLanguageTag());
            final Optional optional3 = empty;
            knj.E(knj.L(D, a3).m(new Callable() { // from class: jqs
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Optional optional4 = (Optional) mgb.P(D);
                    boolean isEmpty = optional4.isEmpty();
                    jqy jqyVar2 = jqy.this;
                    final Optional optional5 = optional3;
                    if (isEmpty) {
                        ((lnz) ((lnz) jqy.a.h().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl", "triggerModelDownload", 177, "ModelManagerImpl.java")).s("Client requested locale with no matching pack. Ignoring request.");
                        jqy.c(optional5);
                        jqyVar2.f.ifPresent(new jqp(2));
                        return null;
                    }
                    final String str3 = str;
                    final Locale locale = forLanguageTag;
                    boolean z2 = z;
                    final String str4 = (String) mgb.P(a3);
                    final jkw jkwVar = (jkw) optional4.get();
                    jqyVar2.f.ifPresent(new jqw(str4, jkwVar, 1));
                    if (z2) {
                        jqyVar2.h.a(str3, locale, jkwVar, optional5, true);
                        return null;
                    }
                    jqyVar2.g.ifPresent(new Consumer() { // from class: jqq
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            jpt jptVar = (jpt) obj;
                            boolean isEmpty2 = jptVar.b.isEmpty();
                            Optional optional6 = optional5;
                            if (isEmpty2) {
                                ((lnz) ((lnz) jpt.a.h().h(lpi.a, "DialogStaterGrpcImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/DialogStarterGrpcImpl", "show", 56, "DialogStarterGrpcImpl.java")).s("Activity Starter stub missing. Ignoring download request.");
                                jptVar.d.ifPresent(new jpq(1));
                                jpt.a(optional6, 3);
                                return;
                            }
                            jptVar.d.ifPresent(new jpq(0));
                            Object obj2 = jptVar.b.get();
                            mns createBuilder = jrs.a.createBuilder();
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            jkw jkwVar2 = jkwVar;
                            String str5 = str4;
                            mnz mnzVar = createBuilder.b;
                            jrs jrsVar = (jrs) mnzVar;
                            str5.getClass();
                            jrsVar.b = 1 | jrsVar.b;
                            jrsVar.c = str5;
                            if (!mnzVar.isMutable()) {
                                createBuilder.o();
                            }
                            String str6 = str3;
                            long j = jkwVar2.e;
                            Locale locale2 = locale;
                            jrs jrsVar2 = (jrs) createBuilder.b;
                            jrsVar2.b |= 4;
                            jrsVar2.d = j;
                            oap oapVar = (oap) obj2;
                            knj.E(oax.a(oapVar.a.a(jro.a(), oapVar.b), (jrs) createBuilder.m()), new jps(jptVar, str6, optional6, locale2, jkwVar2), jptVar.c);
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return null;
                }
            }, jqyVar.d), new jqt(jqyVar, empty), jqyVar.d);
        }
    }
}
