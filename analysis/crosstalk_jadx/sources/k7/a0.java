package k7;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
/* loaded from: classes.dex */
final class a0 extends f7.r {

    /* renamed from: d  reason: collision with root package name */
    public static final a0 f11217d = new a0();

    private a0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // f7.r
    public Object g(byte b10, ByteBuffer buffer) {
        kotlin.jvm.internal.k.e(buffer, "buffer");
        if (b10 == Byte.MIN_VALUE) {
            Object f10 = f(buffer);
            List<? extends Object> list = f10 instanceof List ? (List) f10 : null;
            if (list != null) {
                return d0.f11225b.a(list);
            }
            return null;
        }
        return super.g(b10, buffer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // f7.r
    public void p(ByteArrayOutputStream stream, Object obj) {
        kotlin.jvm.internal.k.e(stream, "stream");
        if (!(obj instanceof d0)) {
            super.p(stream, obj);
            return;
        }
        stream.write(RecognitionOptions.ITF);
        p(stream, ((d0) obj).a());
    }
}
