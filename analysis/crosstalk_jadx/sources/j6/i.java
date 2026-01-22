package j6;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import f7.j;
import f7.k;
import h8.n;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.UUID;
import o7.r;
import x6.a;
/* loaded from: classes.dex */
public final class i implements k.c, x6.a {
    public static final a E = new a(null);
    private ParcelFileDescriptor A;

    /* renamed from: e  reason: collision with root package name */
    private Handler f10949e;

    /* renamed from: f  reason: collision with root package name */
    private k f10950f;

    /* renamed from: g  reason: collision with root package name */
    private k.d f10951g;

    /* renamed from: h  reason: collision with root package name */
    private k.d f10952h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10953i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10954j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f10955k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f10956l;

    /* renamed from: m  reason: collision with root package name */
    private Context f10957m;

    /* renamed from: n  reason: collision with root package name */
    private TextToSpeech f10958n;

    /* renamed from: r  reason: collision with root package name */
    private Bundle f10962r;

    /* renamed from: s  reason: collision with root package name */
    private int f10963s;

    /* renamed from: t  reason: collision with root package name */
    private int f10964t;

    /* renamed from: u  reason: collision with root package name */
    private String f10965u;

    /* renamed from: v  reason: collision with root package name */
    private String f10966v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f10967w;

    /* renamed from: x  reason: collision with root package name */
    private int f10968x;

    /* renamed from: y  reason: collision with root package name */
    private Integer f10969y;

    /* renamed from: z  reason: collision with root package name */
    private k.d f10970z;

    /* renamed from: o  reason: collision with root package name */
    private final String f10959o = "TTS";

