package f9;

import android.content.Context;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    protected static c f8886b;

    /* renamed from: a  reason: collision with root package name */
    private final k9.o f8887a;

    protected c(k9.o oVar) {
        this.f8887a = oVar;
    }

    public static c m() {
        if (f8886b == null) {
            f8886b = new c(k9.o.c());
        }
        return f8886b;
    }

    public void a(Context context) {
        i(context);
        b(context);
    }

    public void b(Context context) {
        j9.e.k(context);
    }

    public boolean c(Context context, Integer num) {
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid notification id", "arguments.invalid.notificationId");
        }
        f(context, num);
        j(context, num);
        return true;
    }

    public boolean d(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid channel key", "arguments.invalid.channelKey");
        }
        k(context, str);
        g(context, str);
        return true;
    }

    public boolean e(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid group key", "arguments.invalid.groupKey");
        }
        l(context, str);
        h(context, str);
        return true;
    }

    public boolean f(Context context, Integer num) {
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid notification id", "arguments.invalid.notificationId");
        }
        j9.e.m(context, num);
        return true;
    }

    public boolean g(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid channel key", "arguments.invalid.channelKey");
        }
        j9.e.n(context, str);
        return true;
    }

    public boolean h(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid group key", "arguments.invalid.groupKey");
        }
        j9.e.o(context, str);
        return true;
    }

    public void i(Context context) {
        StatusBarManager.k(context).c(context);
    }

    public boolean j(Context context, Integer num) {
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid notification id", "arguments.invalid.notificationId");
        }
        StatusBarManager.k(context).d(context, num);
        return true;
    }

    public boolean k(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid channel key", "arguments.invalid.channelKey");
        }
        StatusBarManager.k(context).e(context, str);
        return true;
    }

    public boolean l(Context context, String str) {
        if (this.f8887a.e(str).booleanValue()) {
            throw b9.b.e().c("CancellationManager", "INVALID_ARGUMENTS", "Invalid group key", "arguments.invalid.groupKey");
        }
        StatusBarManager.k(context).f(context, str);
        return true;
    }
}
