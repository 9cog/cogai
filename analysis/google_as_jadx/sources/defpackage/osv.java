package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: osv  reason: default package */
/* loaded from: classes.dex */
public final class osv {
    private final boolean a;
    private String[] b;
    private String[] c;
    private boolean d;

    public osv(osw oswVar) {
        this.a = oswVar.c;
        this.b = oswVar.e;
        this.c = oswVar.f;
        this.d = oswVar.d;
    }

    public final osw a() {
        return new osw(this.a, this.d, this.b, this.c);
    }

    public final void b(String... strArr) {
        ogo.e(strArr, "cipherSuites");
        if (this.a) {
            if (strArr.length != 0) {
                this.b = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        throw new IllegalArgumentException("no cipher suites for cleartext connections");
    }

    public final void c() {
        if (this.a) {
            this.d = true;
            return;
        }
        throw new IllegalArgumentException("no TLS extensions for cleartext connections");
    }

    public final void d(String... strArr) {
        ogo.e(strArr, "tlsVersions");
        if (this.a) {
            if (strArr.length != 0) {
                this.c = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        throw new IllegalArgumentException("no TLS versions for cleartext connections");
    }

    public final void e(osu... osuVarArr) {
        ogo.e(osuVarArr, "cipherSuites");
        if (this.a) {
            ArrayList arrayList = new ArrayList(osuVarArr.length);
            for (osu osuVar : osuVarArr) {
                arrayList.add(osuVar.s);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            b((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no cipher suites for cleartext connections");
    }

    public final void f(otw... otwVarArr) {
        if (this.a) {
            ArrayList arrayList = new ArrayList(otwVarArr.length);
            for (otw otwVar : otwVarArr) {
                arrayList.add(otwVar.f);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no TLS versions for cleartext connections");
    }

    public osv(boolean z) {
        this.a = z;
    }
}
