package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.support.v7.widget.RecyclerView;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dnn  reason: default package */
/* loaded from: classes.dex */
public final class dnn implements dki {
    public static final lph a = flc.a;
    private static final lhz p = lhz.J(Integer.valueOf((int) R.id.captions_box_main_container), Integer.valueOf((int) R.id.multilang_top_bar));
    public final clx b;
    public final cpc c;
    public final Executor d;
    public final cnt e;
    public dmq f;
    public final Optional i;
    public final dmm o;
    private final dle q;
    private final mar r;
    private dnk s;
    private final cji v;
    private final Optional w;
    public final AtomicBoolean g = new AtomicBoolean(true);
    private final AtomicBoolean t = new AtomicBoolean(false);
    private final AtomicBoolean u = new AtomicBoolean(false);
    public final AtomicReference h = new AtomicReference(Locale.US);
    dnm j = dnm.UNINITIALIZED;
    public Optional k = Optional.empty();
    public Optional l = Optional.empty();
    private Optional x = Optional.empty();
    private Optional y = Optional.empty();
    private Set z = lmi.a;
    private Optional A = Optional.empty();
    public Optional m = Optional.empty();
    private Optional B = Optional.empty();
    Optional n = Optional.empty();

    public dnn(dle dleVar, clx clxVar, cpc cpcVar, cji cjiVar, Optional optional, mar marVar, Executor executor, Optional optional2, cnt cntVar) {
        this.q = dleVar;
        this.b = clxVar;
        this.c = cpcVar;
        this.d = executor;
        this.r = marVar;
        this.v = cjiVar;
        this.w = optional;
        this.o = new dmm(dleVar.a(), cjiVar);
        this.i = optional2;
        this.e = cntVar;
    }

    public static final void ab(ViewGroup viewGroup, Locale locale) {
        String b = clu.b(locale);
        ((TextView) viewGroup.findViewById(R.id.asr_dropdown)).setText(b);
        ((TextView) aj(viewGroup).findViewById(R.id.multilang_dropdown_source_language)).setText(b);
        ((TextView) ak(viewGroup).findViewById(R.id.multilang_overflow_dropdown_source_language)).setText(b);
    }

    private final int ac() {
        if (this.v.M()) {
            return R.layout.captions_box_multilang_v2;
        }
        return R.layout.captions_box_multilang;
    }

    private final void ad(int i, dnl dnlVar, Consumer consumer) {
        af(dnlVar.a, i, dnlVar, consumer);
    }

