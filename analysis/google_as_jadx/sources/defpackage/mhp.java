package defpackage;

import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: mhp  reason: default package */
/* loaded from: classes.dex */
public final class mhp {
    public final String a;

    public mhp() {
        this(UUID.randomUUID().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Objects.equals(this.a, ((mhp) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return String.format(Locale.US, "TextClassificationSessionId {%s}", this.a);
    }

    public mhp(String str) {
        hgz.at(str);
        this.a = str;
    }
}
