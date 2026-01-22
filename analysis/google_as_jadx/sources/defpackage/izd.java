package defpackage;

import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: izd  reason: default package */
/* loaded from: classes.dex */
public final class izd {
    public final String a;
    public final Map b;
    public final Set c;
    public final ohn d;

    public izd(String str, Map map, Set set, ohn ohnVar) {
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = ohnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof izd)) {
            return false;
        }
        izd izdVar = (izd) obj;
        if (ogo.i(this.a, izdVar.a) && ogo.i(this.b, izdVar.b) && ogo.i(this.c, izdVar.c) && ogo.i(this.d, izdVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "DataTypeDescriptor(name=" + this.a + ", fields=" + this.b + ", innerTypes=" + this.c + ", cls=" + this.d + ")";
    }
}
