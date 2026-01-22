package g5;

import android.util.Base64;
import android.util.JsonWriter;
import e5.f;
import e5.g;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
/* loaded from: classes.dex */
final class e implements e5.e, g {

    /* renamed from: a  reason: collision with root package name */
    private e f8980a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f8981b = true;

    /* renamed from: c  reason: collision with root package name */
    private final JsonWriter f8982c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, e5.d<?>> f8983d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Class<?>, f<?>> f8984e;

    /* renamed from: f  reason: collision with root package name */
    private final e5.d<Object> f8985f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f8986g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Writer writer, Map<Class<?>, e5.d<?>> map, Map<Class<?>, f<?>> map2, e5.d<Object> dVar, boolean z9) {
        this.f8982c = new JsonWriter(writer);
        this.f8983d = map;
        this.f8984e = map2;
        this.f8985f = dVar;
        this.f8986g = z9;
    }

    private boolean l(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e o(String str, Object obj) {
        q();
        this.f8982c.name(str);
        if (obj == null) {
            this.f8982c.nullValue();
            return this;
        }
        return f(obj, false);
    }

    private e p(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        q();
        this.f8982c.name(str);
        return f(obj, false);
    }

    private void q() {
        if (!this.f8981b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f8980a;
        if (eVar != null) {
            eVar.q();
            this.f8980a.f8981b = false;
            this.f8980a = null;
            this.f8982c.endObject();
        }
    }

    @Override // e5.e
    public e5.e a(e5.c cVar, long j10) {
        return h(cVar.b(), j10);
    }

    @Override // e5.e
    public e5.e b(e5.c cVar, Object obj) {
        return i(cVar.b(), obj);
    }

    public e e(long j10) {
        q();
        this.f8982c.value(j10);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e f(Object obj, boolean z9) {
        int[] iArr;
        int i10 = 0;
        if (z9 && l(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new e5.b(String.format("%s cannot be encoded inline", objArr));
        } else if (obj == null) {
            this.f8982c.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.f8982c.value((Number) obj);
            return this;
        } else if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f8982c.beginArray();
                for (Object obj2 : (Collection) obj) {
                    f(obj2, false);
                }
                this.f8982c.endArray();
                return this;
            } else if (obj instanceof Map) {
                this.f8982c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new e5.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                this.f8982c.endObject();
                return this;
            } else {
                e5.d<?> dVar = this.f8983d.get(obj.getClass());
                if (dVar != null) {
                    return n(dVar, obj, z9);
                }
                f<?> fVar = this.f8984e.get(obj.getClass());
                if (fVar != null) {
                    fVar.a(obj, this);
                    return this;
                } else if (obj instanceof Enum) {
                    c(((Enum) obj).name());
                    return this;
                } else {
                    return n(this.f8985f, obj, z9);
                }
            }
        } else if (obj instanceof byte[]) {
            return k((byte[]) obj);
        } else {
            this.f8982c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i10 < length) {
                    this.f8982c.value(iArr[i10]);
                    i10++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i10 < length2) {
                    e(jArr[i10]);
                    i10++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i10 < length3) {
                    this.f8982c.value(dArr[i10]);
                    i10++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i10 < length4) {
                    this.f8982c.value(zArr[i10]);
                    i10++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    f(number, false);
                }
            } else {
                for (Object obj3 : (Object[]) obj) {
                    f(obj3, false);
                }
            }
            this.f8982c.endArray();
            return this;
        }
    }

    @Override // e5.g
    /* renamed from: g */
    public e c(String str) {
        q();
        this.f8982c.value(str);
        return this;
    }

    public e h(String str, long j10) {
        q();
        this.f8982c.name(str);
        return e(j10);
    }

    public e i(String str, Object obj) {
        return this.f8986g ? p(str, obj) : o(str, obj);
    }

    @Override // e5.g
    /* renamed from: j */
    public e d(boolean z9) {
        q();
        this.f8982c.value(z9);
        return this;
    }

    public e k(byte[] bArr) {
        q();
        if (bArr == null) {
            this.f8982c.nullValue();
        } else {
            this.f8982c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        q();
        this.f8982c.flush();
    }

    e n(e5.d<Object> dVar, Object obj, boolean z9) {
        if (!z9) {
            this.f8982c.beginObject();
        }
        dVar.a(obj, this);
        if (!z9) {
            this.f8982c.endObject();
        }
        return this;
    }
}
