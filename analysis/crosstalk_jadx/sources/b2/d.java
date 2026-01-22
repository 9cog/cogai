package b2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private List<b> f5499a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f5500b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5501c;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c  reason: collision with root package name */
        private boolean f5504c = false;

        /* renamed from: a  reason: collision with root package name */
        private List<b> f5502a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private List<String> f5503b = new ArrayList();

        private List<String> f() {
            return this.f5503b;
        }

        private List<b> h() {
            return this.f5502a;
        }

        private boolean j() {
            return this.f5504c;
        }

        public a a(String str) {
            this.f5503b.add(str);
            return this;
        }

        public a b(String str) {
            this.f5502a.add(new b(str, "direct://"));
            return this;
        }

        public a c(String str) {
            this.f5502a.add(new b(str));
            return this;
        }

        public a d(String str, String str2) {
            this.f5502a.add(new b(str2, str));
            return this;
        }

        public d e() {
            return new d(h(), f(), j());
        }

        public a g() {
            return a("<local>");
        }

        public a i() {
            return a("<-loopback>");
        }

        public a k(boolean z9) {
            this.f5504c = z9;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f5505a;

        /* renamed from: b  reason: collision with root package name */
        private String f5506b;

        public b(String str) {
            this("*", str);
        }

        public b(String str, String str2) {
            this.f5505a = str;
            this.f5506b = str2;
        }

        public String a() {
            return this.f5505a;
        }

        public String b() {
            return this.f5506b;
        }
    }

    public d(List<b> list, List<String> list2, boolean z9) {
        this.f5499a = list;
        this.f5500b = list2;
        this.f5501c = z9;
    }

    public List<String> a() {
        return Collections.unmodifiableList(this.f5500b);
    }

    public List<b> b() {
        return Collections.unmodifiableList(this.f5499a);
    }

    public boolean c() {
        return this.f5501c;
    }
}
