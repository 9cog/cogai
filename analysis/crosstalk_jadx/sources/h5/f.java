package h5;

import com.google.android.libraries.barhopper.RecognitionOptions;
import h5.d;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
/* loaded from: classes.dex */
final class f implements e5.e {

    /* renamed from: f  reason: collision with root package name */
    private static final Charset f9592f = Charset.forName("UTF-8");

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f9593g = e5.c.a("key").b(h5.a.b().c(1).a()).a();

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f9594h = e5.c.a("value").b(h5.a.b().c(2).a()).a();

    /* renamed from: i  reason: collision with root package name */
    private static final e5.d<Map.Entry<Object, Object>> f9595i = new e5.d() { // from class: h5.e
        @Override // e5.d
        public final void a(Object obj, Object obj2) {
            f.s((Map.Entry) obj, (e5.e) obj2);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f9596a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, e5.d<?>> f9597b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, e5.f<?>> f9598c;

    /* renamed from: d  reason: collision with root package name */
    private final e5.d<Object> f9599d;

    /* renamed from: e  reason: collision with root package name */
    private final i f9600e = new i(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9601a;

        static {
            int[] iArr = new int[d.a.values().length];
            f9601a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9601a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9601a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(OutputStream outputStream, Map<Class<?>, e5.d<?>> map, Map<Class<?>, e5.f<?>> map2, e5.d<Object> dVar) {
        this.f9596a = outputStream;
        this.f9597b = map;
        this.f9598c = map2;
        this.f9599d = dVar;
    }

    private static ByteBuffer l(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long m(e5.d<T> dVar, T t9) {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f9596a;
            this.f9596a = bVar;
            dVar.a(t9, this);
            this.f9596a = outputStream;
            long a10 = bVar.a();
            bVar.close();
            return a10;
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private <T> f n(e5.d<T> dVar, e5.c cVar, T t9, boolean z9) {
        long m10 = m(dVar, t9);
        if (z9 && m10 == 0) {
            return this;
        }
        t((r(cVar) << 3) | 2);
        u(m10);
        dVar.a(t9, this);
        return this;
    }

    private <T> f o(e5.f<T> fVar, e5.c cVar, T t9, boolean z9) {
        this.f9600e.b(cVar, z9);
        fVar.a(t9, this.f9600e);
        return this;
    }

    private static d q(e5.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    private static int r(e5.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(Map.Entry entry, e5.e eVar) {
        eVar.b(f9593g, entry.getKey());
        eVar.b(f9594h, entry.getValue());
    }

    private void t(int i10) {
        while (true) {
            int i11 = ((i10 & (-128)) > 0L ? 1 : ((i10 & (-128)) == 0L ? 0 : -1));
            OutputStream outputStream = this.f9596a;
            if (i11 == 0) {
                outputStream.write(i10 & 127);
                return;
            } else {
                outputStream.write((i10 & 127) | RecognitionOptions.ITF);
                i10 >>>= 7;
            }
        }
    }

    private void u(long j10) {
        while (true) {
            int i10 = (((-128) & j10) > 0L ? 1 : (((-128) & j10) == 0L ? 0 : -1));
            OutputStream outputStream = this.f9596a;
            if (i10 == 0) {
                outputStream.write(((int) j10) & 127);
                return;
            } else {
                outputStream.write((((int) j10) & 127) | RecognitionOptions.ITF);
                j10 >>>= 7;
            }
        }
    }

    @Override // e5.e
    public e5.e b(e5.c cVar, Object obj) {
        return f(cVar, obj, true);
    }

    e5.e d(e5.c cVar, double d10, boolean z9) {
        if (z9 && d10 == 0.0d) {
            return this;
        }
        t((r(cVar) << 3) | 1);
        this.f9596a.write(l(8).putDouble(d10).array());
        return this;
    }

    e5.e e(e5.c cVar, float f10, boolean z9) {
        if (z9 && f10 == 0.0f) {
            return this;
        }
        t((r(cVar) << 3) | 5);
        this.f9596a.write(l(4).putFloat(f10).array());
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e5.e f(e5.c cVar, Object obj, boolean z9) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z9 && charSequence.length() == 0) {
                return this;
            }
            t((r(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f9592f);
            t(bytes.length);
            this.f9596a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                f(cVar, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                n(f9595i, cVar, entry, false);
            }
            return this;
        } else if (obj instanceof Double) {
            return d(cVar, ((Double) obj).doubleValue(), z9);
        } else {
            if (obj instanceof Float) {
                return e(cVar, ((Float) obj).floatValue(), z9);
            }
            if (obj instanceof Number) {
                return j(cVar, ((Number) obj).longValue(), z9);
            }
            if (obj instanceof Boolean) {
                return k(cVar, ((Boolean) obj).booleanValue(), z9);
            }
            if (!(obj instanceof byte[])) {
                e5.d<?> dVar = this.f9597b.get(obj.getClass());
                if (dVar != null) {
                    return n(dVar, cVar, obj, z9);
                }
                e5.f<?> fVar = this.f9598c.get(obj.getClass());
                return fVar != null ? o(fVar, cVar, obj, z9) : obj instanceof c ? g(cVar, ((c) obj).d()) : obj instanceof Enum ? g(cVar, ((Enum) obj).ordinal()) : n(this.f9599d, cVar, obj, z9);
            }
            byte[] bArr = (byte[]) obj;
            if (z9 && bArr.length == 0) {
                return this;
            }
            t((r(cVar) << 3) | 2);
            t(bArr.length);
            this.f9596a.write(bArr);
            return this;
        }
    }

    public f g(e5.c cVar, int i10) {
        return h(cVar, i10, true);
    }

    f h(e5.c cVar, int i10, boolean z9) {
        if (z9 && i10 == 0) {
            return this;
        }
        d q10 = q(cVar);
        int i11 = a.f9601a[q10.intEncoding().ordinal()];
        if (i11 == 1) {
            t(q10.tag() << 3);
            t(i10);
        } else if (i11 == 2) {
            t(q10.tag() << 3);
            t((i10 << 1) ^ (i10 >> 31));
        } else if (i11 == 3) {
            t((q10.tag() << 3) | 5);
            this.f9596a.write(l(4).putInt(i10).array());
        }
        return this;
    }

    @Override // e5.e
    /* renamed from: i */
    public f a(e5.c cVar, long j10) {
        return j(cVar, j10, true);
    }

    f j(e5.c cVar, long j10, boolean z9) {
        if (z9 && j10 == 0) {
            return this;
        }
        d q10 = q(cVar);
        int i10 = a.f9601a[q10.intEncoding().ordinal()];
        if (i10 == 1) {
            t(q10.tag() << 3);
            u(j10);
        } else if (i10 == 2) {
            t(q10.tag() << 3);
            u((j10 >> 63) ^ (j10 << 1));
        } else if (i10 == 3) {
            t((q10.tag() << 3) | 1);
            this.f9596a.write(l(8).putLong(j10).array());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f k(e5.c cVar, boolean z9, boolean z10) {
        return h(cVar, z9 ? 1 : 0, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f p(Object obj) {
        if (obj == null) {
            return this;
        }
        e5.d<?> dVar = this.f9597b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new e5.b("No encoder for " + obj.getClass());
    }
}
