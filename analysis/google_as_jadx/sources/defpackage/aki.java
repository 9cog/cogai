package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: aki  reason: default package */
/* loaded from: classes.dex */
public final class aki {
    public static volatile aki a;
    public static final Object b = new Object();
    public final Context e;
    public final Set d = new HashSet();
    final Map c = new HashMap();

    public aki(Context context) {
        this.e = context.getApplicationContext();
    }

    public final void a(Class cls, Set set) {
        if (Trace.isEnabled()) {
            try {
                wr.l(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!set.contains(cls)) {
            if (!this.c.containsKey(cls)) {
                set.add(cls);
                akj akjVar = (akj) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> b2 = akjVar.b();
                if (!b2.isEmpty()) {
                    for (Class cls2 : b2) {
                        if (!this.c.containsKey(cls2)) {
                            a(cls2, set);
                        }
                    }
                }
                Object a2 = akjVar.a(this.e);
                set.remove(cls);
                this.c.put(cls, a2);
            } else {
                this.c.get(cls);
            }
            return;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
    }
}
