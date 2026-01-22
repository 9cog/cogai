package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dlz  reason: default package */
/* loaded from: classes.dex */
public final class dlz extends dit implements djy, clw {
    public static final /* synthetic */ int B = 0;
    private static final lph C = flc.a;
    private final dhx D;
    private final cji E;
    private final cpc F;
    private final Optional G;
    private final Optional I;
    private int J;
    private int K;
    private int L;
    private SpannableString M;

    public dlz(Context context, cji cjiVar, dkd dkdVar, dkr dkrVar, dhx dhxVar, ftc ftcVar, nzn nznVar, dmb dmbVar, dki dkiVar, din dinVar, mar marVar, cnt cntVar, cpc cpcVar, Optional optional, Optional optional2) {
        super(1, context, cjiVar, dkdVar, dkrVar, ftcVar, nznVar, dmbVar, dkiVar, dinVar, marVar, cntVar, cpcVar);
        this.J = Integer.MIN_VALUE;
        this.D = dhxVar;
        this.E = cjiVar;
        this.F = cpcVar;
        this.G = optional;
        this.I = optional2;
        ((lpe) ((lpe) C.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/MediaCaptionOverlayLifecycleOwner", "<init>", 107, "MediaCaptionOverlayLifecycleOwner.java")).s("MediaCaptionOverlayLifecycleOwner()");
    }

    private final ScrollView e() {
        ViewGroup viewGroup = this.n;
        q();
        return (ScrollView) viewGroup.findViewById(R.id.captions_scroll_view);
    }

    private final void h() {
        boolean z;
        boolean z2;
        abl ablVar = this.e.f;
        List a = this.f.a();
        dkb dkbVar = (dkb) ablVar.a();
        if (a == null) {
            ((lpe) ((lpe) C.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/MediaCaptionOverlayLifecycleOwner", "updateCaptionsTextView", 232, "MediaCaptionOverlayLifecycleOwner.java")).s("updateCaptionsTextView(): Unexpected null captions");
            return;
        }
        TextView textView = this.o;
        final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.g.x()) {
            if (this.M == null) {
                SpannableString spannableString = new SpannableString(String.valueOf(this.H.getResources().getString(R.string.captions_live_caption_name)).concat("\n"));
                l(spannableString);
                spannableString.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableString.length(), 33);
                this.M = spannableString;
            }
            spannableStringBuilder.append((CharSequence) this.M);
        }
        int size = a.size();
        int size2 = a.size() - 1;
        while (true) {
            if (size2 >= 0) {
                if (((chu) a.get(size2)).j() != chq.CONTEXT_SWITCH) {
                    break;
                }
                size2--;
            } else {
                size2 = -1;
                break;
            }
        }
        if (size2 != -1) {
            Optional empty = Optional.empty();
            for (int i = 0; i < size; i++) {
                final chu chuVar = (chu) a.get(i);
                if (m(chuVar, this.E.O())) {
                    if (this.F.I() && this.F.H()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.F.J() && this.F.H()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String a2 = this.D.a(chuVar, z, z2);
                    if (!TextUtils.isEmpty(a2)) {
                        empty.ifPresent(new Consumer() { // from class: dlx
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                chq chqVar = (chq) obj;
                                int i2 = dlz.B;
                                SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                                if (chqVar == chq.TRANSCRIPTION && chu.this.j() == chq.TRANSCRIPTION) {
                                    spannableStringBuilder2.append((CharSequence) " ");
                                } else {
                                    spannableStringBuilder2.append((CharSequence) "\n");
                                }
                            }

                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        spannableStringBuilder.append((CharSequence) a2);
                        empty = Optional.of(chuVar.j());
                    }
                } else {
                    spannableStringBuilder.append((CharSequence) this.D.b(chuVar));
                }
                if (chuVar.j() == chq.CONTEXT_SWITCH) {
                    if (!this.A.Q(dkbVar)) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    } else if (this.A.Q(dkbVar) && i < size - 1) {
                        spannableStringBuilder.clear();
                    }
                } else if (i < size - 1 && i < size2 && !m(chuVar, this.E.O())) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
            }
        }
        textView.setText(spannableStringBuilder);
        int lineCount = this.o.getLineCount();
        if (this.K != lineCount) {
            this.K = lineCount;
            if (e().getVisibility() == 0 && this.L < 2) {
                this.e.d(z(false));
                this.L++;
            }
        }
        G();
    }

    private final void l(SpannableString spannableString) {
        spannableString.setSpan(new ForegroundColorSpan(ws.n(this.J)), 0, spannableString.length(), 33);
    }

    private static boolean m(chu chuVar, boolean z) {
        if (!z) {
            return false;
        }
        if (chuVar.j() == chq.TRANSCRIPTION || chuVar.j() == chq.SOUND_EVENT) {
            return true;
        }
        if (chuVar.j() != chq.SONG_EVENT) {
            return false;
        }
        return true;
    }

    @Override // defpackage.dit
    protected final Optional A() {
        return Optional.of((ImageButton) this.n.findViewById(R.id.captions_change_display_button));
    }

    @Override // defpackage.dit
    protected final Optional B() {
        return Optional.ofNullable(this.n.findViewWithTag(this.H.getString(R.string.drag_bar_tag)));
    }

    @Override // defpackage.dit
    protected final Optional C() {
        return this.I.map(new Function() { // from class: dlw
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                dor dorVar = (dor) obj;
                return dor.d(dlz.this.n);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    @Override // defpackage.dit
    protected final Optional D() {
        return Optional.ofNullable(this.n.findViewWithTag(this.H.getString(R.string.live_transcribe_icon_tag)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final void G() {
        if (this.u == 1 && e().getVisibility() == 0 && !a.m(this.e.h.a(), true)) {
            e().fullScroll(130);
        }
    }

    @Override // defpackage.dit, defpackage.dmc
    public final void L() {
        super.L();
        this.J = ws.n(16842806);
        this.G.ifPresent(new Consumer() { // from class: dly
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((clx) obj).t(dlz.this);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final void N(dkb dkbVar) {
        h();
        super.N(dkbVar);
    }

    @Override // defpackage.dit
    public final void Q(dkp dkpVar) {
        super.Q(dkpVar);
        e().setOnTouchListener(dkpVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final boolean V() {
        return this.g.u();
    }

    @Override // defpackage.dit
    protected final void X() {
        Optional.ofNullable((ViewGroup) this.n.findViewById(this.g.f()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final void Y() {
        this.g.F();
    }

    @Override // defpackage.djy
    public final void Z(int i) {
        this.o.setBackgroundColor(i);
    }

    @Override // defpackage.djy
    public final void aa(int i) {
        this.J = i;
        SpannableString spannableString = this.M;
        if (spannableString != null) {
            l(spannableString);
        }
        this.o.setTextColor(i);
    }

    @Override // defpackage.djy
    public final void ab(float f) {
        this.o.setTextSize(0, f);
    }

    @Override // defpackage.djy
    public final void ac(Typeface typeface) {
        this.o.setTypeface(typeface);
    }

    @Override // defpackage.dkq
    public final void ad(chu chuVar) {
        h();
    }

    @Override // defpackage.dkq
    public final void ae(chu chuVar) {
        this.f.d(50);
        h();
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
        this.L = 0;
    }

    @Override // defpackage.clw
    public final void f() {
        this.L = 0;
    }

    @Override // defpackage.clw
    public final void g() {
        this.L = 0;
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        this.L = 0;
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        if (dziVar == dzi.SWITCH_SUCCEEDED) {
            this.L = 0;
        }
    }

    @Override // defpackage.dit
    protected final int q() {
        this.g.D();
        return R.id.captions_scroll_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final int s() {
        Integer num;
        int i;
        if (am()) {
            num = (Integer) this.e.n.a();
        } else {
            num = (Integer) this.e.m.a();
        }
        if (num == null) {
            jzm jzmVar = this.z;
            boolean am = am();
            dki dkiVar = this.g;
            Context context = this.H;
            int d = dkiVar.d(context);
            int i2 = jzmVar.i() - ((d + jzmVar.l(((nzn) jzmVar.c).O())) + dkiVar.c(context));
            if (am) {
                i = i2 - jzmVar.e(16);
            } else {
                i = i2 / 2;
            }
            num = Integer.valueOf(i);
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.dit
    public final int u() {
        return 8;
    }

    @Override // defpackage.dit
    protected final ViewGroup v() {
        dki dkiVar = this.g;
        ViewGroup viewGroup = this.n;
        dkiVar.C();
        return (ViewGroup) viewGroup.findViewById(R.id.captions_box);
    }

    @Override // defpackage.dit
    protected final ViewGroup w() {
        return (ViewGroup) LayoutInflater.from(this.H).inflate(this.g.e(), (ViewGroup) null);
    }

    @Override // defpackage.dit
    protected final TextView x() {
        dki dkiVar = this.g;
        ViewGroup viewGroup = this.n;
        dkiVar.E();
        return (TextView) viewGroup.findViewById(R.id.captions_text);
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.dkh
    public final void aj() {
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
