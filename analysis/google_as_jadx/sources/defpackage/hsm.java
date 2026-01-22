package defpackage;
/* compiled from: PG */
/* renamed from: hsm  reason: default package */
/* loaded from: classes.dex */
public final class hsm {
    public final String a;
    public final int b;
    public final boolean c;
    public final hso d;

    public hsm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsm) {
            hsm hsmVar = (hsm) obj;
            if (this.a.equals(hsmVar.a) && this.b == hsmVar.b && this.c == hsmVar.c && this.d.equals(hsmVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.d.hashCode() ^ (((((((((((hashCode * 1000003) ^ this.b) * 1000003) ^ Integer.MAX_VALUE) * 1000003) ^ Integer.MAX_VALUE) * 1000003) ^ 1231) * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        String obj = this.d.toString();
        return "ThreadPoolConfig{name=" + this.a + ", numThreads=" + this.b + ", maxThreadSize=2147483647, maxQueueSize=2147483647, enableStats=true, enabledMetrics=" + this.c + ", listener=" + obj + "}";
    }

    public hsm(String str, int i, boolean z, hso hsoVar) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = hsoVar;
    }
}
