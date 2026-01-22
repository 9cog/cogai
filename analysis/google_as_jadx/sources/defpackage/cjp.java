package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.LocaleList;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.Base64;
import android.view.accessibility.CaptioningManager;
import j$.util.Optional;
import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cjp  reason: default package */
/* loaded from: classes.dex */
public final class cjp implements cji {
    public static final lph a = flc.a;
    public final cjr b;
    private final Context h;
    private final ebv i;
    private final Optional j;
    private final Optional l;
    public final AtomicReference c = new AtomicReference(null);
    public final AtomicReference d = new AtomicReference(null);
    public final AtomicReference e = new AtomicReference(null);
    public final AtomicReference f = new AtomicReference(null);
    private final AtomicReference k = new AtomicReference(null);
    public final Set g = hie.u();

    public cjp(Context context, cjr cjrVar, Optional optional, Optional optional2, ebv ebvVar) {
        this.h = context;
        this.b = cjrVar;
        this.j = optional;
        this.l = optional2;
        this.i = ebvVar;
        cjrVar.g(new cjo(this));
    }

    private final boolean an(boolean z) {
        if (!((cjk) this.b.f()).ao) {
            return false;
        }
        if (z || this.k.get() == null) {
            this.k.set(Boolean.valueOf(B()));
        }
        return a.m(this.k.get(), Boolean.TRUE);
    }

    @Override // defpackage.cji
    public final void A(cjh cjhVar) {
        this.g.add(cjhVar);
    }

    @Override // defpackage.cji
    public final boolean B() {
        LocaleList locales = this.h.getResources().getConfiguration().getLocales();
        String str = ((cjk) this.b.f()).at;
        lph lphVar = cju.a;
        if (str.equals("All")) {
            ((lpe) ((lpe) cju.a.e()).j("com/google/android/apps/miphone/aiai/captions/config/util/CaptionsConfigUtil", "isSupportedLanguagesAvailableForEc", 93, "CaptionsConfigUtil.java")).s("isSupportedLanguagesAvailableForEc(): All languages are supported for EC");
            return true;
        }
        lhz a2 = cju.a(str);
        for (int i = 0; i < locales.size(); i++) {
            Locale locale = locales.get(i);
            Locale build = new Locale.Builder().setLanguage(locale.getLanguage()).setScript(locale.getScript()).setRegion(locale.getCountry()).build();
            if (a2.contains(build.toLanguageTag())) {
                ((lpe) ((lpe) cju.a.e()).j("com/google/android/apps/miphone/aiai/captions/config/util/CaptionsConfigUtil", "isSupportedLanguagesAvailableForEc", 103, "CaptionsConfigUtil.java")).v("isSupportedLanguagesAvailableForEc(): locale: %s is supported for EC", build.toLanguageTag());
                return true;
            } else if (a2.contains(build.getLanguage())) {
                ((lpe) ((lpe) cju.a.e()).j("com/google/android/apps/miphone/aiai/captions/config/util/CaptionsConfigUtil", "isSupportedLanguagesAvailableForEc", 108, "CaptionsConfigUtil.java")).v("isSupportedLanguagesAvailableForEc(): language: %s is supported for EC", build.getLanguage());
                return true;
            }
        }
        ((lpe) ((lpe) cju.a.e()).j("com/google/android/apps/miphone/aiai/captions/config/util/CaptionsConfigUtil", "isSupportedLanguagesAvailableForEc", 114, "CaptionsConfigUtil.java")).s("isSupportedLanguagesAvailableForEc(): No language is supported for EC");
        return false;
    }

    @Override // defpackage.cji
    public final boolean C() {
        return ((cjk) this.b.f()).ai;
    }

    @Override // defpackage.cji
    public final boolean D() {
        return ((cjk) this.b.f()).f;
    }

    @Override // defpackage.cji
    public final boolean E() {
        return ((cjk) this.b.f()).p;
    }

    @Override // defpackage.cji
    public final boolean F() {
        return ((cjk) this.b.f()).au;
    }

    @Override // defpackage.cji
    public final boolean G() {
        return ((cjk) this.b.f()).af;
    }

    @Override // defpackage.cji
    public final boolean H() {
        return ((cjk) this.b.f()).ae;
    }

    @Override // defpackage.cji
    public final boolean I() {
        return ((cjk) this.b.f()).d;
    }

    @Override // defpackage.cji
    public final boolean J() {
        boolean isCallCaptioningEnabled = ((CaptioningManager) this.h.getSystemService(CaptioningManager.class)).isCallCaptioningEnabled();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/config/impl/CaptionsConfigImpl", "shouldEnableCaptionsForCalls", 143, "CaptionsConfigImpl.java")).v("shouldEnableCaptionsForCalls: isCallCaptioningEnabled is %b", Boolean.valueOf(isCallCaptioningEnabled));
        if (isCallCaptioningEnabled) {
            return true;
        }
        return ((cjk) this.b.f()).e;
    }

