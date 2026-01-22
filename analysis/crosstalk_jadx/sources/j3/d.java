package j3;

import android.content.Context;
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static final d f10926b = new d();

    /* renamed from: a  reason: collision with root package name */
    private c f10927a = null;

    public static c a(Context context) {
        return f10926b.b(context);
    }

    public final synchronized c b(Context context) {
        if (this.f10927a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f10927a = new c(context);
        }
        return this.f10927a;
    }
}
