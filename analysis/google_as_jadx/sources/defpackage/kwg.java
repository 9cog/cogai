package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: kwg  reason: default package */
/* loaded from: classes.dex */
public class kwg {
    public static final knj e = new knj();
    private final kwg a;
    public final qa c;
    public boolean d = false;

    public kwg(kwg kwgVar, qa qaVar) {
        if (kwgVar != null) {
            hgz.aa(kwgVar.d);
        }
        this.a = kwgVar;
        this.c = qaVar;
    }

    public static kwe b() {
        return new kwf(kwf.a, new qa());
    }

    public static kwg c(Set set) {
        boolean z;
        if (set.isEmpty()) {
            return kwf.a;
        }
        if (set.size() == 1) {
            return (kwg) set.iterator().next();
        }
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            kwg kwgVar = (kwg) it.next();
            do {
                i += kwgVar.c.f;
                kwgVar = kwgVar.a;
            } while (kwgVar != null);
        }
        if (i == 0) {
            return kwf.a;
        }
        qa qaVar = new qa(i);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            kwg kwgVar2 = (kwg) it2.next();
            do {
                int i2 = 0;
                while (true) {
                    qa qaVar2 = kwgVar2.c;
                    if (i2 >= qaVar2.f) {
                        break;
                    }
                    if (qaVar.put((knj) qaVar2.c(i2), kwgVar2.c.f(i2)) == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hgz.af(z, "Duplicate bindings: %s", kwgVar2.c.c(i2));
                    i2++;
                }
                kwgVar2 = kwgVar2.a;
            } while (kwgVar2 != null);
        }
        return new kwf(null, qaVar).e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static kwg d(kwg kwgVar, kwg kwgVar2) {
        if (kwgVar.f()) {
            return kwgVar2;
        }
        if (kwgVar2.f()) {
            return kwgVar;
        }
        return c(lhz.J(kwgVar, kwgVar2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final kwg e() {
        if (!this.d) {
            this.d = true;
            kwg kwgVar = this.a;
            if (kwgVar != null && this.c.isEmpty()) {
                return kwgVar;
            }
            return this;
        }
        throw new IllegalStateException("Already frozen");
    }

    public final boolean f() {
        if (this == kwf.a) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object g(knj knjVar) {
        kwg kwgVar;
        hgz.am(this.d);
        Object obj = this.c.get(knjVar);
        if (obj == null && (kwgVar = this.a) != null) {
            return kwgVar.g(knjVar);
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h(knj knjVar) {
        if (this.c.containsKey(knjVar)) {
            return true;
        }
        kwg kwgVar = this.a;
        if (kwgVar != null && kwgVar.h(knjVar)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (kwg kwgVar = this; kwgVar != null; kwgVar = kwgVar.a) {
            for (int i = 0; i < kwgVar.c.f; i++) {
                sb.append(this.c.f(i));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }
}
