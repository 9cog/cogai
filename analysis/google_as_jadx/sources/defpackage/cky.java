package defpackage;

import android.content.ServiceConnection;
/* compiled from: PG */
/* renamed from: cky  reason: default package */
/* loaded from: classes.dex */
public final class cky {
    public final ServiceConnection a;
    public final ckn b;

    public cky() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cky) {
            cky ckyVar = (cky) obj;
            if (this.a.equals(ckyVar.a) && this.b.equals(ckyVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        ckn cknVar = this.b;
        String obj = this.a.toString();
        String obj2 = cknVar.toString();
        return "CaptionsDownloadServiceBinding{serviceConnection=" + obj + ", downloadService=" + obj2 + "}";
    }

    public cky(ServiceConnection serviceConnection, ckn cknVar) {
        this.a = serviceConnection;
        if (cknVar == null) {
            throw new NullPointerException("Null downloadService");
        }
        this.b = cknVar;
    }
}
