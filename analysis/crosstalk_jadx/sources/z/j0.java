package z;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.utils.j;
import androidx.camera.core.o;
import java.nio.ByteBuffer;
import java.util.Objects;
/* loaded from: classes.dex */
public final class j0 implements androidx.camera.core.o {

    /* renamed from: e  reason: collision with root package name */
    private final Object f16572e;

    /* renamed from: f  reason: collision with root package name */
    private final int f16573f;

    /* renamed from: g  reason: collision with root package name */
    private final int f16574g;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f16575h;

    /* renamed from: i  reason: collision with root package name */
    o.a[] f16576i;

    /* renamed from: j  reason: collision with root package name */
    private final x.k0 f16577j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements o.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16578a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f16579b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f16580c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f16578a = i10;
            this.f16579b = i11;
            this.f16580c = byteBuffer;
        }

        @Override // androidx.camera.core.o.a
        public int a() {
            return this.f16578a;
        }

        @Override // androidx.camera.core.o.a
        public ByteBuffer b() {
            return this.f16580c;
        }

        @Override // androidx.camera.core.o.a
        public int c() {
            return this.f16579b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements x.k0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f16581a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f16582b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Matrix f16583c;

        b(long j10, int i10, Matrix matrix) {
            this.f16581a = j10;
            this.f16582b = i10;
            this.f16583c = matrix;
        }

        @Override // x.k0
        public o2 a() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // x.k0
        public void b(j.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // x.k0
        public long c() {
            return this.f16581a;
        }

        @Override // x.k0
        public int d() {
            return this.f16582b;
        }
    }

    public j0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(g0.b.b(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public j0(h0.c0<Bitmap> c0Var) {
        this(c0Var.c(), c0Var.b(), c0Var.f(), c0Var.g(), c0Var.a().c());
    }

    public j0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f16572e = new Object();
        this.f16573f = i11;
        this.f16574g = i12;
        this.f16575h = rect;
        this.f16577j = b(j10, i13, matrix);
        byteBuffer.rewind();
        this.f16576i = new o.a[]{c(byteBuffer, i11 * i10, i10)};
    }

    private void a() {
        synchronized (this.f16572e) {
            w0.h.n(this.f16576i != null, "The image is closed.");
        }
    }

    private static x.k0 b(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static o.a c(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.o
    public Image E() {
        synchronized (this.f16572e) {
            a();
        }
        return null;
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f16572e) {
            a();
            this.f16576i = null;
        }
    }

    @Override // androidx.camera.core.o
    public o.a[] e() {
        o.a[] aVarArr;
        synchronized (this.f16572e) {
            a();
            o.a[] aVarArr2 = this.f16576i;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        synchronized (this.f16572e) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.o
    public int getHeight() {
        int i10;
        synchronized (this.f16572e) {
            a();
            i10 = this.f16574g;
        }
        return i10;
    }

    @Override // androidx.camera.core.o
    public int getWidth() {
        int i10;
        synchronized (this.f16572e) {
            a();
            i10 = this.f16573f;
        }
        return i10;
    }

    @Override // androidx.camera.core.o
    public void w(Rect rect) {
        synchronized (this.f16572e) {
            a();
            if (rect != null) {
                this.f16575h.set(rect);
            }
        }
    }

    @Override // androidx.camera.core.o
    public x.k0 x() {
        x.k0 k0Var;
        synchronized (this.f16572e) {
            a();
            k0Var = this.f16577j;
        }
        return k0Var;
    }
}
