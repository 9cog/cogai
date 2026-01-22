package defpackage;

import org.tensorflow.lite.TensorFlowLite;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;
/* compiled from: PG */
/* renamed from: pat  reason: default package */
/* loaded from: classes.dex */
public final class pat implements AutoCloseable, pan {
    public boolean a;
    public NnApiDelegateImpl b;
    public final obr c;

    public pat() {
        obr obrVar = new obr();
        TensorFlowLite.a();
        this.c = obrVar;
    }

    @Override // defpackage.pan
    public final long a() {
        String str;
        NnApiDelegateImpl nnApiDelegateImpl = this.b;
        if (nnApiDelegateImpl == null) {
            if (true != this.a) {
                str = "Should not access delegate before interpreter has been constructed.";
            } else {
                str = "Should not access delegate after delegate has been closed.";
            }
            throw new IllegalStateException(str);
        }
        return nnApiDelegateImpl.a;
    }

    @Override // java.lang.AutoCloseable, defpackage.pan, java.io.Closeable
    public final void close() {
        NnApiDelegateImpl nnApiDelegateImpl = this.b;
        if (nnApiDelegateImpl != null) {
            nnApiDelegateImpl.close();
            this.b = null;
        }
    }
}
