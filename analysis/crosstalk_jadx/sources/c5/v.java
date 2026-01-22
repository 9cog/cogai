package c5;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class v<T> implements j5.b<Set<T>> {

    /* renamed from: b  reason: collision with root package name */
    private volatile Set<T> f5906b = null;

    /* renamed from: a  reason: collision with root package name */
    private volatile Set<j5.b<T>> f5905a = Collections.newSetFromMap(new ConcurrentHashMap());

    v(Collection<j5.b<T>> collection) {
        this.f5905a.addAll(collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v<?> b(Collection<j5.b<?>> collection) {
        return new v<>((Set) collection);
    }

    private synchronized void d() {
        for (j5.b<T> bVar : this.f5905a) {
            this.f5906b.add(bVar.get());
        }
        this.f5905a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(j5.b<T> bVar) {
        Set set;
        if (this.f5906b == null) {
            set = this.f5905a;
        } else {
            set = this.f5906b;
            bVar = (j5.b<T>) bVar.get();
        }
        set.add(bVar);
    }

    @Override // j5.b
    /* renamed from: c */
    public Set<T> get() {
        if (this.f5906b == null) {
            synchronized (this) {
                if (this.f5906b == null) {
                    this.f5906b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.f5906b);
    }
}
