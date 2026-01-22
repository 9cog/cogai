package f7;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public interface c {

    /* loaded from: classes.dex */
    public interface a {
        void a(ByteBuffer byteBuffer, b bVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(ByteBuffer byteBuffer);
    }

    /* renamed from: f7.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0125c {
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private boolean f8849a = true;

        public boolean a() {
            return this.f8849a;
        }
    }

    InterfaceC0125c a(d dVar);

    InterfaceC0125c b();

    void d(String str, ByteBuffer byteBuffer, b bVar);

    void e(String str, ByteBuffer byteBuffer);

    void h(String str, a aVar, InterfaceC0125c interfaceC0125c);

    void i(String str, a aVar);
}
