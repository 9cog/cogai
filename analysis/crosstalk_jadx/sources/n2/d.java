package n2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: c  reason: collision with root package name */
    private static final d f11869c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final String f11870a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f11871b;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f11872a = "";

        /* renamed from: b  reason: collision with root package name */
        private List<c> f11873b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f11872a, Collections.unmodifiableList(this.f11873b));
        }

        public a b(List<c> list) {
            this.f11873b = list;
            return this;
        }

        public a c(String str) {
            this.f11872a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f11870a = str;
        this.f11871b = list;
    }

    public static a c() {
        return new a();
    }

    @h5.d(tag = 2)
    public List<c> a() {
        return this.f11871b;
    }

    @h5.d(tag = 1)
    public String b() {
        return this.f11870a;
    }
}
