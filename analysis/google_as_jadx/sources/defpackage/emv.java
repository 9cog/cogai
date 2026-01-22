package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
/* compiled from: PG */
/* renamed from: emv  reason: default package */
/* loaded from: classes.dex */
public final class emv extends lg {
    final /* synthetic */ ValueAnimator m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emv(int i, ValueAnimator valueAnimator, Context context) {
        super(context);
        this.m = valueAnimator;
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lg
    public final float d(DisplayMetrics displayMetrics) {
        if (displayMetrics != null) {
            return 40.0f / displayMetrics.densityDpi;
        }
        return super.d(null);
    }

    @Override // defpackage.lg
    protected final int f() {
        return -1;
    }

    @Override // defpackage.lg
    protected final void g() {
        this.m.start();
    }
}
