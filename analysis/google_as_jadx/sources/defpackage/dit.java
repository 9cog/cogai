package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.as.R;
import j$.time.Duration;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dit  reason: default package */
/* loaded from: classes.dex */
public abstract class dit extends dmc implements dkq, dkh {
    public static final lph a = flc.a;
    static final Duration b = Duration.ofSeconds(10);
    static final Duration c = Duration.ofSeconds(2);
    protected final nzn A;
    private final int B;
    private final mar C;
    private dkk D;
    private Optional E;
    private Optional F;
    private Optional G;
    private Optional I;
    private dkg J;
    private dig K;
    private final ftc L;
    public final cji d;
    public final dkd e;
    public final dkr f;
    public final dki g;
    public final cnt h;
    public final cpc i;
    public din j;
    public dkf k;
    public WindowManager l;
    public dmg m;
    public ViewGroup n;
    public TextView o;
    public ViewGroup p;
    public dkp q;
    public Optional r;
    public djz s;
    public dlc t;
    public int u;
    Optional v;
    public ViewPropertyAnimator w;
    public ViewPropertyAnimator x;
    public final div y;
    public jzm z;

    public dit(int i, Context context, cji cjiVar, dkd dkdVar, dkr dkrVar, ftc ftcVar, nzn nznVar, div divVar, dki dkiVar, din dinVar, mar marVar, cnt cntVar, cpc cpcVar) {
        super(context);
        this.r = Optional.empty();
        this.u = 0;
        this.v = Optional.empty();
        this.B = i;
        this.d = cjiVar;
        this.e = dkdVar;
        this.f = dkrVar;
        this.L = ftcVar;
        this.A = nznVar;
        this.y = divVar;
        this.g = dkiVar;
        this.j = dinVar;
        this.C = marVar;
        this.h = cntVar;
        this.i = cpcVar;
    }

    protected abstract Optional A();

    protected abstract Optional B();

    protected abstract Optional C();

    protected abstract Optional D();

    @Override // defpackage.dkh
    public final void E() {
        F(r());
    }

