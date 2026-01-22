package s7;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.k;
import p7.f;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c<T extends Enum<T>> extends p7.b<T> implements a<T>, Serializable {

    /* renamed from: f  reason: collision with root package name */
    private final T[] f15402f;

    public c(T[] entries) {
        k.e(entries, "entries");
        this.f15402f = entries;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p7.a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m((Enum) obj);
        }
        return false;
    }

    @Override // p7.a
    public int g() {
        return this.f15402f.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p7.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return s((Enum) obj);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p7.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return u((Enum) obj);
        }
        return -1;
    }

    public boolean m(T element) {
        k.e(element, "element");
        return ((Enum) f.n(this.f15402f, element.ordinal())) == element;
    }

    @Override // p7.b, java.util.List
    /* renamed from: o */
    public T get(int i10) {
        p7.b.f12634e.a(i10, this.f15402f.length);
        return this.f15402f[i10];
    }

    public int s(T element) {
        k.e(element, "element");
        int ordinal = element.ordinal();
        if (((Enum) f.n(this.f15402f, ordinal)) == element) {
            return ordinal;
        }
        return -1;
    }

    public int u(T element) {
        k.e(element, "element");
        return indexOf(element);
    }
}