    /* renamed from: p  reason: collision with root package name */
    private final ArrayList<Runnable> f10960p = new ArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    private final HashMap<String, String> f10961q = new HashMap<>();
    private final UtteranceProgressListener B = new b();
    private final TextToSpeech.OnInitListener C = new TextToSpeech.OnInitListener() { // from class: j6.b
        @Override // android.speech.tts.TextToSpeech.OnInitListener
        public final void onInit(int i10) {
            i.L(i.this, i10);
        }
    };
    private final TextToSpeech.OnInitListener D = new TextToSpeech.OnInitListener() { // from class: j6.c
        @Override // android.speech.tts.TextToSpeech.OnInitListener
        public final void onInit(int i10) {
            i.x(i.this, i10);
        }
    };

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends UtteranceProgressListener {
        b() {
        }

        private final void a(String str, int i10, int i11) {
            boolean p10;
            if (str != null) {
                p10 = n.p(str, "STF_", false, 2, null);
                if (p10) {
                    return;
                }
                String str2 = (String) i.this.f10961q.get(str);
                HashMap hashMap = new HashMap();
                hashMap.put("text", str2);
                hashMap.put("start", String.valueOf(i10));
                hashMap.put("end", String.valueOf(i11));
                kotlin.jvm.internal.k.b(str2);
                String substring = str2.substring(i10, i11);
                kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                hashMap.put("word", substring);
                i.this.G("speak.onProgress", hashMap);
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(String utteranceId) {
            boolean p10;
            boolean p11;
            i iVar;
            Boolean bool;
            String str;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            p10 = n.p(utteranceId, "SIL_", false, 2, null);
            if (p10) {
                return;
            }
            p11 = n.p(utteranceId, "STF_", false, 2, null);
            if (p11) {
                i.this.w(false);
                String str2 = i.this.f10959o;
                r6.b.a(str2, "Utterance ID has completed: " + utteranceId);
                if (i.this.f10955k) {
                    i.this.Y(1);
                }
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "synth.onComplete";
            } else {
                String str3 = i.this.f10959o;
                r6.b.a(str3, "Utterance ID has completed: " + utteranceId);
                if (i.this.f10953i && i.this.f10968x == 0) {
                    i.this.V(1);
                }
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "speak.onComplete";
            }
            iVar.G(str, bool);
            i.this.f10964t = 0;
            i.this.f10966v = null;
            i.this.f10961q.remove(utteranceId);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String utteranceId) {
            boolean p10;
            i iVar;
            String str;
            String str2;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            p10 = n.p(utteranceId, "STF_", false, 2, null);
            if (p10) {
                i.this.w(true);
                if (i.this.f10955k) {
                    i.this.f10956l = false;
                }
                iVar = i.this;
                str = "synth.onError";
                str2 = "Error from TextToSpeech (synth)";
            } else {
                if (i.this.f10953i) {
                    i.this.f10954j = false;
                }
                iVar = i.this;
                str = "speak.onError";
                str2 = "Error from TextToSpeech (speak)";
            }
            iVar.G(str, str2);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String utteranceId, int i10) {
            boolean p10;
            i iVar;
            String str;
            String str2;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            p10 = n.p(utteranceId, "STF_", false, 2, null);
            if (p10) {
                i.this.w(true);
                if (i.this.f10955k) {
                    i.this.f10956l = false;
                }
                iVar = i.this;
                str = "Error from TextToSpeech (synth) - " + i10;
                str2 = "synth.onError";
            } else {
                if (i.this.f10953i) {
                    i.this.f10954j = false;
                }
                iVar = i.this;
                str = "Error from TextToSpeech (speak) - " + i10;
                str2 = "speak.onError";
            }
            iVar.G(str2, str);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onRangeStart(String utteranceId, int i10, int i11, int i12) {
            boolean p10;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            p10 = n.p(utteranceId, "STF_", false, 2, null);
            if (p10) {
                return;
            }
            i.this.f10964t = i10;
            super.onRangeStart(utteranceId, i10, i11, i12);
            a(utteranceId, i10, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        @Override // android.speech.tts.UtteranceProgressListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onStart(String utteranceId) {
            boolean p10;
            i iVar;
            Boolean bool;
            String str;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            p10 = n.p(utteranceId, "STF_", false, 2, null);
            if (p10) {
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "synth.onStart";
            } else if (i.this.f10967w) {
                i.this.G("speak.onContinue", Boolean.TRUE);
                i.this.f10967w = false;
                if (Build.VERSION.SDK_INT >= 26) {
                    Object obj = i.this.f10961q.get(utteranceId);
                    kotlin.jvm.internal.k.b(obj);
                    a(utteranceId, 0, ((String) obj).length());
                    return;
                }
                return;
            } else {
                String str2 = i.this.f10959o;
                r6.b.a(str2, "Utterance ID has started: " + utteranceId);
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "speak.onStart";
            }
            iVar.G(str, bool);
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStop(String utteranceId, boolean z9) {
            i iVar;
            Boolean bool;
            String str;
            kotlin.jvm.internal.k.e(utteranceId, "utteranceId");
            String str2 = i.this.f10959o;
            r6.b.a(str2, "Utterance ID has been stopped: " + utteranceId + ". Interrupted: " + z9);
            if (i.this.f10953i) {
                i.this.f10954j = false;
            }
            if (i.this.f10967w) {
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "speak.onPause";
            } else {
                iVar = i.this;
                bool = Boolean.TRUE;
                str = "speak.onCancel";
            }
            iVar.G(str, bool);
        }
    }

    private final void A(k.d dVar) {
        ArrayList arrayList = new ArrayList();
        try {
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            for (TextToSpeech.EngineInfo engineInfo : textToSpeech.getEngines()) {
                arrayList.add(engineInfo.name);
            }
        } catch (Exception e10) {
            String str = this.f10959o;
            r6.b.a(str, "getEngines: " + e10.getMessage());
        }
        dVar.success(arrayList);
    }

    private final void B(k.d dVar) {
        String str;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                TextToSpeech textToSpeech = this.f10958n;
                kotlin.jvm.internal.k.b(textToSpeech);
                for (Locale locale : textToSpeech.getAvailableLanguages()) {
                    arrayList.add(locale.toLanguageTag());
                }
            } else {
                Locale[] availableLocales = Locale.getAvailableLocales();
                kotlin.jvm.internal.k.d(availableLocales, "getAvailableLocales(...)");
                for (Locale locale2 : availableLocales) {
                    String variant = locale2.getVariant();
                    kotlin.jvm.internal.k.d(variant, "getVariant(...)");
                    if ((variant.length() == 0) && I(locale2)) {
                        arrayList.add(locale2.toLanguageTag());
                    }
                }
            }
        } catch (NullPointerException e10) {
            e = e10;
            str = this.f10959o;
            sb = new StringBuilder();
            sb.append("getLanguages: ");
            sb.append(e.getMessage());
            r6.b.a(str, sb.toString());
            dVar.success(arrayList);
        } catch (MissingResourceException e11) {
            e = e11;
            str = this.f10959o;
            sb = new StringBuilder();
            sb.append("getLanguages: ");
            sb.append(e.getMessage());
            r6.b.a(str, sb.toString());
            dVar.success(arrayList);
        }
        dVar.success(arrayList);
    }

    private final int C() {
        return TextToSpeech.getMaxSpeechInputLength();
    }

    private final void D(k.d dVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("min", "0");
        hashMap.put("normal", "0.5");
        hashMap.put("max", "1.5");
        hashMap.put("platform", "android");
        dVar.success(hashMap);
    }

    private final void E(k.d dVar) {
        ArrayList arrayList = new ArrayList();
        try {
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            for (Voice voice : textToSpeech.getVoices()) {
                HashMap hashMap = new HashMap();
                String name = voice.getName();
                kotlin.jvm.internal.k.d(name, "getName(...)");
                hashMap.put("name", name);
                String languageTag = voice.getLocale().toLanguageTag();
                kotlin.jvm.internal.k.d(languageTag, "toLanguageTag(...)");
                hashMap.put("locale", languageTag);
                arrayList.add(hashMap);
            }
            dVar.success(arrayList);
        } catch (NullPointerException e10) {
            String str = this.f10959o;
            r6.b.a(str, "getVoices: " + e10.getMessage());
            dVar.success(null);
        }
    }

    private final void F(f7.c cVar, Context context) {
        this.f10957m = context;
        k kVar = new k(cVar, "flutter_tts");
        this.f10950f = kVar;
        kotlin.jvm.internal.k.b(kVar);
        kVar.e(this);
        this.f10949e = new Handler(Looper.getMainLooper());
        this.f10962r = new Bundle();
        this.f10958n = new TextToSpeech(context, this.D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(final String str, final Object obj) {
        Handler handler = this.f10949e;
        kotlin.jvm.internal.k.b(handler);
        handler.post(new Runnable() { // from class: j6.f
            @Override // java.lang.Runnable
            public final void run() {
                i.H(i.this, str, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(i this$0, String method, Object arguments) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(method, "$method");
        kotlin.jvm.internal.k.e(arguments, "$arguments");
        k kVar = this$0.f10950f;
        if (kVar != null) {
            kotlin.jvm.internal.k.b(kVar);
            kVar.c(method, arguments);
        }
    }

    private final boolean I(Locale locale) {
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        return textToSpeech.isLanguageAvailable(locale) >= 0;
    }

    private final boolean J(String str) {
        kotlin.jvm.internal.k.b(str);
        Locale forLanguageTag = Locale.forLanguageTag(str);
        kotlin.jvm.internal.k.d(forLanguageTag, "forLanguageTag(...)");
        if (I(forLanguageTag)) {
            Voice voice = null;
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            Iterator<Voice> it = textToSpeech.getVoices().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Voice next = it.next();
                if (kotlin.jvm.internal.k.a(next.getLocale(), forLanguageTag) && !next.isNetworkConnectionRequired()) {
                    voice = next;
                    break;
                }
            }
            if (voice != null) {
                Set<String> features = voice.getFeatures();
                kotlin.jvm.internal.k.d(features, "getFeatures(...)");
                return !features.contains("notInstalled");
            }
            return false;
        }
        return false;
    }

    private final boolean K(TextToSpeech textToSpeech) {
        boolean z9;
        Throwable e10;
        if (textToSpeech == null) {
            return false;
        }
        Field[] declaredFields = textToSpeech.getClass().getDeclaredFields();
        kotlin.jvm.internal.k.d(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        boolean z10 = true;
        for (int i10 = 0; i10 < length; i10++) {
            declaredFields[i10].setAccessible(true);
            if (kotlin.jvm.internal.k.a("mServiceConnection", declaredFields[i10].getName()) && kotlin.jvm.internal.k.a("android.speech.tts.TextToSpeech$Connection", declaredFields[i10].getType().getName())) {
                try {
                    if (declaredFields[i10].get(textToSpeech) == null) {
                        try {
                            r6.b.b(this.f10959o, "*******TTS -> mServiceConnection == null*******");
                            z10 = false;
                        } catch (IllegalAccessException | IllegalArgumentException | Exception e11) {
                            e10 = e11;
                            z9 = false;
                            e10.printStackTrace();
                            z10 = z9;
                        }
                    }
                } catch (IllegalAccessException | IllegalArgumentException | Exception e12) {
                    z9 = z10;
                    e10 = e12;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(i this$0, int i10) {
        String str;
        StringBuilder sb;
        kotlin.jvm.internal.k.e(this$0, "this$0");
        synchronized (this$0) {
            this$0.f10969y = Integer.valueOf(i10);
            Iterator<Runnable> it = this$0.f10960p.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this$0.f10960p.clear();
            r rVar = r.f12379a;
        }
        if (i10 == 0) {
            TextToSpeech textToSpeech = this$0.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            textToSpeech.setOnUtteranceProgressListener(this$0.B);
            try {
                TextToSpeech textToSpeech2 = this$0.f10958n;
                kotlin.jvm.internal.k.b(textToSpeech2);
                Locale locale = textToSpeech2.getDefaultVoice().getLocale();
                kotlin.jvm.internal.k.d(locale, "getLocale(...)");
                if (this$0.I(locale)) {
                    TextToSpeech textToSpeech3 = this$0.f10958n;
                    kotlin.jvm.internal.k.b(textToSpeech3);
                    textToSpeech3.setLanguage(locale);
                }
            } catch (IllegalArgumentException e10) {
                e = e10;
                str = this$0.f10959o;
                sb = new StringBuilder();
                sb.append("getDefaultLocale: ");
                sb.append(e.getMessage());
                r6.b.b(str, sb.toString());
                k.d dVar = this$0.f10970z;
                kotlin.jvm.internal.k.b(dVar);
                dVar.success(1);
                this$0.f10970z = null;
            } catch (NullPointerException e11) {
                e = e11;
                str = this$0.f10959o;
                sb = new StringBuilder();
                sb.append("getDefaultLocale: ");
                sb.append(e.getMessage());
                r6.b.b(str, sb.toString());
                k.d dVar2 = this$0.f10970z;
                kotlin.jvm.internal.k.b(dVar2);
                dVar2.success(1);
                this$0.f10970z = null;
            }
            k.d dVar22 = this$0.f10970z;
            kotlin.jvm.internal.k.b(dVar22);
            dVar22.success(1);
        } else {
            k.d dVar3 = this$0.f10970z;
            kotlin.jvm.internal.k.b(dVar3);
            dVar3.error("TtsError", "Failed to initialize TextToSpeech with status: " + i10, null);
        }
        this$0.f10970z = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(i this$0, j call, k.d result) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(call, "$call");
        kotlin.jvm.internal.k.e(result, "$result");
        this$0.onMethodCall(call, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(i this$0, j call, k.d result) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(call, "$call");
        kotlin.jvm.internal.k.e(result, "$result");
        this$0.onMethodCall(call, result);
    }

    private final void O(String str, k.d dVar) {
        this.f10969y = null;
        this.f10970z = dVar;
        this.f10958n = new TextToSpeech(this.f10957m, this.C, str);
    }

    private final void P(String str, k.d dVar) {
        int i10;
        kotlin.jvm.internal.k.b(str);
        Locale forLanguageTag = Locale.forLanguageTag(str);
        kotlin.jvm.internal.k.d(forLanguageTag, "forLanguageTag(...)");
        if (I(forLanguageTag)) {
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            textToSpeech.setLanguage(forLanguageTag);
            i10 = 1;
        } else {
            i10 = 0;
        }
        dVar.success(Integer.valueOf(i10));
    }

    private final void Q(float f10, k.d dVar) {
        int i10;
        if (0.5f <= f10 && f10 <= 2.0f) {
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            textToSpeech.setPitch(f10);
            i10 = 1;
        } else {
            String str = this.f10959o;
            r6.b.a(str, "Invalid pitch " + f10 + " value - Range is from 0.5 to 2.0");
            i10 = 0;
        }
        dVar.success(i10);
    }

    private final void R(float f10) {
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        textToSpeech.setSpeechRate(f10);
    }

    private final void S(HashMap<String, String> hashMap, k.d dVar) {
        int i10;
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        Iterator<Voice> it = textToSpeech.getVoices().iterator();
        while (true) {
            if (!it.hasNext()) {
                String str = this.f10959o;
                r6.b.a(str, "Voice name not found: " + hashMap);
                i10 = 0;
                break;
            }
            Voice next = it.next();
            if (kotlin.jvm.internal.k.a(next.getName(), hashMap.get("name")) && kotlin.jvm.internal.k.a(next.getLocale().toLanguageTag(), hashMap.get("locale"))) {
                TextToSpeech textToSpeech2 = this.f10958n;
                kotlin.jvm.internal.k.b(textToSpeech2);
                textToSpeech2.setVoice(next);
                i10 = 1;
                break;
            }
        }
        dVar.success(Integer.valueOf(i10));
    }

    private final void T(float f10, k.d dVar) {
        int i10;
        if (0.0f <= f10 && f10 <= 1.0f) {
            Bundle bundle = this.f10962r;
            kotlin.jvm.internal.k.b(bundle);
            bundle.putFloat("volume", f10);
            i10 = 1;
        } else {
            String str = this.f10959o;
            r6.b.a(str, "Invalid volume " + f10 + " value - Range is from 0.0 to 1.0");
            i10 = 0;
        }
        dVar.success(i10);
    }

    private final boolean U(String str) {
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.k.d(uuid, "toString(...)");
        this.f10961q.put(uuid, str);
        if (!K(this.f10958n)) {
            this.f10969y = null;
            this.f10958n = new TextToSpeech(this.f10957m, this.C);
        } else if (this.f10963s > 0) {
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            textToSpeech.playSilentUtterance(this.f10963s, 0, "SIL_" + uuid);
            TextToSpeech textToSpeech2 = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech2);
            if (textToSpeech2.speak(str, 1, this.f10962r, uuid) == 0) {
                return true;
            }
        } else {
            TextToSpeech textToSpeech3 = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech3);
            if (textToSpeech3.speak(str, this.f10968x, this.f10962r, uuid) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(i this$0, int i10) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        k.d dVar = this$0.f10951g;
        if (dVar != null) {
            dVar.success(Integer.valueOf(i10));
        }
        this$0.f10951g = null;
    }

    private final void X() {
        if (this.f10955k) {
            this.f10956l = false;
        }
        if (this.f10953i) {
            this.f10954j = false;
        }
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        textToSpeech.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(i this$0, int i10) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        k.d dVar = this$0.f10952h;
        if (dVar != null) {
            dVar.success(Integer.valueOf(i10));
        }
    }

    private final void a0(String str, String str2) {
        String path;
        int synthesizeToFile;
        String str3;
        StringBuilder sb;
        String str4;
        ParcelFileDescriptor parcelFileDescriptor;
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.k.d(uuid, "toString(...)");
        Bundle bundle = this.f10962r;
        kotlin.jvm.internal.k.b(bundle);
        bundle.putString("utteranceId", "STF_" + uuid);
        if (Build.VERSION.SDK_INT >= 30) {
            Context context = this.f10957m;
            ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str2);
            contentValues.put("mime_type", "audio/wav");
            contentValues.put("relative_path", Environment.DIRECTORY_MUSIC);
            Uri insert = contentResolver != null ? contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues) : null;
            if (contentResolver != null) {
                kotlin.jvm.internal.k.b(insert);
                parcelFileDescriptor = contentResolver.openFileDescriptor(insert, "rw");
            } else {
                parcelFileDescriptor = null;
            }
            this.A = parcelFileDescriptor;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(insert != null ? insert.getPath() : null);
            sb2.append(File.separatorChar);
            sb2.append(str2);
            path = sb2.toString();
            TextToSpeech textToSpeech = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            Bundle bundle2 = this.f10962r;
            kotlin.jvm.internal.k.b(bundle2);
            ParcelFileDescriptor parcelFileDescriptor2 = this.A;
            kotlin.jvm.internal.k.b(parcelFileDescriptor2);
            synthesizeToFile = textToSpeech.synthesizeToFile(str, bundle2, parcelFileDescriptor2, "STF_" + uuid);
        } else {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), str2);
            path = file.getPath();
            kotlin.jvm.internal.k.d(path, "getPath(...)");
            TextToSpeech textToSpeech2 = this.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech2);
            Bundle bundle3 = this.f10962r;
            kotlin.jvm.internal.k.b(bundle3);
            synthesizeToFile = textToSpeech2.synthesizeToFile(str, bundle3, file, "STF_" + uuid);
        }
        if (synthesizeToFile == 0) {
            str3 = this.f10959o;
            sb = new StringBuilder();
            str4 = "Successfully created file : ";
        } else {
            str3 = this.f10959o;
            sb = new StringBuilder();
            str4 = "Failed creating file : ";
        }
        sb.append(str4);
        sb.append(path);
        r6.b.a(str3, sb.toString());
    }

    private final Map<String, Boolean> u(List<String> list) {
        HashMap hashMap = new HashMap();
        for (String str : list) {
            hashMap.put(str, Boolean.valueOf(J(str)));
        }
        return hashMap;
    }

    private final void v(k.d dVar) {
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        TextToSpeech textToSpeech2 = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech2);
        textToSpeech.setVoice(textToSpeech2.getDefaultVoice());
        dVar.success(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(boolean z9) {
        ParcelFileDescriptor parcelFileDescriptor = this.A;
        if (parcelFileDescriptor != null) {
            kotlin.jvm.internal.k.b(parcelFileDescriptor);
            if (z9) {
                parcelFileDescriptor.closeWithError("Error synthesizing TTS to file");
            } else {
                parcelFileDescriptor.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(i this$0, int i10) {
        String str;
        StringBuilder sb;
        kotlin.jvm.internal.k.e(this$0, "this$0");
        synchronized (this$0) {
            this$0.f10969y = Integer.valueOf(i10);
            Iterator<Runnable> it = this$0.f10960p.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this$0.f10960p.clear();
            r rVar = r.f12379a;
        }
        if (i10 == 0) {
            TextToSpeech textToSpeech = this$0.f10958n;
            kotlin.jvm.internal.k.b(textToSpeech);
            textToSpeech.setOnUtteranceProgressListener(this$0.B);
            try {
                TextToSpeech textToSpeech2 = this$0.f10958n;
                kotlin.jvm.internal.k.b(textToSpeech2);
                Locale locale = textToSpeech2.getDefaultVoice().getLocale();
                kotlin.jvm.internal.k.d(locale, "getLocale(...)");
                if (this$0.I(locale)) {
                    TextToSpeech textToSpeech3 = this$0.f10958n;
                    kotlin.jvm.internal.k.b(textToSpeech3);
                    textToSpeech3.setLanguage(locale);
                    return;
                }
                return;
            } catch (IllegalArgumentException e10) {
                e = e10;
                str = this$0.f10959o;
                sb = new StringBuilder();
                sb.append("getDefaultLocale: ");
                sb.append(e.getMessage());
                r6.b.b(str, sb.toString());
            } catch (NullPointerException e11) {
                e = e11;
                str = this$0.f10959o;
                sb = new StringBuilder();
                sb.append("getDefaultLocale: ");
                sb.append(e.getMessage());
                r6.b.b(str, sb.toString());
            }
        }
        str = this$0.f10959o;
        sb = new StringBuilder();
        sb.append("Failed to initialize TextToSpeech with status: ");
        sb.append(i10);
        r6.b.b(str, sb.toString());
    }

    private final void y(k.d dVar) {
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        dVar.success(textToSpeech.getDefaultEngine());
    }

    private final void z(k.d dVar) {
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        Voice defaultVoice = textToSpeech.getDefaultVoice();
        HashMap hashMap = new HashMap();
        if (defaultVoice != null) {
            String name = defaultVoice.getName();
            kotlin.jvm.internal.k.d(name, "getName(...)");
            hashMap.put("name", name);
            String languageTag = defaultVoice.getLocale().toLanguageTag();
            kotlin.jvm.internal.k.d(languageTag, "toLanguageTag(...)");
            hashMap.put("locale", languageTag);
        }
        dVar.success(hashMap);
    }

    public final void V(final int i10) {
        this.f10954j = false;
        Handler handler = this.f10949e;
        kotlin.jvm.internal.k.b(handler);
        handler.post(new Runnable() { // from class: j6.d
            @Override // java.lang.Runnable
            public final void run() {
                i.W(i.this, i10);
            }
        });
    }

    public final void Y(final int i10) {
        this.f10956l = false;
        Handler handler = this.f10949e;
        kotlin.jvm.internal.k.b(handler);
        handler.post(new Runnable() { // from class: j6.e
            @Override // java.lang.Runnable
            public final void run() {
                i.Z(i.this, i10);
            }
        });
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        f7.c b10 = binding.b();
        kotlin.jvm.internal.k.d(b10, "getBinaryMessenger(...)");
        Context a10 = binding.a();
        kotlin.jvm.internal.k.d(a10, "getApplicationContext(...)");
        F(b10, a10);
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        X();
        TextToSpeech textToSpeech = this.f10958n;
        kotlin.jvm.internal.k.b(textToSpeech);
        textToSpeech.shutdown();
        this.f10957m = null;
        k kVar = this.f10950f;
        kotlin.jvm.internal.k.b(kVar);
        kVar.e(null);
        this.f10950f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b6, code lost:
        if (r0.equals("setSharedInstance") == false) goto L154;
     */
    @Override // f7.k.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(final j call, final k.d result) {
        int u9;
        k.d dVar;
        boolean I;
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        synchronized (this) {
            if (this.f10969y == null) {
                this.f10960p.add(new Runnable() { // from class: j6.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.M(i.this, call, result);
                    }
                });
                return;
            }
            r rVar = r.f12379a;
            String str = call.f8863a;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1360770792:
                        if (str.equals("awaitSpeakCompletion")) {
                            this.f10953i = Boolean.parseBoolean(call.f8864b.toString());
                            u9 = 1;
                            result.success(u9);
                            return;
                        }
                        break;
                    case -1228785901:
                        if (str.equals("areLanguagesInstalled")) {
                            List<String> list = (List) call.b();
                            kotlin.jvm.internal.k.b(list);
                            u9 = u(list);
                            result.success(u9);
                            return;
                        }
                        break;
                    case -1153981156:
                        break;
                    case -741268763:
                        if (str.equals("clearVoice")) {
                            v(result);
                            return;
                        }
                        break;
                    case -707999742:
                        if (str.equals("awaitSynthCompletion")) {
                            this.f10955k = Boolean.parseBoolean(call.f8864b.toString());
                            u9 = 1;
                            result.success(u9);
                            return;
                        }
                        break;
                    case -566982085:
                        if (str.equals("getEngines")) {
                            A(result);
                            return;
                        }
                        break;
                    case -550697939:
                        if (str.equals("getDefaultEngine")) {
                            y(result);
                            return;
                        }
                        break;
                    case -200275950:
                        if (str.equals("setQueueMode")) {
                            this.f10968x = Integer.parseInt(call.f8864b.toString());
                            u9 = 1;
                            result.success(u9);
                            return;
                        }
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            this.f10967w = false;
                            this.f10966v = null;
                            X();
                            this.f10964t = 0;
                            result.success(1);
                            dVar = this.f10951g;
                            if (dVar == null) {
                                return;
                            }
                            kotlin.jvm.internal.k.b(dVar);
                            dVar.success(0);
                            this.f10951g = null;
                            return;
                        }
                        break;
                    case 106440182:
                        if (str.equals("pause")) {
                            this.f10967w = true;
                            String str2 = this.f10966v;
                            if (str2 != null) {
                                kotlin.jvm.internal.k.b(str2);
                                String substring = str2.substring(this.f10964t);
                                kotlin.jvm.internal.k.d(substring, "this as java.lang.String).substring(startIndex)");
                                this.f10966v = substring;
                            }
                            X();
                            result.success(1);
                            dVar = this.f10951g;
                            if (dVar == null) {
                                return;
                            }
                            kotlin.jvm.internal.k.b(dVar);
                            dVar.success(0);
                            this.f10951g = null;
                            return;
                        }
                        break;
                    case 109641682:
                        if (str.equals("speak")) {
                            String obj = call.f8864b.toString();
                            if (this.f10966v == null) {
                                this.f10966v = obj;
                                kotlin.jvm.internal.k.b(obj);
                                this.f10965u = obj;
                            }
                            if (this.f10967w) {
                                if (kotlin.jvm.internal.k.a(this.f10965u, obj)) {
                                    obj = this.f10966v;
                                    kotlin.jvm.internal.k.b(obj);
                                } else {
                                    this.f10966v = obj;
                                    kotlin.jvm.internal.k.b(obj);
                                    this.f10965u = obj;
                                    this.f10964t = 0;
                                }
                            }
                            if (!this.f10954j || this.f10968x != 0) {
                                if (!U(obj)) {
                                    synchronized (this) {
                                        this.f10960p.add(new Runnable() { // from class: j6.h
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                i.N(i.this, call, result);
                                            }
                                        });
                                    }
                                    return;
                                }
                                if (this.f10953i && this.f10968x == 0) {
                                    this.f10954j = true;
                                    this.f10951g = result;
                                    return;
                                }
                                u9 = 1;
                                result.success(u9);
                                return;
                            }
                            result.success(0);
                            return;
                        }
                        break;
                    case 182735172:
                        if (str.equals("setEngine")) {
                            O(call.f8864b.toString(), result);
                            return;
                        }
                        break;
                    case 277104199:
                        if (str.equals("isLanguageAvailable")) {
                            Locale forLanguageTag = Locale.forLanguageTag(call.f8864b.toString());
                            kotlin.jvm.internal.k.d(forLanguageTag, "forLanguageTag(...)");
                            I = I(forLanguageTag);
                            u9 = Boolean.valueOf(I);
                            result.success(u9);
                            return;
                        }
                        break;
                    case 375730650:
                        if (str.equals("setLanguage")) {
                            P(call.f8864b.toString(), result);
                            return;
                        }
                        break;
                    case 670514716:
                        if (str.equals("setVolume")) {
                            T(Float.parseFloat(call.f8864b.toString()), result);
                            return;
                        }
                        break;
                    case 771325407:
                        if (str.equals("setSilence")) {
                            this.f10963s = Integer.parseInt(call.f8864b.toString());
                            return;
                        }
                        break;
                    case 885024887:
                        if (str.equals("getVoices")) {
                            E(result);
                            return;
                        }
                        break;
                    case 967798247:
                        if (str.equals("getDefaultVoice")) {
                            z(result);
                            return;
                        }
                        break;
                    case 971982233:
                        if (str.equals("getSpeechRateValidRange")) {
                            D(result);
                            return;
                        }
                        break;
                    case 1040052984:
                        if (str.equals("isLanguageInstalled")) {
                            I = J(call.f8864b.toString());
                            u9 = Boolean.valueOf(I);
                            result.success(u9);
                            return;
                        }
                        break;
                    case 1087344356:
                        if (str.equals("setSpeechRate")) {
                            R(Float.parseFloat(call.f8864b.toString()) * 2.0f);
                            u9 = 1;
                            result.success(u9);
                            return;
                        }
                        break;
                    case 1326839649:
                        if (str.equals("synthesizeToFile")) {
                            String str3 = (String) call.a("text");
                            if (!this.f10956l) {
                                String str4 = (String) call.a("fileName");
                                kotlin.jvm.internal.k.b(str3);
                                kotlin.jvm.internal.k.b(str4);
                                a0(str3, str4);
                                if (this.f10955k) {
                                    this.f10956l = true;
                                    this.f10952h = result;
                                    return;
                                }
                                u9 = 1;
                                result.success(u9);
                                return;
                            }
                            result.success(0);
                            return;
                        }
                        break;
                    case 1401390078:
                        if (str.equals("setPitch")) {
                            Q(Float.parseFloat(call.f8864b.toString()), result);
                            return;
                        }
                        break;
                    case 1407099376:
                        if (str.equals("setVoice")) {
                            HashMap<String, String> hashMap = (HashMap) call.b();
                            kotlin.jvm.internal.k.b(hashMap);
                            S(hashMap, result);
                            return;
                        }
                        break;
                    case 1508723045:
                        if (str.equals("getLanguages")) {
                            B(result);
                            return;
                        }
                        break;
                    case 1742137472:
                        if (str.equals("getMaxSpeechInputLength")) {
                            u9 = Integer.valueOf(C());
                            result.success(u9);
                            return;
                        }
                        break;
                }
            }
            result.notImplemented();
        }
    }
}
