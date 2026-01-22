package q3;

import com.google.android.libraries.barhopper.RecognitionOptions;
import e5.c;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
/* loaded from: classes.dex */
final class t2 implements e5.e {

    /* renamed from: f  reason: collision with root package name */
    private static final Charset f13630f = Charset.forName("UTF-8");

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f13631g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f13632h;

    /* renamed from: i  reason: collision with root package name */
    private static final e5.d f13633i;

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f13634a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f13635b;

    /* renamed from: c  reason: collision with root package name */
    private final Map f13636c;

    /* renamed from: d  reason: collision with root package name */
    private final e5.d f13637d;

    /* renamed from: e  reason: collision with root package name */
    private final x2 f13638e = new x2(this);

    static {
        c.b a10 = e5.c.a("key");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13631g = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("value");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13632h = a11.b(n2Var2.b()).a();
        f13633i = new e5.d() { // from class: q3.s2
            @Override // e5.d
            public final void a(Object obj, Object obj2) {
                t2.i((Map.Entry) obj, (e5.e) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t2(OutputStream outputStream, Map map, Map map2, e5.d dVar) {
        this.f13634a = outputStream;
        this.f13635b = map;
        this.f13636c = map2;
        this.f13637d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void i(Map.Entry entry, e5.e eVar) {
        eVar.b(f13631g, entry.getKey());
        eVar.b(f13632h, entry.getValue());
    }

    private static int j(e5.c cVar) {
        r2 r2Var = (r2) cVar.c(r2.class);
        if (r2Var != null) {
            return r2Var.zza();
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    private final long k(e5.d dVar, Object obj) {
        o2 o2Var = new o2();
        try {
            OutputStream outputStream = this.f13634a;
            this.f13634a = o2Var;
            dVar.a(obj, this);
            this.f13634a = outputStream;
            long a10 = o2Var.a();
            o2Var.close();
            return a10;
        } catch (Throwable th) {
            try {
                o2Var.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    private static r2 l(e5.c cVar) {
        r2 r2Var = (r2) cVar.c(r2.class);
        if (r2Var != null) {
            return r2Var;
        }
        throw new e5.b("Field has no @Protobuf config");
    }

    private final t2 m(e5.d dVar, e5.c cVar, Object obj, boolean z9) {
        long k10 = k(dVar, obj);
        if (z9 && k10 == 0) {
            return this;
        }
        p((j(cVar) << 3) | 2);
        q(k10);
        dVar.a(obj, this);
        return this;
    }

    private final t2 n(e5.f fVar, e5.c cVar, Object obj, boolean z9) {
        this.f13638e.a(cVar, z9);
        fVar.a(obj, this.f13638e);
        return this;
    }

    private static ByteBuffer o(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void p(int i10) {
        while (true) {
            int i11 = ((i10 & (-128)) > 0L ? 1 : ((i10 & (-128)) == 0L ? 0 : -1));
            OutputStream outputStream = this.f13634a;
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
            OutputStream outputStream = this.f13634a;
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
        this.f13634a.write(o(8).putDouble(d10).array());
        return this;
    }

    final e5.e d(e5.c cVar, float f10, boolean z9) {
        if (z9 && f10 == 0.0f) {
            return this;
        }
        p((j(cVar) << 3) | 5);
        this.f13634a.write(o(4).putFloat(f10).array());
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
            byte[] bytes = charSequence.toString().getBytes(f13630f);
            p(bytes.length);
            this.f13634a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                e(cVar, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m(f13633i, cVar, entry, false);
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
            this.f13634a.write(bArr);
            return this;
        } else {
            e5.d dVar = (e5.d) this.f13635b.get(obj.getClass());
            if (dVar != null) {
                m(dVar, cVar, obj, z9);
                return this;
            }
            e5.f fVar = (e5.f) this.f13636c.get(obj.getClass());
            if (fVar != null) {
                n(fVar, cVar, obj, z9);
                return this;
            } else if (obj instanceof p2) {
                f(cVar, ((p2) obj).zza(), true);
                return this;
            } else if (obj instanceof Enum) {
                f(cVar, ((Enum) obj).ordinal(), true);
                return this;
            } else {
                m(this.f13637d, cVar, obj, z9);
                return this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t2 f(e5.c cVar, int i10, boolean z9) {
        if (z9 && i10 == 0) {
            return this;
        }
        r2 l10 = l(cVar);
        q2 q2Var = q2.DEFAULT;
        int ordinal = l10.zzb().ordinal();
        if (ordinal == 0) {
            p(l10.zza() << 3);
            p(i10);
        } else if (ordinal == 1) {
            p(l10.zza() << 3);
            p((i10 + i10) ^ (i10 >> 31));
        } else if (ordinal == 2) {
            p((l10.zza() << 3) | 5);
            this.f13634a.write(o(4).putInt(i10).array());
        }
        return this;
    }

    final t2 g(e5.c cVar, long j10, boolean z9) {
        if (z9 && j10 == 0) {
            return this;
        }
        r2 l10 = l(cVar);
        q2 q2Var = q2.DEFAULT;
        int ordinal = l10.zzb().ordinal();
        if (ordinal == 0) {
            p(l10.zza() << 3);
            q(j10);
        } else if (ordinal == 1) {
            p(l10.zza() << 3);
            q((j10 >> 63) ^ (j10 + j10));
        } else if (ordinal == 2) {
            p((l10.zza() << 3) | 1);
            this.f13634a.write(o(8).putLong(j10).array());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t2 h(Object obj) {
        if (obj == null) {
            return this;
        }
        e5.d dVar = (e5.d) this.f13635b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new e5.b("No encoder for ".concat(String.valueOf(obj.getClass())));
    }
}
