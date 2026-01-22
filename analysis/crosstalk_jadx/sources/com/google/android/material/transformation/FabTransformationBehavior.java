package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import e4.d;
import java.util.ArrayList;
import java.util.List;
import x3.f;
import y3.h;
import y3.i;
import y3.j;
@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    private final Rect f8139c;

    /* renamed from: d  reason: collision with root package name */
    private final RectF f8140d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f8141e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f8142f;

    /* renamed from: g  reason: collision with root package name */
    private float f8143g;

    /* renamed from: h  reason: collision with root package name */
    private float f8144h;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f8145a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f8146b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f8147c;

        a(boolean z9, View view, View view2) {
            this.f8145a = z9;
            this.f8146b = view;
            this.f8147c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f8145a) {
                return;
            }
            this.f8146b.setVisibility(4);
            this.f8147c.setAlpha(1.0f);
            this.f8147c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f8145a) {
                this.f8146b.setVisibility(0);
                this.f8147c.setAlpha(0.0f);
                this.f8147c.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f8149a;

        b(View view) {
            this.f8149a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f8149a.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e4.d f8151a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Drawable f8152b;

        c(e4.d dVar, Drawable drawable) {
            this.f8151a = dVar;
            this.f8152b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8151a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f8151a.setCircularRevealOverlayDrawable(this.f8152b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e4.d f8154a;

        d(e4.d dVar) {
            this.f8154a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.e revealInfo = this.f8154a.getRevealInfo();
            revealInfo.f8386c = Float.MAX_VALUE;
            this.f8154a.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public h f8156a;

        /* renamed from: b  reason: collision with root package name */
        public j f8157b;
    }

    public FabTransformationBehavior() {
        this.f8139c = new Rect();
        this.f8140d = new RectF();
        this.f8141e = new RectF();
        this.f8142f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8139c = new Rect();
        this.f8140d = new RectF();
        this.f8141e = new RectF();
        this.f8142f = new int[2];
    }

    private ViewGroup K(View view) {
        View findViewById = view.findViewById(f.mtrl_child_content_container);
        return findViewById != null ? f0(findViewById) : ((view instanceof w4.b) || (view instanceof w4.a)) ? f0(((ViewGroup) view).getChildAt(0)) : f0(view);
    }

    private void L(View view, e eVar, i iVar, i iVar2, float f10, float f11, float f12, float f13, RectF rectF) {
        float S = S(eVar, iVar, f10, f12);
        float S2 = S(eVar, iVar2, f11, f13);
        Rect rect = this.f8139c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f8140d;
        rectF2.set(rect);
        RectF rectF3 = this.f8141e;
        T(view, rectF3);
        rectF3.offset(S, S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.f8143g, this.f8144h);
    }

    private Pair<i, i> N(float f10, float f11, boolean z9, e eVar) {
        i e10;
        h hVar;
        String str;
        int i10;
        if (f10 == 0.0f || f11 == 0.0f) {
            e10 = eVar.f8156a.e("translationXLinear");
            hVar = eVar.f8156a;
            str = "translationYLinear";
        } else if ((!z9 || f11 >= 0.0f) && (z9 || i10 <= 0)) {
            e10 = eVar.f8156a.e("translationXCurveDownwards");
            hVar = eVar.f8156a;
            str = "translationYCurveDownwards";
        } else {
            e10 = eVar.f8156a.e("translationXCurveUpwards");
            hVar = eVar.f8156a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(e10, hVar.e(str));
    }

    private float O(View view, View view2, j jVar) {
        RectF rectF = this.f8140d;
        RectF rectF2 = this.f8141e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float P(View view, View view2, j jVar) {
        RectF rectF = this.f8140d;
        RectF rectF2 = this.f8141e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float Q(View view, View view2, j jVar) {
        float centerX;
        float centerX2;
        float f10;
        RectF rectF = this.f8140d;
        RectF rectF2 = this.f8141e;
        M(view, rectF);
        T(view2, rectF2);
        int i10 = jVar.f16494a & 7;
        if (i10 == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i10 == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else if (i10 != 5) {
            f10 = 0.0f;
            return f10 + jVar.f16495b;
        } else {
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f10 = centerX - centerX2;
        return f10 + jVar.f16495b;
    }

    private float R(View view, View view2, j jVar) {
        float centerY;
        float centerY2;
        float f10;
        RectF rectF = this.f8140d;
        RectF rectF2 = this.f8141e;
        M(view, rectF);
        T(view2, rectF2);
        int i10 = jVar.f16494a & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i10 == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i10 == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else if (i10 != 80) {
            f10 = 0.0f;
            return f10 + jVar.f16496c;
        } else {
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f10 = centerY - centerY2;
        return f10 + jVar.f16496c;
    }

    private float S(e eVar, i iVar, float f10, float f11) {
        long c10 = iVar.c();
        long d10 = iVar.d();
        i e10 = eVar.f8156a.e("expansion");
        return y3.a.a(f10, f11, iVar.e().getInterpolation(((float) (((e10.c() + e10.d()) + 17) - c10)) / ((float) d10)));
    }

    private void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f8142f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void U(View view, View view2, boolean z9, boolean z10, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup K;
        ObjectAnimator ofFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof e4.d) && e4.c.f8379a == 0) || (K = K(view2)) == null) {
                return;
            }
            if (z9) {
                if (!z10) {
                    y3.d.f16480a.set(K, Float.valueOf(0.0f));
                }
                ofFloat = ObjectAnimator.ofFloat(K, y3.d.f16480a, 1.0f);
            } else {
                ofFloat = ObjectAnimator.ofFloat(K, y3.d.f16480a, 0.0f);
            }
            eVar.f8156a.e("contentFade").a(ofFloat);
            list.add(ofFloat);
        }
    }

    private void V(View view, View view2, boolean z9, boolean z10, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (view2 instanceof e4.d) {
            e4.d dVar = (e4.d) view2;
            int d02 = d0(view);
            int i10 = 16777215 & d02;
            if (z9) {
                if (!z10) {
                    dVar.setCircularRevealScrimColor(d02);
                }
                ofInt = ObjectAnimator.ofInt(dVar, d.C0111d.f8383a, i10);
            } else {
                ofInt = ObjectAnimator.ofInt(dVar, d.C0111d.f8383a, d02);
            }
            ofInt.setEvaluator(y3.c.b());
            eVar.f8156a.e("color").a(ofInt);
            list.add(ofInt);
        }
    }

    private void W(View view, View view2, boolean z9, e eVar, List<Animator> list) {
        float Q = Q(view, view2, eVar.f8157b);
        float R = R(view, view2, eVar.f8157b);
        Pair<i, i> N = N(Q, R, z9, eVar);
        i iVar = (i) N.first;
        i iVar2 = (i) N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z9) {
            Q = this.f8143g;
        }
        fArr[0] = Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z9) {
            R = this.f8144h;
        }
        fArr2[0] = R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    private void X(View view, View view2, boolean z9, boolean z10, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float x9 = v0.x(view2) - v0.x(view);
        if (z9) {
            if (!z10) {
                view2.setTranslationZ(-x9);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -x9);
        }
        eVar.f8156a.e("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    private void Y(View view, View view2, boolean z9, boolean z10, e eVar, float f10, float f11, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof e4.d) {
            e4.d dVar = (e4.d) view2;
            float O = O(view, view2, eVar.f8157b);
            float P = P(view, view2, eVar.f8157b);
            ((FloatingActionButton) view).i(this.f8139c);
            float width = this.f8139c.width() / 2.0f;
            i e10 = eVar.f8156a.e("expansion");
            if (z9) {
                if (!z10) {
                    dVar.setRevealInfo(new d.e(O, P, width));
                }
                if (z10) {
                    width = dVar.getRevealInfo().f8386c;
                }
                animator = e4.a.a(dVar, O, P, l4.a.b(O, P, 0.0f, 0.0f, f10, f11));
                animator.addListener(new d(dVar));
                b0(view2, e10.c(), (int) O, (int) P, width, list);
            } else {
                float f12 = dVar.getRevealInfo().f8386c;
                Animator a10 = e4.a.a(dVar, O, P, width);
                int i10 = (int) O;
                int i11 = (int) P;
                b0(view2, e10.c(), i10, i11, f12, list);
                a0(view2, e10.c(), e10.d(), eVar.f8156a.f(), i10, i11, width, list);
                animator = a10;
            }
            e10.a(animator);
            list.add(animator);
            list2.add(e4.a.b(dVar));
        }
    }

    private void Z(View view, View view2, boolean z9, boolean z10, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof e4.d) && (view instanceof ImageView)) {
            e4.d dVar = (e4.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z9) {
                if (!z10) {
                    drawable.setAlpha(255);
                }
                ofInt = ObjectAnimator.ofInt(drawable, y3.e.f16481b, 0);
            } else {
                ofInt = ObjectAnimator.ofInt(drawable, y3.e.f16481b, 255);
            }
            ofInt.addUpdateListener(new b(view2));
            eVar.f8156a.e("iconFade").a(ofInt);
            list.add(ofInt);
            list2.add(new c(dVar, drawable));
        }
    }

    private void a0(View view, long j10, long j11, long j12, int i10, int i11, float f10, List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(j13);
            createCircularReveal.setDuration(j12 - j13);
            list.add(createCircularReveal);
        }
    }

    private void b0(View view, long j10, int i10, int i11, float f10, List<Animator> list) {
        if (j10 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j10);
            list.add(createCircularReveal);
        }
    }

    private void c0(View view, View view2, boolean z9, boolean z10, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float Q = Q(view, view2, eVar.f8157b);
        float R = R(view, view2, eVar.f8157b);
        Pair<i, i> N = N(Q, R, z9, eVar);
        i iVar = (i) N.first;
        i iVar2 = (i) N.second;
        if (z9) {
            if (!z10) {
                view2.setTranslationX(-Q);
                view2.setTranslationY(-R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            L(view2, eVar, iVar, iVar2, -Q, -R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -R);
        }
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private int d0(View view) {
        ColorStateList t9 = v0.t(view);
        if (t9 != null) {
            return t9.getColorForState(view.getDrawableState(), t9.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet J(View view, View view2, boolean z9, boolean z10) {
        e e02 = e0(view2.getContext(), z9);
        if (z9) {
            this.f8143g = view.getTranslationX();
            this.f8144h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        X(view, view2, z9, z10, e02, arrayList, arrayList2);
        RectF rectF = this.f8140d;
        c0(view, view2, z9, z10, e02, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        W(view, view2, z9, e02, arrayList);
        Z(view, view2, z9, z10, e02, arrayList, arrayList2);
        Y(view, view2, z9, z10, e02, width, height, arrayList, arrayList2);
        V(view, view2, z9, z10, e02, arrayList, arrayList2);
        U(view, view2, z9, z10, e02, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        y3.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z9, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener(arrayList2.get(i10));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            if (view2 instanceof FloatingActionButton) {
                int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
                return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
            }
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    protected abstract e e0(Context context, boolean z9);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        if (fVar.f3071h == 0) {
            fVar.f3071h = 80;
        }
    }
}
