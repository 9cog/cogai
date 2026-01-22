package defpackage;
/* compiled from: PG */
/* renamed from: orw  reason: default package */
/* loaded from: classes.dex */
public final class orw implements oem {
    private final ThreadLocal a;

    public orw(ThreadLocal threadLocal) {
        this.a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof orw) && ogo.i(this.a, ((orw) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.a + ")";
    }
}
