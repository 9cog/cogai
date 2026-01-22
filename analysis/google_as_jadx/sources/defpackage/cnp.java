package defpackage;

import android.os.Bundle;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cnp  reason: default package */
/* loaded from: classes.dex */
public final class cnp extends ckp {
    final /* synthetic */ cnq a;

    public cnp(cnq cnqVar) {
        this.a = cnqVar;
    }

    @Override // defpackage.ckq
    public final void e(String str) {
        Collection.EL.stream(this.a.g).forEach(new cnb(Locale.forLanguageTag(str), 3));
    }

    @Override // defpackage.ckq
    public final void g(final String str) {
        Runnable runnable = new Runnable() { // from class: cno
            @Override // java.lang.Runnable
            public final void run() {
                Optional map = Optional.ofNullable(str).map(new cmz(3));
                ((lpe) ((lpe) cnq.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$RemoteListener", "onLanguageActivityResult", 1156, "RemoteLanguageManagerImpl.java")).v("onLanguageActivityResult(): resultLocale: %s", map);
                cnp cnpVar = cnp.this;
                cnpVar.a.t.ifPresent(new cnb(map, 4));
                cnpVar.a.t = Optional.empty();
            }
        };
        cnq cnqVar = this.a;
        cnqVar.v.g(cnqVar.f.a(runnable), cnq.a);
    }

    @Override // defpackage.ckq
    public final void h(Bundle bundle) {
        Locale locale;
        cll cllVar;
        lph lphVar = cnq.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            Locale forLanguageTag = Locale.forLanguageTag(str);
            try {
                int i = bundle.getInt(str);
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            cllVar = cll.STATE_NOT_AVAILABLE;
                        } else {
                            cllVar = cll.DOWNLOADED;
                        }
                    } else {
                        cllVar = cll.DOWNLOADING;
                    }
                } else {
                    cllVar = cll.AVAILABLE_FOR_DOWNLOAD;
                }
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "languageStateValueToEnum", 730, "RemoteLanguageManagerImpl.java")).v("languageStateValueToEnum(): error while converting '%s' to language state.", bundle.getString(str));
                cllVar = cll.STATE_NOT_AVAILABLE;
            }
            if (cllVar != cll.STATE_NOT_AVAILABLE) {
                linkedHashMap.put(forLanguageTag, cllVar);
            }
        }
        lgy h = lgy.h(linkedHashMap);
        lgy lgyVar = (lgy) this.a.h.getAndSet(h);
        if (this.a.c.S()) {
            if (this.a.q()) {
                locale = (Locale) this.a.m.get();
            } else {
                locale = (Locale) ((Optional) this.a.k.get()).orElse(Locale.ROOT);
            }
            if (lgyVar.get(locale) == cll.DOWNLOADED && h.get(locale) == cll.AVAILABLE_FOR_DOWNLOAD) {
                if (((lgy) this.a.h.get()).get(this.a.n.get()) == cll.DOWNLOADED) {
                    cnq cnqVar = this.a;
                    cnqVar.o((Locale) cnqVar.n.get());
                } else {
                    this.a.o(Locale.US);
                }
            }
        }
        Optional optional = (Optional) this.a.k.get();
        if (!this.a.q() && !this.a.q() && optional.isPresent() && h.get(optional.get()) == cll.DOWNLOADING && optional.isPresent() && this.a.v((Locale) optional.get(), dzi.NO_SWITCH_DOWNLOADING)) {
            this.a.n(optional, dzi.NO_SWITCH_DOWNLOADING);
        }
        cnq cnqVar2 = this.a;
        Collection.EL.forEach(cnqVar2.g, new cnb(h, 5));
    }

    @Override // defpackage.ckq
    public final void i(String str) {
        AtomicReference atomicReference = this.a.n;
        final Locale forLanguageTag = Locale.forLanguageTag(str);
        atomicReference.set(forLanguageTag);
        cnq cnqVar = this.a;
        final boolean z = cnqVar.o.get();
        Collection.EL.stream(cnqVar.g).forEach(new Consumer() { // from class: cnm
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                clw clwVar = (clw) obj;
                clwVar.d(forLanguageTag);
                if (z) {
                    clwVar.f();
                } else {
                    clwVar.g();
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.ckq
    public final void j(final boolean z) {
        this.a.p.set(z);
        Collection.EL.forEach(this.a.g, new Consumer() { // from class: cnn
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((clw) obj).c(z);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.ckq
    public final void k() {
        this.a.o.set(true);
        Collection.EL.forEach(this.a.g, new cnd(5));
    }

    @Override // defpackage.ckq
    public final void l() {
        this.a.o.set(false);
        Collection.EL.forEach(this.a.g, new cnd(7));
    }

    @Override // defpackage.ckq
    public final void m(Bundle bundle) {
        lph lphVar = cnq.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            linkedHashMap.put(Locale.forLanguageTag(str), Integer.valueOf(bundle.getInt(str)));
        }
        lgy h = lgy.h(linkedHashMap);
        this.a.i.set(h);
        cnq cnqVar = this.a;
        lnq it = h.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int intValue = ((Integer) entry.getValue()).intValue();
            if (intValue == 2 || intValue == 1) {
                Locale locale = (Locale) entry.getKey();
                cnqVar.d.S(locale);
                cnqVar.d.Q(locale);
                cnqVar.d.R(locale);
            }
        }
        Collection.EL.stream(this.a.g).forEach(new cnd(6));
    }

    @Override // defpackage.ckq
    public final void f(boolean z) {
    }
}
