package defpackage;

import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: kjv  reason: default package */
/* loaded from: classes.dex */
final class kjv extends Drawable.ConstantState {
    final /* synthetic */ kjw a;

    public kjv(kjw kjwVar) {
        this.a = kjwVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return this.a;
    }
}
