package c5;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b0 extends c5.a {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Class<?>> f5846a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Class<?>> f5847b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<Class<?>> f5848c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<Class<?>> f5849d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<Class<?>> f5850e;

    /* renamed from: f  reason: collision with root package name */
    private final Set<Class<?>> f5851f;

    /* renamed from: g  reason: collision with root package name */
    private final d f5852g;

    /* loaded from: classes.dex */
    private static class a implements i5.c {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Class<?>> f5853a;

        /* renamed from: b  reason: collision with root package name */
        private final i5.c f5854b;

        public a(Set<Class<?>> set, i5.c cVar) {
            this.f5853a = set;
            this.f5854b = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (o oVar : cVar.c()) {
            if (oVar.d()) {
                boolean f10 = oVar.f();
                Class<?> b10 = oVar.b();
                if (f10) {
                    hashSet4.add(b10);
                } else {
                    hashSet.add(b10);
                }
            } else if (oVar.c()) {
                hashSet3.add(oVar.b());
            } else {
                boolean f11 = oVar.f();
                Class<?> b11 = oVar.b();
                if (f11) {
                    hashSet5.add(b11);
                } else {
                    hashSet2.add(b11);
                }
            }
        }
        if (!cVar.f().isEmpty()) {
            hashSet.add(i5.c.class);
        }
        this.f5846a = Collections.unmodifiableSet(hashSet);
        this.f5847b = Collections.unmodifiableSet(hashSet2);
        this.f5848c = Collections.unmodifiableSet(hashSet3);
        this.f5849d = Collections.unmodifiableSet(hashSet4);
        this.f5850e = Collections.unmodifiableSet(hashSet5);
        this.f5851f = cVar.f();
        this.f5852g = dVar;
    }

    @Override // c5.a, c5.d
    public <T> T a(Class<T> cls) {
        if (this.f5846a.contains(cls)) {
            T t9 = (T) this.f5852g.a(cls);
            return !cls.equals(i5.c.class) ? t9 : (T) new a(this.f5851f, (i5.c) t9);
        }
        throw new q(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // c5.d
    public <T> j5.b<T> b(Class<T> cls) {
        if (this.f5847b.contains(cls)) {
            return this.f5852g.b(cls);
        }
        throw new q(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // c5.d
    public <T> j5.b<Set<T>> c(Class<T> cls) {
        if (this.f5850e.contains(cls)) {
            return this.f5852g.c(cls);
        }
        throw new q(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // c5.a, c5.d
    public <T> Set<T> d(Class<T> cls) {
        if (this.f5849d.contains(cls)) {
            return this.f5852g.d(cls);
        }
        throw new q(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }
}
