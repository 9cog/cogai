package b2;

import android.webkit.WebSettings;
import androidx.webkit.internal.a;
import androidx.webkit.internal.f1;
import androidx.webkit.internal.g1;
import androidx.webkit.internal.h0;
import androidx.webkit.internal.h1;
import java.util.Set;
/* loaded from: classes.dex */
public class q {
    private static f1 a(WebSettings webSettings) {
        return h1.c().f(webSettings);
    }

    public static int b(WebSettings webSettings) {
        a.c cVar = g1.f5365d;
        if (cVar.c()) {
            return androidx.webkit.internal.m.f(webSettings);
        }
        if (cVar.d()) {
            return a(webSettings).a();
        }
        throw g1.a();
    }

    public static boolean c(WebSettings webSettings) {
        if (g1.Z.d()) {
            return a(webSettings).b();
        }
        throw g1.a();
    }

    @Deprecated
    public static int d(WebSettings webSettings) {
        a.h hVar = g1.T;
        if (hVar.c()) {
            return h0.a(webSettings);
        }
        if (hVar.d()) {
            return a(webSettings).c();
        }
        throw g1.a();
    }

    @Deprecated
    public static int e(WebSettings webSettings) {
        if (g1.U.d()) {
            return a(webSettings).c();
        }
        throw g1.a();
    }

    public static boolean f(WebSettings webSettings) {
        a.b bVar = g1.f5362b;
        if (bVar.c()) {
            return androidx.webkit.internal.h.g(webSettings);
        }
        if (bVar.d()) {
            return a(webSettings).d();
        }
        throw g1.a();
    }

    public static Set<String> g(WebSettings webSettings) {
        if (g1.f5363b0.d()) {
            return a(webSettings).e();
        }
        throw g1.a();
    }

    public static boolean h(WebSettings webSettings) {
        a.e eVar = g1.f5364c;
        if (eVar.c()) {
            return androidx.webkit.internal.s.b(webSettings);
        }
        if (eVar.d()) {
            return a(webSettings).f();
        }
        throw g1.a();
    }

    public static boolean i(WebSettings webSettings) {
        if (g1.P.d()) {
            return a(webSettings).g();
        }
        throw g1.a();
    }

    public static void j(WebSettings webSettings, boolean z9) {
        if (!g1.P.d()) {
            throw g1.a();
        }
        a(webSettings).h(z9);
    }

    public static void k(WebSettings webSettings, int i10) {
        a.c cVar = g1.f5365d;
        if (cVar.c()) {
            androidx.webkit.internal.m.o(webSettings, i10);
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            a(webSettings).i(i10);
        }
    }

    public static void l(WebSettings webSettings, boolean z9) {
        if (!g1.Z.d()) {
            throw g1.a();
        }
        a(webSettings).j(z9);
    }

    @Deprecated
    public static void m(WebSettings webSettings, int i10) {
        a.h hVar = g1.T;
        if (hVar.c()) {
            h0.d(webSettings, i10);
        } else if (!hVar.d()) {
            throw g1.a();
        } else {
            a(webSettings).k(i10);
        }
    }

    @Deprecated
    public static void n(WebSettings webSettings, int i10) {
        if (!g1.U.d()) {
            throw g1.a();
        }
        a(webSettings).l(i10);
    }

    public static void o(WebSettings webSettings, boolean z9) {
        a.b bVar = g1.f5362b;
        if (bVar.c()) {
            androidx.webkit.internal.h.k(webSettings, z9);
        } else if (!bVar.d()) {
            throw g1.a();
        } else {
            a(webSettings).m(z9);
        }
    }

    public static void p(WebSettings webSettings, Set<String> set) {
        if (!g1.f5363b0.d()) {
            throw g1.a();
        }
        a(webSettings).n(set);
    }

    public static void q(WebSettings webSettings, boolean z9) {
        a.e eVar = g1.f5364c;
        if (eVar.c()) {
            androidx.webkit.internal.s.e(webSettings, z9);
        } else if (!eVar.d()) {
            throw g1.a();
        } else {
            a(webSettings).o(z9);
        }
    }

    @Deprecated
    public static void r(WebSettings webSettings, boolean z9) {
        if (!g1.R.d()) {
            throw g1.a();
        }
        a(webSettings).p(z9);
    }

    @Deprecated
    public static boolean s(WebSettings webSettings) {
        if (g1.R.d()) {
            return a(webSettings).q();
        }
        throw g1.a();
    }
}
