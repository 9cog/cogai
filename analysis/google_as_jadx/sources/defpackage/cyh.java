package defpackage;

import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: cyh  reason: default package */
/* loaded from: classes.dex */
public final class cyh implements cxm {
    public static final lph a = flc.a;
    public final dhw b;
    public final cha d;
    public final boolean e;
    public final Set f;
    cyg g;
    public cul h;
    public cxl i;
    public final pac l;
    private final cji m;
    private final cuj n;
    private final Optional o;
    private final crk p;
    private final cnt q;
    private final Supplier r;
    private final Optional s;
    private final cpc t;
    public volatile int j = 1;
    private long u = -1;
    public int k = 1;
    public final Supplier c = new cyf(this);

    public cyh(pac pacVar, Supplier supplier, dhw dhwVar, cji cjiVar, cuj cujVar, Optional optional, crk crkVar, cha chaVar, cnt cntVar, Set set, Optional optional2, cpc cpcVar) {
        this.b = dhwVar;
        this.m = cjiVar;
        this.n = cujVar;
        this.o = optional;
        this.p = crkVar;
        this.d = chaVar;
        this.q = cntVar;
        this.f = set;
        this.r = supplier;
        this.l = pacVar;
        this.s = optional2;
        this.e = cjiVar.ae();
        this.t = cpcVar;
    }

    private static final long d() {
        return Instant.now().toEpochMilli();
    }

