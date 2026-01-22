package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
/* loaded from: classes.dex */
public final class c3 {

    /* loaded from: classes.dex */
    static class a {
        static void a(Window window, boolean z9) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z9 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static void a(Window window, boolean z9) {
            window.setDecorFitsSystemWindows(z9);
        }
    }

    public static p3 a(Window window, View view) {
        return new p3(window, view);
    }

    public static void b(Window window, boolean z9) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(window, z9);
        } else {
            a.a(window, z9);
        }
    }
}
