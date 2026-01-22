package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: ogq  reason: default package */
/* loaded from: classes.dex */
public final class ogq implements ogi {
    private final Class a;

    public ogq(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.ogi
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ogq) && ogo.i(this.a, ((ogq) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Class cls = this.a;
        Objects.toString(cls);
        return cls.toString().concat(" (Kotlin reflection is not available)");
    }
}
