package defpackage;

import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: jjf  reason: default package */
/* loaded from: classes.dex */
public final class jjf {
    public final int a;
    public final ExecutorService b;
    private final kzi c;

    public jjf() {
        throw null;
    }

    public static jjf a() {
        return new jjf(new lzk(), kyi.a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjf) {
            jjf jjfVar = (jjf) obj;
            if (this.a == jjfVar.a && this.b.equals(jjfVar.b) && this.c.equals(jjfVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return ((this.b.hashCode() ^ ((i ^ 1000003) * 1000003)) * 1000003) ^ 2040732332;
    }

    public final String toString() {
        kzi kziVar = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar);
        return "AppFlowLoggerConfiguration{maxEventsInMemory=" + this.a + ", loggingExecutorService=" + valueOf + ", backgroundExecutorService=" + valueOf2 + "}";
    }

    public jjf(ExecutorService executorService, kzi kziVar) {
        this.a = 300;
        this.b = executorService;
        this.c = kziVar;
    }
}
