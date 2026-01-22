package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.as.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: kkl  reason: default package */
/* loaded from: classes.dex */
public class kkl {
    static final TimeInterpolator a = khf.c;
    public static final int b = R.attr.motionDurationLong2;
    public static final int c = R.attr.motionEasingEmphasizedInterpolator;
    public static final int d = R.attr.motionDurationMedium1;
    public static final int e = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    static final int[] f = {16842919, 16842910};
    static final int[] g = {16843623, 16842908, 16842910};
    static final int[] h = {16842908, 16842910};
    static final int[] i = {16843623, 16842910};
    static final int[] j = {16842910};
    static final int[] k = new int[0];
    public final FloatingActionButton B;
    public ViewTreeObserver.OnPreDrawListener C;
    final pac D;
    private final par I;
    public knr l;
    public knm m;
    public Drawable n;
    public kjw o;
    public Drawable p;
    public boolean q;
    public float r;
    public float s;
    public float t;
    public int u;
    public Animator v;
    public khj w;
    public khj x;
    public int z;
    public float y = 1.0f;
    public int A = 0;
    private final Rect E = new Rect();
    private final RectF F = new RectF();
    private final RectF G = new RectF();
    private final Matrix H = new Matrix();

    public kkl(FloatingActionButton floatingActionButton, pac pacVar) {
        this.B = floatingActionButton;
        this.D = pacVar;
        par parVar = new par((byte[]) null, (byte[]) null, (byte[]) null);
        this.I = parVar;
        parVar.q(p(new kki(this)));
        parVar.q(p(new kkh(this)));
        parVar.q(p(new kkh(this)));
        parVar.q(p(new kkh(this)));
        parVar.q(p(new kkj(this)));
        parVar.q(p(new kkg(this)));
        floatingActionButton.getRotation();
    }

    private static final ValueAnimator p(kkk kkkVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(kkkVar);
        valueAnimator.addUpdateListener(kkkVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float a() {
        return this.r;
    }

    public final int b() {
        if (!this.q) {
            return 0;
        }
        return Math.max((this.u - this.B.b()) / 2, 0);
    }

    public final AnimatorSet c(khj khjVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.B, View.ALPHA, f2);
        khjVar.b("opacity").b(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.B, View.SCALE_X, f3);
        khjVar.b("scale").b(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.B, View.SCALE_Y, f3);
        khjVar.b("scale").b(ofFloat3);
        arrayList.add(ofFloat3);
        e(f4, this.H);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.B, new khh(), new kke(this), new Matrix(this.H));
        khjVar.b("iconScale").b(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        kgj.b(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet d(float f2, float f3, float f4, int i2, int i3) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.B;
        ofFloat.addUpdateListener(new kkf(this, floatingActionButton.getAlpha(), f2, floatingActionButton.getScaleX(), f3, floatingActionButton.getScaleY(), this.y, f4, new Matrix(this.H)));
        arrayList.add(ofFloat);
        kgj.b(animatorSet, arrayList);
        FloatingActionButton floatingActionButton2 = this.B;
        animatorSet.setDuration(knj.n(floatingActionButton2.getContext(), i2, floatingActionButton2.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(kjt.l(this.B.getContext(), i3, khf.b));
        return animatorSet;
    }

    public final void e(float f2, Matrix matrix) {
        Drawable drawable;
        matrix.reset();
        if (this.B.getDrawable() != null && this.z != 0) {
            RectF rectF = this.F;
            RectF rectF2 = this.G;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            float f3 = this.z;
            rectF2.set(0.0f, 0.0f, f3, f3);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f4 = this.z / 2.0f;
            matrix.postScale(f2, f2, f4, f4);
        }
    }

    public void f(Rect rect) {
        int b2 = b();
        float a2 = a() + this.t;
        int max = Math.max(b2, (int) Math.ceil(a2));
        int max2 = Math.max(b2, (int) Math.ceil(a2 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public void g(float f2, float f3, float f4) {
        throw null;
    }

    public final void h(float f2) {
        this.y = f2;
        Matrix matrix = this.H;
        e(f2, matrix);
        this.B.setImageMatrix(matrix);
    }

    public final void i(knr knrVar) {
        this.l = knrVar;
        knm knmVar = this.m;
        if (knmVar != null) {
            knmVar.c(knrVar);
        }
        kjw kjwVar = this.o;
        if (kjwVar != null) {
            kjwVar.h = knrVar;
            kjwVar.invalidateSelf();
        }
    }

    public final void j() {
        h(this.y);
    }

    public final void k() {
        Rect rect = this.E;
        f(rect);
        a.x(this.p, "Didn't initialize content background");
        if (m()) {
            this.D.f(new InsetDrawable(this.p, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            this.D.f(this.p);
        }
        pac pacVar = this.D;
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        ((FloatingActionButton) pacVar.a).c.set(i2, i3, i4, i5);
        FloatingActionButton floatingActionButton = (FloatingActionButton) pacVar.a;
        int i6 = floatingActionButton.a;
        floatingActionButton.setPadding(i2 + i6, i3 + i6, i4 + i6, i5 + i6);
    }

    public final void l(float f2) {
        knm knmVar = this.m;
        if (knmVar != null) {
            knmVar.l(f2);
        }
    }

    public boolean m() {
        return true;
    }

    public final boolean n() {
        if (this.B.isLaidOut() && !this.B.isInEditMode()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean o() {
        if (this.q && this.B.b() < this.u) {
            return false;
        }
        return true;
    }
}
