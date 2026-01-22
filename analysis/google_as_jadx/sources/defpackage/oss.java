package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: oss  reason: default package */
/* loaded from: classes.dex */
public final class oss {
    public static final oss a = new oss(obr.ax(new ArrayList()), null);
    public final oxo b;
    private final Set c;

    public oss(Set set, oxo oxoVar) {
        this.c = set;
        this.b = oxoVar;
    }

    public final oss a(oxo oxoVar) {
        ogo.e(oxoVar, "certificateChainCleaner");
        if (ogo.i(this.b, oxoVar)) {
            return this;
        }
        return new oss(this.c, oxoVar);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        if (!it.hasNext()) {
            return;
        }
        osr osrVar = (osr) it.next();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oss) {
            oss ossVar = (oss) obj;
            if (ogo.i(ossVar.c, this.c) && ogo.i(ossVar.b, this.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.c.hashCode() + 1517;
        oxo oxoVar = this.b;
        if (oxoVar != null) {
            i = oxoVar.hashCode();
        } else {
            i = 0;
        }
        return (hashCode * 41) + i;
    }
}
