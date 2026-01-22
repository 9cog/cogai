package defpackage;

import java.io.PipedInputStream;
import java.io.PipedOutputStream;
/* compiled from: PG */
/* renamed from: eas  reason: default package */
/* loaded from: classes.dex */
public final class eas {
    public final PipedInputStream a;
    public final PipedOutputStream b;

    public eas() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eas) {
            eas easVar = (eas) obj;
            if (this.a.equals(easVar.a) && this.b.equals(easVar.b)) {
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

    public eas(PipedInputStream pipedInputStream, PipedOutputStream pipedOutputStream) {
        this.a = pipedInputStream;
        this.b = pipedOutputStream;
    }
}