    private final void ae(View view, final dnl dnlVar, final Consumer consumer) {
        view.setOnClickListener(new View.OnClickListener() { // from class: dmu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                lph lphVar = dnn.a;
                Consumer.this.accept(dnlVar);
            }
        });
        if (!(view instanceof Button) && !(view instanceof ImageButton)) {
            this.z.add(view);
        }
    }

    private final void af(ViewGroup viewGroup, int i, dnl dnlVar, Consumer consumer) {
        ae(viewGroup.findViewById(i), dnlVar, consumer);
    }

    private final void ag(ViewGroup viewGroup) {
        dor.a(new dms(this, (Object) viewGroup, 2));
    }

    private final boolean ah(dmm dmmVar) {
        if (!this.v.S() && this.u.get() && dmmVar.b() <= 1) {
            return true;
        }
        return false;
    }

    private static final void ai(final ViewGroup viewGroup, final int i) {
        Collection.EL.forEach(p, new Consumer() { // from class: dnd
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lph lphVar = dnn.a;
                View findViewById = viewGroup.findViewById(((Integer) obj).intValue());
                if (findViewById != null && findViewById.getBackground() != null) {
                    findViewById.getBackground().setAlpha(i);
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    private static final ViewGroup aj(ViewGroup viewGroup) {
        return (ViewGroup) viewGroup.findViewById(R.id.multilang_initial_dropdowns_container);
    }

    private static final ViewGroup ak(ViewGroup viewGroup) {
        return (ViewGroup) viewGroup.findViewById(R.id.multilang_overflow_menu);
    }

    private static final void al(dnl dnlVar) {
        dnlVar.a.findViewById(R.id.multilang_initial_dropdowns_done_button).setEnabled(true);
    }

    @Override // defpackage.dki
    public final Iterable B() {
        return lhz.G(this.z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v41, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, java.lang.Object] */
    @Override // defpackage.dki
    public final void G(ViewGroup viewGroup, int i, dkh dkhVar, div divVar) {
        dnl dnlVar = new dnl(viewGroup, i, dkhVar, divVar);
        dnk dnkVar = new dnk(this, dnlVar);
        this.s = dnkVar;
        this.b.t(dnkVar);
        this.z = new HashSet();
        ad(R.id.asr_dropdown, dnlVar, new dmr(this, 14));
        ad(R.id.multilang_top_bar_overflow_button, dnlVar, new dmr(this, 5));
        ad(R.id.language_picker_done_button, dnlVar, new dmr(this, 6));
        ad(R.id.more_languages_button, dnlVar, new dmr(this, 7));
        if (this.v.V() && dnlVar.a.findViewById(R.id.live_transcribe_button) != null) {
            ad(R.id.live_transcribe_button, dnlVar, new dmr(this, 8));
        }
        if (Z()) {
            this.i.isPresent();
            if (this.n.isEmpty()) {
                Optional of = Optional.of(new dnj(this, dnlVar));
                this.n = of;
                this.c.n(of.get());
            }
            this.B = Optional.of(new dms(this, (Object) dnlVar, 0));
            Optional optional = this.i;
            ViewGroup viewGroup2 = dnlVar.a;
            optional.get();
            ImageView d = dor.d(viewGroup2);
            if (d != null) {
                ae(d, dnlVar, new dmr(this, 9));
                wt.f(d, xp.a, dnlVar.a.getContext().getString(R.string.ec_toggle_action), null);
            }
        }
        if (this.v.M()) {
            ad(R.id.caption_preferecne_button, dnlVar, new dmr(this, 10));
        }
        af(aj(dnlVar.a), R.id.multilang_dropdown_source_language, dnlVar, new dmr(this, 11));
        af(ak(dnlVar.a), R.id.multilang_overflow_dropdown_source_language, dnlVar, new dmr(this, 11));
        ad(R.id.multilang_initial_dropdowns_done_button, dnlVar, new dmr(this, 15));
        ad(R.id.multilang_initial_dropdowns_cancel_button, dnlVar, new dmr(this, 16));
        ad(R.id.overflow_done_button, dnlVar, new dmr(this, 17));
        ad(R.id.background_transparency_switch_click_area, dnlVar, new dmr(this, 1));
        ad(R.id.overflow_captions_settings_link_click_area, dnlVar, new dmr(this, 0));
        ad(R.id.downloading_chip, dnlVar, new dmr(this, 2));
        ad(R.id.download_detected_language_button, dnlVar, new dmr(this, 3));
        ad(R.id.download_chip_dismiss, dnlVar, new dmr(this, 4));
        this.o.f = new dni(this, dnlVar);
        this.f = new dmq(H(), dnlVar.a, dnlVar.c, H().getResources().getDimensionPixelSize(R.dimen.language_bar_height_with_additional_padding));
        wt.a(dnlVar.a, H().getString(R.string.captions_a11y_label_reveal_language_bar), new yb() { // from class: dnc
            @Override // defpackage.yb
            public final boolean a(View view) {
                dnn dnnVar = dnn.this;
                dmq dmqVar = dnnVar.f;
                if (dmqVar != null) {
                    dmqVar.f();
                    dnnVar.f.a();
                    return true;
                }
                return true;
            }
        });
        this.A = Optional.of(new dms(this, (Object) dnlVar, 8));
        if (Z()) {
            this.i.ifPresent(new dne(this, dnlVar, 1));
        }
        O(dnlVar);
        ag(viewGroup);
    }

    public final Context H() {
        return this.q.a();
    }

    public final void I(dnl dnlVar) {
        switch (this.j.ordinal()) {
            case Barcode.PRODUCT /* 5 */:
            case Barcode.TEXT /* 7 */:
            case Barcode.WIFI /* 9 */:
            case Barcode.GEO /* 10 */:
                O(dnlVar);
                return;
            case Barcode.SMS /* 6 */:
            case 8:
                P(dnm.OVERFLOW_ONLY_ASR, dnlVar);
                return;
            default:
                L("finalizeLanguagePicking");
                return;
        }
    }

    public final void J(dnl dnlVar) {
        aa(dnlVar, H().getString(R.string.language_picker_title_captions_language), dnlVar.e, null);
    }

    public final void K(dnl dnlVar) {
        int ordinal = this.j.ordinal();
        if (ordinal != 5 && ordinal != 6) {
            L("launchLanguagePickerActivityForCurrentState");
        } else {
            J(dnlVar);
        }
    }

    public final void L(String str) {
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "logUnexpectedState", 1555, "MultilangCaptionsBoxLayoutHelper.java")).G("MultilangCaptionsBoxLayoutHelper::%s(): Unexpected event at state %s", str, this.j.name());
    }

    public final void M(dnl dnlVar) {
        if (this.w.isEmpty()) {
            return;
        }
        this.r.d(new dms(this, (Object) dnlVar, 1), 200L, TimeUnit.MILLISECONDS);
    }

    public final void N(boolean z) {
        if (this.f != null) {
            int ordinal = this.j.ordinal();
            if (ordinal != 1 && ordinal != 2) {
                return;
            }
            if (z) {
                this.f.f();
            } else {
                dmq dmqVar = this.f;
                if (!dmqVar.c.isAttachedToWindow()) {
                    ((lpe) ((lpe) dmq.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/LanguageBarAnimator", "surfaceTopBarImmediately", 127, "LanguageBarAnimator.java")).s("surfaceTopBarImmediately(): Called when rootView isn't attached, ignoring");
                } else {
                    if (dmqVar.d.getVisibility() != 0) {
                        dmqVar.d.setVisibility(0);
                        dmqVar.d.setAlpha(1.0f);
                        ViewGroup.LayoutParams layoutParams = dmqVar.e.getLayoutParams();
                        layoutParams.height = dmqVar.i.r();
                        dmqVar.e.setLayoutParams(layoutParams);
                    }
                    if (((Boolean) dmqVar.k.get()).booleanValue()) {
                        dmqVar.d();
                    }
                }
            }
            this.f.b();
        }
    }

    public final void O(dnl dnlVar) {
        if (dnlVar.f) {
            P(dnm.DETECTED_LANGUAGE_NEEDS_DOWNLOAD_ASR_ONLY, dnlVar);
        } else {
            P(dnm.CAPTIONS_ONLY_ASR_WITHOUT_CHIP, dnlVar);
        }
    }

    public final void P(dnm dnmVar, dnl dnlVar) {
        int i;
        dnm dnmVar2;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "moveToState", 1274, "MultilangCaptionsBoxLayoutHelper.java")).G("MultilangCaptionsBoxLayoutHelper::moveToState(): %s -> %s", this.j.name(), dnmVar.name());
        dnm dnmVar3 = this.j;
        this.j = dnmVar;
        if (dnmVar3.a()) {
            this.w.isPresent();
        }
        if (dnlVar != null) {
            this.x.ifPresent(new dnb(1));
            cji cjiVar = this.v;
            ViewGroup viewGroup = dnlVar.a;
            View findViewById = viewGroup.findViewById(dnlVar.b);
            View findViewById2 = viewGroup.findViewById(R.id.multilang_top_bar);
            View findViewById3 = viewGroup.findViewById(R.id.multilang_top_bar_asr_title_layout);
            ViewGroup aj = aj(viewGroup);
            View findViewById4 = viewGroup.findViewById(R.id.inline_language_picker);
            ViewGroup ak = ak(viewGroup);
            View findViewById5 = viewGroup.findViewById(R.id.downloading_chip);
            View findViewById6 = viewGroup.findViewById(R.id.download_chip_dismiss);
            if (true != cjiVar.ai()) {
                i = 4;
            } else {
                i = 0;
            }
            findViewById6.setVisibility(i);
            ViewGroup viewGroup2 = dnlVar.a;
            View findViewById7 = viewGroup2.findViewById(R.id.multilang_chip_layout);
            View findViewById8 = viewGroup2.findViewById(R.id.download_detected_language_prompt);
            View findViewById9 = viewGroup2.findViewById(R.id.download_detected_language_prompt_after_dismissal);
            View findViewById10 = viewGroup2.findViewById(R.id.live_relay_voices_settings_info);
            View findViewById11 = viewGroup2.findViewById(R.id.resize_drag_bar);
            int visibility = findViewById2.getVisibility();
            for (View view : Arrays.asList(findViewById, findViewById2, findViewById3, aj, findViewById4, ak, findViewById5, findViewById7, findViewById8, findViewById9, findViewById11)) {
                if (view != null) {
                    view.setVisibility(8);
                }
            }
            int ordinal = this.j.ordinal();
            if (ordinal != 10) {
                if (ordinal != 11) {
                    switch (ordinal) {
                        case 1:
                            findViewById.setVisibility(0);
                            findViewById2.setVisibility(visibility);
                            findViewById3.setVisibility(0);
                            break;
                        case 2:
                            findViewById.setVisibility(0);
                            findViewById2.setVisibility(0);
                            findViewById3.setVisibility(0);
                            findViewById7.setVisibility(0);
                            break;
                        case 3:
                            aj.setVisibility(0);
                            break;
                        case 4:
                            ak.setVisibility(0);
                            break;
                        case Barcode.PRODUCT /* 5 */:
                        case Barcode.SMS /* 6 */:
                            if (!ah(this.o)) {
                                findViewById4.setVisibility(0);
                            }
                            if (this.t.get()) {
                                findViewById10.setVisibility(0);
                                break;
                            }
                            break;
                        default:
                            if (this.j.b()) {
                                findViewById5.setVisibility(0);
                                break;
                            }
                            break;
                    }
                } else {
                    findViewById2.setVisibility(0);
                    findViewById3.setVisibility(0);
                    findViewById9.setVisibility(0);
                }
            } else {
                findViewById2.setVisibility(0);
                findViewById3.setVisibility(0);
                findViewById8.setVisibility(0);
            }
            T(dnlVar.c);
            if (this.f != null && (dnmVar2 = this.j) != dnm.UNINITIALIZED) {
                int ordinal2 = dnmVar2.ordinal();
                if (ordinal2 != 2) {
                    if (ordinal2 == 10) {
                        this.f.f();
                        this.f.a();
                    }
                } else {
                    this.f.f();
                    this.f.b();
                }
            }
            dnm dnmVar4 = this.j;
            if (dnmVar4 != dnm.UNINITIALIZED && !dnmVar4.c()) {
                dnlVar.d.c();
            } else {
                dnlVar.d.d();
            }
            X(dnlVar);
            CompoundButton compoundButton = (CompoundButton) dnlVar.a.findViewById(R.id.background_transparency_switch);
            if (compoundButton != null) {
                compoundButton.setChecked(this.c.A());
            }
            int ordinal3 = this.j.ordinal();
            int i2 = 255;
            if (ordinal3 != 1 && ordinal3 != 2 && ordinal3 != 10 && ordinal3 != 11) {
                ai(dnlVar.a, 255);
            } else {
                View findViewById12 = dnlVar.a.findViewById(R.id.captions_text);
                if (findViewById12 != null) {
                    findViewById12.setBackgroundColor(0);
                }
                ViewGroup viewGroup3 = dnlVar.a;
                if (true == this.c.A()) {
                    i2 = 138;
                }
                ai(viewGroup3, i2);
            }
            int ordinal4 = dnmVar.ordinal();
            if (ordinal4 != 3) {
                if (ordinal4 != 5 && ordinal4 != 6) {
                    if (ordinal4 != 10) {
                        if (ordinal4 != 11) {
                            if (this.j.b()) {
                                ((TextView) dnlVar.a.findViewById(R.id.downloading_chip_title)).setText(H().getString(R.string.downloading_chip_title));
                                dnlVar.a.findViewById(R.id.download_progress_bar).setVisibility(0);
                                dnlVar.a.findViewById(R.id.download_error_icon).setVisibility(8);
                                Q(0L, 0L, dnlVar);
                                return;
                            }
                            return;
                        }
                        this.x = Optional.of(this.r.d(new dms(this, (Object) dnlVar, 4), dmq.b.toMillis(), TimeUnit.MILLISECONDS));
                        return;
                    }
                    M(dnlVar);
                    return;
                }
                ((TextView) dnlVar.a.findViewById(R.id.language_picker_title)).setText(H().getString(R.string.language_picker_title_captions_language));
                dmm dmmVar = this.o;
                ((RecyclerView) dnlVar.a.findViewById(R.id.language_picker_recycler_view)).U(dmmVar);
                if (ah(dmmVar)) {
                    K(dnlVar);
                }
                if (this.t.get()) {
                    Resources resources = H().getResources();
                    SpannedString spannedString = (SpannedString) resources.getText(R.string.captions_lang_picker_lr_voices_settings_info);
                    final String string = resources.getString(R.string.captions_lang_picker_lr_voices_settings_info_link);
                    Optional findFirst = DesugarArrays.stream((Annotation[]) spannedString.getSpans(0, spannedString.length(), Annotation.class)).filter(new Predicate() { // from class: dmx
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            lph lphVar = dnn.a;
                            return ((Annotation) obj).getValue().equals(string);
                        }
                    }).findFirst();
                    SpannableString spannableString = new SpannableString(spannedString);
                    spannableString.setSpan(new dng(this, dnlVar), spannedString.getSpanStart(findFirst.get()), spannedString.getSpanEnd(findFirst.get()), 0);
                    TextView textView = (TextView) dnlVar.a.findViewById(R.id.live_relay_voices_settings_info);
                    textView.setText(spannableString);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                this.b.k();
                return;
            }
            al(dnlVar);
        }
    }

    public final void Q(long j, long j2, dnl dnlVar) {
        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) dnlVar.a.findViewById(R.id.download_progress_bar);
        if (j2 <= 0) {
            circularProgressIndicator.setIndeterminate(true);
            circularProgressIndicator.f(0);
            return;
        }
        circularProgressIndicator.setIndeterminate(false);
        circularProgressIndicator.f(ws.p(H(), R.attr.colorSurfaceVariant));
        circularProgressIndicator.setProgress((int) ((j * 100) / j2), true);
    }

    public final void R(Locale locale, dnl dnlVar) {
        switch (this.j.ordinal()) {
            case Barcode.PRODUCT /* 5 */:
            case Barcode.SMS /* 6 */:
            case Barcode.TEXT /* 7 */:
            case 8:
            case Barcode.WIFI /* 9 */:
            case Barcode.GEO /* 10 */:
                Y(locale, dnlVar);
                return;
            default:
                L("onLanguagePicked");
                return;
        }
    }

    public final void S(final Locale locale, cre creVar, final dnl dnlVar, dnm dnmVar) {
        this.b.f(locale, creVar, Optional.of(new cln() { // from class: dmt
            @Override // defpackage.cln
            public final void a(final long j, final long j2) {
                final dnn dnnVar = dnn.this;
                final dnl dnlVar2 = dnlVar;
                dor.a(new Runnable() { // from class: dmv
                    @Override // java.lang.Runnable
                    public final void run() {
                        dnn.this.Q(j, j2, dnlVar2);
                    }
                });
            }
        }), Optional.of(new clm() { // from class: dmw
            @Override // defpackage.clm
            public final void a(int i) {
                dnn dnnVar = dnn.this;
                Locale locale2 = locale;
                dnl dnlVar2 = dnlVar;
                int i2 = i - 1;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((lpe) ((lpe) dnn.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "triggerLocaleDownload", 1218, "MultilangCaptionsBoxLayoutHelper.java")).v("triggerLocaleDownload(): ASR Download cancelled %s", locale2);
                        dor.a(new dms(dnnVar, (Object) dnlVar2, 6));
                        return;
                    }
                    ((lpe) ((lpe) dnn.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "triggerLocaleDownload", 1213, "MultilangCaptionsBoxLayoutHelper.java")).v("triggerLocaleDownload(): ASR DownloadFailed() %s", locale2);
                    dor.a(new dms(dnnVar, (Object) dnlVar2, 5));
                    return;
                }
                ((lpe) ((lpe) dnn.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "triggerLocaleDownload", 1209, "MultilangCaptionsBoxLayoutHelper.java")).s("triggerLocaleDownload(): ASR Download successful.");
                dor.a(new dmy(dnnVar, locale2, dnlVar2, 0));
            }
        }));
        P(dnmVar, dnlVar);
    }

    public final void T(dkh dkhVar) {
        int ordinal = this.j.ordinal();
        if (ordinal != 10) {
            if (ordinal != 11) {
                switch (ordinal) {
                    case 1:
                    case 2:
                        dkhVar.E();
                        return;
                    case 3:
                        dkhVar.F(H().getResources().getDimensionPixelSize(R.dimen.translate_box_height_with_initial_dropdowns));
                        return;
                    case 4:
                        dkhVar.F(H().getResources().getDimensionPixelSize(R.dimen.multilang_box_overflow_menu_height_without_preferences));
                        return;
                    case Barcode.PRODUCT /* 5 */:
                    case Barcode.SMS /* 6 */:
                        dmm dmmVar = this.o;
                        int i = 0;
                        if (!ah(dmmVar)) {
                            Resources resources = H().getResources();
                            int m = (int) ws.m(H(), R.attr.captionsBoxVerticalPadding);
                            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.translate_preference_views_additional_padding);
                            int dimensionPixelSize2 = m + m + dimensionPixelSize + dimensionPixelSize + resources.getDimensionPixelSize(R.dimen.language_picker_languages_top_margin) + resources.getDimensionPixelSize(R.dimen.translate_preference_views_title_height) + resources.getDimensionPixelSize(R.dimen.translate_preference_views_done_top_margin) + resources.getDimensionPixelSize(R.dimen.translate_outlined_button_height);
                            if (this.t.get()) {
                                Resources resources2 = H().getResources();
                                i = resources2.getDimensionPixelSize(R.dimen.translate_lr_voices_settings_info_height) + resources2.getDimensionPixelSize(R.dimen.translate_lr_voices_settings_info_bottom_margin) + resources2.getDimensionPixelSize(R.dimen.translate_lr_voices_settings_info_top_margin);
                            }
                            i = dimensionPixelSize2 + i + ((dmmVar.b() + 1) * resources.getDimensionPixelSize(R.dimen.language_picker_item_height));
                        }
                        dkhVar.F(i);
                        return;
                    default:
                        if (this.j.b()) {
                            dkhVar.F(H().getResources().getDimensionPixelSize(R.dimen.translate_box_downloading_chip_height));
                            return;
                        }
                        return;
                }
            }
            dkhVar.F(H().getResources().getDimensionPixelSize(R.dimen.download_detected_language_prompt_after_dismissal_box_height));
            return;
        }
        dkhVar.F(H().getResources().getDimensionPixelSize(R.dimen.download_detected_language_prompt_box_height));
    }

    public final void U(dnl dnlVar) {
        Locale locale = dnlVar.e;
        if (locale == null) {
            return;
        }
        ViewGroup viewGroup = dnlVar.a;
        String b = clu.b(locale);
        ((TextView) viewGroup.findViewById(R.id.download_detected_language_prompt_description)).setText(H().getString(R.string.download_detected_language_prompt_description_without_translate, b));
        ((TextView) viewGroup.findViewById(R.id.download_detected_language_button)).setText(H().getString(R.string.download_detected_language_button, b));
        this.w.isPresent();
    }

    public final void V(dnl dnlVar) {
        ViewGroup viewGroup = dnlVar.a;
        Locale locale = dnlVar.e;
        if (locale == null) {
            return;
        }
        ((TextView) viewGroup.findViewById(R.id.download_detected_language_prompt_after_dismissal_description)).setText(H().getString(R.string.download_detected_language_prompt_after_dismissal_description, clu.b(locale)));
    }

    public final void W(dnl dnlVar) {
        this.i.ifPresent(new dne(this, dnlVar, 0));
    }

    public final void X(dnl dnlVar) {
        View findViewById = dnlVar.a.findViewById(R.id.live_transcribe_button);
        if (findViewById != null) {
            int i = 8;
            if (this.v.V() && ws.x(H())) {
                i = 0;
            }
            findViewById.setVisibility(i);
        }
    }

    public final void Y(Locale locale, dnl dnlVar) {
        dnlVar.e = locale;
        dnlVar.f = false;
        al(dnlVar);
        this.b.o(locale);
        W(dnlVar);
    }

    public final boolean Z() {
        if (this.v.M() && this.v.O()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dki
    public final int a() {
        return ac();
    }

    public final void aa(dnl dnlVar, String str, Locale locale, Locale locale2) {
        Intent intent = new Intent();
        if (str != null) {
            intent.putExtra("picker_custom_title", str);
        }
        if (locale != null) {
            intent.putExtra("selected_language_name", clu.c(locale));
        }
        if (locale2 != null) {
            intent.putExtra("preselected_for_download_language_name", clu.c(locale2));
        }
        intent.putExtra("picker_launch_action", 4);
        intent.setFlags(268468224);
        intent.setClass(H(), AutoTranslateSettingLanguageActivity.class);
        dnlVar.d.a();
        H().startActivity(intent);
        this.b.l(new dne(this, dnlVar, 3));
    }

    @Override // defpackage.dki
    public final int b() {
        return R.id.captions_box;
    }

    @Override // defpackage.dki
    public final int c(Context context) {
        float m = ws.m(context, R.attr.captionsBoxVerticalPadding) + ws.m(context, R.attr.captionsBoxSurroundingMargin);
        if (this.j == dnm.CAPTIONS_ONLY_ASR_WITH_CHIP) {
            m += context.getResources().getDimensionPixelSize(R.dimen.translate_chip_top_margin) + context.getResources().getDimensionPixelSize(R.dimen.translate_chip_height);
        }
        int i = (int) m;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "getFooterHeightPixels", 248, "MultilangCaptionsBoxLayoutHelper.java")).E("getFooterHeightPixels(): Called at state %s, returning %d", this.j.name(), i);
        return i;
    }

    @Override // defpackage.dki
    public final int d(Context context) {
        dmq dmqVar;
        float m = ws.m(context, R.attr.captionsBoxVerticalPadding) + ws.m(context, R.attr.captionsBoxSurroundingMargin);
        if (this.j.c() && (dmqVar = this.f) != null) {
            int i = 0;
            if (dmqVar.g()) {
                int i2 = dmqVar.g;
                if (dmqVar.f.isPresent()) {
                    i = dmqVar.h;
                }
                i += i2;
            }
            m += i;
        }
        int i3 = (int) m;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "getHeaderHeightPixels", 232, "MultilangCaptionsBoxLayoutHelper.java")).E("getHeaderHeightPixels(): Called at state %s, returning %d", this.j.name(), i3);
        return i3;
    }

    @Override // defpackage.dki
    public final int e() {
        return ac();
    }

    @Override // defpackage.dki
    public final int f() {
        return R.id.captions_box_main_container;
    }

    @Override // defpackage.dki
    public final void g(long j) {
        dmq dmqVar = this.f;
        if (dmqVar != null) {
            dmqVar.k.set(true);
            dmqVar.e(j);
        }
    }

    @Override // defpackage.dki
    public final void h(String str) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onActivityStarted", 463, "MultilangCaptionsBoxLayoutHelper.java")).v("onActivityStarted: %s", str);
        this.l.ifPresent(new dmr(this, 12));
        this.y = Optional.of(str);
        this.k.ifPresent(new dnb(0));
    }

    @Override // defpackage.dki
    public final void i(String str) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onActivityStopped", 477, "MultilangCaptionsBoxLayoutHelper.java")).v("onActivityStopped: %s", str);
        if (!this.y.isEmpty() && ((String) this.y.get()).equals(str)) {
            this.y = Optional.empty();
            this.k.ifPresent(new dnb(3));
            this.l = Optional.of(this.r.e(new Callable() { // from class: dnf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    dnn dnnVar = dnn.this;
                    Optional empty = Optional.empty();
                    dnnVar.k = empty;
                    return empty;
                }
            }, 1L, TimeUnit.SECONDS));
            return;
        }
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onActivityStopped", 480, "MultilangCaptionsBoxLayoutHelper.java")).s("onActivityStopped: ignoring stop");
    }

    @Override // defpackage.dki
    public final void j(ViewGroup viewGroup, int i) {
        int i2;
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(R.id.captions_main_view_stub);
        if (i != 1) {
            if (i != 3) {
                if (i == 4) {
                    this.t.set(true);
                    this.u.set(true);
                    View findViewById = viewGroup.findViewById(R.id.multilang_top_bar_overflow_button);
                    if (findViewById != null) {
                        findViewById.setVisibility(8);
                    }
                    viewStub.setLayoutResource(R.layout.captions_calls_box_content);
                    viewStub.inflate();
                    return;
                }
                throw new UnsupportedOperationException(String.format("Overlay type %d is not currently supported for translate.", Integer.valueOf(i)));
            }
            this.t.set(false);
            this.u.set(true);
            viewStub.setLayoutResource(R.layout.captions_calls_box_content);
            viewStub.inflate();
            return;
        }
        this.t.set(false);
        this.u.set(false);
        if (true != this.v.M()) {
            i2 = R.layout.media_scroll_view;
        } else {
            i2 = R.layout.media_scroll_view_v2;
        }
        viewStub.setLayoutResource(i2);
        viewStub.inflate();
        if (Z()) {
            this.i.ifPresent(new dmr(viewGroup, 13));
        }
    }

    @Override // defpackage.dki
    public final void k() {
        if (this.f != null && v() && this.j == dnm.CAPTIONS_ONLY_ASR_WITHOUT_CHIP) {
            this.f.c();
            this.f.a();
        }
    }

    @Override // defpackage.dki
    public final void l() {
        dmq dmqVar = this.f;
        if (dmqVar != null) {
            dmqVar.a();
        }
    }

    @Override // defpackage.dki
    public final void m() {
        N(false);
        this.A.ifPresent(new dnb(2));
    }

    @Override // defpackage.dki
    public final void n() {
        this.d.execute(new dmz(this, 2));
    }

    @Override // defpackage.dki
    public final void p() {
        dmq dmqVar = this.f;
        if (dmqVar != null) {
            dmqVar.a();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // defpackage.dki
    public final void r(Boolean bool) {
        this.m = Optional.ofNullable(bool);
        if (this.B.isPresent()) {
            this.B.get().run();
        }
    }

    @Override // defpackage.dki
    public final void s(dkh dkhVar) {
        T(dkhVar);
    }

    @Override // defpackage.dki
    public final void t(ViewGroup viewGroup, boolean z) {
        if (this.g.getAndSet(z) != z) {
            ag(viewGroup);
        }
    }

    @Override // defpackage.dki
    public final /* synthetic */ boolean u() {
        return false;
    }

    @Override // defpackage.dki
    public final boolean v() {
        dmq dmqVar = this.f;
        if (dmqVar != null && dmqVar.g()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dki
    public final boolean w() {
        if (v() && this.j == dnm.CAPTIONS_ONLY_ASR_WITHOUT_CHIP) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dki
    public final boolean x() {
        return false;
    }

    @Override // defpackage.dki
    public final boolean y() {
        int ordinal = this.j.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, java.lang.Object] */
    @Override // defpackage.dki
    public final void z(int i) {
        if (i != 3) {
            P(dnm.UNINITIALIZED, null);
        }
        this.b.m(this.s);
        this.g.set(true);
        dmq dmqVar = this.f;
        if (dmqVar != null) {
            dmqVar.a();
            this.f = null;
        }
        this.t.set(false);
        if (Z()) {
            this.i.isPresent();
            if (this.n.isPresent()) {
                this.c.x(this.n.get());
                this.n = Optional.empty();
            }
        }
    }

    @Override // defpackage.dki
    public final void A() {
    }

    @Override // defpackage.dki
    public final void C() {
    }

    @Override // defpackage.dki
    public final void D() {
    }

    @Override // defpackage.dki
    public final void E() {
    }

    @Override // defpackage.dki
    public final /* synthetic */ void F() {
    }

    @Override // defpackage.dki
    public final void o() {
    }

    @Override // defpackage.dki
    public final /* synthetic */ void q() {
    }
}
