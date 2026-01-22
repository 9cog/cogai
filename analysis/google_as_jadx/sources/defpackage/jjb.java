package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jjb  reason: default package */
/* loaded from: classes.dex */
public final class jjb {
    public final boolean a;
    public final String b;
    public final kzi c;
    public final lhz d;
    public final kzi e;
    private final kzi f;
    private final Executor g;

    static {
        a().g();
    }

    public jjb() {
        throw null;
    }

    public static jzj a() {
        jzj jzjVar = new jzj(null, null);
        jzjVar.b = true;
        jzjVar.c = (byte) 3;
        lzj lzjVar = lzj.a;
        if (lzjVar != null) {
            jzjVar.d = lzjVar;
            jzjVar.e = "Unknown";
            return jzjVar;
        }
        throw new NullPointerException("Null listenerExecutor");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjb) {
            jjb jjbVar = (jjb) obj;
            if (this.a == jjbVar.a && this.b.equals(jjbVar.b) && this.f.equals(jjbVar.f) && this.c.equals(jjbVar.c) && this.d.equals(jjbVar.d) && this.g.equals(jjbVar.g) && this.e.equals(jjbVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        boolean z = this.a;
        int hashCode = this.b.hashCode();
        if (true != z) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.e.hashCode() ^ ((((((((((((((i ^ 1000003) * 1000003) ^ hashCode) * 1000003) ^ 1237) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ ((lmi) this.d).c) * 1000003) ^ this.g.hashCode()) * 1000003);
    }

    public final String toString() {
        kzi kziVar = this.e;
        Executor executor = this.g;
        lhz lhzVar = this.d;
        kzi kziVar2 = this.c;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(kziVar2);
        String valueOf3 = String.valueOf(lhzVar);
        String valueOf4 = String.valueOf(executor);
        String valueOf5 = String.valueOf(kziVar);
        return "LoggerOptions{dumpable=" + this.a + ", loggerName=" + this.b + ", enableTikTokIntegration=false, appIdOverrideForProducts=" + valueOf + ", maxEventsInMemory=" + valueOf2 + ", appFlowListeners=" + valueOf3 + ", listenerExecutor=" + valueOf4 + ", loggerId=" + valueOf5 + "}";
    }

    public jjb(boolean z, String str, kzi kziVar, kzi kziVar2, lhz lhzVar, Executor executor, kzi kziVar3) {
        this.a = z;
        this.b = str;
        this.f = kziVar;
        this.c = kziVar2;
        this.d = lhzVar;
        this.g = executor;
        this.e = kziVar3;
    }
}
