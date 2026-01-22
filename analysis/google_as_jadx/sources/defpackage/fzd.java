package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: fzd  reason: default package */
/* loaded from: classes.dex */
public final class fzd implements fyl {
    private static final lph a = flt.a;
    private static final String b = "fzd";
    private final Set c;
    private final dqg d;
    private final Map e;

    public fzd(iys iysVar, Set set, dqg dqgVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(set, "chronicleLabels");
        ogo.e(dqgVar, "pecanDeletionTrigger");
        this.c = set;
        this.d = dqgVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(set)), 16));
        lnq it = ((lmi) set).iterator();
        if (!it.hasNext()) {
            this.e = linkedHashMap;
        } else {
            dqe dqeVar = (dqe) it.next();
            throw null;
        }
    }

    private final jfi f(Class cls) {
        List list = (List) this.e.get(cls);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof jfi) {
                    arrayList.add(obj);
                }
            }
            return (jfi) h(arrayList);
        }
        return null;
    }

    private final jfk g(Class cls) {
        List list = (List) this.e.get(cls);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof jfk) {
                    arrayList.add(obj);
                }
            }
            return (jfk) h(arrayList);
        }
        return null;
    }

    private static final Object h(Collection collection) {
        Object obj = null;
        if (!collection.isEmpty()) {
            if (collection.size() != 1) {
                collection = null;
            }
            if (collection != null) {
                obj = obr.af(collection);
            }
            if (obj == null) {
                throw new IllegalArgumentException("Contains multiple elements");
            }
        }
        return obj;
    }

    @Override // defpackage.fyl
    public final void a(Class cls) {
        ogo.e(cls, "cls");
        this.d.a(cls, Instant.now());
    }

    @Override // defpackage.fyl
    public final void b(Class cls) {
        ogo.e(cls, "cls");
        try {
            if (f(cls) != null && g(cls) != null) {
                return;
            }
            throw new IllegalStateException(a.al(cls, "Attempting to use label ", " without a ChronicleLabel configuration."));
        } catch (Throwable th) {
            ((lpe) ((lpe) a.f()).g(1, TimeUnit.HOURS)).v("%s", th.getMessage());
        }
    }

    @Override // defpackage.fyl
    public final fvr c(Class cls) {
        ogo.e(cls, "cls");
        jfi f = f(cls);
        if (f != null) {
            a.l().G("[%s] Using chronicle reader for label type %s", b, cls);
            return (fvr) f.a();
        }
        return null;
    }

    @Override // defpackage.fyl
    public final void d(Class cls) {
        ogo.e(cls, "cls");
        jfk g = g(cls);
        if (g != null) {
            a.l().G("[%s] Using chronicle writer to remove for label type %s", b, cls);
            g.a();
        }
    }

    @Override // defpackage.fyl
    public final void e(Class cls, fvr fvrVar, Instant instant, String str) {
        ogo.e(fvrVar, "label");
        ogo.e(instant, "ttlTimestamp");
        ogo.e(str, "packageName");
        jfk g = g(cls);
        if (g != null) {
            a.l().G("[%s] Using chronicle writer for label type %s", b, cls);
            g.b();
        }
    }
}
