package n2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k2.l;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final a f11852e = new C0183a().b();

    /* renamed from: a  reason: collision with root package name */
    private final f f11853a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f11854b;

    /* renamed from: c  reason: collision with root package name */
    private final b f11855c;

    /* renamed from: d  reason: collision with root package name */
    private final String f11856d;

    /* renamed from: n2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0183a {

        /* renamed from: a  reason: collision with root package name */
        private f f11857a = null;

        /* renamed from: b  reason: collision with root package name */
        private List<d> f11858b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private b f11859c = null;

        /* renamed from: d  reason: collision with root package name */
        private String f11860d = "";

        C0183a() {
        }

        public C0183a a(d dVar) {
            this.f11858b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f11857a, Collections.unmodifiableList(this.f11858b), this.f11859c, this.f11860d);
        }

        public C0183a c(String str) {
            this.f11860d = str;
            return this;
        }

        public C0183a d(b bVar) {
            this.f11859c = bVar;
            return this;
        }

        public C0183a e(f fVar) {
            this.f11857a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f11853a = fVar;
        this.f11854b = list;
        this.f11855c = bVar;
        this.f11856d = str;
    }

    public static C0183a e() {
        return new C0183a();
    }

    @h5.d(tag = 4)
    public String a() {
        return this.f11856d;
    }

    @h5.d(tag = 3)
    public b b() {
        return this.f11855c;
    }

    @h5.d(tag = 2)
    public List<d> c() {
        return this.f11854b;
    }

    @h5.d(tag = 1)
    public f d() {
        return this.f11853a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