    @Override // defpackage.cji
    public final boolean K() {
        return ((cjk) this.b.f()).A;
    }

    @Override // defpackage.cji
    public final boolean L() {
        return ((cjk) this.b.f()).o;
    }

    @Override // defpackage.cji
    public final boolean M() {
        return ((cjk) this.b.f()).ah;
    }

    @Override // defpackage.cji
    public final boolean N() {
        return ((cjk) this.b.f()).y;
    }

    @Override // defpackage.cji
    public final boolean O() {
        return an(false);
    }

    @Override // defpackage.cji
    public final boolean P() {
        return ((cjk) this.b.f()).ao;
    }

    @Override // defpackage.cji
    public final boolean Q() {
        return an(true);
    }

    @Override // defpackage.cji
    public final boolean R() {
        return ((cjk) this.b.f()).q;
    }

    @Override // defpackage.cji
    public final boolean S() {
        return ((cjk) this.b.f()).s;
    }

    @Override // defpackage.cji
    public final boolean T() {
        if (!((cjk) this.b.f()).w) {
            am();
            return false;
        }
        return true;
    }

    @Override // defpackage.cji
    public final /* synthetic */ boolean U() {
        if (T()) {
            am();
            return true;
        }
        return false;
    }

    @Override // defpackage.cji
    public final boolean V() {
        return ((cjk) this.b.f()).aj;
    }

    @Override // defpackage.cji
    public final boolean W() {
        return ((cjk) this.b.f()).z;
    }

    @Override // defpackage.cji
    public final boolean X() {
        return ((cjk) this.b.f()).l;
    }

    @Override // defpackage.cji
    public final boolean Y() {
        return ((cjk) this.b.f()).t;
    }

    @Override // defpackage.cji
    public final boolean Z() {
        return ((cjk) this.b.f()).u;
    }

    @Override // defpackage.cji
    public final float a() {
        return ((cjk) this.b.f()).ar;
    }

    @Override // defpackage.cji
    public final boolean aa() {
        return ((cjk) this.b.f()).i;
    }

    @Override // defpackage.cji
    public final boolean ab() {
        return ((cjk) this.b.f()).ak;
    }

    @Override // defpackage.cji
    public final boolean ac() {
        if (!((cjk) this.b.f()).g) {
            return false;
        }
        return true;
    }

    @Override // defpackage.cji
    public final boolean ad() {
        return ((cjk) this.b.f()).r;
    }

    @Override // defpackage.cji
    public final boolean ae() {
        if (!((cjk) this.b.f()).C) {
            return false;
        }
        return true;
    }

    @Override // defpackage.cji
    public final boolean af() {
        return ((cjk) this.b.f()).k;
    }

    @Override // defpackage.cji
    public final boolean ag() {
        return ((cjk) this.b.f()).j;
    }

    @Override // defpackage.cji
    public final boolean ah() {
        return ((cjk) this.b.f()).aw;
    }

    @Override // defpackage.cji
    public final boolean ai() {
        return ((cjk) this.b.f()).av;
    }

    @Override // defpackage.cji
    public final boolean aj() {
        Boolean bool = (Boolean) this.c.get();
        if (bool == null) {
            boolean z = ((cjk) this.b.f()).ad;
            Context context = this.h;
            lob lobVar = jry.a;
            if (SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) {
                try {
                    ((lnz) ((lnz) jry.a.c()).j("com/google/android/libraries/speech/transcription/TranscriptionUtils", "isOnDeviceModelManagerAvailable", 254, "TranscriptionUtils.java")).u("AiAi version: %d", context.getPackageManager().getPackageInfo("com.google.android.as", 0).getLongVersionCode());
                } catch (PackageManager.NameNotFoundException e) {
                    ((lnz) ((lnz) ((lnz) jry.a.g()).i(e)).j("com/google/android/libraries/speech/transcription/TranscriptionUtils", "isOnDeviceModelManagerAvailable", 257, "TranscriptionUtils.java")).s("Error fetching AiAi version code");
                }
            }
            bool = false;
            a.r(this.c, bool);
            bool.getClass();
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/config/impl/CaptionsConfigImpl", "useAiAiForSpeechRecognition", 353, "CaptionsConfigImpl.java")).v("Live Caption will use %s for model mgt and audio transcription.", "SP");
        }
        return bool.booleanValue();
    }

    @Override // defpackage.cji
    public final void ak() {
        ((cjk) this.b.f()).b();
    }

