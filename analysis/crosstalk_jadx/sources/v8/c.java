package v8;

import java.util.ArrayList;
import java.util.List;
import k9.o;
/* loaded from: classes.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static c f15798c;

    /* renamed from: a  reason: collision with root package name */
    protected final o f15799a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d9.c> f15800b = new ArrayList();

    private c(o oVar) {
        this.f15799a = oVar;
    }

    public static c a() {
        if (f15798c == null) {
            f15798c = new c(o.c());
        }
        return f15798c;
    }

    public void b(String str, Exception exc) {
        e9.a.b(str, exc.getLocalizedMessage());
        if (this.f15800b.isEmpty()) {
            exc.printStackTrace();
            return;
        }
        for (d9.c cVar : this.f15800b) {
            cVar.a(exc);
        }
    }
}
