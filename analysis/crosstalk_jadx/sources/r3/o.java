package r3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final Map f14605a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f14606b;

    /* renamed from: c  reason: collision with root package name */
    private final e5.d f14607c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Map map, Map map2, e5.d dVar) {
        this.f14605a = map;
        this.f14606b = map2;
        this.f14607c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new l(byteArrayOutputStream, this.f14605a, this.f14606b, this.f14607c).h(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
