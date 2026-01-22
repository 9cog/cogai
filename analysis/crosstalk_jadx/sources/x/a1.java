package x;

import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public interface a1 extends Closeable {

    /* loaded from: classes.dex */
    public static abstract class a {
        public static a c(int i10, a1 a1Var) {
            return new f(i10, a1Var);
        }

        public abstract int a();

        public abstract a1 b();
    }

    Surface H(Executor executor, w0.a<a> aVar);

    Size M();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getFormat();

    void j(float[] fArr, float[] fArr2);
}
