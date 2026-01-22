package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.DesugarArrays;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: dhe  reason: default package */
/* loaded from: classes.dex */
public final class dhe implements TextToSpeech.OnInitListener, dgk {
    public static final lph a = flc.a;
    TextToSpeech b;
    lgy d;
    private final Context f;
    private mbc j;
    private dgj k;
    private final Object g = new Object();
    private final Object h = new Object();
    private final AtomicLong i = new AtomicLong(0);
    final Map c = DesugarCollections.synchronizedMap(new LinkedHashMap());
    private volatile int l = 1;
    final UtteranceProgressListener e = new dhc(this);

    public dhe(Context context) {
        this.f = context;
    }

    private final Optional i(Locale locale) {
        return Collection.EL.stream(f(locale, Integer.MAX_VALUE)).findFirst();
    }

    private final void j(String str) {
        synchronized (this.h) {
            if (this.l != 3) {
                throw new IllegalStateException(String.format(Locale.US, "The synthesizer state %s is invalid: %s", dor.r(this.l), str));
            }
        }
    }

    @Override // defpackage.dgk
    public final lgy a(java.util.Collection collection, final int i) {
        j("langVoices()");
        return (lgy) Collection.EL.stream(collection).collect(led.a(Function$CC.identity(), new Function() { // from class: dhb
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Stream map = Collection.EL.stream(dhe.this.f((Locale) obj, i)).map(new dgx());
                int i2 = lgq.d;
                return (lgq) map.collect(led.a);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }));
    }

