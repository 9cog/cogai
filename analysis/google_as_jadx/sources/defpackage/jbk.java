package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jbk  reason: default package */
/* loaded from: classes.dex */
public final class jbk {
    public static final hjl b = new hjl((byte[]) null);
    public final Set a;
    private final izd c;
    private final List d;
    private final Map e;
    private final Set f;
    private final Set g;

    public jbk(izd izdVar, List list) {
        ogo.e(list, "fieldPath");
        this.c = izdVar;
        this.d = list;
        this.a = new LinkedHashSet();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashSet();
        this.g = new LinkedHashSet();
    }

    public final jaz a() {
        Set set = this.g;
        return new jaz(this.d, this.a, this.e, obr.as(this.f), obr.as(set));
    }

    public final void b(String str, oft oftVar) {
        izd izdVar = this.c;
        if (izdVar != null) {
            jbk jbkVar = new jbk(b.v(str, izdVar), obr.am(this.d, obr.N(str)));
            oftVar.a(jbkVar);
            this.f.add(jbkVar.a());
            return;
        }
        throw new IllegalArgumentException(a.am(str, "Trying to lookup field '", "' in a non-entity type."));
    }
}
