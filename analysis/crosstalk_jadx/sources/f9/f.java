package f9;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
/* loaded from: classes.dex */
public class f extends j {

    /* renamed from: a  reason: collision with root package name */
    private static final p<h9.b> f8894a = new p<>(k9.o.c(), "CreatedManager", h9.b.class, "NotificationReceived");

    /* renamed from: b  reason: collision with root package name */
    private static f f8895b;

    private f() {
    }

    public static f e() {
        if (f8895b == null) {
            f8895b = new f();
        }
        return f8895b;
    }

    public boolean d(Context context) {
        return f8894a.a(context);
    }

    public List<h9.b> f(Context context) {
        return f8894a.d(context, "created");
    }

    public boolean g(Context context) {
        return f8894a.g(context, "created").booleanValue();
    }

    public boolean h(Context context, Integer num, Calendar calendar) {
        return f8894a.f(context, "created", j.c(num, calendar)).booleanValue();
    }

    public boolean i(Context context, h9.b bVar) {
        return f8894a.h(context, "created", j.c(bVar.f9071k, bVar.f9065b0), bVar).booleanValue();
    }
}
