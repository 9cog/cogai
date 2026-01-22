package j;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.a2;
import androidx.core.content.res.n;
import androidx.core.graphics.drawable.j;
import j.b;
import j.e;
import l0.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class a extends j.e implements j {

    /* renamed from: x  reason: collision with root package name */
    private static final String f10723x = a.class.getSimpleName();

    /* renamed from: s  reason: collision with root package name */
    private c f10724s;

    /* renamed from: t  reason: collision with root package name */
    private g f10725t;

    /* renamed from: u  reason: collision with root package name */
    private int f10726u;

    /* renamed from: v  reason: collision with root package name */
    private int f10727v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f10728w;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        private final Animatable f10729a;

        b(Animatable animatable) {
            super();
            this.f10729a = animatable;
        }

        @Override // j.a.g
        public void c() {
            this.f10729a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f10729a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends e.a {
        l0.d<Long> K;
        h<Integer> L;

        c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            h<Integer> hVar;
            if (cVar != null) {
                this.K = cVar.K;
                hVar = cVar.L;
            } else {
                this.K = new l0.d<>();
                hVar = new h<>();
            }
            this.L = hVar;
        }

        private static long D(int i10, int i11) {
            return i11 | (i10 << 32);
        }

        int B(int[] iArr, Drawable drawable, int i10) {
            int z9 = super.z(iArr, drawable);
            this.L.l(z9, Integer.valueOf(i10));
            return z9;
        }

        int C(int i10, int i11, Drawable drawable, boolean z9) {
            int a10 = super.a(drawable);
            long D = D(i10, i11);
            long j10 = z9 ? 8589934592L : 0L;
            long j11 = a10;
            this.K.c(D, Long.valueOf(j11 | j10));
            if (z9) {
                this.K.c(D(i11, i10), Long.valueOf(4294967296L | j11 | j10));
            }
            return a10;
        }

        int E(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return this.L.i(i10, 0).intValue();
        }

        int F(int[] iArr) {
            int A = super.A(iArr);
            return A >= 0 ? A : super.A(StateSet.WILD_CARD);
        }

        int G(int i10, int i11) {
            return (int) this.K.i(D(i10, i11), -1L).longValue();
        }

        boolean H(int i10, int i11) {
            return (this.K.i(D(i10, i11), -1L).longValue() & 4294967296L) != 0;
        }

        boolean I(int i10, int i11) {
            return (this.K.i(D(i10, i11), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // j.e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // j.e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }

        @Override // j.e.a, j.b.d
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.e f10730a;

        d(androidx.vectordrawable.graphics.drawable.e eVar) {
            super();
            this.f10730a = eVar;
        }

        @Override // j.a.g
        public void c() {
            this.f10730a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f10730a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ObjectAnimator f10731a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f10732b;

        e(AnimationDrawable animationDrawable, boolean z9, boolean z10) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z9 ? numberOfFrames - 1 : 0;
            int i11 = z9 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z9);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i10, i11);
            k.b.a(ofInt, true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f10732b = z10;
            this.f10731a = ofInt;
        }

        @Override // j.a.g
        public boolean a() {
            return this.f10732b;
        }

        @Override // j.a.g
        public void b() {
            this.f10731a.reverse();
        }

        @Override // j.a.g
        public void c() {
            this.f10731a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f10731a.cancel();
        }
    }

    /* loaded from: classes.dex */
    private static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private int[] f10733a;

        /* renamed from: b  reason: collision with root package name */
        private int f10734b;

        /* renamed from: c  reason: collision with root package name */
        private int f10735c;

        f(AnimationDrawable animationDrawable, boolean z9) {
            b(animationDrawable, z9);
        }

        int a() {
            return this.f10735c;
        }

        int b(AnimationDrawable animationDrawable, boolean z9) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f10734b = numberOfFrames;
            int[] iArr = this.f10733a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f10733a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f10733a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z9 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f10735c = i10;
            return i10;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            int i10 = (int) ((f10 * this.f10735c) + 0.5f);
            int i11 = this.f10734b;
            int[] iArr = this.f10733a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (i12 / i11) + (i12 < i11 ? i10 / this.f10735c : 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    a(c cVar, Resources resources) {
        super(null);
        this.f10726u = -1;
        this.f10727v = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static a m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.n(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    r(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void p() {
        onStateChange(getState());
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k10 = n.k(resources, theme, attributeSet, k.e.f11029h);
        int resourceId = k10.getResourceId(k.e.f11030i, 0);
        int resourceId2 = k10.getResourceId(k.e.f11031j, -1);
        Drawable j10 = resourceId2 > 0 ? a2.h().j(context, resourceId2) : null;
        k10.recycle();
        int[] k11 = k(attributeSet);
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j10 = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.j.c(resources, xmlPullParser, attributeSet, theme) : k.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j10 != null) {
            return this.f10724s.B(k11, j10, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k10 = n.k(resources, theme, attributeSet, k.e.f11032k);
        int resourceId = k10.getResourceId(k.e.f11035n, -1);
        int resourceId2 = k10.getResourceId(k.e.f11034m, -1);
        int resourceId3 = k10.getResourceId(k.e.f11033l, -1);
        Drawable j10 = resourceId3 > 0 ? a2.h().j(context, resourceId3) : null;
        boolean z9 = k10.getBoolean(k.e.f11036o, false);
        k10.recycle();
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j10 = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.e.b(context, resources, xmlPullParser, attributeSet, theme) : k.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j10 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId == -1 || resourceId2 == -1) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        } else {
            return this.f10724s.C(resourceId, resourceId2, j10, z9);
        }
    }

    private boolean s(int i10) {
        int c10;
        int G;
        g bVar;
        g gVar = this.f10725t;
        if (gVar == null) {
            c10 = c();
        } else if (i10 == this.f10726u) {
            return true;
        } else {
            if (i10 == this.f10727v && gVar.a()) {
                gVar.b();
                this.f10726u = this.f10727v;
                this.f10727v = i10;
                return true;
            }
            c10 = this.f10726u;
            gVar.d();
        }
        this.f10725t = null;
        this.f10727v = -1;
        this.f10726u = -1;
        c cVar = this.f10724s;
        int E = cVar.E(c10);
        int E2 = cVar.E(i10);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else if (!(current instanceof androidx.vectordrawable.graphics.drawable.e)) {
            if (current instanceof Animatable) {
                bVar = new b((Animatable) current);
            }
            return false;
        } else {
            bVar = new d((androidx.vectordrawable.graphics.drawable.e) current);
        }
        bVar.c();
        this.f10725t = bVar;
        this.f10727v = c10;
        this.f10726u = i10;
        return true;
    }

    private void t(TypedArray typedArray) {
        c cVar = this.f10724s;
        cVar.f10753d |= k.c.b(typedArray);
        cVar.x(typedArray.getBoolean(k.e.f11025d, cVar.f10758i));
        cVar.t(typedArray.getBoolean(k.e.f11026e, cVar.f10761l));
        cVar.u(typedArray.getInt(k.e.f11027f, cVar.A));
        cVar.v(typedArray.getInt(k.e.f11028g, cVar.B));
        setDither(typedArray.getBoolean(k.e.f11023b, cVar.f10773x));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j.e, j.b
    public void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f10724s = (c) dVar;
        }
    }

    @Override // j.e, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // j.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f10725t;
        if (gVar != null) {
            gVar.d();
            this.f10725t = null;
            g(this.f10726u);
            this.f10726u = -1;
            this.f10727v = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j.e
    /* renamed from: l */
    public c j() {
        return new c(this.f10724s, this, null);
    }

    @Override // j.e, j.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f10728w && super.mutate() == this) {
            this.f10724s.r();
            this.f10728w = true;
        }
        return this;
    }

    public void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray k10 = n.k(resources, theme, attributeSet, k.e.f11022a);
        setVisible(k10.getBoolean(k.e.f11024c, true), true);
        t(k10);
        i(resources);
        k10.recycle();
        o(context, resources, xmlPullParser, attributeSet, theme);
        p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j.e, j.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int F = this.f10724s.F(iArr);
        boolean z9 = F != c() && (s(F) || g(F));
        Drawable current = getCurrent();
        return current != null ? z9 | current.setState(iArr) : z9;
    }

    @Override // j.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        g gVar = this.f10725t;
        if (gVar != null && (visible || z10)) {
            if (z9) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
