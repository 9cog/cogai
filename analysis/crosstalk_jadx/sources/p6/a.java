package p6;

import android.media.Image;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f12615a;

    /* renamed from: b  reason: collision with root package name */
    private final ByteBuffer f12616b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0192a {

        /* renamed from: a  reason: collision with root package name */
        private final int f12617a;

        /* renamed from: b  reason: collision with root package name */
        private final int f12618b;

        /* renamed from: c  reason: collision with root package name */
        private final b f12619c;

        /* renamed from: d  reason: collision with root package name */
        private final b f12620d;

        /* renamed from: e  reason: collision with root package name */
        private final b f12621e;

        public C0192a(Image image) {
            k.e(image, "image");
            int width = image.getWidth();
            this.f12617a = width;
            int height = image.getHeight();
            this.f12618b = height;
            boolean z9 = false;
            Image.Plane plane = image.getPlanes()[0];
            k.d(plane, "get(...)");
            b bVar = new b(width, height, plane);
            this.f12619c = bVar;
            Image.Plane plane2 = image.getPlanes()[1];
            k.d(plane2, "get(...)");
            b bVar2 = new b(width / 2, height / 2, plane2);
            this.f12620d = bVar2;
            Image.Plane plane3 = image.getPlanes()[2];
            k.d(plane3, "get(...)");
            b bVar3 = new b(width / 2, height / 2, plane3);
            this.f12621e = bVar3;
            if (!(bVar.c() == 1)) {
                throw new IllegalArgumentException(("Pixel stride for Y plane must be 1 but got " + bVar.c() + " instead.").toString());
            }
            if (bVar2.c() == bVar3.c() && bVar2.d() == bVar3.d()) {
                if (!((bVar2.c() == 1 || bVar2.c() == 2) ? true : true)) {
                    throw new IllegalArgumentException("Supported pixel strides for U and V planes are 1 and 2".toString());
                }
                return;
            }
            throw new IllegalArgumentException(("U and V planes must have the same pixel and row strides but got pixel=" + bVar2.c() + " row=" + bVar2.d() + " for U and pixel=" + bVar3.c() + " and row=" + bVar3.d() + " for V").toString());
        }

        public final b a() {
            return this.f12620d;
        }

        public final b b() {
            return this.f12621e;
        }

        public final b c() {
            return this.f12619c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f12622a;

        /* renamed from: b  reason: collision with root package name */
        private final int f12623b;

        /* renamed from: c  reason: collision with root package name */
        private final ByteBuffer f12624c;

        /* renamed from: d  reason: collision with root package name */
        private final int f12625d;

        /* renamed from: e  reason: collision with root package name */
        private final int f12626e;

        public b(int i10, int i11, Image.Plane plane) {
            k.e(plane, "plane");
            this.f12622a = i10;
            this.f12623b = i11;
            ByteBuffer buffer = plane.getBuffer();
            k.d(buffer, "getBuffer(...)");
            this.f12624c = buffer;
            this.f12625d = plane.getRowStride();
            this.f12626e = plane.getPixelStride();
        }

        public final ByteBuffer a() {
            return this.f12624c;
        }

        public final int b() {
            return this.f12623b;
        }

        public final int c() {
            return this.f12626e;
        }

        public final int d() {
            return this.f12625d;
        }

        public final int e() {
            return this.f12622a;
        }
    }

    public a(Image image, ByteBuffer byteBuffer) {
        k.e(image, "image");
        C0192a c0192a = new C0192a(image);
        this.f12615a = c0192a.a().c() == 1 ? 35 : 17;
        int width = ((image.getWidth() * image.getHeight()) * 3) / 2;
        if (byteBuffer == null || byteBuffer.capacity() < width || byteBuffer.isReadOnly() || !byteBuffer.isDirect()) {
            byteBuffer = ByteBuffer.allocateDirect(width);
            k.b(byteBuffer);
        }
        this.f12616b = byteBuffer;
        byteBuffer.rewind();
        d(c0192a);
    }

    private final ByteBuffer a(ByteBuffer byteBuffer, int i10, int i11) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(i10);
        duplicate.limit(i10 + i11);
        ByteBuffer slice = duplicate.slice();
        k.d(slice, "slice(...)");
        return slice;
    }

    private final void d(C0192a c0192a) {
        ByteBuffer byteBuffer;
        int e10 = c0192a.c().e() * c0192a.c().b();
        int e11 = c0192a.a().e() * c0192a.a().b();
        if (c0192a.c().d() > c0192a.c().e()) {
            e(c0192a.c(), this.f12616b, 0);
        } else {
            this.f12616b.position(0);
            this.f12616b.put(c0192a.c().a());
        }
        if (this.f12615a == 35) {
            if (c0192a.a().d() > c0192a.a().e()) {
                e(c0192a.a(), this.f12616b, e10);
                e(c0192a.b(), this.f12616b, e10 + e11);
            } else {
                this.f12616b.position(e10);
                this.f12616b.put(c0192a.a().a());
                this.f12616b.position(e10 + e11);
                this.f12616b.put(c0192a.b().a());
            }
        } else if (c0192a.a().d() > c0192a.a().e() * 2) {
            f(c0192a, this.f12616b, e10);
        } else {
            this.f12616b.position(e10);
            ByteBuffer a10 = c0192a.b().a();
            int b10 = (c0192a.b().b() * c0192a.b().d()) - 1;
            if (a10.capacity() > b10) {
                a10 = a(c0192a.b().a(), 0, b10);
            }
            this.f12616b.put(a10);
            byte b11 = c0192a.a().a().get(c0192a.a().a().capacity() - 1);
            this.f12616b.put(byteBuffer.capacity() - 1, b11);
        }
        this.f12616b.rewind();
    }

    private final void e(b bVar, ByteBuffer byteBuffer, int i10) {
        if (!(bVar.c() == 1)) {
            throw new IllegalArgumentException("use removePaddingCompact with pixelStride == 1".toString());
        }
        ByteBuffer a10 = bVar.a();
        int d10 = bVar.d();
        byteBuffer.position(i10);
        int b10 = bVar.b();
        for (int i11 = 0; i11 < b10; i11++) {
            byteBuffer.put(a(a10, i11 * d10, bVar.e()));
        }
    }

    private final void f(C0192a c0192a, ByteBuffer byteBuffer, int i10) {
        if (!(c0192a.a().c() == 2)) {
            throw new IllegalArgumentException("use removePaddingNotCompact pixelStride == 2".toString());
        }
        int e10 = c0192a.a().e();
        int b10 = c0192a.a().b();
        int d10 = c0192a.a().d();
        byteBuffer.position(i10);
        int i11 = b10 - 1;
        for (int i12 = 0; i12 < i11; i12++) {
            byteBuffer.put(a(c0192a.b().a(), i12 * d10, e10 * 2));
        }
        byteBuffer.put(a(c0192a.a().a(), (i11 * d10) - 1, e10 * 2));
    }

    public final ByteBuffer b() {
        return this.f12616b;
    }

    public final int c() {
        return this.f12615a;
    }
}
