package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: akw  reason: default package */
/* loaded from: classes.dex */
public final class akw extends Drawable.ConstantState {
    private final Drawable.ConstantState a;

    public akw(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        akx akxVar = new akx();
        akxVar.c = this.a.newDrawable();
        akxVar.c.setCallback(akxVar.b);
        return akxVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        akx akxVar = new akx();
        akxVar.c = this.a.newDrawable(resources);
        akxVar.c.setCallback(akxVar.b);
        return akxVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        akx akxVar = new akx();
        akxVar.c = this.a.newDrawable(resources, theme);
        akxVar.c.setCallback(akxVar.b);
        return akxVar;
    }
}
