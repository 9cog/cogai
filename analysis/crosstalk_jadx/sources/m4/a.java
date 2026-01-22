package m4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
/* loaded from: classes.dex */
public abstract class a<V extends View> {

    /* renamed from: a  reason: collision with root package name */
    private final TimeInterpolator f11686a;

    /* renamed from: b  reason: collision with root package name */
    protected final V f11687b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f11688c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f11689d;

    /* renamed from: e  reason: collision with root package name */
    protected final int f11690e;

    public a(V v9) {
        this.f11687b = v9;
        Context context = v9.getContext();
        this.f11686a = e.g(context, x3.b.motionEasingStandardDecelerateInterpolator, androidx.core.view.animation.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f11688c = e.f(context, x3.b.motionDurationMedium2, 300);
        this.f11689d = e.f(context, x3.b.motionDurationShort3, 150);
        this.f11690e = e.f(context, x3.b.motionDurationShort2, 100);
    }
}
