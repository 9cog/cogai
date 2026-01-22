package defpackage;

import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
/* compiled from: PG */
/* renamed from: kri  reason: default package */
/* loaded from: classes.dex */
public final class kri implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ ImageView a;

    public kri(ImageView imageView) {
        this.a = imageView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.a.getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.a.getDrawable() != null && !(this.a.getDrawable() instanceof VectorDrawable) && !(this.a.getDrawable() instanceof alg)) {
            if (Build.TYPE.equals("userdebug") || Build.TYPE.equals("eng")) {
                Log.w("HeaderAreaStyler", "To achieve scaling icon in SetupDesign lib, should use vector drawable icon from ".concat(String.valueOf(this.a.getContext().getPackageName())));
                return true;
            }
            return true;
        }
        return true;
    }
}
