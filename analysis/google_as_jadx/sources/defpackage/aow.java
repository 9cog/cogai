package defpackage;

import android.net.NetworkRequest;
import java.util.Set;
/* compiled from: PG */
/* renamed from: aow  reason: default package */
/* loaded from: classes.dex */
public final class aow {
    public static final aow a;
    public final apu b;
    public final axv c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;
    public final Set j;

    static {
        apu apuVar = apu.NOT_REQUIRED;
        ogo.e(apuVar, "requiredNetworkType");
        a = new aow(apuVar, false, false);
    }

    public aow(axv axvVar, apu apuVar, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        ogo.e(apuVar, "requiredNetworkType");
        this.c = axvVar;
        this.b = apuVar;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = j;
        this.i = j2;
        this.j = set;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.c.b;
    }

    public final boolean b() {
        if (!this.j.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ogo.i(getClass(), obj.getClass())) {
            return false;
        }
        aow aowVar = (aow) obj;
        if (this.d != aowVar.d || this.e != aowVar.e || this.f != aowVar.f || this.g != aowVar.g || this.h != aowVar.h || this.i != aowVar.i || !ogo.i(a(), aowVar.a()) || this.b != aowVar.b) {
            return false;
        }
        return ogo.i(this.j, aowVar.j);
    }

    public final int hashCode() {
        int i;
        long j = this.i;
        Set set = this.j;
        long j2 = this.h;
        int hashCode = (((((((((((((this.b.hashCode() * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + set.hashCode();
        NetworkRequest a2 = a();
        if (a2 != null) {
            i = a2.hashCode();
        } else {
            i = 0;
        }
        return (hashCode * 31) + i;
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.b + ", requiresCharging=" + this.d + ", requiresDeviceIdle=" + this.e + ", requiresBatteryNotLow=" + this.f + ", requiresStorageNotLow=" + this.g + ", contentTriggerUpdateDelayMillis=" + this.h + ", contentTriggerMaxDelayMillis=" + this.i + ", contentUriTriggers=" + this.j + ", }";
    }

    public aow(aow aowVar) {
        ogo.e(aowVar, "other");
        this.d = aowVar.d;
        this.e = aowVar.e;
        this.c = aowVar.c;
        this.b = aowVar.b;
        this.f = aowVar.f;
        this.g = aowVar.g;
        this.j = aowVar.j;
        this.h = aowVar.h;
        this.i = aowVar.i;
    }

    public aow(apu apuVar, boolean z, boolean z2) {
        ogo.e(apuVar, "requiredNetworkType");
        ode odeVar = ode.a;
        ogo.e(apuVar, "requiredNetworkType");
        this.c = new axv((byte[]) null);
        this.b = apuVar;
        this.d = z;
        this.e = z2;
        this.f = false;
        this.g = false;
        this.h = -1L;
        this.i = -1L;
        this.j = odeVar;
    }
}