    @Override // defpackage.dkh
    public final void F(int i) {
        hgz.at(this.t);
        int min = Math.min(i, this.z.j());
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "animateToHeight", 790, "AbstractCaptionOverlayLifecycleOwner.java")).K("animateToHeight(): Animating from %d to %d. Line height: %d", Integer.valueOf(this.n.getHeight()), Integer.valueOf(min), Integer.valueOf(ftc.H(this.o)));
        this.t.a(min);
        this.F.ifPresent(new Consumer() { // from class: dib
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i2;
                View view = (View) obj;
                if (true != dit.this.g.w()) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                view.setVisibility(i2);
                ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateDragBarVisibility", 805, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateDragBarVisibility(): visibility:%d", i2);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        this.v.ifPresent(new die(0));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void G();

    /* JADX INFO: Access modifiers changed from: protected */
    public void H() {
        if (!this.g.y()) {
            return;
        }
        this.y.c();
        this.e.f(z(true), true, this.A);
        I();
        this.y.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void I() {
        din dinVar;
        int i;
        if (!this.E.isEmpty() && this.d.N() && (i = (dinVar = this.j).d) != -1) {
            Display display = dinVar.a.getDisplay(i);
            if (display.isValid() && display.getState() == 2) {
                Object obj = this.E.get();
                ImageButton imageButton = (ImageButton) obj;
                imageButton.setVisibility(0);
                imageButton.setAlpha(1.0f);
                dif difVar = new dif(obj, 0);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setStartOffset(3000L);
                alphaAnimation.setAnimationListener(new dih(difVar));
                imageButton.startAnimation(alphaAnimation);
                imageButton.setOnClickListener(new dip(this, 1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "maybeTurnFocusableFlagOn", 339, "AbstractCaptionOverlayLifecycleOwner.java")).s("maybeSetOverlayFocusable(): not setting focusable flag; default mode.");
    }

    @Override // defpackage.dmc
    public void L() {
        WindowManager windowManager;
        Display display;
        din dinVar = this.j;
        DisplayManager displayManager = dinVar.a;
        int i = dinVar.c;
        Context context = this.H;
        if (displayManager != null && (display = displayManager.getDisplay(i)) != null && context.getDisplay() != display) {
            windowManager = (WindowManager) dle.d(context, i).getSystemService(WindowManager.class);
        } else {
            windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        }
        this.l = windowManager;
        this.D = new dkk(this.H, this.l);
        this.m = new dmg(this.l, this.D);
        ViewGroup w = w();
        this.n = w;
        this.g.j(w, this.B);
        this.p = v();
        this.o = x();
        X();
        this.E = A();
        this.F = B();
        this.G = D();
        this.I = C();
        this.z = new jzm(this.l, this.H.getResources().getDisplayMetrics(), this.L, this.A, this.o, this.d);
        this.s = new djz(this.H, y(), this.i);
        this.t = new dlc(this.p, this.e);
        this.k = new dkf(this.H.getResources(), this.n, this.l, this.z, this.p, this.F);
        R();
        P();
        this.f.b(this);
        this.e.i.d(this, new abm(this) { // from class: dic
            public final /* synthetic */ dit a;

            {
                this.a = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                if ((r6 - r2) < (-0.5d)) goto L81;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
            @Override // defpackage.abm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                int i2;
                dlc dlcVar;
                Typeface typeface;
                int p;
                int p2;
                int i3 = r2;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    dit ditVar = this.a;
                                    djz djzVar = ditVar.s;
                                    float b2 = dor.b(ditVar.H, (Float) obj);
                                    if (b2 != djzVar.f) {
                                        ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                        djzVar.g.ab(b2);
                                        djzVar.f = b2;
                                    }
                                    ditVar.U();
                                    ditVar.R();
                                    return;
                                }
                                CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                dit ditVar2 = this.a;
                                djz djzVar2 = ditVar2.s;
                                Context context2 = djzVar2.b;
                                CaptioningManager.CaptionStyle captionStyle2 = null;
                                if (captionStyle == null) {
                                    typeface = null;
                                } else {
                                    typeface = captionStyle.getTypeface();
                                }
                                if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                    typeface = dor.c(context2);
                                }
                                if (!Objects.equals(typeface, djzVar2.c)) {
                                    djzVar2.g.ac(typeface);
                                    djzVar2.c = typeface;
                                }
                                if (captionStyle != null) {
                                    if (captionStyle.hasForegroundColor()) {
                                        p = captionStyle.foregroundColor;
                                        captionStyle2 = captionStyle;
                                        if (djzVar2.d != p) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                            djzVar2.g.aa(p);
                                            djzVar2.d = p;
                                        }
                                        if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                            p2 = captionStyle2.backgroundColor;
                                        } else if (!djzVar2.h.A()) {
                                            p2 = 0;
                                        } else {
                                            p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                        }
                                        if (djzVar2.e != p2) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                            djzVar2.g.Z(p2);
                                            djzVar2.e = p2;
                                        }
                                        if (ditVar2.V()) {
                                            if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                            } else {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                            }
                                        }
                                        ditVar2.U();
                                        ditVar2.R();
                                        return;
                                    }
                                    captionStyle2 = captionStyle;
                                }
                                p = ws.p(djzVar2.b, 16842806);
                                if (djzVar2.d != p) {
                                }
                                if (captionStyle2 == null) {
                                }
                                if (!djzVar2.h.A()) {
                                }
                                if (djzVar2.e != p2) {
                                }
                                if (ditVar2.V()) {
                                }
                                ditVar2.U();
                                ditVar2.R();
                                return;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool == null) {
                                ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                return;
                            } else if (!bool.booleanValue()) {
                                dit ditVar3 = this.a;
                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                ditVar3.G();
                                return;
                            } else {
                                return;
                            }
                        }
                        this.a.g.r((Boolean) obj);
                        return;
                    }
                    Integer num = (Integer) obj;
                    if (num == null) {
                        ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                        return;
                    }
                    dit ditVar4 = this.a;
                    hgz.at(ditVar4.t);
                    int r = ditVar4.r();
                    int t = ditVar4.t();
                    int intValue = num.intValue();
                    int d = ditVar4.g.d(ditVar4.H);
                    int c2 = ditVar4.g.c(ditVar4.H);
                    jzm jzmVar = ditVar4.z;
                    ditVar4.z(true);
                    ditVar4.Y();
                    TextView textView = (TextView) jzmVar.g;
                    double G = ftc.G(textView);
                    double H = ftc.H(textView);
                    double d2 = (((r - d) - c2) - G) / H;
                    int a2 = lxl.a(d2, RoundingMode.FLOOR);
                    double d3 = d2 + (intValue / H);
                    int a3 = lxl.a(d3, RoundingMode.FLOOR);
                    if (intValue > 0 && a3 - a2 > 0) {
                        i2 = a3;
                    } else {
                        if (intValue < 0) {
                            i2 = a3;
                        }
                        int a4 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a4), Integer.valueOf(t));
                        int max = Math.max(t, a4);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max, dlcVar.b.getHeight());
                        int height = max - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow() || height != 0) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                            layoutParams.height = max;
                            dlcVar.b.setLayoutParams(layoutParams);
                        }
                        ditVar4.S(max);
                        return;
                    }
                    a2 = i2;
                    int a42 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a42), Integer.valueOf(t));
                    int max2 = Math.max(t, a42);
                    dlcVar = ditVar4.t;
                    ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max2, dlcVar.b.getHeight());
                    int height2 = max2 - dlcVar.b.getHeight();
                    if (dlcVar.b.isAttachedToWindow()) {
                    }
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                    layoutParams2.height = max2;
                    dlcVar.b.setLayoutParams(layoutParams2);
                    ditVar4.S(max2);
                    return;
                }
                this.a.N((dkb) obj);
            }
        });
        this.e.j.d(this, new abm(this) { // from class: dic
            public final /* synthetic */ dit a;

            {
                this.a = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                if ((r6 - r2) < (-0.5d)) goto L81;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
            @Override // defpackage.abm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                int i2;
                dlc dlcVar;
                Typeface typeface;
                int p;
                int p2;
                int i3 = r2;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    dit ditVar = this.a;
                                    djz djzVar = ditVar.s;
                                    float b2 = dor.b(ditVar.H, (Float) obj);
                                    if (b2 != djzVar.f) {
                                        ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                        djzVar.g.ab(b2);
                                        djzVar.f = b2;
                                    }
                                    ditVar.U();
                                    ditVar.R();
                                    return;
                                }
                                CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                dit ditVar2 = this.a;
                                djz djzVar2 = ditVar2.s;
                                Context context2 = djzVar2.b;
                                CaptioningManager.CaptionStyle captionStyle2 = null;
                                if (captionStyle == null) {
                                    typeface = null;
                                } else {
                                    typeface = captionStyle.getTypeface();
                                }
                                if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                    typeface = dor.c(context2);
                                }
                                if (!Objects.equals(typeface, djzVar2.c)) {
                                    djzVar2.g.ac(typeface);
                                    djzVar2.c = typeface;
                                }
                                if (captionStyle != null) {
                                    if (captionStyle.hasForegroundColor()) {
                                        p = captionStyle.foregroundColor;
                                        captionStyle2 = captionStyle;
                                        if (djzVar2.d != p) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                            djzVar2.g.aa(p);
                                            djzVar2.d = p;
                                        }
                                        if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                            p2 = captionStyle2.backgroundColor;
                                        } else if (!djzVar2.h.A()) {
                                            p2 = 0;
                                        } else {
                                            p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                        }
                                        if (djzVar2.e != p2) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                            djzVar2.g.Z(p2);
                                            djzVar2.e = p2;
                                        }
                                        if (ditVar2.V()) {
                                            if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                            } else {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                            }
                                        }
                                        ditVar2.U();
                                        ditVar2.R();
                                        return;
                                    }
                                    captionStyle2 = captionStyle;
                                }
                                p = ws.p(djzVar2.b, 16842806);
                                if (djzVar2.d != p) {
                                }
                                if (captionStyle2 == null) {
                                }
                                if (!djzVar2.h.A()) {
                                }
                                if (djzVar2.e != p2) {
                                }
                                if (ditVar2.V()) {
                                }
                                ditVar2.U();
                                ditVar2.R();
                                return;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool == null) {
                                ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                return;
                            } else if (!bool.booleanValue()) {
                                dit ditVar3 = this.a;
                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                ditVar3.G();
                                return;
                            } else {
                                return;
                            }
                        }
                        this.a.g.r((Boolean) obj);
                        return;
                    }
                    Integer num = (Integer) obj;
                    if (num == null) {
                        ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                        return;
                    }
                    dit ditVar4 = this.a;
                    hgz.at(ditVar4.t);
                    int r = ditVar4.r();
                    int t = ditVar4.t();
                    int intValue = num.intValue();
                    int d = ditVar4.g.d(ditVar4.H);
                    int c2 = ditVar4.g.c(ditVar4.H);
                    jzm jzmVar = ditVar4.z;
                    ditVar4.z(true);
                    ditVar4.Y();
                    TextView textView = (TextView) jzmVar.g;
                    double G = ftc.G(textView);
                    double H = ftc.H(textView);
                    double d2 = (((r - d) - c2) - G) / H;
                    int a2 = lxl.a(d2, RoundingMode.FLOOR);
                    double d3 = d2 + (intValue / H);
                    int a3 = lxl.a(d3, RoundingMode.FLOOR);
                    if (intValue > 0 && a3 - a2 > 0) {
                        i2 = a3;
                    } else {
                        if (intValue < 0) {
                            i2 = a3;
                        }
                        int a42 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a42), Integer.valueOf(t));
                        int max2 = Math.max(t, a42);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max2, dlcVar.b.getHeight());
                        int height2 = max2 - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow() || height2 != 0) {
                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                            layoutParams2.height = max2;
                            dlcVar.b.setLayoutParams(layoutParams2);
                        }
                        ditVar4.S(max2);
                        return;
                    }
                    a2 = i2;
                    int a422 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a422), Integer.valueOf(t));
                    int max22 = Math.max(t, a422);
                    dlcVar = ditVar4.t;
                    ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max22, dlcVar.b.getHeight());
                    int height22 = max22 - dlcVar.b.getHeight();
                    if (dlcVar.b.isAttachedToWindow()) {
                    }
                    RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                    layoutParams22.height = max22;
                    dlcVar.b.setLayoutParams(layoutParams22);
                    ditVar4.S(max22);
                    return;
                }
                this.a.N((dkb) obj);
            }
        });
        this.e.e.d(this, new abm() { // from class: did
            @Override // defpackage.abm
            public final void a(Object obj) {
                Integer num;
                int intValue;
                dit ditVar = dit.this;
                dkc dkcVar = (dkc) obj;
                if (dkcVar == null) {
                    ((lpe) ((lpe) dit.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupStateObserver", 655, "AbstractCaptionOverlayLifecycleOwner.java")).s("observe(): Unexpected null state");
                    ditVar.m.a(ditVar.n);
                    return;
                }
                int ordinal = dkcVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        return;
                    }
                    int i2 = ditVar.u;
                    if (i2 == 1) {
                        ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "handleToVisible", 1035, "AbstractCaptionOverlayLifecycleOwner.java")).s("handleToVisible(): Already attached");
                        return;
                    }
                    if (i2 == 0) {
                        int h = ditVar.z.h();
                        ((lpe) ((lpe) dit.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "handleToVisible", 1041, "AbstractCaptionOverlayLifecycleOwner.java")).t("Setting width to %dpx", h);
                        dmg dmgVar = ditVar.m;
                        ViewGroup viewGroup = ditVar.n;
                        if (!ditVar.d.H()) {
                            intValue = ditVar.z.f();
                        } else {
                            if (ditVar.am()) {
                                num = (Integer) ditVar.e.l.a();
                            } else {
                                num = (Integer) ditVar.e.k.a();
                            }
                            if (num == null) {
                                num = Integer.valueOf(ditVar.z.f());
                            }
                            intValue = num.intValue();
                        }
                        dmgVar.a.addView(viewGroup, dmg.b(viewGroup.getContext(), intValue, ditVar.s(), h, ditVar.u()));
                        dkk dkkVar = dmgVar.b;
                        if (dkkVar.e == null) {
                            Point point = new Point();
                            dkkVar.d.getDefaultDisplay().getRealSize(point);
                            int dimensionPixelSize = dkkVar.c.getResources().getDimensionPixelSize(R.dimen.captions_dismiss_gradient_height);
                            int dimensionPixelSize2 = dkkVar.c.getResources().getDimensionPixelSize(R.dimen.captions_dismiss_text_bottom_margin);
                            dkkVar.e = LayoutInflater.from(dkkVar.c).inflate(R.layout.captions_dismiss_view, (ViewGroup) null);
                            dkkVar.e.forceHasOverlappingRendering(false);
                            Drawable drawable = dkkVar.c.getResources().getDrawable(R.drawable.captions_dismiss_gradient_bg, null);
                            drawable.setAlpha(216);
                            View view = dkkVar.e;
                            if (view != null) {
                                view.setBackground(drawable);
                                dkkVar.e.setVisibility(8);
                                View findViewById = dkkVar.e.findViewById(R.id.captions_dismiss_text);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                                layoutParams.bottomMargin = dimensionPixelSize2;
                                findViewById.setLayoutParams(layoutParams);
                                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, dimensionPixelSize, 0, point.y - dimensionPixelSize, 2038, 280, -3);
                                layoutParams2.gravity = 49;
                                if (dkkVar.c.checkSelfPermission("android.permission.SYSTEM_APPLICATION_OVERLAY") == 0) {
                                    layoutParams2.setSystemApplicationOverlay(true);
                                }
                                dkkVar.d.addView(dkkVar.e, layoutParams2);
                            }
                        }
                        ditVar.n.setAlpha(0.0f);
                        ditVar.n.setVisibility(0);
                        ditVar.x = ditVar.n.animate();
                        ditVar.x.alpha(1.0f).setDuration(ditVar.H.getResources().getInteger(R.integer.captions_show_animation_duration_millis)).start();
                        ditVar.g.m();
                    } else {
                        ViewPropertyAnimator viewPropertyAnimator = ditVar.w;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.cancel();
                            ditVar.w = null;
                        }
                    }
                    ditVar.n.setAlpha(1.0f);
                    ditVar.u = 1;
                    ditVar.T();
                } else if (ditVar.u == 0) {
                    ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "handleToHidden", 981, "AbstractCaptionOverlayLifecycleOwner.java")).s("handleToHidden(): Already detached");
                } else {
                    ditVar.g.l();
                    ditVar.n.setTranslationX(0.0f);
                    if (ditVar.u == 1) {
                        ditVar.u = 2;
                        ViewPropertyAnimator viewPropertyAnimator2 = ditVar.x;
                        if (viewPropertyAnimator2 != null) {
                            ((lpe) ((lpe) dit.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "handleToHidden", 993, "AbstractCaptionOverlayLifecycleOwner.java")).s("handleToHidden(): Cancelling show animation");
                            viewPropertyAnimator2.cancel();
                            ditVar.x = null;
                        }
                        ditVar.w = ditVar.n.animate();
                        ditVar.w.alpha(0.0f).setDuration(ditVar.H.getResources().getInteger(R.integer.captions_hide_animation_duration_millis)).withEndAction(new dif(ditVar, 1)).start();
                    }
                    ditVar.O();
                }
            }
        });
        this.e.h.d(this, new abm(this) { // from class: dic
            public final /* synthetic */ dit a;

            {
                this.a = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                if ((r6 - r2) < (-0.5d)) goto L81;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
            @Override // defpackage.abm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                int i2;
                dlc dlcVar;
                Typeface typeface;
                int p;
                int p2;
                int i3 = r2;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    dit ditVar = this.a;
                                    djz djzVar = ditVar.s;
                                    float b2 = dor.b(ditVar.H, (Float) obj);
                                    if (b2 != djzVar.f) {
                                        ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                        djzVar.g.ab(b2);
                                        djzVar.f = b2;
                                    }
                                    ditVar.U();
                                    ditVar.R();
                                    return;
                                }
                                CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                dit ditVar2 = this.a;
                                djz djzVar2 = ditVar2.s;
                                Context context2 = djzVar2.b;
                                CaptioningManager.CaptionStyle captionStyle2 = null;
                                if (captionStyle == null) {
                                    typeface = null;
                                } else {
                                    typeface = captionStyle.getTypeface();
                                }
                                if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                    typeface = dor.c(context2);
                                }
                                if (!Objects.equals(typeface, djzVar2.c)) {
                                    djzVar2.g.ac(typeface);
                                    djzVar2.c = typeface;
                                }
                                if (captionStyle != null) {
                                    if (captionStyle.hasForegroundColor()) {
                                        p = captionStyle.foregroundColor;
                                        captionStyle2 = captionStyle;
                                        if (djzVar2.d != p) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                            djzVar2.g.aa(p);
                                            djzVar2.d = p;
                                        }
                                        if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                            p2 = captionStyle2.backgroundColor;
                                        } else if (!djzVar2.h.A()) {
                                            p2 = 0;
                                        } else {
                                            p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                        }
                                        if (djzVar2.e != p2) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                            djzVar2.g.Z(p2);
                                            djzVar2.e = p2;
                                        }
                                        if (ditVar2.V()) {
                                            if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                            } else {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                            }
                                        }
                                        ditVar2.U();
                                        ditVar2.R();
                                        return;
                                    }
                                    captionStyle2 = captionStyle;
                                }
                                p = ws.p(djzVar2.b, 16842806);
                                if (djzVar2.d != p) {
                                }
                                if (captionStyle2 == null) {
                                }
                                if (!djzVar2.h.A()) {
                                }
                                if (djzVar2.e != p2) {
                                }
                                if (ditVar2.V()) {
                                }
                                ditVar2.U();
                                ditVar2.R();
                                return;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool == null) {
                                ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                return;
                            } else if (!bool.booleanValue()) {
                                dit ditVar3 = this.a;
                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                ditVar3.G();
                                return;
                            } else {
                                return;
                            }
                        }
                        this.a.g.r((Boolean) obj);
                        return;
                    }
                    Integer num = (Integer) obj;
                    if (num == null) {
                        ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                        return;
                    }
                    dit ditVar4 = this.a;
                    hgz.at(ditVar4.t);
                    int r = ditVar4.r();
                    int t = ditVar4.t();
                    int intValue = num.intValue();
                    int d = ditVar4.g.d(ditVar4.H);
                    int c2 = ditVar4.g.c(ditVar4.H);
                    jzm jzmVar = ditVar4.z;
                    ditVar4.z(true);
                    ditVar4.Y();
                    TextView textView = (TextView) jzmVar.g;
                    double G = ftc.G(textView);
                    double H = ftc.H(textView);
                    double d2 = (((r - d) - c2) - G) / H;
                    int a2 = lxl.a(d2, RoundingMode.FLOOR);
                    double d3 = d2 + (intValue / H);
                    int a3 = lxl.a(d3, RoundingMode.FLOOR);
                    if (intValue > 0 && a3 - a2 > 0) {
                        i2 = a3;
                    } else {
                        if (intValue < 0) {
                            i2 = a3;
                        }
                        int a422 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a422), Integer.valueOf(t));
                        int max22 = Math.max(t, a422);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max22, dlcVar.b.getHeight());
                        int height22 = max22 - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow() || height22 != 0) {
                            RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                            layoutParams22.height = max22;
                            dlcVar.b.setLayoutParams(layoutParams22);
                        }
                        ditVar4.S(max22);
                        return;
                    }
                    a2 = i2;
                    int a4222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a4222), Integer.valueOf(t));
                    int max222 = Math.max(t, a4222);
                    dlcVar = ditVar4.t;
                    ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max222, dlcVar.b.getHeight());
                    int height222 = max222 - dlcVar.b.getHeight();
                    if (dlcVar.b.isAttachedToWindow()) {
                    }
                    RelativeLayout.LayoutParams layoutParams222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                    layoutParams222.height = max222;
                    dlcVar.b.setLayoutParams(layoutParams222);
                    ditVar4.S(max222);
                    return;
                }
                this.a.N((dkb) obj);
            }
        });
        this.e.f.d(this, new abm(this) { // from class: dic
            public final /* synthetic */ dit a;

            {
                this.a = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                if ((r6 - r2) < (-0.5d)) goto L81;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
            @Override // defpackage.abm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                int i2;
                dlc dlcVar;
                Typeface typeface;
                int p;
                int p2;
                int i3 = r2;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    dit ditVar = this.a;
                                    djz djzVar = ditVar.s;
                                    float b2 = dor.b(ditVar.H, (Float) obj);
                                    if (b2 != djzVar.f) {
                                        ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                        djzVar.g.ab(b2);
                                        djzVar.f = b2;
                                    }
                                    ditVar.U();
                                    ditVar.R();
                                    return;
                                }
                                CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                dit ditVar2 = this.a;
                                djz djzVar2 = ditVar2.s;
                                Context context2 = djzVar2.b;
                                CaptioningManager.CaptionStyle captionStyle2 = null;
                                if (captionStyle == null) {
                                    typeface = null;
                                } else {
                                    typeface = captionStyle.getTypeface();
                                }
                                if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                    typeface = dor.c(context2);
                                }
                                if (!Objects.equals(typeface, djzVar2.c)) {
                                    djzVar2.g.ac(typeface);
                                    djzVar2.c = typeface;
                                }
                                if (captionStyle != null) {
                                    if (captionStyle.hasForegroundColor()) {
                                        p = captionStyle.foregroundColor;
                                        captionStyle2 = captionStyle;
                                        if (djzVar2.d != p) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                            djzVar2.g.aa(p);
                                            djzVar2.d = p;
                                        }
                                        if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                            p2 = captionStyle2.backgroundColor;
                                        } else if (!djzVar2.h.A()) {
                                            p2 = 0;
                                        } else {
                                            p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                        }
                                        if (djzVar2.e != p2) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                            djzVar2.g.Z(p2);
                                            djzVar2.e = p2;
                                        }
                                        if (ditVar2.V()) {
                                            if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                            } else {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                            }
                                        }
                                        ditVar2.U();
                                        ditVar2.R();
                                        return;
                                    }
                                    captionStyle2 = captionStyle;
                                }
                                p = ws.p(djzVar2.b, 16842806);
                                if (djzVar2.d != p) {
                                }
                                if (captionStyle2 == null) {
                                }
                                if (!djzVar2.h.A()) {
                                }
                                if (djzVar2.e != p2) {
                                }
                                if (ditVar2.V()) {
                                }
                                ditVar2.U();
                                ditVar2.R();
                                return;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool == null) {
                                ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                return;
                            } else if (!bool.booleanValue()) {
                                dit ditVar3 = this.a;
                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                ditVar3.G();
                                return;
                            } else {
                                return;
                            }
                        }
                        this.a.g.r((Boolean) obj);
                        return;
                    }
                    Integer num = (Integer) obj;
                    if (num == null) {
                        ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                        return;
                    }
                    dit ditVar4 = this.a;
                    hgz.at(ditVar4.t);
                    int r = ditVar4.r();
                    int t = ditVar4.t();
                    int intValue = num.intValue();
                    int d = ditVar4.g.d(ditVar4.H);
                    int c2 = ditVar4.g.c(ditVar4.H);
                    jzm jzmVar = ditVar4.z;
                    ditVar4.z(true);
                    ditVar4.Y();
                    TextView textView = (TextView) jzmVar.g;
                    double G = ftc.G(textView);
                    double H = ftc.H(textView);
                    double d2 = (((r - d) - c2) - G) / H;
                    int a2 = lxl.a(d2, RoundingMode.FLOOR);
                    double d3 = d2 + (intValue / H);
                    int a3 = lxl.a(d3, RoundingMode.FLOOR);
                    if (intValue > 0 && a3 - a2 > 0) {
                        i2 = a3;
                    } else {
                        if (intValue < 0) {
                            i2 = a3;
                        }
                        int a4222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a4222), Integer.valueOf(t));
                        int max222 = Math.max(t, a4222);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max222, dlcVar.b.getHeight());
                        int height222 = max222 - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow() || height222 != 0) {
                            RelativeLayout.LayoutParams layoutParams222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                            layoutParams222.height = max222;
                            dlcVar.b.setLayoutParams(layoutParams222);
                        }
                        ditVar4.S(max222);
                        return;
                    }
                    a2 = i2;
                    int a42222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a42222), Integer.valueOf(t));
                    int max2222 = Math.max(t, a42222);
                    dlcVar = ditVar4.t;
                    ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max2222, dlcVar.b.getHeight());
                    int height2222 = max2222 - dlcVar.b.getHeight();
                    if (dlcVar.b.isAttachedToWindow()) {
                    }
                    RelativeLayout.LayoutParams layoutParams2222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                    layoutParams2222.height = max2222;
                    dlcVar.b.setLayoutParams(layoutParams2222);
                    ditVar4.S(max2222);
                    return;
                }
                this.a.N((dkb) obj);
            }
        });
        this.e.g.d(this, new abm(this) { // from class: dic
            public final /* synthetic */ dit a;

            {
                this.a = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                if ((r6 - r2) < (-0.5d)) goto L81;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
            @Override // defpackage.abm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                int i2;
                dlc dlcVar;
                Typeface typeface;
                int p;
                int p2;
                int i3 = r2;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    dit ditVar = this.a;
                                    djz djzVar = ditVar.s;
                                    float b2 = dor.b(ditVar.H, (Float) obj);
                                    if (b2 != djzVar.f) {
                                        ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                        djzVar.g.ab(b2);
                                        djzVar.f = b2;
                                    }
                                    ditVar.U();
                                    ditVar.R();
                                    return;
                                }
                                CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                dit ditVar2 = this.a;
                                djz djzVar2 = ditVar2.s;
                                Context context2 = djzVar2.b;
                                CaptioningManager.CaptionStyle captionStyle2 = null;
                                if (captionStyle == null) {
                                    typeface = null;
                                } else {
                                    typeface = captionStyle.getTypeface();
                                }
                                if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                    typeface = dor.c(context2);
                                }
                                if (!Objects.equals(typeface, djzVar2.c)) {
                                    djzVar2.g.ac(typeface);
                                    djzVar2.c = typeface;
                                }
                                if (captionStyle != null) {
                                    if (captionStyle.hasForegroundColor()) {
                                        p = captionStyle.foregroundColor;
                                        captionStyle2 = captionStyle;
                                        if (djzVar2.d != p) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                            djzVar2.g.aa(p);
                                            djzVar2.d = p;
                                        }
                                        if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                            p2 = captionStyle2.backgroundColor;
                                        } else if (!djzVar2.h.A()) {
                                            p2 = 0;
                                        } else {
                                            p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                        }
                                        if (djzVar2.e != p2) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                            djzVar2.g.Z(p2);
                                            djzVar2.e = p2;
                                        }
                                        if (ditVar2.V()) {
                                            if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                            } else {
                                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                            }
                                        }
                                        ditVar2.U();
                                        ditVar2.R();
                                        return;
                                    }
                                    captionStyle2 = captionStyle;
                                }
                                p = ws.p(djzVar2.b, 16842806);
                                if (djzVar2.d != p) {
                                }
                                if (captionStyle2 == null) {
                                }
                                if (!djzVar2.h.A()) {
                                }
                                if (djzVar2.e != p2) {
                                }
                                if (ditVar2.V()) {
                                }
                                ditVar2.U();
                                ditVar2.R();
                                return;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool == null) {
                                ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                return;
                            } else if (!bool.booleanValue()) {
                                dit ditVar3 = this.a;
                                ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                ditVar3.G();
                                return;
                            } else {
                                return;
                            }
                        }
                        this.a.g.r((Boolean) obj);
                        return;
                    }
                    Integer num = (Integer) obj;
                    if (num == null) {
                        ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                        return;
                    }
                    dit ditVar4 = this.a;
                    hgz.at(ditVar4.t);
                    int r = ditVar4.r();
                    int t = ditVar4.t();
                    int intValue = num.intValue();
                    int d = ditVar4.g.d(ditVar4.H);
                    int c2 = ditVar4.g.c(ditVar4.H);
                    jzm jzmVar = ditVar4.z;
                    ditVar4.z(true);
                    ditVar4.Y();
                    TextView textView = (TextView) jzmVar.g;
                    double G = ftc.G(textView);
                    double H = ftc.H(textView);
                    double d2 = (((r - d) - c2) - G) / H;
                    int a2 = lxl.a(d2, RoundingMode.FLOOR);
                    double d3 = d2 + (intValue / H);
                    int a3 = lxl.a(d3, RoundingMode.FLOOR);
                    if (intValue > 0 && a3 - a2 > 0) {
                        i2 = a3;
                    } else {
                        if (intValue < 0) {
                            i2 = a3;
                        }
                        int a42222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a42222), Integer.valueOf(t));
                        int max2222 = Math.max(t, a42222);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max2222, dlcVar.b.getHeight());
                        int height2222 = max2222 - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow() || height2222 != 0) {
                            RelativeLayout.LayoutParams layoutParams2222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                            layoutParams2222.height = max2222;
                            dlcVar.b.setLayoutParams(layoutParams2222);
                        }
                        ditVar4.S(max2222);
                        return;
                    }
                    a2 = i2;
                    int a422222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a422222), Integer.valueOf(t));
                    int max22222 = Math.max(t, a422222);
                    dlcVar = ditVar4.t;
                    ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max22222, dlcVar.b.getHeight());
                    int height22222 = max22222 - dlcVar.b.getHeight();
                    if (dlcVar.b.isAttachedToWindow()) {
                    }
                    RelativeLayout.LayoutParams layoutParams22222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                    layoutParams22222.height = max22222;
                    dlcVar.b.setLayoutParams(layoutParams22222);
                    ditVar4.S(max22222);
                    return;
                }
                this.a.N((dkb) obj);
            }
        });
        if (this.d.O()) {
            this.e.q.d(this, new abm(this) { // from class: dic
                public final /* synthetic */ dit a;

                {
                    this.a = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:84:0x0237, code lost:
                    if ((r6 - r2) < (-0.5d)) goto L81;
                 */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
                @Override // defpackage.abm
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void a(Object obj) {
                    int i2;
                    dlc dlcVar;
                    Typeface typeface;
                    int p;
                    int p2;
                    int i3 = r2;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        dit ditVar = this.a;
                                        djz djzVar = ditVar.s;
                                        float b2 = dor.b(ditVar.H, (Float) obj);
                                        if (b2 != djzVar.f) {
                                            ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setTextSizePixels", 62, "CaptionTextBoxStyleManager.java")).v("setTextSizePixels(): Updating size to %fpx", Float.valueOf(b2));
                                            djzVar.g.ab(b2);
                                            djzVar.f = b2;
                                        }
                                        ditVar.U();
                                        ditVar.R();
                                        return;
                                    }
                                    CaptioningManager.CaptionStyle captionStyle = (CaptioningManager.CaptionStyle) obj;
                                    dit ditVar2 = this.a;
                                    djz djzVar2 = ditVar2.s;
                                    Context context2 = djzVar2.b;
                                    CaptioningManager.CaptionStyle captionStyle2 = null;
                                    if (captionStyle == null) {
                                        typeface = null;
                                    } else {
                                        typeface = captionStyle.getTypeface();
                                    }
                                    if (typeface == null || typeface.equals(Typeface.DEFAULT) || typeface.equals(Typeface.SANS_SERIF)) {
                                        typeface = dor.c(context2);
                                    }
                                    if (!Objects.equals(typeface, djzVar2.c)) {
                                        djzVar2.g.ac(typeface);
                                        djzVar2.c = typeface;
                                    }
                                    if (captionStyle != null) {
                                        if (captionStyle.hasForegroundColor()) {
                                            p = captionStyle.foregroundColor;
                                            captionStyle2 = captionStyle;
                                            if (djzVar2.d != p) {
                                                ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setForegroundColor", 76, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting foreground color to %d", p);
                                                djzVar2.g.aa(p);
                                                djzVar2.d = p;
                                            }
                                            if (captionStyle2 == null && captionStyle2.hasBackgroundColor()) {
                                                p2 = captionStyle2.backgroundColor;
                                            } else if (!djzVar2.h.A()) {
                                                p2 = 0;
                                            } else {
                                                p2 = ws.p(djzVar2.b, R.attr.colorOnSurfaceInverse);
                                            }
                                            if (djzVar2.e != p2) {
                                                ((lpe) ((lpe) djz.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager", "setBackgroundColor", 85, "CaptionTextBoxStyleManager.java")).t("setCaptionStyle(): Setting background color to %d", p2);
                                                djzVar2.g.Z(p2);
                                                djzVar2.e = p2;
                                            }
                                            if (ditVar2.V()) {
                                                if (captionStyle != null && captionStyle.hasBackgroundColor()) {
                                                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 928, "AbstractCaptionOverlayLifecycleOwner.java")).t("updateOverlayBackground(): Setting background color to %d", captionStyle.backgroundColor);
                                                    ((GradientDrawable) ditVar2.p.getBackground()).setColor(captionStyle.backgroundColor);
                                                } else {
                                                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateOverlayBackground", 934, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateOverlayBackground(): No background color: setting to default");
                                                    ((GradientDrawable) ditVar2.p.getBackground()).setColor(ws.p(ditVar2.H, R.attr.colorOnSurfaceInverse));
                                                }
                                            }
                                            ditVar2.U();
                                            ditVar2.R();
                                            return;
                                        }
                                        captionStyle2 = captionStyle;
                                    }
                                    p = ws.p(djzVar2.b, 16842806);
                                    if (djzVar2.d != p) {
                                    }
                                    if (captionStyle2 == null) {
                                    }
                                    if (!djzVar2.h.A()) {
                                    }
                                    if (djzVar2.e != p2) {
                                    }
                                    if (ditVar2.V()) {
                                    }
                                    ditVar2.U();
                                    ditVar2.R();
                                    return;
                                }
                                Boolean bool = (Boolean) obj;
                                if (bool == null) {
                                    ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 632, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Unexpected null animating");
                                    return;
                                } else if (!bool.booleanValue()) {
                                    dit ditVar3 = this.a;
                                    ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "setupIsAnimatingObserver", 637, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCreate(): Animation's over - scrolling down");
                                    ditVar3.G();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            this.a.g.r((Boolean) obj);
                            return;
                        }
                        Integer num = (Integer) obj;
                        if (num == null) {
                            ((lpe) dit.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 751, "AbstractCaptionOverlayLifecycleOwner.java")).s("onCaptionBoxSpanYChanged(): Unexpected null value");
                            return;
                        }
                        dit ditVar4 = this.a;
                        hgz.at(ditVar4.t);
                        int r = ditVar4.r();
                        int t = ditVar4.t();
                        int intValue = num.intValue();
                        int d = ditVar4.g.d(ditVar4.H);
                        int c2 = ditVar4.g.c(ditVar4.H);
                        jzm jzmVar = ditVar4.z;
                        ditVar4.z(true);
                        ditVar4.Y();
                        TextView textView = (TextView) jzmVar.g;
                        double G = ftc.G(textView);
                        double H = ftc.H(textView);
                        double d2 = (((r - d) - c2) - G) / H;
                        int a2 = lxl.a(d2, RoundingMode.FLOOR);
                        double d3 = d2 + (intValue / H);
                        int a3 = lxl.a(d3, RoundingMode.FLOOR);
                        if (intValue > 0 && a3 - a2 > 0) {
                            i2 = a3;
                        } else {
                            if (intValue < 0) {
                                i2 = a3;
                            }
                            int a422222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                            ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a422222), Integer.valueOf(t));
                            int max22222 = Math.max(t, a422222);
                            dlcVar = ditVar4.t;
                            ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max22222, dlcVar.b.getHeight());
                            int height22222 = max22222 - dlcVar.b.getHeight();
                            if (dlcVar.b.isAttachedToWindow() || height22222 != 0) {
                                RelativeLayout.LayoutParams layoutParams22222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                                layoutParams22222.height = max22222;
                                dlcVar.b.setLayoutParams(layoutParams22222);
                            }
                            ditVar4.S(max22222);
                            return;
                        }
                        a2 = i2;
                        int a4222222 = d + lxl.a((H * a2) + G, RoundingMode.FLOOR) + c2;
                        ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onCaptionBoxSpanYChanged", 761, "AbstractCaptionOverlayLifecycleOwner.java")).K("onCaptionBoxSpanYChanged(): %d, %d, %d", Integer.valueOf(r), Integer.valueOf(a4222222), Integer.valueOf(t));
                        int max222222 = Math.max(t, a4222222);
                        dlcVar = ditVar4.t;
                        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "setHeight", 89, "CaptionsResizeManager.java")).x("CaptionsResizeManager::setHeight(%d), currentHeight:%d", max222222, dlcVar.b.getHeight());
                        int height222222 = max222222 - dlcVar.b.getHeight();
                        if (dlcVar.b.isAttachedToWindow()) {
                        }
                        RelativeLayout.LayoutParams layoutParams222222 = (RelativeLayout.LayoutParams) dlcVar.b.getLayoutParams();
                        layoutParams222222.height = max222222;
                        dlcVar.b.setLayoutParams(layoutParams222222);
                        ditVar4.S(max222222);
                        return;
                    }
                    this.a.N((dkb) obj);
                }
            });
            dkd dkdVar = this.e;
            mgb.Q(dkdVar.b.e(), new dka(dkdVar), dkdVar.c);
        }
        dkg dkgVar = new dkg(this.d, this.k, this.e, this.A);
        this.J = dkgVar;
        wt.g(this.n, dkgVar);
        I();
        this.g.G(this.n, q(), this, this.y);
        Q(this.q);
    }

    @Override // defpackage.dmc
    public final void M(int i) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onNextDisplayRefresh", 1130, "AbstractCaptionOverlayLifecycleOwner.java")).t("onRefresh(): Updating next display id to %d", i);
        dim dimVar = new dim(this.j);
        dimVar.b(i);
        this.j = dimVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N(dkb dkbVar) {
        if (dkbVar == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onSizeChanged", 693, "AbstractCaptionOverlayLifecycleOwner.java")).s("onSizeChanged(): Unexpected null size");
            return;
        }
        boolean m = a.m(dkbVar, dkb.a);
        if (this.d.M()) {
            if (m) {
                ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onSizeChanged", 701, "AbstractCaptionOverlayLifecycleOwner.java")).s("onSizeChanged(): skip on init size");
                return;
            }
        } else if (m) {
            dkbVar = this.A.O();
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onSizeChanged", 710, "AbstractCaptionOverlayLifecycleOwner.java")).t("onSizeChanged(): set size to %d", dkbVar.b);
        int p = p(dkbVar);
        if (this.z.j() < p) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onSizeChanged", 715, "AbstractCaptionOverlayLifecycleOwner.java")).t("onSizeChanged(): exceed max height, size to %d", dkbVar.b);
            if (!this.A.Q(dkbVar)) {
                this.e.d(this.A.O());
                return;
            }
            return;
        }
        this.J.a = dkbVar;
        F(p);
        S(p);
    }

    public final void O() {
        this.v.ifPresent(new die(1));
        this.v = Optional.empty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void P() {
        djx djxVar = new djx(this.H, this.p, this.z);
        Context context = this.H;
        this.K = new dig(this, djxVar, ws.m(context, R.attr.captionsElevationGripped), ws.m(context, R.attr.captionsElevationAtRest));
        Q(new dkp(this.H, this.K, this.k, this.D, this.C, this.d, this.h));
    }

    public void Q(dkp dkpVar) {
        this.q = dkpVar;
        this.p.setOnTouchListener(dkpVar);
        for (View view : this.g.B()) {
            view.setOnTouchListener(this.q);
        }
    }

    public final void R() {
        this.g.s(this);
    }

    public final void S(int i) {
        dki dkiVar = this.g;
        Context context = this.H;
        int d = i - (dkiVar.d(context) + dkiVar.c(context));
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateLastCaptionBoxHeight", 857, "AbstractCaptionOverlayLifecycleOwner.java")).x("updateLastCaptionBoxHeight(): heightPixels:%d, final height is %d", i, d);
        if (am()) {
            dkd dkdVar = this.e;
            HashMap hashMap = dkdVar.r.a;
            Integer valueOf = Integer.valueOf(d);
            hashMap.put("boxHeightLandscape", valueOf);
            dkdVar.p.h(valueOf);
            return;
        }
        dkd dkdVar2 = this.e;
        HashMap hashMap2 = dkdVar2.r.a;
        Integer valueOf2 = Integer.valueOf(d);
        hashMap2.put("boxHeightPortrait", valueOf2);
        dkdVar2.o.h(valueOf2);
    }

    public final void T() {
        if (this.d.O() && this.i.C() && this.I.isPresent() && ((View) this.I.get()).getVisibility() == 0) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateTooltipControl", 814, "AbstractCaptionOverlayLifecycleOwner.java")).s("call createEcEffectsTooltipControl");
            this.v = Optional.of(new dik(this, this.H, this.g, this.I, dir.EC_EFFECTS));
        } else if (this.d.M() && this.i.B() && this.F.isPresent()) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateTooltipControl", 819, "AbstractCaptionOverlayLifecycleOwner.java")).s("call createDragbarTooltipControl");
            this.v = Optional.of(new dii(this, this.H, this.g, this.F, dir.DRAGBAR));
        } else if (this.d.V() && this.i.E() && this.G.isPresent() && ((View) this.G.get()).getVisibility() == 0) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateTooltipControl", 825, "AbstractCaptionOverlayLifecycleOwner.java")).s("call createLiveTranscribeTooltipControl");
            this.v = Optional.of(new dij(this, this.H, this.g, this.G, dir.LIVE_TRANSCRIBE));
        } else {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateTooltipControl", 828, "AbstractCaptionOverlayLifecycleOwner.java")).s("no tooltip is needed");
            this.v = Optional.empty();
        }
    }

    public final void U() {
        if (!this.n.isAttachedToWindow()) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateWidth", 1021, "AbstractCaptionOverlayLifecycleOwner.java")).s("Cannot update width, not attached to window");
            return;
        }
        int h = this.z.h();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateWidth", 1026, "AbstractCaptionOverlayLifecycleOwner.java")).t("Updating width to %dpx", h);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.n.getLayoutParams();
        layoutParams.width = h;
        this.l.updateViewLayout(this.n, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean V();

    @Override // defpackage.dmc
    public void W(int i) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "onDestroy", 1120, "AbstractCaptionOverlayLifecycleOwner.java")).s("onDestroy(): Removing view");
        this.e.a();
        this.e.g.h(null);
        this.f.c(this);
        this.m.a(this.n);
        this.g.z(i);
    }

    protected abstract void X();

    /* JADX INFO: Access modifiers changed from: protected */
    public int p(dkb dkbVar) {
        int d = this.g.d(this.H);
        jzm jzmVar = this.z;
        Y();
        return d + jzmVar.l(dkbVar) + this.g.c(this.H);
    }

    protected abstract int q();

    @Override // defpackage.dkh
    public int r() {
        Integer num;
        if (am()) {
            num = (Integer) this.e.p.a();
        } else {
            num = (Integer) this.e.o.a();
        }
        if (num == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "getDefaultCaptionsBoxHeightForCurrentState", 881, "AbstractCaptionOverlayLifecycleOwner.java")).s("getDefaultCaptionsBoxHeightForCurrentState(): Size is null, using normal");
            return p(this.A.O());
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "getDefaultCaptionsBoxHeightForCurrentState", 886, "AbstractCaptionOverlayLifecycleOwner.java")).v("getDefaultCaptionsBoxHeightForCurrentState(): heightPixels:%d", num);
        return this.g.d(this.H) + num.intValue() + this.g.c(this.H);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int s();

    public final int t() {
        int d = this.g.d(this.H);
        jzm jzmVar = this.z;
        z(true);
        Y();
        return d + ftc.I(((nzn) ((ftc) jzmVar.b).a).O(), (TextView) jzmVar.g) + this.g.c(this.H);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int u();

    protected abstract ViewGroup v();

    protected abstract ViewGroup w();

    protected abstract TextView x();

    protected abstract djy y();

    /* JADX INFO: Access modifiers changed from: protected */
    public final dkb z(boolean z) {
        Object dkbVar;
        int height = (this.p.getHeight() - this.g.d(this.H)) - this.g.c(this.H);
        TextView textView = this.o;
        int a2 = lxl.a((height - ftc.G(textView)) / ftc.H(textView), RoundingMode.FLOOR);
        ftc ftcVar = this.L;
        if (z) {
            nzn nznVar = (nzn) ftcVar.a;
            dkbVar = nznVar.a;
            int size = ((lgq) nznVar.b).size();
            while (true) {
                size--;
                if (size >= 0) {
                    if (((dkb) ((lgq) nznVar.b).get(size)).b <= a2) {
                        dkbVar = (dkb) ((lgq) nznVar.b).get(size);
                        break;
                    }
                } else {
                    break;
                }
            }
        } else {
            dkbVar = new dkb(Math.max(Math.min(a2, new dkb(((dkb) ((nzn) ftcVar.a).a).b).b), ((nzn) ftcVar.a).O().b));
        }
        return (dkb) dkbVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Y() {
    }
}
