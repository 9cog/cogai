package k7;

import android.util.Log;
import java.util.List;
/* loaded from: classes.dex */
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> b(Throwable th) {
        List<Object> f10;
        List<Object> f11;
        if (th instanceof b0) {
            f11 = p7.n.f(((b0) th).a(), th.getMessage(), ((b0) th).b());
            return f11;
        }
        f10 = p7.n.f(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return f10;
    }
}