    @Override // defpackage.dgk
    public final man b() {
        dgj dgjVar = dgj.VOICES_CATEGORY_COMMON;
        synchronized (this.h) {
            if (this.l == 3) {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "initialize", 118, "TtsSynthesizerImpl.java")).s("TtsSynthesizerImpl::initialize(): TTS engine has been already initialized");
                return this.j;
            } else if (this.l == 2) {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "initialize", 124, "TtsSynthesizerImpl.java")).s("TtsSynthesizerImpl::initialize(): TTS engine is initializing");
                return this.j;
            } else if (this.l == 1) {
                this.j = new mbc();
                this.l = 2;
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "initialize", 137, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::initialize(): Initializing Android TTS engine... Voices category: %s", dgjVar);
                this.k = dgjVar;
                this.b = new TextToSpeech(this.f, this, "com.google.android.tts");
                return this.j;
            } else {
                throw new IllegalStateException(String.format("Can't initialize TTS engine. Wrong state: %s", dor.r(this.l)));
            }
        }
    }

    @Override // defpackage.dgk
    public final man c() {
        ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "shutdown", 183, "TtsSynthesizerImpl.java")).s("TtsSynthesizerImpl::shutdown(): Shutting down the engine...");
        synchronized (this.h) {
            if (this.l != 1) {
                this.b.shutdown();
                this.c.clear();
                this.d = lmh.a;
            }
            this.l = 1;
        }
        return mgb.I(null);
    }

    @Override // defpackage.dgk
    public final man d(dgh dghVar) {
        Optional i;
        j("synthesize()");
        if (!hgz.ay(dghVar.b)) {
            if (!hgz.ay(dghVar.f)) {
                dgm dgmVar = dghVar.d;
                lph lphVar = a;
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "findEngineVoiceForRequest", 310, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::findEngineVoiceForRequest(): TtsVoice: %s", dghVar.d);
                if (dgmVar.equals(dgm.BEST_AVAILABLE_FOR_LOCALE)) {
                    i = i(dghVar.c);
                } else if (dgmVar.equals(dgm.CUSTOM_ENGINE_VOICE)) {
                    if (dghVar.e.isEmpty()) {
                        i = Optional.empty();
                    } else {
                        lgy lgyVar = this.d;
                        hgz.at(lgyVar);
                        i = Optional.ofNullable((Voice) lgyVar.get(dghVar.e.get()));
                    }
                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "findEngineVoiceForRequest", 319, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::findEngineVoiceForRequest(): Custom engine voice: %s", i);
                    if (i.isEmpty()) {
                        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "findEngineVoiceForRequest", 324, "TtsSynthesizerImpl.java")).v("Cant find custom engine voice: %s. Trying fallback.", dghVar.e);
                        i = i(dghVar.c);
                    }
                } else {
                    lgy lgyVar2 = this.d;
                    hgz.at(lgyVar2);
                    Optional ofNullable = Optional.ofNullable((Voice) lgyVar2.get(String.valueOf(dgmVar.o).concat("-local")));
                    if (ofNullable.isPresent()) {
                        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "findEngineVoiceForRequest", 336, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::findEngineVoiceForRequest(): The requested voice '%s' is found", dgmVar);
                        i = ofNullable;
                    } else {
                        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "findEngineVoiceForRequest", 343, "TtsSynthesizerImpl.java")).s("TtsSynthesizerImpl::findEngineVoiceForRequest(): The requested voice is not available. Trying to find another one for the locale.");
                        i = i(dghVar.c);
                    }
                }
                if (i.isEmpty()) {
                    return mgb.H(new dgd("Cannot find matching voice!"));
                }
                dhd dhdVar = new dhd(dghVar);
                dhdVar.d = new mbc();
                dhdVar.b = SystemClock.elapsedRealtime();
                String format = String.format("requestId: %s", Long.valueOf(this.i.incrementAndGet()));
                this.c.put(format, dhdVar);
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "synthesize", 212, "TtsSynthesizerImpl.java")).M("synthesize(): Synthesize request for text: %s. Path: %s. Utterance id: %s. TTS Voice: %s. Engine voice: %s", dghVar.b, dghVar.f, format, dghVar.d, ((Voice) i.get()).getName());
                try {
                } catch (RuntimeException e) {
                    dhdVar.d.n(e);
                }
                synchronized (this.g) {
                    int voice = this.b.setVoice((Voice) i.get());
                    if (voice != 0) {
                        g(format, String.format("synthesize(): Failed setting engine voice during synthesize request. Result: %s", Integer.valueOf(voice)));
                        return dhdVar.d;
                    }
                    int synthesizeToFile = this.b.synthesizeToFile(dghVar.b, new Bundle(), new File(dghVar.f), format);
                    if (synthesizeToFile != 0) {
                        g(format, String.format("synthesize(): Failed adding synthesize request. Result: %s", Integer.valueOf(synthesizeToFile)));
                    }
                    return dhdVar.d;
                }
            }
            throw new IllegalArgumentException("validateRequest(): Invalid synthesize request. The audio path is empty.");
        }
        throw new IllegalArgumentException("validateRequest(): Invalid synthesize request. The text is empty.");
    }

    @Override // defpackage.dgk
    public final boolean e() {
        boolean z;
        synchronized (this.h) {
            if (this.l == 3) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final lgq f(Locale locale, int i) {
        lgy lgyVar = this.d;
        hgz.at(lgyVar);
        Stream limit = Collection.EL.stream(lgyVar.values()).filter(new dgy(locale, 2)).sorted(Comparator.EL.reversed(Comparator.CC.comparingInt(new ToIntFunction() { // from class: dgz
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((Voice) obj).getQuality();
            }
        }))).limit(i);
        int i2 = lgq.d;
        return (lgq) limit.collect(led.a);
    }

    public final void g(String str, String str2) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "handleRequestError", 485, "TtsSynthesizerImpl.java")).G("TtsSynthesizerImpl::handleRequestError(): '%s' for requestId: %s", str2, str);
        dhd dhdVar = (dhd) this.c.get(str);
        if (dhdVar == null) {
            ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "handleRequestError", 491, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::handleRequestError(): Illegal requestId: %s. The entry doesn't exist", str);
            return;
        }
        dhdVar.f = 3;
        dhdVar.e = str2;
        h();
    }

    public final void h() {
        synchronized (this.c) {
            Iterator it = this.c.keySet().iterator();
            loop0: while (true) {
                boolean z = true;
                while (it.hasNext() && z) {
                    String str = (String) it.next();
                    dhd dhdVar = (dhd) this.c.get(str);
                    if (dhdVar == null) {
                        ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "notifyCompletedRequestsByOrder", 520, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::notifyCompletedRequestsByOrder(): Illegal requestId: %s. The entry doesn't exist", str);
                    } else {
                        int i = dhdVar.f;
                        int i2 = i - 1;
                        if (i != 0) {
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 == 2) {
                                        dhdVar.d.n(new dgd(dhdVar.e));
                                        it.remove();
                                    }
                                } else {
                                    dhdVar.d.d(dhdVar.c);
                                    it.remove();
                                }
                            } else {
                                z = false;
                            }
                        } else {
                            throw null;
                        }
                    }
                }
            }
        }
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i) {
        boolean z;
        dgd dgdVar;
        Object obj;
        lph lphVar = a;
        lpe lpeVar = (lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "onInit", 147, "TtsSynthesizerImpl.java");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        lpeVar.X(z, i);
        if (i != 0) {
            dgdVar = new dgd(String.format("onInit(): Error initialization Android TTS engine. Status: %s", Integer.valueOf(i)));
        } else {
            dgdVar = null;
        }
        synchronized (this.h) {
            if (this.l != 2) {
                this.j.n(new dgd(String.format("onInit(): Error - wrong initialization state: %s", dor.r(this.l))));
            } else if (dgdVar == null) {
                this.l = 3;
                this.b.setOnUtteranceProgressListener(this.e);
                Set<Voice> voices = this.b.getVoices();
                if (voices == null) {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "initVoicesMap", 396, "TtsSynthesizerImpl.java")).s("TtsSynthesizerImpl::initVoicesMap(): There are no engine voices available!");
                    this.d = lmh.a;
                } else {
                    dgj dgjVar = this.k;
                    hgz.at(dgjVar);
                    final String string = this.f.getResources().getString(R.string.android_tts_locale_voices_separator);
                    if (dgjVar == dgj.VOICES_CATEGORY_COMMON) {
                        obj = (lhz) DesugarArrays.stream(this.f.getResources().getStringArray(R.array.android_tts_google_only_voices)).map(new Function() { // from class: dha
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                lph lphVar2 = dhe.a;
                                return ((String) obj2).split(string, -1)[1];
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(led.b);
                    } else {
                        obj = lmi.a;
                    }
                    this.d = (lgy) Collection.EL.stream(voices).filter(new dgy(obj, 0)).collect(led.a(new dgx(), Function$CC.identity()));
                }
                this.j.d(null);
            } else {
                this.l = 4;
                this.j.n(dgdVar);
            }
        }
    }
}
