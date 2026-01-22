package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eac  reason: default package */
/* loaded from: classes.dex */
public final class eac implements maa {
    final /* synthetic */ Optional a;
    final /* synthetic */ eae b;

    public eac(eae eaeVar, Optional optional) {
        this.a = optional;
        this.b = eaeVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        eae eaeVar = this.b;
        eaeVar.b.b(new dzl(String.valueOf(eaeVar.c.d).concat(" model not available on device"), th, 13));
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        mza mzaVar = (mza) obj;
        ((lpe) ((lpe) eae.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$2", "onSuccess", 168, "AsrSessionImpl.java")).v("initAndRunModel(): %s model available on device - starting", this.b.c.d);
        lpe lpeVar = (lpe) eae.a.l().j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$2", "onSuccess", 171, "AsrSessionImpl.java");
        myz myzVar = mzaVar.e;
        if (myzVar == null) {
            myzVar = myz.a;
        }
        myx myxVar = myzVar.m;
        if (myxVar == null) {
            myxVar = myx.a;
        }
        lpeVar.v("initAndRunModel(): %s languages' models available for LangId on device", DesugarCollections.unmodifiableMap(myxVar.c).keySet());
        eae eaeVar = this.b;
        Optional optional = this.a;
        try {
            if (eaeVar.k.isEmpty()) {
                ((lpe) ((lpe) eae.a.g()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "runModel", 197, "AsrSessionImpl.java")).s("runModel(): null recognizerFactory");
                eaeVar.b.b(new dzl("Null recognizer", 17));
                return;
            }
            Object obj2 = ((pac) eaeVar.k.get()).a;
            final eae eaeVar2 = (eae) obj2;
            eaeVar.l = new Soda(((eae) obj2).h, new hpw() { // from class: dzz
                @Override // defpackage.hpw
                public final void b(naa naaVar) {
                    int B;
                    int B2;
                    boolean z;
                    List list;
                    mzw mzwVar;
                    naf nafVar;
                    mzk mzkVar;
                    int i = naaVar.b;
                    int i2 = i & 2;
                    eae eaeVar3 = eae.this;
                    if (i2 != 0) {
                        dza dzaVar = eaeVar3.b;
                        dzr dzrVar = eaeVar3.e;
                        lph lphVar = dzh.a;
                        mzz mzzVar = naaVar.d;
                        if (mzzVar == null) {
                            mzzVar = mzz.a;
                        }
                        int i3 = mzzVar.b;
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            list = ((mzk) mzzVar.c).c;
                        } else if (i3 == 2) {
                            list = ((mzw) mzzVar.c).c;
                        } else {
                            int i4 = lgq.d;
                            list = lmc.a;
                        }
                        if (!list.isEmpty()) {
                            String trim = ((String) list.get(0)).trim();
                            boolean z2 = !z;
                            long j = dzrVar.a.a;
                            if (z) {
                                if (mzzVar.b == 1) {
                                    mzkVar = (mzk) mzzVar.c;
                                } else {
                                    mzkVar = mzk.a;
                                }
                                nafVar = mzkVar.f;
                                if (nafVar == null) {
                                    nafVar = naf.a;
                                }
                            } else {
                                if (mzzVar.b == 2) {
                                    mzwVar = (mzw) mzzVar.c;
                                } else {
                                    mzwVar = mzw.a;
                                }
                                nafVar = mzwVar.e;
                                if (nafVar == null) {
                                    nafVar = naf.a;
                                }
                            }
                            dzaVar.a(new dyz(trim, z2, Optional.of(Long.valueOf((long) ((dzh.b * j) - TimeUnit.MICROSECONDS.toMillis(nafVar.d))))), mzzVar);
                        }
                        dza dzaVar2 = eaeVar3.b;
                        Locale locale = eaeVar3.o;
                        mzz mzzVar2 = naaVar.d;
                        if (mzzVar2 == null) {
                            mzzVar2 = mzz.a;
                        }
                        String str = mzzVar2.f;
                        Locale forLanguageTag = Locale.forLanguageTag(str);
                        if (!str.isEmpty() && !locale.equals(forLanguageTag)) {
                            ((lpe) ((lpe) dzh.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/AsrUtils", "checkLocaleChanged", 96, "AsrUtils.java")).G("checkLocaleChanged(): recogntion locale changed from %s to %s", locale, forLanguageTag);
                            dzaVar2.c(new dzj(forLanguageTag, dzi.SWITCH_SUCCEEDED));
                            locale = forLanguageTag;
                        }
                        eaeVar3.o = locale;
                    } else if ((16777216 & i) != 0) {
                        dza dzaVar3 = eaeVar3.b;
                        lhz lhzVar = eaeVar3.i;
                        Optional optional2 = eaeVar3.j;
                        lph lphVar2 = dzh.a;
                        mzs mzsVar = naaVar.j;
                        if (mzsVar == null) {
                            mzsVar = mzs.a;
                        }
                        if (!optional2.isEmpty() && dzh.c(mzsVar) && (1 & mzsVar.b) != 0) {
                            Optional b = dzh.b(lhzVar, mzsVar);
                            if (!b.isEmpty()) {
                                int i5 = mzsVar.d;
                                dzh.a(mzsVar);
                                Instant.now();
                                Locale locale2 = (Locale) b.get();
                                ((dzk) optional2.get()).d();
                            }
                        }
                        if (dzh.c(mzsVar)) {
                            int i6 = mzsVar.b;
                            if (((i6 & 1) != 0 && (B2 = dor.B(mzsVar.d)) != 0 && B2 == 4) || ((i6 & 2) != 0 && (B = dor.B(mzsVar.f)) != 0 && B == 2)) {
                                Optional b2 = dzh.b(lhzVar, mzsVar);
                                if (!b2.isEmpty()) {
                                    dzaVar3.c(new dzj((Locale) b2.get(), dzh.a(mzsVar)));
                                }
                            }
                        }
                    } else if ((i & 8) != 0) {
                        lph lphVar3 = dzh.a;
                        mzj mzjVar = naaVar.e;
                        if (mzjVar == null) {
                            mzjVar = mzj.a;
                        }
                        int i7 = mzjVar.c;
                    }
                }

                @Override // defpackage.hpw
                public final /* synthetic */ void a() {
                }

                @Override // defpackage.hpw
                public final /* synthetic */ void c() {
                }

                @Override // defpackage.hpw
                public final /* synthetic */ void d(hqk hqkVar) {
                }
            });
            Soda soda = eaeVar.l;
            nar f = soda.f(mzaVar);
            nat b = nat.b(f.c);
            if (b == null) {
                b = nat.NO_ERROR;
            }
            if (!b.equals(nat.NO_ERROR)) {
                Locale locale = Locale.US;
                nat b2 = nat.b(f.c);
                if (b2 == null) {
                    b2 = nat.NO_ERROR;
                }
                throw new dzl(String.format(locale, "Failed to initialize Soda: %s", b2.name()), 16);
            }
            final mnu mnuVar = (mnu) nbd.a.createBuilder();
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            nbd.d((nbd) mnuVar.b);
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            nbd.a((nbd) mnuVar.b);
            eaeVar.c.f.apply(mnuVar);
            Objects.requireNonNull(mnuVar);
            optional.ifPresent(new Consumer() { // from class: dzy
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    mnu mnuVar2 = mnu.this;
                    nbo nboVar = (nbo) obj3;
                    if (!mnuVar2.b.isMutable()) {
                        mnuVar2.o();
                    }
                    nbd nbdVar = (nbd) mnuVar2.b;
                    nbd nbdVar2 = nbd.a;
                    nboVar.getClass();
                    nbdVar.e = nboVar;
                    nbdVar.b |= 32;
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            hql.a(mnuVar, 16000, 1);
            mgb.Q(soda.e((nbd) mnuVar.m(), eaeVar.e, kyi.a), new ead(eaeVar, 0), eaeVar.d);
        } catch (dzl e) {
            eaeVar.c();
            eaeVar.b.b(e);
        } catch (Throwable th) {
            ((lpe) ((lpe) ((lpe) eae.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "runModel", (char) 245, "AsrSessionImpl.java")).s("runModel(): Error on runRecognizer");
            eaeVar.c();
            eaeVar.b.b(new dzl("Error on run recognizer", th, 17));
        }
    }
}
