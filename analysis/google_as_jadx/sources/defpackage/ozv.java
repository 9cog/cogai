package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: ozv  reason: default package */
/* loaded from: classes.dex */
public final class ozv {
    public long a;

    public final void a(long j) {
        this.a += j;
    }

    public final void b() {
        this.a++;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ozv) && this.a == ((ozv) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a));
    }

    public final String toString() {
        return Long.toString(this.a);
    }
}
