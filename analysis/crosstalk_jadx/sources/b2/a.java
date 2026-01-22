package b2;

import android.webkit.CookieManager;
import androidx.webkit.internal.g1;
import androidx.webkit.internal.h1;
import androidx.webkit.internal.l0;
import java.util.List;
/* loaded from: classes.dex */
public class a {
    private static l0 a(CookieManager cookieManager) {
        return h1.c().a(cookieManager);
    }

    public static List<String> b(CookieManager cookieManager, String str) {
        if (g1.f5361a0.d()) {
            return a(cookieManager).a(str);
        }
        throw g1.a();
    }
}
