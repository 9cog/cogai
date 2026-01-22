package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.v0;
import java.util.Map;
/* loaded from: classes.dex */
public class c extends l {
    private static final String[] Q = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> R = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> S = new C0229c(PointF.class, "topLeft");
    private static final Property<k, PointF> T = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> U = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> V = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> W = new g(PointF.class, "position");
    private static z1.j X = new z1.j();
    private int[] N = new int[2];
    private boolean O = false;
    private boolean P = false;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f16640a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f16641b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f16642c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f16643d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f16640a = viewGroup;
            this.f16641b = bitmapDrawable;
            this.f16642c = view;
            this.f16643d = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.b(this.f16640a).b(this.f16641b);
            a0.g(this.f16642c, this.f16643d);
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f16645a;

        b(Class cls, String str) {
            super(cls, str);
            this.f16645a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f16645a);
            Rect rect = this.f16645a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f16645a);
            this.f16645a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f16645a);
        }
    }

    /* renamed from: z1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0229c extends Property<k, PointF> {
        C0229c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            a0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes.dex */
    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            a0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes.dex */
    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            a0.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f16646a;
        private k mViewBounds;

        h(k kVar) {
            this.f16646a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f16648a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f16649b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f16650c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f16651d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f16652e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f16653f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f16654g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f16649b = view;
            this.f16650c = rect;
            this.f16651d = i10;
            this.f16652e = i11;
            this.f16653f = i12;
            this.f16654g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16648a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f16648a) {
                return;
            }
            v0.y0(this.f16649b, this.f16650c);
            a0.f(this.f16649b, this.f16651d, this.f16652e, this.f16653f, this.f16654g);
        }
    }

    /* loaded from: classes.dex */
    class j extends m {

        /* renamed from: a  reason: collision with root package name */
        boolean f16656a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f16657b;

        j(ViewGroup viewGroup) {
            this.f16657b = viewGroup;
        }

        @Override // z1.m, z1.l.f
        public void b(l lVar) {
            x.c(this.f16657b, true);
        }

        @Override // z1.l.f
        public void c(l lVar) {
            if (!this.f16656a) {
                x.c(this.f16657b, false);
            }
            lVar.V(this);
        }

        @Override // z1.m, z1.l.f
        public void d(l lVar) {
            x.c(this.f16657b, false);
        }

        @Override // z1.m, z1.l.f
        public void e(l lVar) {
            x.c(this.f16657b, false);
            this.f16656a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f16659a;

        /* renamed from: b  reason: collision with root package name */
        private int f16660b;

        /* renamed from: c  reason: collision with root package name */
        private int f16661c;

        /* renamed from: d  reason: collision with root package name */
        private int f16662d;

        /* renamed from: e  reason: collision with root package name */
        private View f16663e;

        /* renamed from: f  reason: collision with root package name */
        private int f16664f;

        /* renamed from: g  reason: collision with root package name */
        private int f16665g;

        k(View view) {
            this.f16663e = view;
        }

        private void b() {
            a0.f(this.f16663e, this.f16659a, this.f16660b, this.f16661c, this.f16662d);
            this.f16664f = 0;
            this.f16665g = 0;
        }

        void a(PointF pointF) {
            this.f16661c = Math.round(pointF.x);
            this.f16662d = Math.round(pointF.y);
            int i10 = this.f16665g + 1;
            this.f16665g = i10;
            if (this.f16664f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f16659a = Math.round(pointF.x);
            this.f16660b = Math.round(pointF.y);
            int i10 = this.f16664f + 1;
            this.f16664f = i10;
            if (i10 == this.f16665g) {
                b();
            }
        }
    }

    private void i0(s sVar) {
        View view = sVar.f16757b;
        if (!v0.V(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f16756a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f16756a.put("android:changeBounds:parent", sVar.f16757b.getParent());
        if (this.P) {
            sVar.f16757b.getLocationInWindow(this.N);
            sVar.f16756a.put("android:changeBounds:windowX", Integer.valueOf(this.N[0]));
            sVar.f16756a.put("android:changeBounds:windowY", Integer.valueOf(this.N[1]));
        }
        if (this.O) {
            sVar.f16756a.put("android:changeBounds:clip", v0.v(view));
        }
    }

    private boolean j0(View view, View view2) {
        if (this.P) {
            s z9 = z(view, true);
            if (z9 == null) {
                if (view == view2) {
                    return true;
                }
            } else if (view2 == z9.f16757b) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // z1.l
    public String[] J() {
        return Q;
    }

    @Override // z1.l
    public void j(s sVar) {
        i0(sVar);
    }

    @Override // z1.l
    public void n(s sVar) {
        i0(sVar);
    }

    @Override // z1.l
    public Animator t(ViewGroup viewGroup, s sVar, s sVar2) {
        int i10;
        View view;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator c10;
        Path a10;
        Property<View, PointF> property;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f16756a;
        Map<String, Object> map2 = sVar2.f16756a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f16757b;
        if (!j0(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) sVar.f16756a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) sVar.f16756a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) sVar2.f16756a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) sVar2.f16756a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.N);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float c11 = a0.c(view2);
            a0.g(view2, 0.0f);
            a0.b(viewGroup).a(bitmapDrawable);
            z1.g B = B();
            int[] iArr = this.N;
            int i12 = iArr[0];
            int i13 = iArr[1];
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, z1.h.a(R, B.a(intValue - i12, intValue2 - i13, intValue3 - i12, intValue4 - i13)));
            ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c11));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) sVar.f16756a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) sVar2.f16756a.get("android:changeBounds:bounds");
        int i14 = rect2.left;
        int i15 = rect3.left;
        int i16 = rect2.top;
        int i17 = rect3.top;
        int i18 = rect2.right;
        int i19 = rect3.right;
        int i20 = rect2.bottom;
        int i21 = rect3.bottom;
        int i22 = i18 - i14;
        int i23 = i20 - i16;
        int i24 = i19 - i15;
        int i25 = i21 - i17;
        Rect rect4 = (Rect) sVar.f16756a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) sVar2.f16756a.get("android:changeBounds:clip");
        if ((i22 == 0 || i23 == 0) && (i24 == 0 || i25 == 0)) {
            i10 = 0;
        } else {
            i10 = (i14 == i15 && i16 == i17) ? 0 : 1;
            if (i18 != i19 || i20 != i21) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        if (i10 > 0) {
            if (this.O) {
                view = view2;
                a0.f(view, i14, i16, Math.max(i22, i24) + i14, Math.max(i23, i25) + i16);
                ObjectAnimator a11 = (i14 == i15 && i16 == i17) ? null : z1.f.a(view, W, B().a(i14, i16, i15, i17));
                if (rect4 == null) {
                    i11 = 0;
                    rect = new Rect(0, 0, i22, i23);
                } else {
                    i11 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i11, i11, i24, i25) : rect5;
                if (rect.equals(rect6)) {
                    objectAnimator = null;
                } else {
                    v0.y0(view, rect);
                    z1.j jVar = X;
                    Object[] objArr = new Object[2];
                    objArr[i11] = rect;
                    objArr[1] = rect6;
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", jVar, objArr);
                    ofObject.addListener(new i(view, rect5, i15, i17, i19, i21));
                    objectAnimator = ofObject;
                }
                c10 = r.c(a11, objectAnimator);
            } else {
                view = view2;
                a0.f(view, i14, i16, i18, i20);
                if (i10 == 2) {
                    if (i22 == i24 && i23 == i25) {
                        a10 = B().a(i14, i16, i15, i17);
                        property = W;
                    } else {
                        k kVar = new k(view);
                        ObjectAnimator a12 = z1.f.a(kVar, S, B().a(i14, i16, i15, i17));
                        ObjectAnimator a13 = z1.f.a(kVar, T, B().a(i18, i20, i19, i21));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a12, a13);
                        animatorSet.addListener(new h(kVar));
                        c10 = animatorSet;
                    }
                } else if (i14 == i15 && i16 == i17) {
                    a10 = B().a(i18, i20, i19, i21);
                    property = U;
                } else {
                    a10 = B().a(i14, i16, i15, i17);
                    property = V;
                }
                c10 = z1.f.a(view, property, a10);
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                x.c(viewGroup4, true);
                c(new j(viewGroup4));
            }
            return c10;
        }
        return null;
    }
}
