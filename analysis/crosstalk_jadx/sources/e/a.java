package e;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f8351a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f8352b;

    public final void a(b listener) {
        k.e(listener, "listener");
        Context context = this.f8352b;
        if (context != null) {
            listener.a(context);
        }
        this.f8351a.add(listener);
    }

    public final void b() {
        this.f8352b = null;
    }

    public final void c(Context context) {
        k.e(context, "context");
        this.f8352b = context;
        for (b bVar : this.f8351a) {
            bVar.a(context);
        }
    }

    public final Context d() {
        return this.f8352b;
    }

    public final void e(b listener) {
        k.e(listener, "listener");
        this.f8351a.remove(listener);
    }
}
