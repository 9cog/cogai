package z5;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.t;
import java.io.Closeable;
import java.util.List;
import w3.l;
import z2.g;
/* loaded from: classes.dex */
public interface a extends Closeable, k, g {
    @Override // java.lang.AutoCloseable, z5.a
    @t(g.a.ON_DESTROY)
    void close();

    l<List<b6.a>> o(e6.a aVar);
}