    @Override // defpackage.cji
    public final void al() {
        this.l.isPresent();
    }

    @Override // defpackage.cji
    public final void am() {
        this.j.isPresent();
    }

    @Override // defpackage.cji
    public final float b() {
        return ((cjk) this.b.f()).O;
    }

    @Override // defpackage.cji
    public final int c() {
        return ((cjk) this.b.f()).M;
    }

    @Override // defpackage.cji
    public final int d() {
        return ((cjk) this.b.f()).S;
    }

    @Override // defpackage.cji
    public final int e() {
        return ((cjk) this.b.f()).ax;
    }

    @Override // defpackage.cji
    public final int f() {
        return ((Integer) this.l.map(new Function() { // from class: cjl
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
                    return (fks) ((hdy) obj).f();
                }
                return Integer.valueOf(((fks) obj).a());
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).map(new Function() { // from class: cjl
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
                    return (fks) ((hdy) obj).f();
                }
                return Integer.valueOf(((fks) obj).a());
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(-1)).intValue();
    }

    @Override // defpackage.cji
    public final int g() {
        return ((cjk) this.b.f()).W;
    }

    @Override // defpackage.cji
    public final int h() {
        return ((cjk) this.b.f()).V;
    }

    @Override // defpackage.cji
    public final int i() {
        int ordinal = this.i.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                if (ordinal == 4 && ((cjk) this.b.f()).I) {
                    return ((cjk) this.b.f()).H;
                }
                return ((cjk) this.b.f()).E;
            }
            return ((cjk) this.b.f()).G;
        }
        return ((cjk) this.b.f()).F;
    }

    @Override // defpackage.cji
    public final int j() {
        return ((cjk) this.b.f()).ag;
    }

    @Override // defpackage.cji
    public final int k() {
        return ((cjk) this.b.f()).P;
    }

    @Override // defpackage.cji
    public final int l() {
        return ((cjk) this.b.f()).K;
    }

    @Override // defpackage.cji
    public final int m() {
        return ((cjk) this.b.f()).L;
    }

    @Override // defpackage.cji
    public final lgy n() {
        String str = ((cjk) this.b.f()).as;
        lph lphVar = cju.a;
        lgu lguVar = new lgu();
        for (String str2 : TextUtils.split(str, ";")) {
            String[] split = TextUtils.split(str2, "\\|");
            if (split.length == 2) {
                try {
                    lguVar.h(Integer.valueOf(Integer.parseInt(split[0])), Float.valueOf(Float.parseFloat(split[1])));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(e);
                }
            }
        }
        return lguVar.b();
    }

    @Override // defpackage.cji
    public final lhz o() {
        return ((cjk) this.b.f()).B;
    }

    @Override // defpackage.cji
    public final lhz p() {
        return ((cjk) this.b.f()).ay;
    }

    @Override // defpackage.cji
    public final String q() {
        return ((cjk) this.b.f()).N;
    }

    @Override // defpackage.cji
    public final String r() {
        String str = ((cjk) this.b.f()).am;
        lph lphVar = cju.a;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] decode = Base64.decode(str, 2);
            int length = decode.length - 1;
            byte b = decode[length];
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (decode[i] ^ b);
            }
            return new String(bArr);
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    @Override // defpackage.cji
    public final String s() {
        return ((cjk) this.b.f()).al;
    }

    @Override // defpackage.cji
    public final /* bridge */ /* synthetic */ Set t() {
        lhz lhzVar = (lhz) DesugarAtomicReference.updateAndGet(this.f, new cjn(this, 0));
        hgz.at(lhzVar);
        return lhzVar;
    }

    @Override // defpackage.cji
    public final Set u() {
        return ((cjk) this.b.f()).ab;
    }

    @Override // defpackage.cji
    public final /* bridge */ /* synthetic */ Set v() {
        lhz lhzVar = (lhz) DesugarAtomicReference.updateAndGet(this.e, new cjn(this, 2));
        hgz.at(lhzVar);
        return lhzVar;
    }

    @Override // defpackage.cji
    public final /* bridge */ /* synthetic */ Set w() {
        lhz lhzVar = (lhz) DesugarAtomicReference.updateAndGet(this.d, new cjn(this, 1));
        hgz.at(lhzVar);
        return lhzVar;
    }

    @Override // defpackage.cji
    public final /* synthetic */ Set x() {
        return new HashSet(((cjk) this.b.f()).Q);
    }

    @Override // defpackage.cji
    public final /* synthetic */ Set y() {
        return new HashSet(((cjk) this.b.f()).R);
    }

    @Override // defpackage.cji
    public final Set z() {
        return ((cjk) this.b.f()).h;
    }
}
