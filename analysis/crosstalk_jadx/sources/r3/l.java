package r3;

import com.google.android.libraries.barhopper.RecognitionOptions;
import e5.c;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
/* loaded from: classes.dex */
final class l implements e5.e {

    /* renamed from: f  reason: collision with root package name */
    private static final Charset f14498f = Charset.forName("UTF-8");

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f14499g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f14500h;

    /* renamed from: i  reason: collision with root package name */
    private static final e5.d f14501i;

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f14502a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f14503b;

    /* renamed from: c  reason: collision with root package name */
    private final Map f14504c;

    /* renamed from: d  reason: collision with root package name */
    private final e5.d f14505d;

    /* renamed from: e  reason: collision with root package name */
    private final p f14506e = new p(this);

    static {
        c.b a10 = e5.c.a("key");
        f fVar = new f();
        fVar.a(1);
        f14499g = a10.b(fVar.b()).a();
        c.b a11 = e5.c.a("value");
        f fVar2 = new f();
        fVar2.a(2);
        f14500h = a11.b(fVar2.b()).a();
        f14501i = new e5.d() { // from class: r3.k
            @Override // e5.d
            public final void a(Object obj, Object obj2) {
                l.i((Map.Entry) obj, (e5.e) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(OutputStream outputStream, Map map, Map map2, e5.d dVar) {
        this.f14502a = outputStream;
        this.f14503b = map;
        this.f14504c = map2;
        this.f14505d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void i(Map.Entry entry, e5.e eVar) {
        eVar.b(f14499g, entry.getKey());
        eVar.b(f14500h, entry.getValue());
    }

    private static int j(e5.c cVar) {
        j jVar = (j) cVar.c(j.class);
        if (jVar != null) {
            return jVar.zza();
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    private final long k(e5.d dVar, Object obj) {
        g gVar = new g();
        try {
            OutputStream outputStream = this.f14502a;
            this.f14502a = gVar;
            dVar.a(obj, this);
            this.f14502a = outputStream;
            long a10 = gVar.a();
            gVar.close();
            return a10;
        } catch (Throwable th) {
            try {
                gVar.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    private static j l(e5.c cVar) {
        j jVar = (j) cVar.c(j.class);
        if (jVar != null) {
            return jVar;
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    private final l m(e5.d dVar, e5.c cVar, Object obj, boolean z9) {
        long k10 = k(dVar, obj);
        if (z9 && k10 == 0) {
            return this;
        }
        p((j(cVar) << 3) | 2);
        q(k10);
        dVar.a(obj, this);
        return this;
    }

    private final l n(e5.f fVar, e5.c cVar, Object obj, boolean z9) {
        this.f14506e.a(cVar, z9);
        fVar.a(obj, this.f14506e);
        return this;
    }

    private static ByteBuffer o(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void p(int i10) {
        while (true) {
            int i11 = ((i10 & (-128)) > 0L ? 1 : ((i10 & (-128)) == 0L ? 0 : -1));
            OutputStream outputStream = this.f14502a;
            if (i11 == 0) {
                outputStream.write(i10 & 127);
                return;
            } else {
                outputStream.write((i10 & 127) | RecognitionOptions.ITF);
                i10 >>>= 7;
            }
        }
    }

    private final void q(long j10) {
        while (true) {
            int i10 = (((-128) & j10) > 0L ? 1 : (((-128) & j10) == 0L ? 0 : -1));
            OutputStream outputStream = this.f14502a;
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
    public final /* synthetic */ e5.e a(e5.c cVar, long j10) {
        g(cVar, j10, true);
        return this;
    }

    @Override // e5.e
    public final e5.e b(e5.c cVar, Object obj) {
        e(cVar, obj, true);
        return this;
    }

    final e5.e c(e5.c cVar, double d10, boolean z9) {
        if (z9 && d10 == 0.0d) {
            return this;
        }
        p((j(cVar) << 3) | 1);
        this.f14502a.write(o(8).putDouble(d10).array());
        return this;
    }

    final e5.e d(e5.c cVar, float f10, boolean z9) {
        if (z9 && f10 == 0.0f) {
            return this;
        }
        p((j(cVar) << 3) | 5);
        this.f14502a.write(o(4).putFloat(f10).array());
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final e5.e e(e5.c cVar, Object obj, boolean z9) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z9 && charSequence.length() == 0) {
                return this;
            }
            p((j(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f14498f);
            p(bytes.length);
            this.f14502a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                e(cVar, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m(f14501i, cVar, entry, false);
            }
            return this;
        } else if (obj instanceof Double) {
            c(cVar, ((Double) obj).doubleValue(), z9);
            return this;
        } else if (obj instanceof Float) {
            d(cVar, ((Float) obj).floatValue(), z9);
            return this;
        } else if (obj instanceof Number) {
            g(cVar, ((Number) obj).longValue(), z9);
            return this;
        } else if (obj instanceof Boolean) {
            f(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z9);
            return this;
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z9 && bArr.length == 0) {
                return this;
            }
            p((j(cVar) << 3) | 2);
            p(bArr.length);
            this.f14502a.write(bArr);
            return this;
        } else {
            e5.d dVar = (e5.d) this.f14503b.get(obj.getClass());
            if (dVar != null) {
                m(dVar, cVar, obj, z9);
                return this;
            }
            e5.f fVar = (e5.f) this.f14504c.get(obj.getClass());
            if (fVar != null) {
                n(fVar, cVar, obj, z9);
                return this;
            } else if (obj instanceof h) {
                f(cVar, ((h) obj).zza(), true);
                return this;
            } else if (obj instanceof Enum) {
                f(cVar, ((Enum) obj).ordinal(), true);
                return this;
            } else {
                m(this.f14505d, cVar, obj, z9);
                return this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final l f(e5.c cVar, int i10, boolean z9) {
        if (z9 && i10 == 0) {
            return this;
        }
        j l10 = l(cVar);
        i iVar = i.DEFAULT;
        int ordinal = l10.zzb().ordinal();
        if (ordinal == 0) {
            p(l10.zza() << 3);
            p(i10);
        } else if (ordinal == 1) {
            p(l10.zza() << 3);
            p((i10 + i10) ^ (i10 >> 31));
        } else if (ordinal == 2) {
            p((l10.zza() << 3) | 5);
            this.f14502a.write(o(4).putInt(i10).array());
        }
        return this;
    }

    final l g(e5.c cVar, long j10, boolean z9) {
        if (z9 && j10 == 0) {
            return this;
        }
        j l10 = l(cVar);
        i iVar = i.DEFAULT;
        int ordinal = l10.zzb().ordinal();
        if (ordinal == 0) {
            p(l10.zza() << 3);
            q(j10);
        } else if (ordinal == 1) {
            p(l10.zza() << 3);
            q((j10 >> 63) ^ (j10 + j10));
        } else if (ordinal == 2) {
            p((l10.zza() << 3) | 1);
            this.f14502a.write(o(8).putLong(j10).array());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final l h(Object obj) {
        if (obj == null) {
            return this;
        }
        e5.d dVar = (e5.d) this.f14503b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new e5.b("No encoder for ".concat(String.valueOf(obj.getClass())));
    }
}
