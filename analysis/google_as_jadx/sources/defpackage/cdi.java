package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.LocaleList;
import android.view.accessibility.CaptioningManager;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: cdi  reason: default package */
/* loaded from: classes.dex */
public final class cdi implements ccv {
    public static final lph a = flc.a;
    public final CaptioningManager b;
    public final PackageManager c;
    public final cji d;
    public final mar e;
    public final efw f;
    public efv j;
    private final Context m;
    private final AudioManager n;
    private final cpd o;
    private final crk p;
    private final cly q;
    private AudioManager.AudioPlaybackCallback r;
    final AtomicBoolean g = new AtomicBoolean(false);
    final AtomicBoolean h = new AtomicBoolean(false);
    final AtomicBoolean i = new AtomicBoolean(false);
    Optional k = Optional.empty();
    final Set l = hie.u();

    public cdi(Context context, cji cjiVar, cpd cpdVar, CaptioningManager captioningManager, AudioManager audioManager, crk crkVar, cly clyVar, mar marVar, efw efwVar) {
        this.m = context;
        this.b = captioningManager;
        this.n = audioManager;
        this.d = cjiVar;
        this.o = cpdVar;
        this.p = crkVar;
        this.q = clyVar;
        this.e = marVar;
        this.f = efwVar;
        this.c = context.getPackageManager();
    }

    @Override // defpackage.ccv
    public final void a(ccu ccuVar) {
        this.l.add(ccuVar);
    }

    @Override // defpackage.ccv
    public final void b() {
        if (this.o.s() && !this.g.getAndSet(true)) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "registerCaptionsPreferencesChangedListener", 109, "ActivationManagerImpl.java")).s("registerCaptionsPreferencesChangedListener()");
            this.b.addCaptioningChangeListener(new cde(this));
        } else {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "registerCaptionsPreferencesChangedListener", 158, "ActivationManagerImpl.java")).s("registerCaptionsPreferencesChangedListener() already registered");
        }
        g();
        f();
    }

    public final cct c() {
        if (this.b.isEnabled()) {
            return cct.CAPTION_PREFERENCES_ENABLED;
        }
        return cct.NONE;
    }

    public final man d() {
        maf q = maf.q(this.q.a());
        final crk crkVar = this.p;
        Objects.requireNonNull(crkVar);
        return lys.h(q, new lzc() { // from class: cdb
            @Override // defpackage.lzc
            public final man a(Object obj) {
                return crk.this.a((Set) obj);
            }
        }, lzj.a);
    }

    public final Optional e() {
        Object obj;
        LocaleList locales = this.m.getResources().getConfiguration().getLocales();
        lph lphVar = clu.a;
        Optional empty = Optional.empty();
        Set v = this.d.v();
        int size = locales.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Locale locale = locales.get(i);
            Locale locale2 = (Locale) clu.o.getOrDefault(locale, locale);
            ((lpe) clu.a.l().j("com/google/android/apps/miphone/aiai/captions/language/LanguageUtils", "findSupportedLocaleFromSystemLocales", 294, "LanguageUtils.java")).G("findSupportedLocaleFromSystemLocales(): systemLocale:%s, substitutionLocale %s", locale, locale2);
            if (Collection.EL.stream(v).anyMatch(new clr(locale2, 0))) {
                empty = Optional.of(locale2);
                break;
            }
            i++;
        }
        lpe lpeVar = (lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "getOverlappingLocale", 289, "ActivationManagerImpl.java");
        if (empty.isPresent()) {
            obj = empty.get();
        } else {
            obj = "null";
        }
        lpeVar.v("getOverlappingLocale(), locale: %s", obj);
        return empty;
    }

    public final void f() {
        if (this.o.s() && !this.b.isSystemAudioCaptioningEnabled() && i() && c() != cct.NONE && !this.i.getAndSet(true)) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "registerAudioPlaybackListenerIfNeeded", 230, "ActivationManagerImpl.java")).s("registerAudioPlaybackListenerIfNeeded()");
            cdh cdhVar = new cdh(this);
            this.r = cdhVar;
            this.n.registerAudioPlaybackCallback(cdhVar, null);
        }
    }

    public final void g() {
        if (this.o.s() && !this.b.isSystemAudioCaptioningEnabled() && !this.h.getAndSet(true)) {
            ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "registerLocaleChangeListenerIfNeeded", 185, "ActivationManagerImpl.java")).s("registerLocaleChangeListenerIfNeeded()");
            cdf cdfVar = new cdf(this);
            this.j = cdfVar;
            this.f.c(cdfVar);
        }
    }

    public final void h() {
        if ((this.b.isSystemAudioCaptioningEnabled() || !i() || c() == cct.NONE) && this.i.getAndSet(false)) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "unregisterAudioPlaybackListenerIfNeeded", 241, "ActivationManagerImpl.java")).s("unregisterAudioPlaybackListenerIfNeeded()");
            this.k.ifPresent(new ccz(2));
            this.n.unregisterAudioPlaybackCallback(this.r);
        }
    }

    public final boolean i() {
        return e().isPresent();
    }
}
