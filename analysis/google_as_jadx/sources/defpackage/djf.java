package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: djf  reason: default package */
/* loaded from: classes.dex */
public final class djf extends dit implements djy, cxc, crc, clw {
    public static final lph B = flc.a;
    RecyclerView C;
    public final boolean D;
    public final int E;
    public final Optional F;
    public dmf G;
    private lg I;
    private LinearLayoutManager J;
    private final Supplier K;
    private final djl L;
    private final djp M;
    private final Optional N;
    private final AtomicReference O;
    private Optional P;
    private Optional Q;

    public djf(Context context, cji cjiVar, dkd dkdVar, dkr dkrVar, dhx dhxVar, ftc ftcVar, nzn nznVar, djq djqVar, dki dkiVar, din dinVar, djl djlVar, boolean z, Optional optional, Optional optional2, Supplier supplier, Optional optional3, mar marVar, cnt cntVar, int i, cpc cpcVar) {
        super(true != z ? 3 : 4, context, cjiVar, dkdVar, dkrVar, ftcVar, nznVar, djqVar, dkiVar, dinVar, marVar, cntVar, cpcVar);
        this.O = new AtomicReference(Locale.US);
        this.P = Optional.empty();
        this.Q = Optional.empty();
        this.L = djlVar;
        this.D = z;
        this.F = optional;
        this.K = supplier;
        this.M = new djp(context, djlVar, dhxVar);
        this.P = optional3;
        this.N = optional2;
        this.E = i;
    }

    private final void an(final List list) {
        if (((lmc) list).c <= 0) {
            ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "maybeGeneratePredictions", 604, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::maybeGeneratePredictions(): needs at least one caption to based predictions upon.");
        } else {
            this.Q.ifPresent(new Consumer() { // from class: djc
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cpa) obj).c((chu) hgz.v(list), new diy(djf.this, 5));
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
    }

    private final void ao(Locale locale) {
        if (!locale.equals(this.O.getAndSet(locale))) {
            ap(locale);
        }
        this.F.ifPresent(new diy(locale, 1));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, crk] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, maq] */
    private final void ap(Locale locale) {
        if (this.P.isPresent()) {
            this.Q.ifPresent(new dix(0));
            nzn nznVar = (nzn) this.P.get();
            ?? r1 = nznVar.b;
            Optional of = Optional.of(new dfc((Context) nznVar.c, nznVar.a, r1, locale));
            this.Q = of;
            of.ifPresent(new dix(2));
            return;
        }
        this.Q = Optional.empty();
    }

    @Override // defpackage.dit
    protected final Optional A() {
        return Optional.empty();
    }

    @Override // defpackage.dit
    protected final Optional B() {
        return Optional.empty();
    }

    @Override // defpackage.dit
    protected final Optional C() {
        return Optional.empty();
    }

    @Override // defpackage.dit
    protected final Optional D() {
        return Optional.empty();
    }

    @Override // defpackage.dit
    public final void G() {
        int b = this.L.b() - 1;
        if (b < 0) {
            return;
        }
        dje djeVar = new dje(this.H);
        this.I = djeVar;
        djeVar.a = b;
        this.J.aV(djeVar);
    }

