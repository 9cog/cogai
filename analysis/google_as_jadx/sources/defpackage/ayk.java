package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ayk  reason: default package */
/* loaded from: classes.dex */
public final class ayk {
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final Object c = new Object();
    public final bdx d;

    static {
        apt.a("WorkTimer");
    }

    public ayk(bdx bdxVar) {
        this.d = bdxVar;
    }

    public final void a(awe aweVar) {
        synchronized (this.c) {
            if (((ayj) this.a.remove(aweVar)) != null) {
                apt.b();
                Objects.toString(aweVar);
                this.b.remove(aweVar);
            }
        }
    }
}
