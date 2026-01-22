package a3;

import android.app.Activity;
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Object f53a;

    public e(Activity activity) {
        b3.r.l(activity, "Activity must not be null");
        this.f53a = activity;
    }

    public final Activity a() {
        return (Activity) this.f53a;
    }

    public final androidx.fragment.app.s b() {
        return (androidx.fragment.app.s) this.f53a;
    }

    public final boolean c() {
        return this.f53a instanceof Activity;
    }

    public final boolean d() {
        return this.f53a instanceof androidx.fragment.app.s;
    }
}
