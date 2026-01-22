package l0;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes.dex */
public class e<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashMap<K, V> f11500a;

    /* renamed from: b  reason: collision with root package name */
    private int f11501b;

    /* renamed from: c  reason: collision with root package name */
    private int f11502c;

    /* renamed from: d  reason: collision with root package name */
    private int f11503d;

    /* renamed from: e  reason: collision with root package name */
    private int f11504e;

    /* renamed from: f  reason: collision with root package name */
    private int f11505f;

    /* renamed from: g  reason: collision with root package name */
    private int f11506g;

    /* renamed from: h  reason: collision with root package name */
    private int f11507h;

    public e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f11502c = i10;
        this.f11500a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int e(K k10, V v9) {
        int f10 = f(k10, v9);
        if (f10 >= 0) {
            return f10;
        }
        throw new IllegalStateException("Negative size: " + k10 + "=" + v9);
    }

    protected V a(K k10) {
        return null;
    }

    protected void b(boolean z9, K k10, V v9, V v10) {
    }

    public final V c(K k10) {
        V put;
        if (k10 != null) {
            synchronized (this) {
                V v9 = this.f11500a.get(k10);
                if (v9 != null) {
                    this.f11506g++;
                    return v9;
                }
                this.f11507h++;
                V a10 = a(k10);
                if (a10 == null) {
                    return null;
                }
                synchronized (this) {
                    this.f11504e++;
                    put = this.f11500a.put(k10, a10);
                    if (put != null) {
                        this.f11500a.put(k10, put);
                    } else {
                        this.f11501b += e(k10, a10);
                    }
                }
                if (put != null) {
                    b(false, k10, a10, put);
                    return put;
                }
                g(this.f11502c);
                return a10;
            }
        }
        throw new NullPointerException("key == null");
    }

    public final V d(K k10, V v9) {
        V put;
        if (k10 == null || v9 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f11503d++;
            this.f11501b += e(k10, v9);
            put = this.f11500a.put(k10, v9);
            if (put != null) {
                this.f11501b -= e(k10, put);
            }
        }
        if (put != null) {
            b(false, k10, put, v9);
        }
        g(this.f11502c);
        return put;
    }

    protected int f(K k10, V v9) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(int i10) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f11501b >= 0 && (!this.f11500a.isEmpty() || this.f11501b == 0)) {
                    if (this.f11501b <= i10 || this.f11500a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f11500a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f11500a.remove(key);
                    this.f11501b -= e(key, value);
                    this.f11505f++;
                } else {
                    break;
                }
            }
            b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i10;
        int i11;
        i10 = this.f11506g;
        i11 = this.f11507h + i10;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f11502c), Integer.valueOf(this.f11506g), Integer.valueOf(this.f11507h), Integer.valueOf(i11 != 0 ? (i10 * 100) / i11 : 0));
    }
}