    @Override // defpackage.cxm
    public final Integer a(cxl cxlVar) {
        if (chv.a(cxlVar.b)) {
            chv chvVar = cxlVar.b;
            if (!this.m.J()) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "canStartCallSessionForSource", 364, "SessionManagerImpl.java")).s("SessionManagerImpl::canStartCallSessionForSource(): All calls are disabled!");
                return null;
            } else if (!chv.a(chvVar)) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "canStartCallSessionForSource", 370, "SessionManagerImpl.java")).v("SessionManagerImpl::canStartCallSessionForSource(): The audio source '%s' is not of 'CALL' type.", chvVar);
                return null;
            } else if (chv.b(chvVar) && this.m.D()) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "canStartCallSessionForSource", 379, "SessionManagerImpl.java")).s("SessionManagerImpl::canStartCallSessionForSource(): Voip calls are disabled!");
                return null;
            } else if (!cxlVar.f) {
                return 2;
            } else {
                if (cxlVar.i) {
                    return 4;
                }
                return 3;
            }
        } else if (cxlVar.h) {
            return 0;
        } else {
            return 1;
        }
    }

    @Override // defpackage.cxm
    public final void b(cxl cxlVar) {
        cuj cujVar;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "startSession", 130, "SessionManagerImpl.java")).v("SessionManagerImpl::startSession(): Starting Captions session. Audio source: %s", cxlVar.b);
        if (this.h != null) {
            ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "startSession", 135, "SessionManagerImpl.java")).s("SessionManager::startSession: Wrong state - there is still an active session.");
            return;
        }
        try {
            if (this.m.P() && this.o.isPresent()) {
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "startSession", 147, "SessionManagerImpl.java")).v("SessionManagerImpl::startSession(): use expressive caption runner, isEcIntegrationEnabled = %b", Boolean.valueOf(this.m.Q()));
                cujVar = (cuj) this.o.get();
            } else {
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "startSession", 153, "SessionManagerImpl.java")).s("SessionManagerImpl::startSession(): use caption runner");
                cujVar = this.n;
            }
            this.u = d();
            this.k = 1;
            cyg cygVar = new cyg(this);
            this.g = cygVar;
            this.i = cxlVar;
            this.h = cujVar.a(cygVar, this.p, cxlVar);
            if (!cxlVar.g && chv.a(cxlVar.b)) {
                ((Optional) this.r.get()).ifPresent(new Consumer() { // from class: cyd
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        cyh.this.d.a(((cpq) obj).e(), "updateDidUseCallCaptionsBefore", null, null);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            if (this.m.K()) {
                if (cxlVar.c.isPresent() && this.m.o().contains(cxlVar.c.get())) {
                    lgq.i(mjx.f(",").d().a(cxlVar.j));
                } else {
                    int i = lgq.d;
                    lgq lgqVar = lmc.a;
                }
                this.s.ifPresent(new Consumer() { // from class: cye
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        lph lphVar2 = cyh.a;
                        ((dzq) obj).a();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        } catch (cug e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "startSession", (char) 182, "SessionManagerImpl.java")).s("SessionManagerImpl::startSession(): Failed to start captions pipeline");
            this.k = e.a;
            pac pacVar = this.l;
            if (pacVar != null) {
                pacVar.z();
            }
        }
    }

    @Override // defpackage.cxm
    public final void c() {
        int i;
        boolean z;
        boolean z2;
        cyg cygVar = this.g;
        if (cygVar != null) {
            cygVar.a = false;
        }
        cxl cxlVar = this.i;
        cul culVar = this.h;
        if (culVar != null && cxlVar != null) {
            try {
                int e = culVar.e();
                this.h.E();
                int a2 = this.h.a();
                long i2 = this.h.i();
                Locale q = this.h.q();
                Locale r = this.h.r();
                int f = this.h.f();
                int g = this.h.g();
                Locale s = this.h.s();
                Locale u = this.h.u();
                Locale t = this.h.t();
                Locale v = this.h.v();
                boolean z3 = this.h.z();
                lgq k = this.h.k();
                lgq l = this.h.l();
                int c = this.h.c();
                cuk j = this.h.j();
                int size = this.h.w().size();
                Optional n = this.h.n();
                Optional o = this.h.o();
                Optional p = this.h.p();
                boolean A = this.h.A();
                int d = this.h.d();
                boolean y = this.h.y();
                int b = this.h.b();
                int h = this.h.h();
                this.h.close();
                this.h = null;
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "stopSession", 235, "SessionManagerImpl.java")).u("SessionManagerImpl::stopSession(): Average ASR Latency: %s", i2);
                long d2 = d() - this.u;
                cnt cntVar = this.q;
                Optional.empty();
                Optional.empty();
                Optional.empty();
                Optional.empty();
                int i3 = cxlVar.d;
                Optional optional = cxlVar.c;
                if (optional != null) {
                    int i4 = this.j;
                    if (i4 != 0) {
                        chv chvVar = cxlVar.b;
                        if (chvVar != null) {
                            Locale locale = Locale.getDefault();
                            if (locale != null) {
                                if (q != null) {
                                    if (r != null) {
                                        if (s != null) {
                                            if (u != null) {
                                                if (t != null) {
                                                    if (v != null) {
                                                        if (k != null) {
                                                            if (l != null) {
                                                                if (j != null) {
                                                                    if (n != null) {
                                                                        if (o != null) {
                                                                            if (p != null) {
                                                                                if (true != this.m.B()) {
                                                                                    i = 3;
                                                                                } else {
                                                                                    i = 2;
                                                                                }
                                                                                int i5 = i;
                                                                                cpc cpcVar = this.t;
                                                                                if (cpcVar.H() && cpcVar.I()) {
                                                                                    z = true;
                                                                                } else {
                                                                                    z = false;
                                                                                }
                                                                                cpc cpcVar2 = this.t;
                                                                                if (cpcVar2.H() && cpcVar2.J()) {
                                                                                    z2 = true;
                                                                                } else {
                                                                                    z2 = false;
                                                                                }
                                                                                cntVar.u(new cns(d2, i3, e, optional, i4, a2, chvVar, i2, q, r, f, g, locale, z3, s, u, t, v, k, l, c, j, size, n, o, p, A, d, y, b, h, i5, z, z2));
                                                                                this.i = null;
                                                                                this.j = 1;
                                                                                if (this.m.ab() && cxlVar.b == chv.AUDIO_SOURCE_MEDIA && d2 >= cpb.a.b.toMillis()) {
                                                                                    this.t.m(cpb.a);
                                                                                }
                                                                            } else {
                                                                                throw new NullPointerException("Null typingMessagesSentCount");
                                                                            }
                                                                        } else {
                                                                            throw new NullPointerException("Null smartRepliesUsedCount");
                                                                        }
                                                                    } else {
                                                                        throw new NullPointerException("Null keyboardTogglesCount");
                                                                    }
                                                                } else {
                                                                    throw new NullPointerException("Null interestsModelBiasingStatus");
                                                                }
                                                            } else {
                                                                throw new NullPointerException("Null translationDurationPerLanguagePair");
                                                            }
                                                        } else {
                                                            throw new NullPointerException("Null asrDurationPerLocale");
                                                        }
                                                    } else {
                                                        throw new NullPointerException("Null translationTargetLocaleEnd");
                                                    }
                                                } else {
                                                    throw new NullPointerException("Null translationSourceLocaleEnd");
                                                }
                                            } else {
                                                throw new NullPointerException("Null translationTargetLocaleBeginning");
                                            }
                                        } else {
                                            throw new NullPointerException("Null translationSourceLocaleBeginning");
                                        }
                                    } else {
                                        throw new NullPointerException("Null asrLocaleEnd");
                                    }
                                } else {
                                    throw new NullPointerException("Null asrLocaleBeginning");
                                }
                            } else {
                                throw new NullPointerException("Null devicePrimaryLocale");
                            }
                        } else {
                            throw new NullPointerException("Null audioSource");
                        }
                    } else {
                        throw new NullPointerException("Null dismissedBy");
                    }
                } else {
                    throw new NullPointerException("Null packageName");
                }
            } catch (IOException e2) {
                ((lpe) ((lpe) ((lpe) a.h()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "stopSession", (char) 290, "SessionManagerImpl.java")).s("SessionManagerImpl::stopSession(): IO error closing captions session");
            }
        } else {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl", "stopSession", 294, "SessionManagerImpl.java")).s("SessionManagerImpl::stopSession(): The session is not active.");
        }
        int i6 = this.k;
        if (i6 != 1) {
            this.q.B(i6, this.m.aj());
        }
    }
}
