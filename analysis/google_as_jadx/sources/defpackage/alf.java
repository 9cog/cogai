package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
/* compiled from: PG */
/* renamed from: alf  reason: default package */
/* loaded from: classes.dex */
final class alf extends Drawable.ConstantState {
    private final Drawable.ConstantState a;

    public alf(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        alg algVar = new alg();
        algVar.c = (VectorDrawable) this.a.newDrawable();
        return algVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        alg algVar = new alg();
        algVar.c = (VectorDrawable) this.a.newDrawable(resources);
        return algVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        alg algVar = new alg();
        algVar.c = (VectorDrawable) this.a.newDrawable(resources, theme);
        return algVar;
    }
}
