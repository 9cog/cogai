package f9;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
/* loaded from: classes.dex */
public class i extends j {

    /* renamed from: a  reason: collision with root package name */
    private static final p<h9.b> f8901a = new p<>(k9.o.c(), "DisplayedManager", h9.b.class, "NotificationReceived");

    /* renamed from: b  reason: collision with root package name */
    private static i f8902b;

    private i() {
    }

    public static i e() {
        if (f8902b == null) {
            f8902b = new i();
        }
        return f8902b;
    }

    public boolean d(Context context) {
        return f8901a.a(context);
    }

    public List<h9.b> f(Context context) {
        return f8901a.d(context, "displayed");
    }

    public boolean g(Context context) {
        return f8901a.g(context, "displayed").booleanValue();
    }

    public Boolean h(Context context, Integer num, Calendar calendar) {
        return f8901a.f(context, "displayed", j.c(num, calendar));
    }

    public boolean i(Context context, h9.b bVar) {
        return f8901a.h(context, "displayed", j.c(bVar.f9071k, bVar.f9067d0), bVar).booleanValue();
    }
}
