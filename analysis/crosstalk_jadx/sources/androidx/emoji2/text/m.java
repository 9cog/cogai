package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final j1.b f4114a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f4115b;

    /* renamed from: c  reason: collision with root package name */
    private final a f4116c = new a(RecognitionOptions.UPC_E);

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f4117d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f4118a;

        /* renamed from: b  reason: collision with root package name */
        private g f4119b;

        private a() {
            this(1);
        }

        a(int i10) {
            this.f4118a = new SparseArray<>(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(int i10) {
            SparseArray<a> sparseArray = this.f4118a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final g b() {
            return this.f4119b;
        }

        void c(g gVar, int i10, int i11) {
            a a10 = a(gVar.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f4118a.put(gVar.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(gVar, i10 + 1, i11);
            } else {
                a10.f4119b = gVar;
            }
        }
    }

    private m(Typeface typeface, j1.b bVar) {
        this.f4117d = typeface;
        this.f4114a = bVar;
        this.f4115b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(j1.b bVar) {
        int k10 = bVar.k();
        for (int i10 = 0; i10 < k10; i10++) {
            g gVar = new g(this, i10);
            Character.toChars(gVar.f(), this.f4115b, i10 * 2);
            h(gVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.o.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            androidx.core.os.o.b();
        }
    }

    public char[] c() {
        return this.f4115b;
    }

    public j1.b d() {
        return this.f4114a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f4114a.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a f() {
        return this.f4116c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface g() {
        return this.f4117d;
    }

    void h(g gVar) {
        w0.h.l(gVar, "emoji metadata cannot be null");
        w0.h.b(gVar.c() > 0, "invalid metadata codepoint length");
        this.f4116c.c(gVar, 0, gVar.c() - 1);
    }
}
