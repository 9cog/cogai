package k7;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class b {

    /* loaded from: classes.dex */
    public static class a extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f11218e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f11219f;
    }

    /* renamed from: k7.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0162b {
        Map<String, Object> a(String str, List<String> list);

        Boolean b(String str, List<String> list);

        Boolean c(String str, List<String> list);

        Boolean d(String str, Long l10);

        Boolean e(String str, String str2);

        Boolean f(String str, Boolean bool);

        Boolean g(String str, Double d10);

        Boolean remove(String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> a(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof a) {
            a aVar = (a) th;
            arrayList.add(aVar.f11218e);
            arrayList.add(aVar.getMessage());
            obj = aVar.f11219f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
