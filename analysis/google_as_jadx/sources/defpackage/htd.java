package defpackage;
/* compiled from: PG */
/* renamed from: htd  reason: default package */
/* loaded from: classes.dex */
public final class htd {
    public final htb a;
    public final hsz b;
    public final int c;

    public htd() {
        throw null;
    }

    public static htc a() {
        htc htcVar = new htc();
        htcVar.a = htb.a(100, 100);
        htcVar.b = new hsz(null);
        htcVar.b(15);
        return htcVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof htd) {
            htd htdVar = (htd) obj;
            if (this.a.equals(htdVar.a) && this.b.equals(htdVar.b) && this.c == htdVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        hsz hszVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(hszVar);
        return "Options{margin=" + valueOf + ", calibration=" + valueOf2 + ", maxYawAllowedDegrees=" + this.c + "}";
    }

    public htd(htb htbVar, hsz hszVar, int i) {
        this.a = htbVar;
        this.b = hszVar;
        this.c = i;
    }
}
