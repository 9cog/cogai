package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dod  reason: default package */
/* loaded from: classes.dex */
public final class dod implements dme, djy {
    public static final lph a = flc.a;
    private AudioManager.AudioRecordingCallback A;
    private final dnp B;
    public ViewGroup c;
    public dmf d;
    LinearLayout e;
    public HorizontalScrollView f;
    public cxc g;
    public int h;
    public int i;
    public float j;
    public Typeface k;
    public View l;
    List n;
    private final dle r;
    private final cji s;
    private final AudioManager t;
    private int u;
    private int v;
    private dkf w;
    private ViewGroup x;
    volatile boolean b = false;
    volatile boolean m = true;
    private volatile boolean y = false;
    public volatile boolean o = false;
    private Locale z = Locale.US;
    public final ViewTreeObserver.OnWindowFocusChangeListener p = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: dnu
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            dod dodVar = dod.this;
            dodVar.m = z;
            ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "<init>", 115, "TypingSectionAttacherImpl.java")).v("onWindowFocusChanged(): hasFocus%s ", Boolean.valueOf(z));
            dodVar.z(z);
        }
    };
    public final View.OnFocusChangeListener q = new View.OnFocusChangeListener() { // from class: dnv
        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            dod.this.z(z);
        }
    };

    public dod(dle dleVar, dnp dnpVar, cji cjiVar, AudioManager audioManager) {
        this.r = dleVar;
        this.B = dnpVar;
        int i = lgq.d;
        this.n = lmc.a;
        Context a2 = dleVar.a();
        this.k = dor.c(a2);
        this.j = dor.b(a2, null);
        this.h = ws.p(a2, 16842806);
        this.v = ws.p(a2, R.attr.colorOnSurfaceInverse);
        this.s = cjiVar;
        this.t = audioManager;
    }

    public static final boolean E(ViewGroup viewGroup) {
        if (m(viewGroup) == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "isTypingBoxInitialized", 315, "TypingSectionAttacherImpl.java")).s("Unexpected state - typing view aren't available!");
            return false;
        }
        return true;
    }

    private final Context F() {
        return this.r.a();
    }

    private final void G(ViewGroup viewGroup, dkf dkfVar, dmf dmfVar, cxc cxcVar, View view) {
        if (this.y && E(viewGroup)) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "collapse", 332, "TypingSectionAttacherImpl.java")).s("onInsetsChanged(): IME is gone");
            L(this.x);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) F().getResources().getDimension(R.dimen.call_typing_box_height);
                viewGroup.setLayoutParams(layoutParams);
            }
            o(viewGroup).setVisibility(0);
            m(viewGroup).setVisibility(8);
            this.o = false;
            dmfVar.a(2);
            cxcVar.h();
            view.setVisibility(8);
            int i = this.u;
            if (i >= 0) {
                dkfVar.h(i);
            }
            this.y = false;
        }
    }

    private final void H() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            x(n(viewGroup));
            G(viewGroup, this.w, this.d, this.g, this.l);
        }
    }

    private final void I() {
        this.y = false;
        this.o = false;
        this.m = true;
    }

    private final void J(Consumer consumer) {
        InputMethodManager inputMethodManager = (InputMethodManager) F().getSystemService("input_method");
        if (inputMethodManager == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "runOnInputMethodManager", 494, "TypingSectionAttacherImpl.java")).s("runOnInputMethodManager(): InputMethodManager was unexpectedly null");
        } else {
            consumer.accept(inputMethodManager);
        }
    }

    private static void K(ImageButton imageButton, int i) {
        if (imageButton != null) {
            imageButton.getDrawable().mutate().setTint(i);
        }
    }

    private final void L(ViewGroup viewGroup) {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(4, 300L);
        layoutTransition.addTransitionListener(new dob(this, viewGroup, layoutTransition));
        viewGroup.setLayoutTransition(layoutTransition);
    }

    private final void M(Consumer consumer) {
        if (this.e != null) {
            for (int i = 0; i < this.e.getChildCount(); i++) {
                consumer.accept((Button) this.e.getChildAt(i));
            }
        }
    }

    public static View m(ViewGroup viewGroup) {
        return viewGroup.findViewById(R.id.typing_box);
    }

    public static EditText n(ViewGroup viewGroup) {
        return (EditText) viewGroup.findViewById(R.id.edit_text_box);
    }

    public static ImageButton o(ViewGroup viewGroup) {
        return (ImageButton) viewGroup.findViewById(R.id.keyboard_button);
    }

    public static ImageButton p(ViewGroup viewGroup) {
        return (ImageButton) viewGroup.findViewById(R.id.send_button);
    }

    public final void A() {
        Button button;
        int left;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && (button = (Button) linearLayout.getChildAt(0)) != null) {
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                left = button.getRight() + F().getResources().getDimensionPixelSize(R.dimen.suggestion_chip_margin);
            } else {
                left = button.getLeft() - F().getResources().getDimensionPixelSize(R.dimen.suggestion_chip_margin);
            }
            int top = button.getTop();
            HorizontalScrollView horizontalScrollView = this.f;
            if (horizontalScrollView != null) {
                horizontalScrollView.scrollTo(left, top);
            }
        }
    }

    public final void B(EditText editText) {
        String str;
        Instant instant;
        Locale locale;
        String editable = editText.getText().toString();
        if (!editable.trim().isEmpty()) {
            this.g.o(3);
            cxc cxcVar = this.g;
            chr chrVar = (chr) chu.f(chq.USER_INPUT);
            if (editable != null) {
                chrVar.b = editable;
                Instant now = Instant.now();
                if (now != null) {
                    chrVar.c = now;
                    Locale locale2 = this.z;
                    if (locale2 != null) {
                        chrVar.d = locale2;
                        chq chqVar = chrVar.a;
                        if (chqVar != null && (str = chrVar.b) != null && (instant = chrVar.c) != null && (locale = chrVar.d) != null) {
                            cxcVar.n(new chs(chqVar, str, instant, locale));
                            u();
                        } else {
                            StringBuilder sb = new StringBuilder();
                            if (chrVar.a == null) {
                                sb.append(" type");
                            }
                            if (chrVar.b == null) {
                                sb.append(" text");
                            }
                            if (chrVar.c == null) {
                                sb.append(" timestamp");
                            }
                            if (chrVar.d == null) {
                                sb.append(" language");
                            }
                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                        }
                    } else {
                        throw new NullPointerException("Null language");
                    }
                } else {
                    throw new NullPointerException("Null timestamp");
                }
            } else {
                throw new NullPointerException("Null text");
            }
        }
        editText.getText().clear();
    }

    public final void C(ImageButton imageButton, boolean z) {
        int i;
        if (imageButton == null) {
            return;
        }
        imageButton.setClickable(z);
        imageButton.setEnabled(z);
        imageButton.setFocusable(z);
        if (z) {
            i = this.h;
        } else {
            i = -7829368;
        }
        K(imageButton, i);
    }

    public final void D(int i) {
        HorizontalScrollView horizontalScrollView = this.f;
        if (horizontalScrollView != null) {
            horizontalScrollView.setVisibility(i);
        }
    }

    @Override // defpackage.djy
    public final void Z(int i) {
        this.v = i;
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        q(viewGroup);
    }

    @Override // defpackage.dme
    public final int a() {
        return (F().getResources().getDisplayMetrics().heightPixels - this.w.b) - this.B.a().getInsets(WindowInsets.Type.ime()).bottom;
    }

    @Override // defpackage.djy
    public final void aa(int i) {
        this.h = i;
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        r(viewGroup);
    }

    @Override // defpackage.djy
    public final void ab(float f) {
        this.j = f;
        s();
    }

    @Override // defpackage.djy
    public final void ac(Typeface typeface) {
        this.k = typeface;
        t();
    }

    @Override // defpackage.dme
    public final void c(final ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, final cxc cxcVar, dlc dlcVar, dkf dkfVar, dmf dmfVar, int i) {
        this.c = viewGroup;
        this.u = -1;
        I();
        l().inflate(R.layout.typing_top_bar, viewGroup2, true);
        this.w = dkfVar;
        this.i = i;
        View findViewById = viewGroup2.findViewById(R.id.typing_top_bar);
        this.l = findViewById;
        findViewById.setVisibility(8);
        this.l.findViewById(R.id.hide_keyboard_top_bar_button).setOnClickListener(new dnr(this, viewGroup, 1));
        l().inflate(R.layout.keyboard_box, viewGroup, true);
        viewGroup.setWindowInsetsAnimationCallback(new doa(this, viewGroup, dlcVar, dkfVar, dmfVar, cxcVar));
        o(viewGroup).setOnClickListener(new View.OnClickListener() { // from class: dns
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cxcVar.e();
                ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "showEditBox", 416, "TypingSectionAttacherImpl.java")).s("showEditBox(): switching to type mode.");
                ViewGroup viewGroup4 = viewGroup;
                dod.o(viewGroup4).setVisibility(8);
                ViewGroup.LayoutParams layoutParams = viewGroup4.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    viewGroup4.setLayoutParams(layoutParams);
                }
                final dod dodVar = dod.this;
                if (dod.m(viewGroup4) != null) {
                    dod.m(viewGroup4).setVisibility(0);
                } else {
                    dodVar.l().inflate(R.layout.typing_box, viewGroup4, true);
                    if (dod.E(viewGroup4)) {
                        viewGroup4.findViewById(R.id.send_button).setOnClickListener(new dnr(dodVar, viewGroup4, 2));
                        dodVar.C(dod.p(viewGroup4), !dodVar.b);
                    }
                    if (dod.E(viewGroup4)) {
                        dodVar.f = (HorizontalScrollView) viewGroup4.findViewById(R.id.horizontal_scroll_view);
                        dodVar.D(0);
                        dodVar.e = (LinearLayout) viewGroup4.findViewById(R.id.horizontal_scroll_view_linear_layout);
                        dodVar.e.removeAllViews();
                        for (int i2 = 0; i2 < 5; i2++) {
                            Button button = (Button) dodVar.l().inflate(R.layout.suggestion_chip, (ViewGroup) dodVar.e, false);
                            button.setOnClickListener(new dnr(dodVar, viewGroup4, 0));
                            dodVar.e.addView(button);
                        }
                        if (dodVar.n.isEmpty()) {
                            dodVar.D(8);
                        } else {
                            dodVar.w();
                        }
                    }
                }
                ViewGroup viewGroup5 = dodVar.c;
                if (viewGroup5 != null) {
                    dodVar.r(viewGroup5);
                    dodVar.q(dodVar.c);
                    dodVar.s();
                    dodVar.t();
                }
                dodVar.o = true;
                dodVar.A();
                if (!dod.E(viewGroup4)) {
                    return;
                }
                final EditText n = dod.n(viewGroup4);
                n.getViewTreeObserver().addOnWindowFocusChangeListener(dodVar.p);
                n.setOnFocusChangeListener(dodVar.q);
                n.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: dny
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                        if (i3 == 4) {
                            dod.this.B(n);
                            return false;
                        }
                        return false;
                    }
                });
                n.addTextChangedListener(new doc(dodVar));
                dodVar.d.a(1);
                n.requestFocus();
                dodVar.m = true;
            }
        });
        this.g = cxcVar;
        this.d = dmfVar;
        this.x = viewGroup3;
        K(o(viewGroup), ws.p(F(), R.attr.colorOnSurface));
        K((ImageButton) this.l.findViewById(R.id.hide_keyboard_top_bar_button), ws.p(F(), R.attr.colorOnSurface));
        if (this.s.C()) {
            v(this.t.getActiveRecordingConfigurations());
            this.t.registerAudioRecordingCallback(this.A, null);
        }
    }

    @Override // defpackage.dme
    public final void d() {
        H();
        if (this.s.C()) {
            this.t.unregisterAudioRecordingCallback(this.A);
        }
    }

    @Override // defpackage.dme
    public final void e() {
        this.m = false;
        H();
    }

    @Override // defpackage.dme
    public final void f() {
        this.A = new dnz(this);
    }

    @Override // defpackage.dme
    public final void g() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            EditText n = n(viewGroup);
            if (n != null) {
                n.getViewTreeObserver().removeOnWindowFocusChangeListener(this.p);
            }
            u();
            I();
        }
        if (this.s.C()) {
            this.t.unregisterAudioRecordingCallback(this.A);
        }
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "destroyViews", 653, "TypingSectionAttacherImpl.java")).s("destroyViews() - destroyed typing section views.");
        this.c = null;
        this.e = null;
        this.f = null;
    }

    @Override // defpackage.dme
    public final void h(final int i) {
        boolean z;
        if (i < 100) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        dor.a(new Runnable() { // from class: dnx
            @Override // java.lang.Runnable
            public final void run() {
                dod dodVar = dod.this;
                if (dodVar.c != null) {
                    if (i == 0) {
                        dodVar.u();
                    }
                    dodVar.C(dod.p(dodVar.c), !dodVar.b);
                }
            }
        });
    }

    @Override // defpackage.dme
    public final void i(Locale locale) {
        this.z = locale;
    }

    @Override // defpackage.dme
    public final void j(List list) {
        if (!list.isEmpty()) {
            this.n = list;
            if (this.e != null) {
                w();
            }
        }
    }

    @Override // defpackage.dme
    public final boolean k() {
        if (this.B.a().isVisible(WindowInsets.Type.ime()) && this.m) {
            return true;
        }
        return false;
    }

    public final LayoutInflater l() {
        return LayoutInflater.from(F());
    }

    public final void q(ViewGroup viewGroup) {
        View m = m(viewGroup);
        if (m != null) {
            m.setBackgroundColor(this.v);
        }
    }

    public final void r(ViewGroup viewGroup) {
        EditText n = n(viewGroup);
        if (n != null) {
            n.setTextColor(this.h);
            n.setHintTextColor(ws.o(this.h));
        }
        M(new dnq(this, 2));
        K(p(viewGroup), this.h);
    }

    public final void s() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            EditText n = n(viewGroup);
            if (n != null) {
                n.setTextSize(0, this.j);
            }
            M(new dnq(this, 4));
            View view = this.l;
            if (view != null) {
                ((TextView) view.findViewById(R.id.call_muted_text)).setTextSize(0, this.j);
            }
        }
    }

    public final void t() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        EditText n = n(viewGroup);
        if (n != null) {
            n.setTypeface(this.k);
        }
        M(new dnq(this, 3));
    }

    public final void u() {
        int i = lgq.d;
        this.n = lmc.a;
        D(8);
    }

    public final void v(List list) {
        lgq lgqVar;
        if (this.c != null) {
            boolean z = true;
            if (list.isEmpty()) {
                int i = lgq.d;
                lgqVar = lmc.a;
            } else {
                Stream filter = Collection.EL.stream(list).filter(new Predicate(this) { // from class: dnw
                    public final /* synthetic */ dod a;

                    {
                        this.a = this;
                    }

                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        if (r2 != 0) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        if (r2 != 0) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        if (r2 != 0) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        if (r2 != 0) {
                            if (((AudioRecordingConfiguration) obj).getClientUid() == this.a.i) {
                                return true;
                            }
                            return false;
                        } else if (((AudioRecordingConfiguration) obj).getClientUid() == this.a.i) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                });
                int i2 = lgq.d;
                lgqVar = (lgq) filter.collect(led.a);
            }
            if ((!lgqVar.isEmpty() && Collection.EL.stream(lgqVar).allMatch(new Predicate() { // from class: dnt
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            lph lphVar = dod.a;
                            if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 7) {
                                return false;
                            }
                            return true;
                        }
                        lph lphVar2 = dod.a;
                        if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 3) {
                            return false;
                        }
                        return true;
                    }
                    lph lphVar3 = dod.a;
                    if (((AudioRecordingConfiguration) obj).getClientAudioSource() == 7) {
                        return false;
                    }
                    return true;
                }
            })) || ((list.isEmpty() || !Collection.EL.stream(list).filter(new Predicate(this) { // from class: dnw
                public final /* synthetic */ dod a;

                {
                    this.a = this;
                }

                public final /* synthetic */ Predicate and(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    if (r2 != 0) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if (r2 != 0) {
                        if (((AudioRecordingConfiguration) obj).getClientUid() == this.a.i) {
                            return true;
                        }
                        return false;
                    } else if (((AudioRecordingConfiguration) obj).getClientUid() == this.a.i) {
                        return true;
                    } else {
                        return false;
                    }
                }
            }).anyMatch(new Predicate() { // from class: dnt
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            lph lphVar = dod.a;
                            if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 7) {
                                return false;
                            }
                            return true;
                        }
                        lph lphVar2 = dod.a;
                        if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 3) {
                            return false;
                        }
                        return true;
                    }
                    lph lphVar3 = dod.a;
                    if (((AudioRecordingConfiguration) obj).getClientAudioSource() == 7) {
                        return false;
                    }
                    return true;
                }
            })) && (list.isEmpty() || !Collection.EL.stream(list).anyMatch(new Predicate() { // from class: dnt
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            lph lphVar = dod.a;
                            if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 7) {
                                return false;
                            }
                            return true;
                        }
                        lph lphVar2 = dod.a;
                        if (((AudioRecordingConfiguration) obj).getClientAudioSource() != 3) {
                            return false;
                        }
                        return true;
                    }
                    lph lphVar3 = dod.a;
                    if (((AudioRecordingConfiguration) obj).getClientAudioSource() == 7) {
                        return false;
                    }
                    return true;
                }
            })))) {
                z = false;
            }
            ViewGroup viewGroup = this.c;
            hgz.at(viewGroup);
            C(o(viewGroup), z);
            ViewGroup viewGroup2 = this.c;
            hgz.at(viewGroup2);
            C(p(viewGroup2), z);
            return;
        }
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "disableKeyboardAndSendButtonsIfNeeded", 524, "TypingSectionAttacherImpl.java")).s("typingAreaRoot is null");
    }

    public final void w() {
        if (!this.n.isEmpty() && this.e != null) {
            int i = 0;
            while (i < this.n.size()) {
                if (i < this.e.getChildCount()) {
                    Button button = (Button) this.e.getChildAt(i);
                    button.setText((CharSequence) this.n.get(i));
                    button.setVisibility(0);
                }
                i++;
            }
            while (i < this.e.getChildCount()) {
                ((Button) this.e.getChildAt(i)).setVisibility(8);
                i++;
            }
            A();
            D(0);
        }
    }

    public final void x(EditText editText) {
        if (editText != null) {
            J(new dnq(editText, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y(ViewGroup viewGroup, dlc dlcVar, dkf dkfVar, dmf dmfVar, cxc cxcVar, View view) {
        if (this.m) {
            if (k()) {
                if (!this.y) {
                    if (!this.m && this.o) {
                        G(viewGroup, dkfVar, this.d, this.g, view);
                        return;
                    } else if (this.m) {
                        L(this.x);
                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl", "expand", 375, "TypingSectionAttacherImpl.java")).s("onInsetsChanged(): IME is visible");
                        dlcVar.a(a());
                        view.setVisibility(0);
                        this.u = dkfVar.e();
                        dkfVar.h(dkfVar.b);
                        this.y = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            G(viewGroup, dkfVar, dmfVar, cxcVar, view);
        }
    }

    public final void z(boolean z) {
        if (z && this.m) {
            J(new dnq(this, 0));
        }
    }

    @Override // defpackage.dme
    public final djy b() {
        return this;
    }
}
