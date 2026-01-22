package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: kjk  reason: default package */
/* loaded from: classes.dex */
final class kjk extends akr {
    final /* synthetic */ kjo b;

    public kjk(kjo kjoVar) {
        this.b = kjoVar;
    }

    @Override // defpackage.akr
    public final void b(Drawable drawable) {
        ColorStateList colorStateList = this.b.b;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // defpackage.akr
    public final void c(Drawable drawable) {
        kjo kjoVar = this.b;
        ColorStateList colorStateList = kjoVar.b;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(kjoVar.d, colorStateList.getDefaultColor()));
        }
    }
}
