package w8;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.p;
import f9.l;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.managers.LifeCycleManager;
import v8.b;
import x8.d;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static a f15908a;

    private a() {
    }

    public static a c() {
        if (f15908a == null) {
            f15908a = new a();
        }
        return f15908a;
    }

    private boolean d() {
        return LifeCycleManager.a() == k.Terminated || b.c().d() || !b.c().e();
    }

    public void a(Context context, String str, h9.a aVar, Intent intent) {
        if (t8.a.f15590l == null) {
            return;
        }
        p.d(context, t8.a.f15590l, 42, d.n().b(context, intent, str, aVar, t8.a.f15590l));
    }

    public void b(Context context, String str, h9.a aVar, Intent intent) {
        p.d(context, t8.a.f15590l, 42, d.n().b(context, intent, str, aVar, t8.a.f15590l));
    }

    public void e(Context context, h9.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            b.c().a(context, "broadcast.awesome_notifications.BACKGROUND_ACTION", aVar);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void f(Context context, h9.a aVar, boolean z9) {
        if (aVar == null) {
            return;
        }
        if (z9) {
            try {
                f9.a.f().k(context, aVar);
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        if (d()) {
            f9.a.f().j(context, aVar);
        } else {
            b.c().a(context, "broadcast.awesome_notifications.DEFAULT_ACTION", aVar);
        }
    }

    public void g(Context context, h9.b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            if (d()) {
                l.b().h(context, bVar);
            } else {
                b.c().b(context, "broadcast.awesome_notifications.CREATED_NOTIFICATION", bVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void h(Context context, h9.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            if (d()) {
                l.b().i(context, aVar);
            } else {
                b.c().a(context, "broadcast.awesome_notifications.DISMISSED_NOTIFICATION", aVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void i(Context context, h9.b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            if (d()) {
                l.b().j(context, bVar);
            } else {
                b.c().b(context, "broadcast.awesome_notifications.DISPLAYED_NOTIFICATION", bVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void j(Context context, h9.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            b.c().a(context, "broadcast.awesome_notifications.SILENT_ACTION", aVar);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
