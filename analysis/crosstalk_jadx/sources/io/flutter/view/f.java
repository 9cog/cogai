package io.flutter.view;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e7.a;
import io.flutter.plugin.platform.s;
import io.flutter.view.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class f extends AccessibilityNodeProvider {

    /* renamed from: a  reason: collision with root package name */
    private final View f10629a;

    /* renamed from: b  reason: collision with root package name */
    private final e7.a f10630b;

    /* renamed from: c  reason: collision with root package name */
    private final AccessibilityManager f10631c;

    /* renamed from: d  reason: collision with root package name */
    private final AccessibilityViewEmbedder f10632d;

    /* renamed from: e  reason: collision with root package name */
    private final s f10633e;

    /* renamed from: f  reason: collision with root package name */
    private final ContentResolver f10634f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<Integer, l> f10635g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<Integer, h> f10636h;

    /* renamed from: i  reason: collision with root package name */
    private l f10637i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f10638j;

    /* renamed from: k  reason: collision with root package name */
    private Integer f10639k;

    /* renamed from: l  reason: collision with root package name */
    private int f10640l;

    /* renamed from: m  reason: collision with root package name */
    private l f10641m;

    /* renamed from: n  reason: collision with root package name */
    private l f10642n;

    /* renamed from: o  reason: collision with root package name */
    private l f10643o;

    /* renamed from: p  reason: collision with root package name */
    private final List<Integer> f10644p;

    /* renamed from: q  reason: collision with root package name */
    private int f10645q;

    /* renamed from: r  reason: collision with root package name */
    private Integer f10646r;

    /* renamed from: s  reason: collision with root package name */
    private k f10647s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f10648t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f10649u;

    /* renamed from: v  reason: collision with root package name */
    private final a.b f10650v;

    /* renamed from: w  reason: collision with root package name */
    private final AccessibilityManager.AccessibilityStateChangeListener f10651w;

    /* renamed from: x  reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f10652x;

    /* renamed from: y  reason: collision with root package name */
    private final ContentObserver f10653y;

    /* renamed from: z  reason: collision with root package name */
    private static final int f10628z = ((g.SCROLL_RIGHT.value | g.SCROLL_LEFT.value) | g.SCROLL_UP.value) | g.SCROLL_DOWN.value;
    private static final int A = ((((((((((i.HAS_CHECKED_STATE.value | i.IS_CHECKED.value) | i.IS_SELECTED.value) | i.IS_TEXT_FIELD.value) | i.IS_FOCUSED.value) | i.HAS_ENABLED_STATE.value) | i.IS_ENABLED.value) | i.IS_IN_MUTUALLY_EXCLUSIVE_GROUP.value) | i.HAS_TOGGLED_STATE.value) | i.IS_TOGGLED.value) | i.IS_FOCUSABLE.value) | i.IS_SLIDER.value;
    private static int B = 267386881;
    static int C = (g.DID_GAIN_ACCESSIBILITY_FOCUS.value & g.DID_LOSE_ACCESSIBILITY_FOCUS.value) & g.SHOW_ON_SCREEN.value;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements a.b {
        a() {
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.a
        public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            }
            f.this.d0(byteBuffer, strArr, byteBufferArr);
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.a
        public void b(ByteBuffer byteBuffer, String[] strArr) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            f.this.c0(byteBuffer, strArr);
        }

        @Override // e7.a.b
        public void c(int i10) {
            f.this.T(i10, 1);
        }

        @Override // e7.a.b
        public void d(String str) {
            f.this.f10629a.announceForAccessibility(str);
        }

        @Override // e7.a.b
        public void e(String str) {
            if (Build.VERSION.SDK_INT >= 28) {
                return;
            }
            AccessibilityEvent I = f.this.I(0, 32);
            I.getText().add(str);
            f.this.U(I);
        }

        @Override // e7.a.b
        public void f(int i10) {
            f.this.T(i10, 8);
        }

        @Override // e7.a.b
        public void g(int i10) {
            f.this.T(i10, 2);
        }
    }

    /* loaded from: classes.dex */
    class b implements AccessibilityManager.AccessibilityStateChangeListener {
        b() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z9) {
            if (f.this.f10649u) {
                return;
            }
            f fVar = f.this;
            if (z9) {
                fVar.f10630b.g(f.this.f10650v);
                f.this.f10630b.e();
            } else {
                fVar.Y(false);
                f.this.f10630b.g(null);
                f.this.f10630b.d();
            }
            if (f.this.f10647s != null) {
                f.this.f10647s.a(z9, f.this.f10631c.isTouchExplorationEnabled());
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends ContentObserver {
        c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9) {
            onChange(z9, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9, Uri uri) {
            if (f.this.f10649u) {
                return;
            }
            String string = Settings.Global.getString(f.this.f10634f, "transition_animation_scale");
            if (string != null && string.equals("0")) {
                f.f(f.this, EnumC0148f.DISABLE_ANIMATIONS.value);
            } else {
                f.e(f.this, ~EnumC0148f.DISABLE_ANIMATIONS.value);
            }
            f.this.V();
        }
    }

    /* loaded from: classes.dex */
    class d implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f10657a;

        d(AccessibilityManager accessibilityManager) {
            this.f10657a = accessibilityManager;
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z9) {
            if (f.this.f10649u) {
                return;
            }
            if (!z9) {
                f.this.Y(false);
                f.this.N();
            }
            if (f.this.f10647s != null) {
                f.this.f10647s.a(this.f10657a.isEnabled(), z9);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10659a;

        static {
            int[] iArr = new int[o.values().length];
            f10659a = iArr;
            try {
                iArr[o.SPELLOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10659a[o.LOCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.flutter.view.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0148f {
        ACCESSIBLE_NAVIGATION(1),
        INVERT_COLORS(2),
        DISABLE_ANIMATIONS(4),
        BOLD_TEXT(8),
        REDUCE_MOTION(16),
        HIGH_CONTRAST(32),
        ON_OFF_SWITCH_LABELS(64);
        
        final int value;

        EnumC0148f(int i10) {
            this.value = i10;
        }
    }

    /* loaded from: classes.dex */
    public enum g {
        TAP(1),
        LONG_PRESS(2),
        SCROLL_LEFT(4),
        SCROLL_RIGHT(8),
        SCROLL_UP(16),
        SCROLL_DOWN(32),
        INCREASE(64),
        DECREASE(RecognitionOptions.ITF),
        SHOW_ON_SCREEN(RecognitionOptions.QR_CODE),
        MOVE_CURSOR_FORWARD_BY_CHARACTER(RecognitionOptions.UPC_A),
        MOVE_CURSOR_BACKWARD_BY_CHARACTER(RecognitionOptions.UPC_E),
        SET_SELECTION(RecognitionOptions.PDF417),
        COPY(RecognitionOptions.AZTEC),
        CUT(8192),
        PASTE(16384),
        DID_GAIN_ACCESSIBILITY_FOCUS(RecognitionOptions.TEZ_CODE),
        DID_LOSE_ACCESSIBILITY_FOCUS(65536),
        CUSTOM_ACTION(131072),
        DISMISS(262144),
        MOVE_CURSOR_FORWARD_BY_WORD(524288),
        MOVE_CURSOR_BACKWARD_BY_WORD(1048576),
        SET_TEXT(2097152);
        
        public final int value;

        g(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private int f10660a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f10661b = -1;

        /* renamed from: c  reason: collision with root package name */
        private int f10662c = -1;

        /* renamed from: d  reason: collision with root package name */
        private String f10663d;

        /* renamed from: e  reason: collision with root package name */
        private String f10664e;

        h() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum i {
        HAS_CHECKED_STATE(1),
        IS_CHECKED(2),
        IS_SELECTED(4),
        IS_BUTTON(8),
        IS_TEXT_FIELD(16),
        IS_FOCUSED(32),
        HAS_ENABLED_STATE(64),
        IS_ENABLED(RecognitionOptions.ITF),
        IS_IN_MUTUALLY_EXCLUSIVE_GROUP(RecognitionOptions.QR_CODE),
        IS_HEADER(RecognitionOptions.UPC_A),
        IS_OBSCURED(RecognitionOptions.UPC_E),
        SCOPES_ROUTE(RecognitionOptions.PDF417),
        NAMES_ROUTE(RecognitionOptions.AZTEC),
        IS_HIDDEN(8192),
        IS_IMAGE(16384),
        IS_LIVE_REGION(RecognitionOptions.TEZ_CODE),
        HAS_TOGGLED_STATE(65536),
        IS_TOGGLED(131072),
        HAS_IMPLICIT_SCROLLING(262144),
        IS_MULTILINE(524288),
        IS_READ_ONLY(1048576),
        IS_FOCUSABLE(2097152),
        IS_LINK(4194304),
        IS_SLIDER(8388608),
        IS_KEYBOARD_KEY(16777216),
        IS_CHECK_STATE_MIXED(33554432),
        HAS_EXPANDED_STATE(67108864),
        IS_EXPANDED(134217728);
        
        final int value;

        i(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j extends n {

        /* renamed from: d  reason: collision with root package name */
        String f10665d;

        private j() {
            super(null);
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        void a(boolean z9, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {
        private p B;
        private int D;
        private int E;
        private int F;
        private int G;
        private float H;
        private float I;
        private float J;
        private String K;
        private String L;
        private float M;
        private float N;
        private float O;
        private float P;
        private float[] Q;
        private l R;
        private List<h> U;
        private h V;
        private h W;
        private float[] Y;

        /* renamed from: a  reason: collision with root package name */
        final f f10666a;

        /* renamed from: a0  reason: collision with root package name */
        private float[] f10667a0;

        /* renamed from: b0  reason: collision with root package name */
        private Rect f10669b0;

        /* renamed from: c  reason: collision with root package name */
        private int f10670c;

        /* renamed from: d  reason: collision with root package name */
        private int f10671d;

        /* renamed from: e  reason: collision with root package name */
        private int f10672e;

        /* renamed from: f  reason: collision with root package name */
        private int f10673f;

        /* renamed from: g  reason: collision with root package name */
        private int f10674g;

        /* renamed from: h  reason: collision with root package name */
        private int f10675h;

        /* renamed from: i  reason: collision with root package name */
        private int f10676i;

        /* renamed from: j  reason: collision with root package name */
        private int f10677j;

        /* renamed from: k  reason: collision with root package name */
        private int f10678k;

        /* renamed from: l  reason: collision with root package name */
        private float f10679l;

        /* renamed from: m  reason: collision with root package name */
        private float f10680m;

        /* renamed from: n  reason: collision with root package name */
        private float f10681n;

        /* renamed from: o  reason: collision with root package name */
        private String f10682o;

        /* renamed from: p  reason: collision with root package name */
        private String f10683p;

        /* renamed from: q  reason: collision with root package name */
        private List<n> f10684q;

        /* renamed from: r  reason: collision with root package name */
        private String f10685r;

        /* renamed from: s  reason: collision with root package name */
        private List<n> f10686s;

        /* renamed from: t  reason: collision with root package name */
        private String f10687t;

        /* renamed from: u  reason: collision with root package name */
        private List<n> f10688u;

        /* renamed from: v  reason: collision with root package name */
        private String f10689v;

        /* renamed from: w  reason: collision with root package name */
        private List<n> f10690w;

        /* renamed from: x  reason: collision with root package name */
        private String f10691x;

        /* renamed from: y  reason: collision with root package name */
        private List<n> f10692y;

        /* renamed from: z  reason: collision with root package name */
        private String f10693z;

        /* renamed from: b  reason: collision with root package name */
        private int f10668b = -1;
        private int A = -1;
        private boolean C = false;
        private List<l> S = new ArrayList();
        private List<l> T = new ArrayList();
        private boolean X = true;
        private boolean Z = true;

        l(f fVar) {
            this.f10666a = fVar;
        }

        private float A0(float f10, float f11, float f12, float f13) {
            return Math.max(f10, Math.max(f11, Math.max(f12, f13)));
        }

        private float B0(float f10, float f11, float f12, float f13) {
            return Math.min(f10, Math.min(f11, Math.min(f12, f13)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean C0(l lVar, m7.d<l> dVar) {
            return (lVar == null || lVar.l0(dVar) == null) ? false : true;
        }

        private void D0(float[] fArr, float[] fArr2, float[] fArr3) {
            Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
            float f10 = fArr[3];
            fArr[0] = fArr[0] / f10;
            fArr[1] = fArr[1] / f10;
            fArr[2] = fArr[2] / f10;
            fArr[3] = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E0(float[] fArr, Set<l> set, boolean z9) {
            set.add(this);
            if (this.Z) {
                z9 = true;
            }
            if (z9) {
                if (this.f10667a0 == null) {
                    this.f10667a0 = new float[16];
                }
                if (this.Q == null) {
                    this.Q = new float[16];
                }
                Matrix.multiplyMM(this.f10667a0, 0, fArr, 0, this.Q, 0);
                float[] fArr2 = {this.M, this.N, 0.0f, 1.0f};
                float[] fArr3 = new float[4];
                float[] fArr4 = new float[4];
                float[] fArr5 = new float[4];
                float[] fArr6 = new float[4];
                D0(fArr3, this.f10667a0, fArr2);
                fArr2[0] = this.O;
                fArr2[1] = this.N;
                D0(fArr4, this.f10667a0, fArr2);
                fArr2[0] = this.O;
                fArr2[1] = this.P;
                D0(fArr5, this.f10667a0, fArr2);
                fArr2[0] = this.M;
                fArr2[1] = this.P;
                D0(fArr6, this.f10667a0, fArr2);
                if (this.f10669b0 == null) {
                    this.f10669b0 = new Rect();
                }
                this.f10669b0.set(Math.round(B0(fArr3[0], fArr4[0], fArr5[0], fArr6[0])), Math.round(B0(fArr3[1], fArr4[1], fArr5[1], fArr6[1])), Math.round(A0(fArr3[0], fArr4[0], fArr5[0], fArr6[0])), Math.round(A0(fArr3[1], fArr4[1], fArr5[1], fArr6[1])));
                this.Z = false;
            }
            int i10 = -1;
            for (l lVar : this.S) {
                lVar.A = i10;
                i10 = lVar.f10668b;
                lVar.E0(this.f10667a0, set, z9);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F0(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
            this.C = true;
            this.K = this.f10685r;
            this.L = this.f10683p;
            this.D = this.f10670c;
            this.E = this.f10671d;
            this.F = this.f10674g;
            this.G = this.f10675h;
            this.H = this.f10679l;
            this.I = this.f10680m;
            this.J = this.f10681n;
            this.f10670c = byteBuffer.getInt();
            this.f10671d = byteBuffer.getInt();
            this.f10672e = byteBuffer.getInt();
            this.f10673f = byteBuffer.getInt();
            this.f10674g = byteBuffer.getInt();
            this.f10675h = byteBuffer.getInt();
            this.f10676i = byteBuffer.getInt();
            this.f10677j = byteBuffer.getInt();
            this.f10678k = byteBuffer.getInt();
            this.f10679l = byteBuffer.getFloat();
            this.f10680m = byteBuffer.getFloat();
            this.f10681n = byteBuffer.getFloat();
            int i10 = byteBuffer.getInt();
            this.f10682o = i10 == -1 ? null : strArr[i10];
            int i11 = byteBuffer.getInt();
            this.f10683p = i11 == -1 ? null : strArr[i11];
            this.f10684q = q0(byteBuffer, byteBufferArr);
            int i12 = byteBuffer.getInt();
            this.f10685r = i12 == -1 ? null : strArr[i12];
            this.f10686s = q0(byteBuffer, byteBufferArr);
            int i13 = byteBuffer.getInt();
            this.f10687t = i13 == -1 ? null : strArr[i13];
            this.f10688u = q0(byteBuffer, byteBufferArr);
            int i14 = byteBuffer.getInt();
            this.f10689v = i14 == -1 ? null : strArr[i14];
            this.f10690w = q0(byteBuffer, byteBufferArr);
            int i15 = byteBuffer.getInt();
            this.f10691x = i15 == -1 ? null : strArr[i15];
            this.f10692y = q0(byteBuffer, byteBufferArr);
            int i16 = byteBuffer.getInt();
            this.f10693z = i16 == -1 ? null : strArr[i16];
            this.B = p.i(byteBuffer.getInt());
            this.M = byteBuffer.getFloat();
            this.N = byteBuffer.getFloat();
            this.O = byteBuffer.getFloat();
            this.P = byteBuffer.getFloat();
            if (this.Q == null) {
                this.Q = new float[16];
            }
            for (int i17 = 0; i17 < 16; i17++) {
                this.Q[i17] = byteBuffer.getFloat();
            }
            this.X = true;
            this.Z = true;
            int i18 = byteBuffer.getInt();
            this.S.clear();
            this.T.clear();
            for (int i19 = 0; i19 < i18; i19++) {
                l z9 = this.f10666a.z(byteBuffer.getInt());
                z9.R = this;
                this.S.add(z9);
            }
            for (int i20 = 0; i20 < i18; i20++) {
                l z10 = this.f10666a.z(byteBuffer.getInt());
                z10.R = this;
                this.T.add(z10);
            }
            int i21 = byteBuffer.getInt();
            if (i21 == 0) {
                this.U = null;
                return;
            }
            List<h> list = this.U;
            if (list == null) {
                this.U = new ArrayList(i21);
            } else {
                list.clear();
            }
            for (int i22 = 0; i22 < i21; i22++) {
                h y9 = this.f10666a.y(byteBuffer.getInt());
                if (y9.f10662c == g.TAP.value) {
                    this.V = y9;
                } else if (y9.f10662c == g.LONG_PRESS.value) {
                    this.W = y9;
                } else {
                    this.U.add(y9);
                }
                this.U.add(y9);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(List<l> list) {
            if (x0(i.SCOPES_ROUTE)) {
                list.add(this);
            }
            for (l lVar : this.S) {
                lVar.g0(list);
            }
        }

        private SpannableString h0(String str, List<n> list) {
            if (str == null) {
                return null;
            }
            SpannableString spannableString = new SpannableString(str);
            if (list != null) {
                for (n nVar : list) {
                    int i10 = e.f10659a[nVar.f10696c.ordinal()];
                    if (i10 == 1) {
                        spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), nVar.f10694a, nVar.f10695b, 0);
                    } else if (i10 == 2) {
                        spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((j) nVar).f10665d)), nVar.f10694a, nVar.f10695b, 0);
                    }
                }
            }
            return spannableString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i0() {
            String str;
            String str2 = this.f10683p;
            if (str2 == null && this.L == null) {
                return false;
            }
            return str2 == null || (str = this.L) == null || !str2.equals(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j0() {
            return (Float.isNaN(this.f10679l) || Float.isNaN(this.H) || this.H == this.f10679l) ? false : true;
        }

        private void k0() {
            if (this.X) {
                this.X = false;
                if (this.Y == null) {
                    this.Y = new float[16];
                }
                if (Matrix.invertM(this.Y, 0, this.Q, 0)) {
                    return;
                }
                Arrays.fill(this.Y, 0.0f);
            }
        }

        private l l0(m7.d<l> dVar) {
            for (l lVar = this.R; lVar != null; lVar = lVar.R) {
                if (dVar.test(lVar)) {
                    return lVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Rect m0() {
            return this.f10669b0;
        }

        static /* synthetic */ int n(l lVar, int i10) {
            int i11 = lVar.f10675h + i10;
            lVar.f10675h = i11;
            return i11;
        }

        private CharSequence n0() {
            return h0(this.f10691x, this.f10692y);
        }

        static /* synthetic */ int o(l lVar, int i10) {
            int i11 = lVar.f10675h - i10;
            lVar.f10675h = i11;
            return i11;
        }

        private CharSequence o0() {
            return h0(this.f10683p, this.f10684q);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String p0() {
            String str;
            if (!x0(i.NAMES_ROUTE) || (str = this.f10683p) == null || str.isEmpty()) {
                for (l lVar : this.S) {
                    String p02 = lVar.p0();
                    if (p02 != null && !p02.isEmpty()) {
                        return p02;
                    }
                }
                return null;
            }
            return this.f10683p;
        }

        private List<n> q0(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
            int i10 = byteBuffer.getInt();
            if (i10 == -1) {
                return null;
            }
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = byteBuffer.getInt();
                int i13 = byteBuffer.getInt();
                o oVar = o.values()[byteBuffer.getInt()];
                int i14 = e.f10659a[oVar.ordinal()];
                if (i14 == 1) {
                    byteBuffer.getInt();
                    m mVar = new m(null);
                    mVar.f10694a = i12;
                    mVar.f10695b = i13;
                    mVar.f10696c = oVar;
                    arrayList.add(mVar);
                } else if (i14 == 2) {
                    ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                    j jVar = new j(null);
                    jVar.f10694a = i12;
                    jVar.f10695b = i13;
                    jVar.f10696c = oVar;
                    jVar.f10665d = Charset.forName("UTF-8").decode(byteBuffer2).toString();
                    arrayList.add(jVar);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CharSequence r0() {
            CharSequence[] charSequenceArr = {o0(), n0()};
            CharSequence charSequence = null;
            for (int i10 = 0; i10 < 2; i10++) {
                CharSequence charSequence2 = charSequenceArr[i10];
                if (charSequence2 != null && charSequence2.length() > 0) {
                    charSequence = (charSequence == null || charSequence.length() == 0) ? charSequence2 : TextUtils.concat(charSequence, ", ", charSequence2);
                }
            }
            return charSequence;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CharSequence s0() {
            return h0(this.f10685r, this.f10686s);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CharSequence t0() {
            CharSequence[] charSequenceArr = {s0(), o0(), n0()};
            CharSequence charSequence = null;
            for (int i10 = 0; i10 < 3; i10++) {
                CharSequence charSequence2 = charSequenceArr[i10];
                if (charSequence2 != null && charSequence2.length() > 0) {
                    charSequence = (charSequence == null || charSequence.length() == 0) ? charSequence2 : TextUtils.concat(charSequence, ", ", charSequence2);
                }
            }
            return charSequence;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean u0(g gVar) {
            return (gVar.value & this.E) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean v0(i iVar) {
            return (iVar.value & this.D) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean w0(g gVar) {
            return (gVar.value & this.f10671d) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean x0(i iVar) {
            return (iVar.value & this.f10670c) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public l y0(float[] fArr, boolean z9) {
            float f10 = fArr[3];
            boolean z10 = false;
            float f11 = fArr[0] / f10;
            float f12 = fArr[1] / f10;
            if (f11 < this.M || f11 >= this.O || f12 < this.N || f12 >= this.P) {
                return null;
            }
            float[] fArr2 = new float[4];
            for (l lVar : this.T) {
                if (!lVar.x0(i.IS_HIDDEN)) {
                    lVar.k0();
                    Matrix.multiplyMV(fArr2, 0, lVar.Y, 0, fArr, 0);
                    l y02 = lVar.y0(fArr2, z9);
                    if (y02 != null) {
                        return y02;
                    }
                }
            }
            if (z9 && this.f10676i != -1) {
                z10 = true;
            }
            if (z0() || z10) {
                return this;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean z0() {
            String str;
            String str2;
            String str3;
            if (x0(i.SCOPES_ROUTE)) {
                return false;
            }
            return (!x0(i.IS_FOCUSABLE) && (this.f10671d & (~f.f10628z)) == 0 && (this.f10670c & f.A) == 0 && ((str = this.f10683p) == null || str.isEmpty()) && (((str2 = this.f10685r) == null || str2.isEmpty()) && ((str3 = this.f10691x) == null || str3.isEmpty()))) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m extends n {
        private m() {
            super(null);
        }

        /* synthetic */ m(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n {

        /* renamed from: a  reason: collision with root package name */
        int f10694a;

        /* renamed from: b  reason: collision with root package name */
        int f10695b;

        /* renamed from: c  reason: collision with root package name */
        o f10696c;

        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum o {
        SPELLOUT,
        LOCALE
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum p {
        UNKNOWN,
        LTR,
        RTL;

        public static p i(int i10) {
            return i10 != 1 ? i10 != 2 ? UNKNOWN : LTR : RTL;
        }
    }

    public f(View view, e7.a aVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, s sVar) {
        this(view, aVar, accessibilityManager, contentResolver, new AccessibilityViewEmbedder(view, 65536), sVar);
    }

    public f(View view, e7.a aVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, AccessibilityViewEmbedder accessibilityViewEmbedder, s sVar) {
        this.f10635g = new HashMap();
        this.f10636h = new HashMap();
        this.f10640l = 0;
        this.f10644p = new ArrayList();
        this.f10645q = 0;
        this.f10646r = 0;
        this.f10648t = false;
        this.f10649u = false;
        this.f10650v = new a();
        b bVar = new b();
        this.f10651w = bVar;
        c cVar = new c(new Handler());
        this.f10653y = cVar;
        this.f10629a = view;
        this.f10630b = aVar;
        this.f10631c = accessibilityManager;
        this.f10634f = contentResolver;
        this.f10632d = accessibilityViewEmbedder;
        this.f10633e = sVar;
        bVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(bVar);
        d dVar = new d(accessibilityManager);
        this.f10652x = dVar;
        dVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(dVar);
        cVar.onChange(false);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, cVar);
        if (Build.VERSION.SDK_INT >= 31) {
            Z();
        }
        sVar.a(this);
    }

    private l A() {
        return this.f10635g.get(0);
    }

    private void B(float f10, float f11, boolean z9) {
        l y02;
        if (this.f10635g.isEmpty() || (y02 = A().y0(new float[]{f10, f11, 0.0f, 1.0f}, z9)) == this.f10643o) {
            return;
        }
        if (y02 != null) {
            T(y02.f10668b, RecognitionOptions.ITF);
        }
        l lVar = this.f10643o;
        if (lVar != null) {
            T(lVar.f10668b, RecognitionOptions.QR_CODE);
        }
        this.f10643o = y02;
    }

    private boolean D(l lVar) {
        if (lVar.x0(i.SCOPES_ROUTE)) {
            return false;
        }
        return (lVar.t0() == null && (lVar.f10671d & (~C)) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean F(l lVar, l lVar2) {
        return lVar2 == lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean G(l lVar) {
        return lVar.x0(i.HAS_IMPLICIT_SCROLLING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessibilityEvent I(int i10, int i11) {
        AccessibilityEvent H = H(i11);
        H.setPackageName(this.f10629a.getContext().getPackageName());
        H.setSource(this.f10629a, i10);
        return H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        l lVar = this.f10643o;
        if (lVar != null) {
            T(lVar.f10668b, RecognitionOptions.QR_CODE);
            this.f10643o = null;
        }
    }

    private void O(l lVar) {
        String p02 = lVar.p0();
        if (p02 == null) {
            p02 = " ";
        }
        if (Build.VERSION.SDK_INT >= 28) {
            X(p02);
            return;
        }
        AccessibilityEvent I = I(lVar.f10668b, 32);
        I.getText().add(p02);
        U(I);
    }

    private boolean P(l lVar, int i10, Bundle bundle, boolean z9) {
        int i11 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z10 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i12 = lVar.f10674g;
        int i13 = lVar.f10675h;
        R(lVar, i11, z9, z10);
        if (i12 != lVar.f10674g || i13 != lVar.f10675h) {
            String str = lVar.f10685r != null ? lVar.f10685r : "";
            AccessibilityEvent I = I(lVar.f10668b, 8192);
            I.getText().add(str);
            I.setFromIndex(lVar.f10674g);
            I.setToIndex(lVar.f10675h);
            I.setItemCount(str.length());
            U(I);
        }
        if (i11 == 1) {
            if (z9) {
                g gVar = g.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (lVar.w0(gVar)) {
                    this.f10630b.c(i10, gVar, Boolean.valueOf(z10));
                    return true;
                }
            }
            if (z9) {
                return false;
            }
            g gVar2 = g.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
            if (lVar.w0(gVar2)) {
                this.f10630b.c(i10, gVar2, Boolean.valueOf(z10));
                return true;
            }
            return false;
        } else if (i11 != 2) {
            return i11 == 4 || i11 == 8 || i11 == 16;
        } else {
            if (z9) {
                g gVar3 = g.MOVE_CURSOR_FORWARD_BY_WORD;
                if (lVar.w0(gVar3)) {
                    this.f10630b.c(i10, gVar3, Boolean.valueOf(z10));
                    return true;
                }
            }
            if (z9) {
                return false;
            }
            g gVar4 = g.MOVE_CURSOR_BACKWARD_BY_WORD;
            if (lVar.w0(gVar4)) {
                this.f10630b.c(i10, gVar4, Boolean.valueOf(z10));
                return true;
            }
            return false;
        }
    }

    private boolean Q(l lVar, int i10, Bundle bundle) {
        String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
        this.f10630b.c(i10, g.SET_TEXT, string);
        lVar.f10685r = string;
        lVar.f10686s = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
        if (r6 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0024, code lost:
        r5 = r4.f10685r.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
        r4.f10675h = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
        r4.f10675h = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
        if (r5.find() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
        io.flutter.view.f.l.n(r4, r5.start(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
        if (r5.find() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
        r5 = r5.start(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
        if (r5.find() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
        if (r5.find() != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void R(l lVar, int i10, boolean z9, boolean z10) {
        Matcher matcher;
        Matcher matcher2;
        if (lVar.f10675h < 0 || lVar.f10674g < 0) {
            return;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8 || i10 == 16) {
                    }
                } else if (z9 && lVar.f10675h < lVar.f10685r.length()) {
                    matcher2 = Pattern.compile("(?!^)(\\n)").matcher(lVar.f10685r.substring(lVar.f10675h));
                } else if (!z9 && lVar.f10675h > 0) {
                    matcher = Pattern.compile("(?s:.*)(\\n)").matcher(lVar.f10685r.substring(0, lVar.f10675h));
                }
            } else if (z9 && lVar.f10675h < lVar.f10685r.length()) {
                matcher2 = Pattern.compile("\\p{L}(\\b)").matcher(lVar.f10685r.substring(lVar.f10675h));
                matcher2.find();
            } else if (!z9 && lVar.f10675h > 0) {
                matcher = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(lVar.f10685r.substring(0, lVar.f10675h));
            }
        } else if (z9 && lVar.f10675h < lVar.f10685r.length()) {
            l.n(lVar, 1);
        } else if (!z9 && lVar.f10675h > 0) {
            l.o(lVar, 1);
        }
        if (z10) {
            return;
        }
        lVar.f10674g = lVar.f10675h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(AccessibilityEvent accessibilityEvent) {
        if (this.f10631c.isEnabled()) {
            this.f10629a.getParent().requestSendAccessibilityEvent(this.f10629a, accessibilityEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        this.f10630b.f(this.f10640l);
    }

    private void W(int i10) {
        AccessibilityEvent I = I(i10, RecognitionOptions.PDF417);
        I.setContentChangeTypes(1);
        U(I);
    }

    @TargetApi(28)
    private void X(String str) {
        this.f10629a.setAccessibilityPaneTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(boolean z9) {
        if (this.f10648t == z9) {
            return;
        }
        this.f10648t = z9;
        this.f10640l = z9 ? this.f10640l | EnumC0148f.ACCESSIBLE_NAVIGATION.value : this.f10640l & (~EnumC0148f.ACCESSIBLE_NAVIGATION.value);
        V();
    }

    @TargetApi(31)
    private void Z() {
        View view = this.f10629a;
        if (view == null || view.getResources() == null) {
            return;
        }
        int i10 = this.f10629a.getResources().getConfiguration().fontWeightAdjustment;
        this.f10640l = i10 != Integer.MAX_VALUE && i10 >= 300 ? this.f10640l | EnumC0148f.BOLD_TEXT.value : this.f10640l & EnumC0148f.BOLD_TEXT.value;
        V();
    }

    private boolean b0(final l lVar) {
        return lVar.f10677j > 0 && (l.C0(this.f10637i, new m7.d() { // from class: io.flutter.view.d
            @Override // m7.d
            public final boolean test(Object obj) {
                boolean F;
                F = f.F(f.l.this, (f.l) obj);
                return F;
            }
        }) || !l.C0(this.f10637i, new m7.d() { // from class: io.flutter.view.e
            @Override // m7.d
            public final boolean test(Object obj) {
                boolean G;
                G = f.G((f.l) obj);
                return G;
            }
        }));
    }

    static /* synthetic */ int e(f fVar, int i10) {
        int i11 = i10 & fVar.f10640l;
        fVar.f10640l = i11;
        return i11;
    }

    private void e0(l lVar) {
        View b10;
        Integer num;
        lVar.R = null;
        if (lVar.f10676i != -1 && (num = this.f10638j) != null && this.f10632d.platformViewOfNode(num.intValue()) == this.f10633e.b(lVar.f10676i)) {
            T(this.f10638j.intValue(), 65536);
            this.f10638j = null;
        }
        if (lVar.f10676i != -1 && (b10 = this.f10633e.b(lVar.f10676i)) != null) {
            b10.setImportantForAccessibility(4);
        }
        l lVar2 = this.f10637i;
        if (lVar2 == lVar) {
            T(lVar2.f10668b, 65536);
            this.f10637i = null;
        }
        if (this.f10641m == lVar) {
            this.f10641m = null;
        }
        if (this.f10643o == lVar) {
            this.f10643o = null;
        }
    }

    static /* synthetic */ int f(f fVar, int i10) {
        int i11 = i10 | fVar.f10640l;
        fVar.f10640l = i11;
        return i11;
    }

    private AccessibilityEvent u(int i10, String str, String str2) {
        AccessibilityEvent I = I(i10, 16);
        I.setBeforeText(str);
        I.getText().add(str2);
        int i11 = 0;
        while (i11 < str.length() && i11 < str2.length() && str.charAt(i11) == str2.charAt(i11)) {
            i11++;
        }
        if (i11 < str.length() || i11 < str2.length()) {
            I.setFromIndex(i11);
            int length = str.length() - 1;
            int length2 = str2.length() - 1;
            while (length >= i11 && length2 >= i11 && str.charAt(length) == str2.charAt(length2)) {
                length--;
                length2--;
            }
            I.setRemovedCount((length - i11) + 1);
            I.setAddedCount((length2 - i11) + 1);
            return I;
        }
        return null;
    }

    @TargetApi(28)
    private boolean v() {
        Activity e10 = m7.h.e(this.f10629a.getContext());
        if (e10 == null || e10.getWindow() == null) {
            return false;
        }
        int i10 = e10.getWindow().getAttributes().layoutInDisplayCutoutMode;
        return i10 == 2 || i10 == 0;
    }

    private Rect x(Rect rect) {
        Rect rect2 = new Rect(rect);
        int[] iArr = new int[2];
        this.f10629a.getLocationOnScreen(iArr);
        rect2.offset(iArr[0], iArr[1]);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h y(int i10) {
        h hVar = this.f10636h.get(Integer.valueOf(i10));
        if (hVar == null) {
            h hVar2 = new h();
            hVar2.f10661b = i10;
            hVar2.f10660a = B + i10;
            this.f10636h.put(Integer.valueOf(i10), hVar2);
            return hVar2;
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l z(int i10) {
        l lVar = this.f10635g.get(Integer.valueOf(i10));
        if (lVar == null) {
            l lVar2 = new l(this);
            lVar2.f10668b = i10;
            this.f10635g.put(Integer.valueOf(i10), lVar2);
            return lVar2;
        }
        return lVar;
    }

    public boolean C() {
        return this.f10631c.isEnabled();
    }

    public boolean E() {
        return this.f10631c.isTouchExplorationEnabled();
    }

    public AccessibilityEvent H(int i10) {
        return AccessibilityEvent.obtain(i10);
    }

    public AccessibilityNodeInfo J(View view) {
        return AccessibilityNodeInfo.obtain(view);
    }

    public AccessibilityNodeInfo K(View view, int i10) {
        return AccessibilityNodeInfo.obtain(view, i10);
    }

    public boolean L(MotionEvent motionEvent) {
        return M(motionEvent, false);
    }

    public boolean M(MotionEvent motionEvent, boolean z9) {
        if (this.f10631c.isTouchExplorationEnabled() && !this.f10635g.isEmpty()) {
            l y02 = A().y0(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z9);
            if (y02 != null && y02.f10676i != -1) {
                if (z9) {
                    return false;
                }
                return this.f10632d.onAccessibilityHoverEvent(y02.f10668b, motionEvent);
            }
            if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                B(motionEvent.getX(), motionEvent.getY(), z9);
            } else if (motionEvent.getAction() != 10) {
                r6.b.a("flutter", "unexpected accessibility hover event: " + motionEvent);
                return false;
            } else {
                N();
            }
            return true;
        }
        return false;
    }

    public void S() {
        this.f10649u = true;
        this.f10633e.d();
        a0(null);
        this.f10631c.removeAccessibilityStateChangeListener(this.f10651w);
        this.f10631c.removeTouchExplorationStateChangeListener(this.f10652x);
        this.f10634f.unregisterContentObserver(this.f10653y);
        this.f10630b.g(null);
    }

    public void T(int i10, int i11) {
        if (this.f10631c.isEnabled()) {
            U(I(i10, i11));
        }
    }

    public void a0(k kVar) {
        this.f10647s = kVar;
    }

    void c0(ByteBuffer byteBuffer, String[] strArr) {
        while (byteBuffer.hasRemaining()) {
            h y9 = y(byteBuffer.getInt());
            y9.f10662c = byteBuffer.getInt();
            int i10 = byteBuffer.getInt();
            String str = null;
            y9.f10663d = i10 == -1 ? null : strArr[i10];
            int i11 = byteBuffer.getInt();
            if (i11 != -1) {
                str = strArr[i11];
            }
            y9.f10664e = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0473  */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
        String str;
        AccessibilityNodeInfo.CollectionInfo obtain;
        String str2;
        i iVar;
        int i11;
        boolean z9 = true;
        Y(true);
        if (i10 >= 65536) {
            return this.f10632d.createAccessibilityNodeInfo(i10);
        }
        if (i10 == -1) {
            AccessibilityNodeInfo J = J(this.f10629a);
            this.f10629a.onInitializeAccessibilityNodeInfo(J);
            if (this.f10635g.containsKey(0)) {
                J.addChild(this.f10629a, 0);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                J.setImportantForAccessibility(false);
            }
            return J;
        }
        l lVar = this.f10635g.get(Integer.valueOf(i10));
        if (lVar == null) {
            return null;
        }
        if (lVar.f10676i != -1 && this.f10633e.c(lVar.f10676i)) {
            View b10 = this.f10633e.b(lVar.f10676i);
            if (b10 == null) {
                return null;
            }
            return this.f10632d.getRootNode(b10, lVar.f10668b, lVar.m0());
        }
        AccessibilityNodeInfo K = K(this.f10629a, i10);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            K.setImportantForAccessibility(D(lVar));
        }
        K.setViewIdResourceName("");
        if (lVar.f10682o != null) {
            K.setViewIdResourceName(lVar.f10682o);
        }
        K.setPackageName(this.f10629a.getContext().getPackageName());
        K.setClassName("android.view.View");
        K.setSource(this.f10629a, i10);
        K.setFocusable(lVar.z0());
        l lVar2 = this.f10641m;
        if (lVar2 != null) {
            K.setFocused(lVar2.f10668b == i10);
        }
        l lVar3 = this.f10637i;
        if (lVar3 != null) {
            K.setAccessibilityFocused(lVar3.f10668b == i10);
        }
        i iVar2 = i.IS_TEXT_FIELD;
        if (lVar.x0(iVar2)) {
            K.setPassword(lVar.x0(i.IS_OBSCURED));
            if (!lVar.x0(i.IS_READ_ONLY)) {
                K.setClassName("android.widget.EditText");
            }
            K.setEditable(!lVar.x0(iVar));
            if (lVar.f10674g != -1 && lVar.f10675h != -1) {
                K.setTextSelection(lVar.f10674g, lVar.f10675h);
            }
            l lVar4 = this.f10637i;
            if (lVar4 != null && lVar4.f10668b == i10) {
                K.setLiveRegion(1);
            }
            if (lVar.w0(g.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                K.addAction(RecognitionOptions.QR_CODE);
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (lVar.w0(g.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                K.addAction(RecognitionOptions.UPC_A);
                i11 |= 1;
            }
            if (lVar.w0(g.MOVE_CURSOR_FORWARD_BY_WORD)) {
                K.addAction(RecognitionOptions.QR_CODE);
                i11 |= 2;
            }
            if (lVar.w0(g.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                K.addAction(RecognitionOptions.UPC_A);
                i11 |= 2;
            }
            K.setMovementGranularities(i11);
            if (lVar.f10672e >= 0) {
                int length = lVar.f10685r == null ? 0 : lVar.f10685r.length();
                int unused = lVar.f10673f;
                int unused2 = lVar.f10672e;
                K.setMaxTextLength((length - lVar.f10673f) + lVar.f10672e);
            }
        }
        if (lVar.w0(g.SET_SELECTION)) {
            K.addAction(131072);
        }
        if (lVar.w0(g.COPY)) {
            K.addAction(16384);
        }
        if (lVar.w0(g.CUT)) {
            K.addAction(65536);
        }
        if (lVar.w0(g.PASTE)) {
            K.addAction(RecognitionOptions.TEZ_CODE);
        }
        if (lVar.w0(g.SET_TEXT)) {
            K.addAction(2097152);
        }
        if (lVar.x0(i.IS_BUTTON) || lVar.x0(i.IS_LINK)) {
            K.setClassName("android.widget.Button");
        }
        if (lVar.x0(i.IS_IMAGE)) {
            K.setClassName("android.widget.ImageView");
        }
        if (lVar.w0(g.DISMISS)) {
            K.setDismissable(true);
            K.addAction(1048576);
        }
        if (lVar.R != null) {
            K.setParent(this.f10629a, lVar.R.f10668b);
        } else {
            K.setParent(this.f10629a);
        }
        if (lVar.A != -1 && i12 >= 22) {
            K.setTraversalAfter(this.f10629a, lVar.A);
        }
        Rect m02 = lVar.m0();
        if (lVar.R != null) {
            Rect m03 = lVar.R.m0();
            Rect rect = new Rect(m02);
            rect.offset(-m03.left, -m03.top);
            K.setBoundsInParent(rect);
        } else {
            K.setBoundsInParent(m02);
        }
        K.setBoundsInScreen(x(m02));
        K.setVisibleToUser(true);
        K.setEnabled(!lVar.x0(i.HAS_ENABLED_STATE) || lVar.x0(i.IS_ENABLED));
        if (lVar.w0(g.TAP)) {
            if (lVar.V != null) {
                K.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, lVar.V.f10664e));
            } else {
                K.addAction(16);
            }
            K.setClickable(true);
        }
        if (lVar.w0(g.LONG_PRESS)) {
            if (lVar.W != null) {
                K.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, lVar.W.f10664e));
            } else {
                K.addAction(32);
            }
            K.setLongClickable(true);
        }
        g gVar = g.SCROLL_LEFT;
        if (lVar.w0(gVar) || lVar.w0(g.SCROLL_UP) || lVar.w0(g.SCROLL_RIGHT) || lVar.w0(g.SCROLL_DOWN)) {
            K.setScrollable(true);
            if (lVar.x0(i.HAS_IMPLICIT_SCROLLING)) {
                if (lVar.w0(gVar) || lVar.w0(g.SCROLL_RIGHT)) {
                    if (b0(lVar)) {
                        obtain = AccessibilityNodeInfo.CollectionInfo.obtain(0, lVar.f10677j, false);
                        K.setCollectionInfo(obtain);
                    } else {
                        str = "android.widget.HorizontalScrollView";
                        K.setClassName(str);
                    }
                } else if (b0(lVar)) {
                    obtain = AccessibilityNodeInfo.CollectionInfo.obtain(lVar.f10677j, 0, false);
                    K.setCollectionInfo(obtain);
                } else {
                    str = "android.widget.ScrollView";
                    K.setClassName(str);
                }
            }
            if (lVar.w0(gVar) || lVar.w0(g.SCROLL_UP)) {
                K.addAction(RecognitionOptions.AZTEC);
            }
            if (lVar.w0(g.SCROLL_RIGHT) || lVar.w0(g.SCROLL_DOWN)) {
                K.addAction(8192);
            }
        }
        g gVar2 = g.INCREASE;
        if (lVar.w0(gVar2) || lVar.w0(g.DECREASE)) {
            K.setClassName("android.widget.SeekBar");
            if (lVar.w0(gVar2)) {
                K.addAction(RecognitionOptions.AZTEC);
            }
            if (lVar.w0(g.DECREASE)) {
                K.addAction(8192);
            }
        }
        if (lVar.x0(i.IS_LIVE_REGION)) {
            K.setLiveRegion(1);
        }
        if (lVar.x0(iVar2)) {
            K.setText(lVar.s0());
            if (i12 >= 28) {
                K.setHintText(lVar.r0());
            }
        } else if (!lVar.x0(i.SCOPES_ROUTE)) {
            CharSequence t02 = lVar.t0();
            if (i12 < 28 && lVar.f10693z != null) {
                String str3 = t02 != null ? t02 : "";
                t02 = ((Object) str3) + "\n" + lVar.f10693z;
            }
            if (t02 != null) {
                K.setContentDescription(t02);
            }
        }
        if (i12 >= 28 && lVar.f10693z != null) {
            K.setTooltipText(lVar.f10693z);
        }
        boolean x02 = lVar.x0(i.HAS_CHECKED_STATE);
        boolean x03 = lVar.x0(i.HAS_TOGGLED_STATE);
        if (!x02 && !x03) {
            z9 = false;
        }
        K.setCheckable(z9);
        if (!x02) {
            if (x03) {
                K.setChecked(lVar.x0(i.IS_TOGGLED));
                str2 = "android.widget.Switch";
            }
            K.setSelected(lVar.x0(i.IS_SELECTED));
            if (i12 >= 28) {
                K.setHeading(lVar.x0(i.IS_HEADER));
            }
            l lVar5 = this.f10637i;
            K.addAction((lVar5 == null && lVar5.f10668b == i10) ? RecognitionOptions.ITF : 64);
            if (lVar.U != null) {
                for (h hVar : lVar.U) {
                    K.addAction(new AccessibilityNodeInfo.AccessibilityAction(hVar.f10660a, hVar.f10663d));
                }
            }
            for (l lVar6 : lVar.S) {
                if (!lVar6.x0(i.IS_HIDDEN)) {
                    if (lVar6.f10676i != -1) {
                        View b11 = this.f10633e.b(lVar6.f10676i);
                        if (!this.f10633e.c(lVar6.f10676i)) {
                            K.addChild(b11);
                        }
                    }
                    K.addChild(this.f10629a, lVar6.f10668b);
                }
            }
            return K;
        }
        K.setChecked(lVar.x0(i.IS_CHECKED));
        str2 = lVar.x0(i.IS_IN_MUTUALLY_EXCLUSIVE_GROUP) ? "android.widget.RadioButton" : "android.widget.CheckBox";
        K.setClassName(str2);
        K.setSelected(lVar.x0(i.IS_SELECTED));
        if (i12 >= 28) {
        }
        l lVar52 = this.f10637i;
        K.addAction((lVar52 == null && lVar52.f10668b == i10) ? RecognitionOptions.ITF : 64);
        if (lVar.U != null) {
        }
        while (r14.hasNext()) {
        }
        return K;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        r4 = r8.f10629a.getRootWindowInsets();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d0(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        l lVar;
        l lVar2;
        float f10;
        float f11;
        WindowInsets rootWindowInsets;
        Integer valueOf;
        View b10;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.hasRemaining()) {
            l z9 = z(byteBuffer.getInt());
            z9.F0(byteBuffer, strArr, byteBufferArr);
            if (!z9.x0(i.IS_HIDDEN)) {
                if (z9.x0(i.IS_FOCUSED)) {
                    this.f10641m = z9;
                }
                if (z9.C) {
                    arrayList.add(z9);
                }
                if (z9.f10676i != -1 && !this.f10633e.c(z9.f10676i) && (b10 = this.f10633e.b(z9.f10676i)) != null) {
                    b10.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        l A2 = A();
        ArrayList<l> arrayList2 = new ArrayList();
        if (A2 != null) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                if ((i10 >= 28 ? v() : true) && rootWindowInsets != null) {
                    if (!this.f10646r.equals(Integer.valueOf(rootWindowInsets.getSystemWindowInsetLeft()))) {
                        A2.Z = true;
                        A2.X = true;
                    }
                    this.f10646r = Integer.valueOf(rootWindowInsets.getSystemWindowInsetLeft());
                    Matrix.translateM(fArr, 0, valueOf.intValue(), 0.0f, 0.0f);
                }
            }
            A2.E0(fArr, hashSet, false);
            A2.g0(arrayList2);
        }
        l lVar3 = null;
        for (l lVar4 : arrayList2) {
            if (!this.f10644p.contains(Integer.valueOf(lVar4.f10668b))) {
                lVar3 = lVar4;
            }
        }
        if (lVar3 == null && arrayList2.size() > 0) {
            lVar3 = (l) arrayList2.get(arrayList2.size() - 1);
        }
        if (lVar3 != null && (lVar3.f10668b != this.f10645q || arrayList2.size() != this.f10644p.size())) {
            this.f10645q = lVar3.f10668b;
            O(lVar3);
        }
        this.f10644p.clear();
        for (l lVar5 : arrayList2) {
            this.f10644p.add(Integer.valueOf(lVar5.f10668b));
        }
        Iterator<Map.Entry<Integer, l>> it = this.f10635g.entrySet().iterator();
        while (it.hasNext()) {
            l value = it.next().getValue();
            if (!hashSet.contains(value)) {
                e0(value);
                it.remove();
            }
        }
        W(0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            l lVar6 = (l) it2.next();
            if (lVar6.j0()) {
                AccessibilityEvent I = I(lVar6.f10668b, RecognitionOptions.AZTEC);
                float f12 = lVar6.f10679l;
                float f13 = lVar6.f10680m;
                if (Float.isInfinite(lVar6.f10680m)) {
                    if (f12 > 70000.0f) {
                        f12 = 70000.0f;
                    }
                    f13 = 100000.0f;
                }
                if (Float.isInfinite(lVar6.f10681n)) {
                    f10 = f13 + 100000.0f;
                    if (f12 < -70000.0f) {
                        f12 = -70000.0f;
                    }
                    f11 = f12 + 100000.0f;
                } else {
                    f10 = f13 - lVar6.f10681n;
                    f11 = f12 - lVar6.f10681n;
                }
                if (lVar6.u0(g.SCROLL_UP) || lVar6.u0(g.SCROLL_DOWN)) {
                    I.setScrollY((int) f11);
                    I.setMaxScrollY((int) f10);
                } else if (lVar6.u0(g.SCROLL_LEFT) || lVar6.u0(g.SCROLL_RIGHT)) {
                    I.setScrollX((int) f11);
                    I.setMaxScrollX((int) f10);
                }
                if (lVar6.f10677j > 0) {
                    I.setItemCount(lVar6.f10677j);
                    I.setFromIndex(lVar6.f10678k);
                    int i11 = 0;
                    for (l lVar7 : lVar6.T) {
                        if (!lVar7.x0(i.IS_HIDDEN)) {
                            i11++;
                        }
                    }
                    I.setToIndex((lVar6.f10678k + i11) - 1);
                }
                U(I);
            }
            if (lVar6.x0(i.IS_LIVE_REGION) && lVar6.i0()) {
                W(lVar6.f10668b);
            }
            l lVar8 = this.f10637i;
            if (lVar8 != null && lVar8.f10668b == lVar6.f10668b) {
                i iVar = i.IS_SELECTED;
                if (!lVar6.v0(iVar) && lVar6.x0(iVar)) {
                    AccessibilityEvent I2 = I(lVar6.f10668b, 4);
                    I2.getText().add(lVar6.f10683p);
                    U(I2);
                }
            }
            l lVar9 = this.f10641m;
            if (lVar9 != null && lVar9.f10668b == lVar6.f10668b && ((lVar2 = this.f10642n) == null || lVar2.f10668b != this.f10641m.f10668b)) {
                this.f10642n = this.f10641m;
                U(I(lVar6.f10668b, 8));
            } else if (this.f10641m == null) {
                this.f10642n = null;
            }
            l lVar10 = this.f10641m;
            if (lVar10 != null && lVar10.f10668b == lVar6.f10668b) {
                i iVar2 = i.IS_TEXT_FIELD;
                if (lVar6.v0(iVar2) && lVar6.x0(iVar2) && ((lVar = this.f10637i) == null || lVar.f10668b == this.f10641m.f10668b)) {
                    String str = lVar6.K != null ? lVar6.K : "";
                    String str2 = lVar6.f10685r != null ? lVar6.f10685r : "";
                    AccessibilityEvent u9 = u(lVar6.f10668b, str, str2);
                    if (u9 != null) {
                        U(u9);
                    }
                    if (lVar6.F != lVar6.f10674g || lVar6.G != lVar6.f10675h) {
                        AccessibilityEvent I3 = I(lVar6.f10668b, 8192);
                        I3.getText().add(str2);
                        I3.setFromIndex(lVar6.f10674g);
                        I3.setToIndex(lVar6.f10675h);
                        I3.setItemCount(str2.length());
                        U(I3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0016, code lost:
        if (r2 != null) goto L11;
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccessibilityNodeInfo findFocus(int i10) {
        l lVar;
        Integer num;
        int i11;
        if (i10 == 1) {
            lVar = this.f10641m;
            if (lVar == null) {
                num = this.f10639k;
            }
            i11 = lVar.f10668b;
            return createAccessibilityNodeInfo(i11);
        } else if (i10 != 2) {
            return null;
        }
        lVar = this.f10637i;
        if (lVar == null) {
            num = this.f10638j;
            if (num == null) {
                return null;
            }
            i11 = num.intValue();
            return createAccessibilityNodeInfo(i11);
        }
        i11 = lVar.f10668b;
        return createAccessibilityNodeInfo(i11);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i10, int i11, Bundle bundle) {
        int i12;
        if (i10 >= 65536) {
            boolean performAction = this.f10632d.performAction(i10, i11, bundle);
            if (performAction && i11 == 128) {
                this.f10638j = null;
            }
            return performAction;
        }
        l lVar = this.f10635g.get(Integer.valueOf(i10));
        boolean z9 = false;
        if (lVar == null) {
            return false;
        }
        switch (i11) {
            case 16:
                this.f10630b.b(i10, g.TAP);
                return true;
            case 32:
                this.f10630b.b(i10, g.LONG_PRESS);
                return true;
            case 64:
                if (this.f10637i == null) {
                    this.f10629a.invalidate();
                }
                this.f10637i = lVar;
                this.f10630b.b(i10, g.DID_GAIN_ACCESSIBILITY_FOCUS);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "didGainFocus");
                hashMap.put("nodeId", Integer.valueOf(lVar.f10668b));
                this.f10630b.f8400a.c(hashMap);
                T(i10, RecognitionOptions.TEZ_CODE);
                if (lVar.w0(g.INCREASE) || lVar.w0(g.DECREASE)) {
                    T(i10, 4);
                }
                return true;
            case RecognitionOptions.ITF /* 128 */:
                l lVar2 = this.f10637i;
                if (lVar2 != null && lVar2.f10668b == i10) {
                    this.f10637i = null;
                }
                Integer num = this.f10638j;
                if (num != null && num.intValue() == i10) {
                    this.f10638j = null;
                }
                this.f10630b.b(i10, g.DID_LOSE_ACCESSIBILITY_FOCUS);
                T(i10, 65536);
                return true;
            case RecognitionOptions.QR_CODE /* 256 */:
                return P(lVar, i10, bundle, true);
            case RecognitionOptions.UPC_A /* 512 */:
                return P(lVar, i10, bundle, false);
            case RecognitionOptions.AZTEC /* 4096 */:
                g gVar = g.SCROLL_UP;
                if (!lVar.w0(gVar)) {
                    gVar = g.SCROLL_LEFT;
                    if (!lVar.w0(gVar)) {
                        gVar = g.INCREASE;
                        if (!lVar.w0(gVar)) {
                            return false;
                        }
                        lVar.f10685r = lVar.f10687t;
                        lVar.f10686s = lVar.f10688u;
                        T(i10, 4);
                    }
                }
                this.f10630b.b(i10, gVar);
                return true;
            case 8192:
                g gVar2 = g.SCROLL_DOWN;
                if (!lVar.w0(gVar2)) {
                    gVar2 = g.SCROLL_RIGHT;
                    if (!lVar.w0(gVar2)) {
                        gVar2 = g.DECREASE;
                        if (!lVar.w0(gVar2)) {
                            return false;
                        }
                        lVar.f10685r = lVar.f10689v;
                        lVar.f10686s = lVar.f10690w;
                        T(i10, 4);
                    }
                }
                this.f10630b.b(i10, gVar2);
                return true;
            case 16384:
                this.f10630b.b(i10, g.COPY);
                return true;
            case RecognitionOptions.TEZ_CODE /* 32768 */:
                this.f10630b.b(i10, g.PASTE);
                return true;
            case 65536:
                this.f10630b.b(i10, g.CUT);
                return true;
            case 131072:
                HashMap hashMap2 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    z9 = true;
                }
                if (z9) {
                    hashMap2.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    i12 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT");
                } else {
                    hashMap2.put("base", Integer.valueOf(lVar.f10675h));
                    i12 = lVar.f10675h;
                }
                hashMap2.put("extent", Integer.valueOf(i12));
                this.f10630b.c(i10, g.SET_SELECTION, hashMap2);
                l lVar3 = this.f10635g.get(Integer.valueOf(i10));
                lVar3.f10674g = ((Integer) hashMap2.get("base")).intValue();
                lVar3.f10675h = ((Integer) hashMap2.get("extent")).intValue();
                return true;
            case 1048576:
                this.f10630b.b(i10, g.DISMISS);
                return true;
            case 2097152:
                return Q(lVar, i10, bundle);
            case 16908342:
                this.f10630b.b(i10, g.SHOW_ON_SCREEN);
                return true;
            default:
                h hVar = this.f10636h.get(Integer.valueOf(i11 - B));
                if (hVar != null) {
                    this.f10630b.c(i10, g.CUSTOM_ACTION, Integer.valueOf(hVar.f10661b));
                    return true;
                }
                return false;
        }
    }

    @SuppressLint({"SwitchIntDef"})
    public boolean w(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        if (this.f10632d.requestSendAccessibilityEvent(view, view2, accessibilityEvent) && (recordFlutterId = this.f10632d.getRecordFlutterId(view, accessibilityEvent)) != null) {
            int eventType = accessibilityEvent.getEventType();
            if (eventType == 8) {
                this.f10639k = recordFlutterId;
                this.f10641m = null;
                return true;
            } else if (eventType == 128) {
                this.f10643o = null;
                return true;
            } else if (eventType == 32768) {
                this.f10638j = recordFlutterId;
                this.f10637i = null;
                return true;
            } else if (eventType != 65536) {
                return true;
            } else {
                this.f10639k = null;
                this.f10638j = null;
                return true;
            }
        }
        return false;
    }
}
