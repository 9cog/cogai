package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cwh  reason: default package */
/* loaded from: classes.dex */
public final class cwh {
    public final cwi a;
    public final AtomicReference b;
    public final AtomicBoolean c;
    public final int d;
    public final TimeUnit e;
    public final AtomicReference f;
    public final AtomicBoolean g;

    public cwh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cwh) {
            cwh cwhVar = (cwh) obj;
            if (this.a.equals(cwhVar.a) && this.b.equals(cwhVar.b) && this.c.equals(cwhVar.c) && this.d == cwhVar.d && this.e.equals(cwhVar.e) && this.f.equals(cwhVar.f) && this.g.equals(cwhVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        AtomicBoolean atomicBoolean = this.g;
        AtomicReference atomicReference = this.f;
        TimeUnit timeUnit = this.e;
        AtomicBoolean atomicBoolean2 = this.c;
        AtomicReference atomicReference2 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(atomicReference2);
        String valueOf3 = String.valueOf(atomicBoolean2);
        String valueOf4 = String.valueOf(timeUnit);
        String valueOf5 = String.valueOf(atomicReference);
        String valueOf6 = String.valueOf(atomicBoolean);
        return "ControllerCycle{controllerType=" + valueOf + ", modelControllerReference=" + valueOf2 + ", isLoaded=" + valueOf3 + ", timeoutInterval=" + this.d + ", timeoutIntervalUnit=" + valueOf4 + ", restartFutureReference=" + valueOf5 + ", isRestartSchedulingAllowed=" + valueOf6 + "}";
    }

    public cwh(cwi cwiVar, AtomicReference atomicReference, AtomicBoolean atomicBoolean, int i, TimeUnit timeUnit, AtomicReference atomicReference2, AtomicBoolean atomicBoolean2) {
        this.a = cwiVar;
        this.b = atomicReference;
        this.c = atomicBoolean;
        this.d = i;
        this.e = timeUnit;
        this.f = atomicReference2;
        this.g = atomicBoolean2;
    }
}
