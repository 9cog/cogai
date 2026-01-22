package q3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
/* loaded from: classes.dex */
public final class w2 {

    /* renamed from: a  reason: collision with root package name */
    private final Map f13799a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f13800b;

    /* renamed from: c  reason: collision with root package name */
    private final e5.d f13801c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w2(Map map, Map map2, e5.d dVar) {
        this.f13799a = map;
        this.f13800b = map2;
        this.f13801c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new t2(byteArrayOutputStream, this.f13799a, this.f13800b, this.f13801c).h(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
