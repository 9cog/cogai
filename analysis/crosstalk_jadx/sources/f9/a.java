package f9;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class a extends j {

    /* renamed from: c  reason: collision with root package name */
    private static a f8882c;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, h9.a> f8883a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private h9.a f8884b;

    private a() {
    }

    public static a f() {
        if (f8882c == null) {
            f8882c = new a();
        }
        return f8882c;
    }

    public boolean d(Context context) {
        return true;
    }

    public h9.a e() {
        return this.f8884b;
    }

    public List<h9.a> g(Context context) {
        return new ArrayList(this.f8883a.values());
    }

    public boolean h(Context context, Integer num) {
        this.f8883a.remove(num);
        return true;
    }

    public boolean i(Context context) {
        this.f8884b = null;
        this.f8883a.clear();
        return true;
    }

    public boolean j(Context context, h9.a aVar) {
        return this.f8883a.put(aVar.f9071k, aVar) != null;
    }

    public void k(Context context, h9.a aVar) {
        this.f8884b = aVar;
    }
}
