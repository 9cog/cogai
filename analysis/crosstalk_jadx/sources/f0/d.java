package f0;

import androidx.camera.core.impl.b2;
import androidx.camera.core.o;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final e0.e f8600a;

    public d(b2 b2Var) {
        this.f8600a = (e0.e) b2Var.b(e0.e.class);
    }

    public byte[] a(o oVar) {
        e0.e eVar = this.f8600a;
        if (eVar == null) {
            ByteBuffer b10 = oVar.e()[0].b();
            byte[] bArr = new byte[b10.capacity()];
            b10.rewind();
            b10.get(bArr);
            return bArr;
        }
        return eVar.d(oVar);
    }
}
