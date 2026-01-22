package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: djx  reason: default package */
/* loaded from: classes.dex */
public final class djx {
    private static final lph b = flc.a;
    public final float a;
    private final View c;
    private Animator d;

    public djx(Context context, View view, jzm jzmVar) {
        this.c = view;
        float k = jzmVar.k();
        float m = ws.m(context, R.attr.captionsBoxHorizontalMargin);
        float m2 = ws.m(context, R.attr.captionsBoxHorizontalMarginGripped);
        this.a = (k - (m2 + m2)) / (k - (m + m));
    }

    public final void a(float f, float f2) {
        lph lphVar = b;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionGripAnimator", "animateScaling", 40, "CaptionGripAnimator.java")).V(f, f2);
        Animator animator = this.d;
        if (animator != null && animator.isRunning()) {
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionGripAnimator", "animateScaling", 43, "CaptionGripAnimator.java")).s("animateScaling(): Cancel previous animator");
            animator.cancel();
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.c, PropertyValuesHolder.ofFloat(View.SCALE_X, f2), PropertyValuesHolder.ofFloat(View.SCALE_Y, 1.0f));
        ofPropertyValuesHolder.setDuration(80L);
        ofPropertyValuesHolder.start();
        this.d = ofPropertyValuesHolder;
    }
}
