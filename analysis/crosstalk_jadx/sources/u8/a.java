package u8;

import android.content.Context;
import android.content.Intent;
import b9.b;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: g  reason: collision with root package name */
    private static a f15674g;

    /* renamed from: h  reason: collision with root package name */
    private static Class<? extends a> f15675h;

    /* renamed from: e  reason: collision with root package name */
    protected Long f15676e = 0L;

    /* renamed from: f  reason: collision with root package name */
    protected Long f15677f = 0L;

    public static void c(Context context, Intent intent, Long l10, Long l11) {
        try {
            if (f15675h == null) {
                throw b.e().c("BackgroundExecutor", "INITIALIZATION_EXCEPTION", "There is no valid background executor available to run.", "insufficientRequirements.backgroundExecutorClass");
            }
            a aVar = f15674g;
            if (aVar == null || aVar.a()) {
                a newInstance = f15675h.newInstance();
                f15674g = newInstance;
                newInstance.f15676e = l10;
                newInstance.f15677f = l11;
            }
            if (f15674g.b(context, intent)) {
                return;
            }
            f15674g = null;
            throw b.e().c("BackgroundExecutor", "BACKGROUND_EXECUTION_EXCEPTION", "The background executor could not be started.", "insufficientRequirements.backgroundExecutor.run");
        } catch (IllegalAccessException | InstantiationException e10) {
            throw b.e().b("BackgroundExecutor", "BACKGROUND_EXECUTION_EXCEPTION", String.format("%s", e10.getLocalizedMessage()), e10);
        }
    }

    public static void d(Class<? extends a> cls) {
        f15675h = cls;
    }

    public abstract boolean a();

    public abstract boolean b(Context context, Intent intent);
}
