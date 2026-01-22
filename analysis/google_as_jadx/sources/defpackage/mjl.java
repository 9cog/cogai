package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: mjl  reason: default package */
/* loaded from: classes.dex */
public final class mjl implements Closeable {
    public final boolean a;
    public final Object b;
    private final Runnable c;

    public mjl() {
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.run();
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof mjl) {
            mjl mjlVar = (mjl) obj;
            if (this.a == mjlVar.a && ((obj2 = this.b) != null ? obj2.equals(mjlVar.b) : mjlVar.b == null) && this.c.equals(mjlVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        Object obj = this.b;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.c.hashCode() ^ ((hashCode ^ ((i ^ 1000003) * 1000003)) * 1000003);
    }

    public final String toString() {
        Runnable runnable = this.c;
        String valueOf = String.valueOf(this.b);
        String obj = runnable.toString();
        return "ModelResult{changed=" + this.a + ", model=" + valueOf + ", modelUnlocker=" + obj + "}";
    }

    public mjl(boolean z, Object obj, Runnable runnable) {
        this.a = z;
        this.b = obj;
        this.c = runnable;
    }
}
