package defpackage;

import java.io.PipedInputStream;
import java.io.PipedOutputStream;
/* compiled from: PG */
/* renamed from: cvp  reason: default package */
/* loaded from: classes.dex */
final class cvp {
    public final PipedInputStream a;
    public final PipedOutputStream b;

    public cvp() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cvp) {
            cvp cvpVar = (cvp) obj;
            if (this.a.equals(cvpVar.a) && this.b.equals(cvpVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        PipedOutputStream pipedOutputStream = this.b;
        String obj = this.a.toString();
        String obj2 = pipedOutputStream.toString();
        return "ConnectedPipedStreams{pipedInputStream=" + obj + ", pipedOutputStream=" + obj2 + "}";
    }

    public cvp(PipedInputStream pipedInputStream, PipedOutputStream pipedOutputStream) {
        this.a = pipedInputStream;
        this.b = pipedOutputStream;
    }
}