    @Override // defpackage.dit
    public final void H() {
        if (this.D && this.F.isPresent()) {
            return;
        }
        super.H();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final void K() {
        if (this.D && this.F.isPresent()) {
            al(1);
        }
    }

    @Override // defpackage.dit, defpackage.dmc
    public final void L() {
        super.L();
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onCreate", 138, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onCreate()");
        RecyclerView recyclerView = (RecyclerView) this.n.findViewById(R.id.call_recycler_view);
        this.C = recyclerView;
        recyclerView.U(this.L);
        RecyclerView recyclerView2 = this.C;
        recyclerView2.t = true;
        recyclerView2.am();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        this.J = linearLayoutManager;
        linearLayoutManager.r(this.D);
        this.C.V(this.J);
        this.C.q(new djd(this));
        this.G = new dmf(this.l, this.n);
        this.F.ifPresent(new dix(3));
        if (this.D) {
            this.F.ifPresent(new diy(this, 0));
            this.n.setOnTouchListener(new View.OnTouchListener() { // from class: diz
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() == 4) {
                        djf djfVar = djf.this;
                        if (!a.m(djfVar.e.h.a(), true)) {
                            if (djfVar.D && djfVar.F.isPresent()) {
                                djfVar.al(2);
                            }
                            djfVar.F.ifPresent(new dix(5));
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.N.ifPresent(new diy(this, 2));
            ap(Locale.US);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final boolean V() {
        if (this.F.isEmpty() && this.g.u()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dit, defpackage.dmc
    public final void W(int i) {
        super.W(i);
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onDestroy", 213, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onDestroy()");
        this.F.ifPresent(new dix(8));
    }

    @Override // defpackage.dit
    protected final void X() {
        Optional.empty();
    }

    @Override // defpackage.djy
    public final void Z(int i) {
        this.C.setBackgroundColor(i);
        this.F.ifPresent(new dja(i, 2));
    }

    @Override // defpackage.djy
    public final void aa(int i) {
        djl djlVar = this.L;
        if (djlVar != null) {
            djlVar.g = i;
            djlVar.o();
        }
        this.F.ifPresent(new dja(i, 0));
    }

    @Override // defpackage.djy
    public final void ab(final float f) {
        djl djlVar = this.L;
        if (djlVar != null) {
            djlVar.h = f;
            djlVar.o();
        }
        this.o.setTextSize(0, f);
        this.F.ifPresent(new Consumer() { // from class: diw
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lph lphVar = djf.B;
                ((dme) obj).b().ab(f);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.djy
    public final void ac(Typeface typeface) {
        djl djlVar = this.L;
        if (djlVar != null) {
            djlVar.f = typeface;
            djlVar.o();
        }
        this.F.ifPresent(new diy(typeface, 3));
    }

    @Override // defpackage.dkq
    public final void ad(chu chuVar) {
        chu chuVar2;
        hgz.aa(chuVar.j().a());
        djp djpVar = this.M;
        if (chuVar.j() == chq.TRANSCRIPTION) {
            chuVar2 = djpVar.b(chuVar);
            djpVar.h((chp) chuVar, ((djo) djpVar.c.removeLast()).b);
        } else {
            chuVar2 = chuVar;
        }
        djh c = djpVar.c(chuVar2, false);
        djl djlVar = djpVar.b;
        djlVar.v(djlVar.b() - 1, c);
        G();
        an(lgq.m(chuVar));
    }

    @Override // defpackage.dkq
    public final void ae(chu chuVar) {
        this.M.g(chuVar);
        G();
        an(lgq.m(chuVar));
    }

    @Override // defpackage.dmc
    public final void af() {
        super.af();
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onPause", 253, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onPause()");
    }

    @Override // defpackage.dmc
    public final void ag() {
        super.ag();
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onResume", 226, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onResume()");
        djp djpVar = this.M;
        djl djlVar = djpVar.b;
        int b = djlVar.b();
        if (b != 0) {
            djlVar.d.clear();
            djlVar.e.clear();
            djlVar.r(0, b);
        }
        int i = 1;
        djpVar.f = 1;
        djpVar.d = true;
        djp djpVar2 = this.M;
        if (true == this.D) {
            i = 2;
        }
        djpVar2.e = i;
        if (this.g.x()) {
            djp djpVar3 = this.M;
            djg a = djh.a();
            a.a = djpVar3.a(djpVar3.a.getString(R.string.captions_live_caption_name));
            a.d(17);
            djpVar3.b.f(a.a());
        }
        final djp djpVar4 = this.M;
        Collection.EL.forEach(this.f.a(), new Consumer() { // from class: djn
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                djp.this.g((chu) obj);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.dmc
    public final void ah() {
        super.ah();
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onStart", 220, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onStart()");
    }

    @Override // defpackage.dmc
    public final void ai() {
        super.ai();
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onStop", 259, "CallCaptionOverlayLifecycleOwner.java")).s("CallCaptionOverlayLifecycleOwner::onStop()");
    }

    @Override // defpackage.dkh
    public final void aj() {
        this.F.ifPresent(new dix(4));
    }

    public final void ak(final List list) {
        dor.a(new Runnable() { // from class: djb
            @Override // java.lang.Runnable
            public final void run() {
                List list2 = list;
                if (list2 == null) {
                    ((lpe) ((lpe) djf.B.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "updateSmartReplyPredictionsList", 620, "CallCaptionOverlayLifecycleOwner.java")).s("updateSmartReplyPredictionsList(): predictions are null!");
                    return;
                }
                djf djfVar = djf.this;
                djfVar.F.ifPresent(new diy(list2, 4));
            }
        });
    }

    public final void al(int i) {
        this.G.a(i);
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onDestinationLanguageChanged", 559, "CallCaptionOverlayLifecycleOwner.java")).v("onDestinationLanguageChanged(): destinationLanguage %s", locale);
    }

    @Override // defpackage.cxc
    public final void e() {
        this.e.c(true);
        Q(null);
        K();
        ((Optional) this.K.get()).ifPresent(new dix(6));
    }

    @Override // defpackage.cxc
    public final void h() {
        E();
        P();
        ((Optional) this.K.get()).ifPresent(new dix(7));
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onUserSelectedAudioLanguageChanged", 534, "CallCaptionOverlayLifecycleOwner.java")).v("onUserSelectedAudioLanguageChanged(): activeAudioLanguage %s", locale);
        ao(locale);
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        ((lpe) ((lpe) B.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "onDetectedAudioLanguageChanged", 545, "CallCaptionOverlayLifecycleOwner.java")).G("OverlayLifecycleOwner::onDetectedAudioLanguageChanged(): Detected: %s, switch %s", optional, dziVar);
        if (!optional.isEmpty()) {
            if (dziVar != dzi.SWITCH_SUCCEEDED && dziVar != dzi.NO_SWITCH_ALREADY_DETECTED) {
                return;
            }
            ao((Locale) optional.get());
        }
    }

    @Override // defpackage.crc
    public final void l(chq chqVar, Instant instant, int i) {
        lgq l;
        this.L.l(chqVar, instant, i);
        if (chqVar == chq.SYSTEM_MESSAGE) {
            boolean z = true;
            this.F.ifPresent(new dja(i, 1));
            if (i == 100) {
                if (this.Q.isPresent()) {
                    dfc dfcVar = (dfc) this.Q.get();
                    if (!dfcVar.e()) {
                        ((lpe) ((lpe) dfc.a.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl", "getSmartReplySuggestionsAfterSystemMessage", 207, "PredictionsManagerImpl.java")).s("PredictionsManagerImpl failed to initialize.");
                        int i2 = lgq.d;
                        l = lmc.a;
                    } else {
                        l = lgq.l(ws.s(dfcVar.c, dfcVar.f).getStringArray(R.array.call_captions_typing_predictions_post_system_message));
                    }
                    ak(l);
                }
                i = 100;
            }
            dki dkiVar = this.g;
            ViewGroup viewGroup = this.n;
            if (i != 100) {
                z = false;
            }
            dkiVar.t(viewGroup, z);
        }
    }

    @Override // defpackage.cxc
    public final void m() {
        ((Optional) this.K.get()).ifPresent(new dix(1));
    }

    @Override // defpackage.cxc
    public final void n(chu chuVar) {
        ((Optional) this.K.get()).ifPresent(new diy(chuVar, 6));
    }

    @Override // defpackage.cxc
    public final void o(int i) {
        ((Optional) this.K.get()).ifPresent(new dja(i, 3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, dme] */
    @Override // defpackage.dit
    public final int p(dkb dkbVar) {
        ?? r0;
        float p = super.p(dkbVar);
        if (this.D && this.F.isPresent()) {
            p = this.F.get().k() ? r0.a() : p + this.H.getResources().getDimension(R.dimen.call_typing_box_height);
        }
        return (int) p;
    }

    @Override // defpackage.dit
    protected final int q() {
        this.g.A();
        return R.id.captions_calls_box_content;
    }

    @Override // defpackage.dit, defpackage.dkh
    public final int r() {
        dkb dkbVar = (dkb) this.e.f.a();
        if (dkbVar != null && !a.m(dkbVar, dkb.a)) {
            return p(dkbVar);
        }
        ((lpe) ((lpe) B.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionOverlayLifecycleOwner", "getDefaultCaptionsBoxHeightForCurrentState", 502, "CallCaptionOverlayLifecycleOwner.java")).s("getDefaultCaptionsBoxHeightForCurrentState(): Size is null or init, using normal");
        return p(this.A.O());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final int s() {
        return this.z.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final int u() {
        int i;
        int i2 = dmf.a;
        if (true != this.D) {
            i = 0;
        } else {
            i = 262144;
        }
        return i | 524328;
    }

    @Override // defpackage.dit
    protected final ViewGroup v() {
        return (ViewGroup) this.n.findViewById(this.g.b());
    }

    @Override // defpackage.dit
    protected final ViewGroup w() {
        return (ViewGroup) LayoutInflater.from(this.H).inflate(this.g.a(), (ViewGroup) null);
    }

    @Override // defpackage.dit
    protected final TextView x() {
        return (TextView) ((LinearLayout) LayoutInflater.from(this.H).inflate(R.layout.call_item, (ViewGroup) null)).findViewById(R.id.captions_text);
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final void f() {
    }

    @Override // defpackage.clw
    public final void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.dit
    protected final djy y() {
        return this;
    }

    @Override // defpackage.clo
    public final /* synthetic */ void aY(lgy lgyVar) {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }
}
