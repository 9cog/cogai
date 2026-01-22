package h5;

import h5.h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e5.d<?>> f9602a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, e5.f<?>> f9603b;

    /* renamed from: c  reason: collision with root package name */
    private final e5.d<Object> f9604c;

    /* loaded from: classes.dex */
    public static final class a implements f5.b<a> {

        /* renamed from: d  reason: collision with root package name */
        private static final e5.d<Object> f9605d = new e5.d() { // from class: h5.g
            @Override // e5.d
            public final void a(Object obj, Object obj2) {
                h.a.e(obj, (e5.e) obj2);
            }
        };

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, e5.d<?>> f9606a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<Class<?>, e5.f<?>> f9607b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private e5.d<Object> f9608c = f9605d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, e5.e eVar) {
            throw new e5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f9606a), new HashMap(this.f9607b), this.f9608c);
        }

        public a d(f5.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // f5.b
        /* renamed from: f */
        public <U> a a(Class<U> cls, e5.d<? super U> dVar) {
            this.f9606a.put(cls, dVar);
            this.f9607b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, e5.d<?>> map, Map<Class<?>, e5.f<?>> map2, e5.d<Object> dVar) {
        this.f9602a = map;
        this.f9603b = map2;
        this.f9604c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f9602a, this.f9603b, this.f9604c).p(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
