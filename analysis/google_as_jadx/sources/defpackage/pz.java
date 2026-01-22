package defpackage;

import android.graphics.PorterDuff;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: pz  reason: default package */
/* loaded from: classes.dex */
public final class pz {
    public int a;
    public final kr b;
    public final bdx c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public pz() {
        this(6);
    }

    public static int c(int i, PorterDuff.Mode mode) {
        return ((i + 31) * 31) + mode.hashCode();
    }

    public static final void d(Object obj, Object obj2) {
        ogo.e(obj, "key");
        ogo.e(obj2, "oldValue");
    }

    public static final void e(Object obj, Object obj2) {
        ogo.e(obj, "key");
        ogo.e(obj2, "value");
    }

    public final Object a(Object obj) {
        synchronized (this.b) {
            Object obj2 = ((LinkedHashMap) this.c.a).get(obj);
            if (obj2 != null) {
                this.g++;
                return obj2;
            }
            this.h++;
            return null;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object put;
        Object key;
        Object value;
        ogo.e(obj2, "value");
        synchronized (this.b) {
            this.e++;
            int i = this.a;
            e(obj, obj2);
            this.a = i + 1;
            bdx bdxVar = this.c;
            ogo.e(obj2, "value");
            put = ((LinkedHashMap) bdxVar.a).put(obj, obj2);
            if (put != null) {
                int i2 = this.a;
                e(obj, put);
                this.a = i2 - 1;
            }
        }
        if (put != null) {
            d(obj, put);
        }
        int i3 = this.d;
        while (true) {
            synchronized (this.b) {
                if (this.a < 0 || (this.c.D() && this.a != 0)) {
                    kr.A("LruCache.sizeOf() is reporting inconsistent results!");
                }
                if (this.a <= i3 || this.c.D()) {
                    break;
                }
                Set entrySet = ((LinkedHashMap) this.c.a).entrySet();
                ogo.d(entrySet, "<get-entries>(...)");
                Map.Entry entry = (Map.Entry) obr.ah(entrySet);
                if (entry != null) {
                    key = entry.getKey();
                    value = entry.getValue();
                    this.c.C(key);
                    int i4 = this.a;
                    e(key, value);
                    this.a = i4 - 1;
                    this.f++;
                }
            }
            d(key, value);
        }
        return put;
    }

    public final String toString() {
        int i;
        String str;
        synchronized (this.b) {
            int i2 = this.g;
            int i3 = this.h + i2;
            if (i3 != 0) {
                i = (i2 * 100) / i3;
            } else {
                i = 0;
            }
            str = "LruCache[maxSize=" + this.d + ",hits=" + this.g + ",misses=" + this.h + ",hitRate=" + i + "%]";
        }
        return str;
    }

    public pz(int i) {
        this.d = i;
        this.c = new bdx(0, (byte[]) null);
        this.b = new kr((char[]) null);
    }
}
