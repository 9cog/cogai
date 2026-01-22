package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.x0;
/* loaded from: classes.dex */
public final /* synthetic */ class y0 {
    public static x0.b a(Context context, Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 30 ? new e1(context) : i10 >= 29 ? new c1(context) : i10 >= 28 ? b1.h(context) : f1.g(context, handler);
    }
}
