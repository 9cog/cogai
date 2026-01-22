package k7;

import java.util.List;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: b  reason: collision with root package name */
    public static final a f11225b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f11226a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final d0 a(List<? extends Object> list) {
            kotlin.jvm.internal.k.e(list, "list");
            return new d0((String) list.get(0));
        }
    }

    public d0() {
        this(null, 1, null);
    }

    public d0(String str) {
        this.f11226a = str;
    }

    public /* synthetic */ d0(String str, int i10, kotlin.jvm.internal.g gVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public final List<Object> a() {
        List<Object> b10;
        b10 = p7.m.b(this.f11226a);
        return b10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && kotlin.jvm.internal.k.a(this.f11226a, ((d0) obj).f11226a);
    }

    public int hashCode() {
        String str = this.f11226a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "SharedPreferencesPigeonOptions(fileKey=" + this.f11226a + ')';
    }
}
