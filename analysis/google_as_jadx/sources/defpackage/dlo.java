package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.google.android.as.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: dlo  reason: default package */
/* loaded from: classes.dex */
public final class dlo implements dhw, dil {
    public static final lph a = flc.a;
    private int A;
    private final kbj B;
    public final dkd b;
    public final cji c;
    public final dca d;
    public final mar e;
    public final Optional f;
    public final ndp o;
    private final dle p;
    private final dkr q;
    private final dhx r;
    private final cpc s;
    private final cnt t;
    private DisplayManager u;
    private DisplayManager.DisplayListener v;
    private final Optional y;
    private final Optional z;
    public int l = 0;
    volatile boolean m = true;
    volatile boolean n = false;
    public int g = 0;
    public Optional h = Optional.empty();
    public Optional i = Optional.empty();
    public Optional j = Optional.empty();
    public Optional k = Optional.empty();
    private Optional w = Optional.empty();
    private Supplier x = new Supplier() { // from class: dlf
        @Override // java.util.function.Supplier
        public final Object get() {
            return Optional.empty();
        }
    };

    public dlo(dle dleVar, ndp ndpVar, mar marVar, dkd dkdVar, dkr dkrVar, dhx dhxVar, cji cjiVar, dca dcaVar, cpc cpcVar, kbj kbjVar, djv djvVar, cnt cntVar, Optional optional, Optional optional2) {
        this.p = dleVar;
        this.o = ndpVar;
        this.e = marVar;
        this.b = dkdVar;
        this.q = dkrVar;
        this.r = dhxVar;
        this.c = cjiVar;
        this.d = dcaVar;
        this.s = cpcVar;
        this.B = kbjVar;
        this.f = Optional.of(djvVar);
        this.t = cntVar;
        this.y = optional;
        this.z = optional2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(TreeSet treeSet, int i) {
        if (treeSet.size() != 1) {
            Integer valueOf = Integer.valueOf(i);
            if (treeSet.contains(valueOf)) {
                Integer num = (Integer) treeSet.higher(valueOf);
                if (num == null) {
                    num = (Integer) treeSet.first();
                }
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    private final Context n() {
        return this.p.b(this.l);
    }

    private final din o(int i) {
        dim dimVar = new dim();
        DisplayManager displayManager = this.u;
        if (displayManager != null) {
            dimVar.c = displayManager;
            dimVar.d = this;
            dimVar.a = this.l;
            dimVar.b = (byte) (dimVar.b | 1);
            dimVar.b(i);
            return dimVar.a();
        }
        throw new NullPointerException("Null displayManager");
    }

    private final void p() {
        this.k = Optional.empty();
        dkr dkrVar = this.q;
        Optional optional = this.w;
        Objects.requireNonNull(dkrVar);
        optional.ifPresent(new dlh(dkrVar, 1));
        this.w = Optional.empty();
    }

    private final void q(div divVar) {
        dkr dkrVar = this.q;
        Optional optional = this.w;
        Objects.requireNonNull(dkrVar);
        optional.ifPresent(new dlh(dkrVar, 1));
        this.k = Optional.of(divVar);
        dln dlnVar = new dln(this, divVar);
        this.q.b(dlnVar);
        this.w = Optional.of(dlnVar);
    }

    private final synchronized void r(int i, int i2, int i3) {
        int i4;
        int i5;
        boolean z;
        Optional empty;
        if (i != this.g) {
            dkd dkdVar = this.b;
            dkdVar.d.h(dkc.ACTIVE_HIDDEN);
            dkdVar.e.h(dkc.ACTIVE_HIDDEN);
        }
        this.g = i;
        if (true != this.c.N()) {
            i4 = 0;
        } else {
            i4 = i2;
        }
        this.l = i4;
        int k = k(l(), this.l);
        Context n = n();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.f.isPresent();
                    this.b.a();
                    this.l = 0;
                    div divVar = (div) this.i.orElseGet(new Supplier(this) { // from class: dli
                        public final /* synthetic */ dlo a;

                        {
                            this.a = this;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            int i6 = r2;
                            if (i6 != 0) {
                                if (i6 != 1) {
                                    dlo dloVar = this.a;
                                    dlm dlmVar = new dlm(dloVar, 0);
                                    mar marVar = dloVar.e;
                                    cji cjiVar = dloVar.c;
                                    dmb dmbVar = new dmb(dlmVar, marVar, cjiVar.l(), cjiVar.m());
                                    dloVar.h = Optional.of(dmbVar);
                                    return dmbVar;
                                }
                                final dlo dloVar2 = this.a;
                                dloVar2.i = dloVar2.f.map(new Function() { // from class: dlj
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r2 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        if (r2 != 0) {
                                            return ((djv) obj).a(new dlm(dloVar2, 1));
                                        }
                                        return ((djv) obj).b(new dlm(dloVar2, 0));
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r2 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                return (div) dloVar2.i.get();
                            }
                            final dlo dloVar3 = this.a;
                            dloVar3.j = dloVar3.f.map(new Function() { // from class: dlj
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    if (r2 != 0) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    if (r2 != 0) {
                                        return ((djv) obj).a(new dlm(dloVar3, 1));
                                    }
                                    return ((djv) obj).b(new dlm(dloVar3, 0));
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    if (r2 != 0) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            return (div) dloVar3.j.get();
                        }
                    });
                    q(divVar);
                    ndp ndpVar = this.o;
                    Optional optional = this.f;
                    cji cjiVar = this.c;
                    dkd dkdVar2 = this.b;
                    dkr dkrVar = this.q;
                    dhx dhxVar = this.r;
                    Object obj = optional.get();
                    din o = o(-1);
                    Supplier supplier = this.x;
                    mar marVar = this.e;
                    int i6 = this.A;
                    ((lpe) ((lpe) djw.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallUserInterfaceBridgingFactoryImpl", "createOverlayLifecycleOwner", 68, "CallUserInterfaceBridgingFactoryImpl.java")).s("createOverlayLifecycleOwner(): Creating a CallCaptionOverlayLifecycleOwner instance.");
                    hgz.aa(divVar instanceof djq);
                    if (cjiVar.ac() && i == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        empty = ((djw) obj).b;
                    } else {
                        empty = Optional.empty();
                    }
                    nzn c = djw.c(n);
                    djf djfVar = new djf(n, cjiVar, dkdVar2, dkrVar, dhxVar, new ftc(c), c, (djq) divVar, ((djw) obj).h.g(), o, new djl(n), z, empty, ((djw) obj).d, supplier, ((djw) obj).c, marVar, ((djw) obj).f, i6, ((djw) obj).g);
                    ((djw) obj).i.a = Optional.of(djfVar);
                    ndpVar.d(djfVar, i3);
                } else {
                    this.f.isPresent();
                    if (this.m) {
                        div divVar2 = (div) this.j.orElseGet(new Supplier(this) { // from class: dli
                            public final /* synthetic */ dlo a;

                            {
                                this.a = this;
                            }

                            @Override // java.util.function.Supplier
                            public final Object get() {
                                int i62 = r2;
                                if (i62 != 0) {
                                    if (i62 != 1) {
                                        dlo dloVar = this.a;
                                        dlm dlmVar = new dlm(dloVar, 0);
                                        mar marVar2 = dloVar.e;
                                        cji cjiVar2 = dloVar.c;
                                        dmb dmbVar = new dmb(dlmVar, marVar2, cjiVar2.l(), cjiVar2.m());
                                        dloVar.h = Optional.of(dmbVar);
                                        return dmbVar;
                                    }
                                    final dlo dloVar2 = this.a;
                                    dloVar2.i = dloVar2.f.map(new Function() { // from class: dlj
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            if (r2 != 0) {
                                                return Function$CC.$default$andThen(this, function);
                                            }
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            if (r2 != 0) {
                                                return ((djv) obj2).a(new dlm(dloVar2, 1));
                                            }
                                            return ((djv) obj2).b(new dlm(dloVar2, 0));
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            if (r2 != 0) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    return (div) dloVar2.i.get();
                                }
                                final dlo dloVar3 = this.a;
                                dloVar3.j = dloVar3.f.map(new Function() { // from class: dlj
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r2 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        if (r2 != 0) {
                                            return ((djv) obj2).a(new dlm(dloVar3, 1));
                                        }
                                        return ((djv) obj2).b(new dlm(dloVar3, 0));
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r2 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                return (div) dloVar3.j.get();
                            }
                        });
                        q(divVar2);
                        ndp ndpVar2 = this.o;
                        Object obj2 = this.f.get();
                        ((lpe) ((lpe) djw.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallUserInterfaceBridgingFactoryImpl", "createCallConfirmationDialog", 129, "CallUserInterfaceBridgingFactoryImpl.java")).s("callConfirmationDialogFactoryImpl(): Creating a CallConfirmationDialog instance.");
                        nzn c2 = djw.c(n);
                        ndpVar2.d(new dju(n, new ftc(c2), c2, (dlp) divVar2, (WindowManager) n.getSystemService(WindowManager.class), ((djw) obj2).e), i3);
                    } else {
                        ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "setActiveOverlay", 446, "CaptionsUserInterfaceManagerImpl.java")).s("setActiveOverlay(): Illegal state. Cannot show CallConfirmationDialog when the stream is closed.");
                        return;
                    }
                }
            } else {
                dmb dmbVar = (dmb) this.h.orElseGet(new Supplier(this) { // from class: dli
                    public final /* synthetic */ dlo a;

                    {
                        this.a = this;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        int i62 = r2;
                        if (i62 != 0) {
                            if (i62 != 1) {
                                dlo dloVar = this.a;
                                dlm dlmVar = new dlm(dloVar, 0);
                                mar marVar2 = dloVar.e;
                                cji cjiVar2 = dloVar.c;
                                dmb dmbVar2 = new dmb(dlmVar, marVar2, cjiVar2.l(), cjiVar2.m());
                                dloVar.h = Optional.of(dmbVar2);
                                return dmbVar2;
                            }
                            final dlo dloVar2 = this.a;
                            dloVar2.i = dloVar2.f.map(new Function() { // from class: dlj
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    if (r2 != 0) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj22) {
                                    if (r2 != 0) {
                                        return ((djv) obj22).a(new dlm(dloVar2, 1));
                                    }
                                    return ((djv) obj22).b(new dlm(dloVar2, 0));
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    if (r2 != 0) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            return (div) dloVar2.i.get();
                        }
                        final dlo dloVar3 = this.a;
                        dloVar3.j = dloVar3.f.map(new Function() { // from class: dlj
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                if (r2 != 0) {
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj22) {
                                if (r2 != 0) {
                                    return ((djv) obj22).a(new dlm(dloVar3, 1));
                                }
                                return ((djv) obj22).b(new dlm(dloVar3, 0));
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                if (r2 != 0) {
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return (div) dloVar3.j.get();
                    }
                });
                q(dmbVar);
                dki g = this.B.g();
                Resources resources = n.getResources();
                if (this.c.M()) {
                    if (this.c.O()) {
                        i5 = R.array.captions_box_line_options_v2_ec;
                    } else {
                        i5 = R.array.captions_box_line_options_v2;
                    }
                } else {
                    i5 = R.array.captions_box_line_options;
                }
                nzn nznVar = new nzn(resources.getIntArray(i5));
                this.o.d(new dlz(n, this.c, this.b, this.q, this.r, new ftc(nznVar), nznVar, dmbVar, g, o(k), this.e, this.t, this.s, this.y, this.z), i3);
            }
        } else {
            p();
            this.o.d(new dkz(n, this.c), i3);
        }
        if (this.n) {
            this.k.ifPresent(new dlg(1));
        }
    }

    @Override // defpackage.dhw
    public final void a() {
        DisplayManager.DisplayListener displayListener;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "destroy", 248, "CaptionsUserInterfaceManagerImpl.java")).s("CaptionsUserInterfaceManager::destroy(): Removing overlay");
        this.s.t(this.l);
        this.k.ifPresent(new dlg(0));
        p();
        dor.a(new dkv((dkw) this.q, 1));
        cpf cpfVar = this.b.r;
        if (!cpfVar.a.isEmpty()) {
            SharedPreferences.Editor edit = cpfVar.b.k.b().edit();
            for (Map.Entry entry : cpfVar.a.entrySet()) {
                edit.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
            }
            edit.apply();
            cpfVar.a.clear();
        }
        this.o.c(2);
        this.g = 0;
        this.h.ifPresent(new dlh(this, 0));
        this.i = Optional.empty();
        this.j = Optional.empty();
        DisplayManager displayManager = this.u;
        if (displayManager != null && (displayListener = this.v) != null) {
            displayManager.unregisterDisplayListener(displayListener);
        }
    }

    @Override // defpackage.dhw
    public final void b(CaptioningManager.CaptionStyle captionStyle) {
        if (captionStyle != null) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onCaptionStyleChanged", 227, "CaptionsUserInterfaceManagerImpl.java")).s("onCaptionStyleChanged(): Style changed");
        } else {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onCaptionStyleChanged", 229, "CaptionsUserInterfaceManagerImpl.java")).s("onCaptionStyleChanged(): Unsetting style");
        }
        this.b.b(captionStyle);
    }

    @Override // defpackage.dhw
    public final void c(final chu chuVar) {
        int i = this.g;
        if (i != 0 && i != 2) {
            final dkw dkwVar = (dkw) this.q;
            dor.a(new Runnable() { // from class: dks
                /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
                    if (r9.a.isEmpty() != false) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:55:0x0129, code lost:
                    if (((defpackage.chj) r1).a == defpackage.chz.MUSIC) goto L59;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:77:0x0185, code lost:
                    if (defpackage.dkw.e((defpackage.chz) r5.c.get(), r9, r6) != false) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:80:0x018d, code lost:
                    if (r4 != false) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:85:0x01a6, code lost:
                    if (((defpackage.chp) r13).b == ((defpackage.chp) r1).b) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x01ae, code lost:
                    if (r0.f.O() == false) goto L45;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:89:0x01b6, code lost:
                    if (r13.j() == defpackage.chq.SOUND_EVENT) goto L43;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01b8, code lost:
                    r1 = r13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x01b9, code lost:
                    r0.e.set(r0.i, r1);
                    j$.util.Collection.EL.forEach(r0.d, new defpackage.dkt(r1, 1));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x01ca, code lost:
                    return;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    final chu chuVar2;
                    boolean f;
                    dkw dkwVar2 = dkw.this;
                    int i2 = dkwVar2.i;
                    Object obj = null;
                    if (i2 == -1) {
                        chuVar2 = null;
                    } else {
                        chuVar2 = (chu) dkwVar2.e.get(i2);
                    }
                    final chu chuVar3 = chuVar;
                    if (dkwVar2.f.O() && chuVar2 != null && chuVar2.j() == chq.TRANSCRIPTION) {
                        chp chpVar = (chp) chuVar2;
                        if (chpVar.c && !chpVar.a.isEmpty() && (chuVar3.j() == chq.SOUND_EVENT || chuVar3.j() == chq.SONG_EVENT)) {
                            ((lpe) ((lpe) dkw.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsHistoryContainerImpl", "onCaptionUpdate", 94, "CaptionsHistoryContainerImpl.java")).s("[EC-DEBUG]: Skipping sound event or song event due to partial transcription");
                            return;
                        }
                    }
                    if (dkwVar2.f.O() && chuVar3.j() == chq.SONG_EVENT) {
                        chh chhVar = (chh) chuVar3;
                        String d = chhVar.d();
                        long epochMilli = ((Instant) chhVar.c().get()).toEpochMilli();
                        Map map = dkwVar2.h;
                        if (map.containsKey(d) && epochMilli - ((Long) map.get(d)).longValue() <= dkw.b.toMillis()) {
                            ((lpe) ((lpe) dkw.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsHistoryContainerImpl", "onCaptionUpdate", 106, "CaptionsHistoryContainerImpl.java")).s("[EC-DEBUG]: Skipping the upcoming song event due to a duplicate title in ten minutes.");
                            return;
                        }
                        dkwVar2.h.put(chhVar.d(), Long.valueOf(((Instant) chhVar.c().get()).toEpochMilli()));
                    }
                    dhx dhxVar = dkwVar2.c;
                    cji cjiVar = dkwVar2.f;
                    Map map2 = dkwVar2.g;
                    boolean z = true;
                    if (chuVar2 != null) {
                        if (chuVar2.j().equals(chq.TRANSCRIPTION)) {
                            chp chpVar2 = (chp) chuVar2;
                            if (!chpVar2.c) {
                            }
                        }
                        int ordinal = chuVar3.j().ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal == 2) {
                                    if (!dkw.f(chuVar3, chuVar2, dhxVar)) {
                                        if (chuVar2.j().equals(chq.SOUND_EVENT)) {
                                        }
                                        f = false;
                                    }
                                    f = true;
                                }
                            } else if (cjiVar.O()) {
                                if (chuVar3.j() == chuVar2.j() && dkw.g(chuVar3)) {
                                    chj chjVar = (chj) chuVar3;
                                    if (chjVar.a != chz.MUSIC || !chjVar.c.isEmpty() || !dkw.f(chuVar3, chuVar2, dhxVar)) {
                                        long millis = ((Duration) chjVar.d.get()).toMillis();
                                        if (!dkw.e(chjVar.a, millis, map2)) {
                                            if (chjVar.c.isPresent()) {
                                            }
                                        }
                                    }
                                    f = true;
                                }
                                f = false;
                            } else {
                                f = dkw.f(chuVar3, chuVar2, dhxVar);
                            }
                        } else if (chuVar2.j().equals(chq.TRANSCRIPTION)) {
                        }
                    }
                    Map map3 = dkwVar2.g;
                    if (chuVar3.j() == chq.SOUND_EVENT && dkw.g(chuVar3)) {
                        chj chjVar2 = (chj) chuVar3;
                        long millis2 = ((Duration) chjVar2.d.get()).toMillis();
                        chz chzVar = chjVar2.a;
                        Optional empty = Optional.empty();
                        boolean e = dkw.e(chzVar, millis2, map3);
                        if (!chjVar2.c.isPresent() || !dkw.e((chz) chjVar2.c.get(), millis2, map3)) {
                            z = false;
                        }
                        if (e) {
                            chz chzVar2 = chjVar2.a;
                            Long valueOf = Long.valueOf(millis2);
                            map3.put(chzVar2, valueOf);
                            obj = chjVar2.a;
                            if (z) {
                                map3.put(chjVar2.c.get(), valueOf);
                                empty = chjVar2.c;
                            }
                        } else if (z) {
                            map3.put(chjVar2.c.get(), Long.valueOf(millis2));
                            obj = chjVar2.c.get();
                        }
                        if (obj != null) {
                            chi g = chu.g();
                            g.f((chz) obj);
                            g.d(empty);
                            g.e(chjVar2.d);
                            g.c(chjVar2.b);
                            chuVar3 = g.b();
                        }
                    }
                    if (dkwVar2.f.O() && chuVar3.j() != chq.SOUND_EVENT && chuVar3.j() != chq.SONG_EVENT) {
                        dkwVar2.g.clear();
                    }
                    if (chuVar3.j().a()) {
                        dkwVar2.i = dkwVar2.e.size();
                    } else if (chuVar3.j() == chq.USER_INPUT) {
                        dkwVar2.i = -1;
                    }
                    dkwVar2.e.add(chuVar3);
                    Collection.EL.forEach(dkwVar2.d, new Consumer() { // from class: dkt
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            if (r2 != 0) {
                                lph lphVar = dkw.a;
                                ((dkq) obj2).ad(chuVar3);
                                return;
                            }
                            lph lphVar2 = dkw.a;
                            ((dkq) obj2).ae(chuVar3);
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            if (r2 != 0) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
            });
        }
    }

    @Override // defpackage.dhw
    public final void d(Configuration configuration) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onConfigurationChanged", 210, "CaptionsUserInterfaceManagerImpl.java")).x("onConfigurationChanged(): Configuration changed, recreating overlay. (orientation: %d, uiMode: %d)", configuration.orientation, configuration.uiMode);
        this.p.a.set(null);
        r(this.g, this.l, 3);
        dkd dkdVar = this.b;
        dkdVar.b((CaptioningManager.CaptionStyle) dkdVar.j.a());
    }

    @Override // defpackage.dhw
    public final void e(Float f) {
        if (f != null) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onFontScaleChanged", 238, "CaptionsUserInterfaceManagerImpl.java")).v("onFontScaleChanged(): Font scale changed to %f", f);
        } else {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onFontScaleChanged", 240, "CaptionsUserInterfaceManagerImpl.java")).s("onFontScaleChanged(): Unsetting fontScale");
        }
        this.b.i.i(f);
    }

    @Override // defpackage.dhw
    public final synchronized void f(int i, Supplier supplier) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onInitialize", 140, "CaptionsUserInterfaceManagerImpl.java")).t("onInitialize(). shouldDisplayOnboarding: %s", i);
        if (this.u == null) {
            this.u = (DisplayManager) n().getApplicationContext().getSystemService("display");
            if (this.c.N()) {
                dll dllVar = new dll(this);
                this.v = dllVar;
                this.u.registerDisplayListener(dllVar, null);
            }
        }
        int b = this.s.b();
        if (b < 0 || !l().contains(Integer.valueOf(b))) {
            b = 0;
        }
        this.l = b;
        this.x = supplier;
        r(i, b, 1);
    }

    @Override // defpackage.dhw
    public final void g(int i) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onNewStreamStart", 181, "CaptionsUserInterfaceManagerImpl.java")).s("CaptionsUserInterfaceManagerImpl::onNewStreamStart(): Stream started");
        this.A = i;
        this.m = true;
        this.n = true;
        this.k.ifPresent(new dlg(1));
    }

    @Override // defpackage.dhw
    public final void h() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onStreamPause", 191, "CaptionsUserInterfaceManagerImpl.java")).s("CaptionsUserInterfaceManagerImpl::onStreamPause(): Stream paused");
        this.m = false;
        this.n = false;
        this.k.ifPresent(new dlg(2));
    }

    @Override // defpackage.dhw
    public final void i() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl", "onStreamStop", 200, "CaptionsUserInterfaceManagerImpl.java")).s("CaptionsUserInterfaceManagerImpl::onStreamStop(): Stream stopped");
        this.m = false;
        this.n = false;
        this.k.ifPresent(new dlg(2));
        dor.a(new dkv((dkw) this.q, 0));
    }

    @Override // defpackage.dil
    public final void j(int i) {
        if (this.c.N() && i != -1) {
            this.o.c(3);
            r(this.g, i, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TreeSet l() {
        Display[] displays;
        if (this.u == null) {
            return new TreeSet(Arrays.asList(0));
        }
        TreeSet treeSet = new TreeSet();
        for (Display display : this.u.getDisplays()) {
            if (display.isValid() && display.getState() == 2) {
                treeSet.add(Integer.valueOf(display.getDisplayId()));
            }
        }
        if (!this.c.W()) {
            for (Display display2 : this.u.getDisplays("android.hardware.display.category.PRESENTATION")) {
                treeSet.remove(Integer.valueOf(display2.getDisplayId()));
            }
        }
        return treeSet;
    }

    public final void m() {
        this.b.e(dkc.ACTIVE_HIDDEN);
        if (this.c.O()) {
            this.q.d(0);
        }
    }
}
