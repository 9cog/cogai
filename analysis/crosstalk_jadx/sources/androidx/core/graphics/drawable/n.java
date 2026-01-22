package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f3388a;

    /* renamed from: b  reason: collision with root package name */
    Drawable.ConstantState f3389b;

    /* renamed from: c  reason: collision with root package name */
    ColorStateList f3390c;

    /* renamed from: d  reason: collision with root package name */
    PorterDuff.Mode f3391d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(n nVar) {
        this.f3390c = null;
        this.f3391d = l.f3380k;
        if (nVar != null) {
            this.f3388a = nVar.f3388a;
            this.f3389b = nVar.f3389b;
            this.f3390c = nVar.f3390c;
            this.f3391d = nVar.f3391d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f3389b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i10 = this.f3388a;
        Drawable.ConstantState constantState = this.f3389b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new m(this, resources);
    }
}
