package f9;

import android.content.Context;
/* loaded from: classes.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final p<g9.b> f8896b = new p<>(k9.o.c(), "DefaultsManager", g9.b.class, "DefaultsModel");

    /* renamed from: c  reason: collision with root package name */
    private static g f8897c;

    /* renamed from: a  reason: collision with root package name */
    private z8.g f8898a;

    private g(Context context) {
        this.f8898a = z8.g.n(context);
        try {
            g9.b e10 = e(context);
            if (e10 != null) {
                k(context, e10.f9018i);
                j(context, Long.valueOf(Long.parseLong(e10.f9020k)));
                h(context, Long.valueOf(Long.parseLong(e10.f9019j)));
                g(context, null);
            }
        } catch (b9.a e11) {
            throw new RuntimeException(e11);
        }
    }

    private static g9.b e(Context context) {
        return f8896b.c(context, "defaults", "Defaults");
    }

    public static g f(Context context) {
        if (f8897c == null) {
            f8897c = new g(context);
        }
        return f8897c;
    }

    private static void g(Context context, g9.b bVar) {
        if (bVar != null) {
            f8896b.h(context, "defaults", "Defaults", bVar);
        } else {
            f8896b.f(context, "defaults", "Defaults");
        }
    }

    public void a(Context context) {
        f8896b.a(context);
    }

    public Long b(Context context) {
        return Long.valueOf(this.f8898a.r(context, "defaults", "actionHandle", 0L));
    }

    public Long c(Context context) {
        return Long.valueOf(this.f8898a.r(context, "defaults", "awesomeDartBGHandle", 0L));
    }

    public String d(Context context) {
        return this.f8898a.v(context, "defaults", "defaultIcon", null);
    }

    public boolean h(Context context, Long l10) {
        return this.f8898a.N(context, "defaults", "actionHandle", l10.longValue());
    }

    public boolean i(Context context, Long l10) {
        return this.f8898a.N(context, "defaults", "createdHandle", l10.longValue());
    }

    public boolean j(Context context, Long l10) {
        return this.f8898a.N(context, "defaults", "awesomeDartBGHandle", l10.longValue());
    }

    public boolean k(Context context, String str) {
        return this.f8898a.O(context, "defaults", "defaultIcon", str);
    }

    public boolean l(Context context, Long l10) {
        return this.f8898a.N(context, "defaults", "dismissedHandle", l10.longValue());
    }

    public boolean m(Context context, Long l10) {
        return this.f8898a.N(context, "defaults", "displayedHandle", l10.longValue());
    }
}
