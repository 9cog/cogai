package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: dyy  reason: default package */
/* loaded from: classes.dex */
public class dyy {
    private final Map b = new HashMap();
    public List a = new ArrayList();

    public final dyw a(dyt dytVar) {
        dyw dywVar = (dyw) this.b.get(dytVar);
        if (dytVar.a.isInstance(dywVar)) {
            return dywVar;
        }
        return null;
    }

    public void b() {
        this.a.clear();
        this.b.clear();
    }

    public final void c(dyt dytVar, dyw dywVar) {
        if (dywVar != null) {
            this.a.add(dytVar);
            this.b.put(dytVar, dywVar);
            return;
        }
        this.b.remove(dytVar);
    }
}
