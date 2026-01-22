package f9;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
/* loaded from: classes.dex */
public class h extends j {

    /* renamed from: a  reason: collision with root package name */
    private static final p<h9.a> f8899a = new p<>(k9.o.c(), "DismissedManager", h9.a.class, "ActionReceived");

    /* renamed from: b  reason: collision with root package name */
    private static h f8900b;

    private h() {
    }

    public static h e() {
        if (f8900b == null) {
            f8900b = new h();
        }
        return f8900b;
    }

    public boolean d(Context context) {
        return f8899a.a(context);
    }

    public List<h9.a> f(Context context) {
        return f8899a.d(context, "dismissed");
    }

    public boolean g(Context context) {
        return f8899a.g(context, "dismissed").booleanValue();
    }

    public boolean h(Context context, Integer num, Calendar calendar) {
        return f8899a.f(context, "dismissed", j.c(num, calendar)).booleanValue();
    }

    public boolean i(Context context, h9.a aVar) {
        return f8899a.h(context, "dismissed", j.c(aVar.f9071k, aVar.f9648n0), aVar).booleanValue();
    }
}
