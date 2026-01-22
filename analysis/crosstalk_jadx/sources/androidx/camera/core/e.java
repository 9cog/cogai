package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.o;
import java.util.HashSet;
import java.util.Set;
import x.k0;
/* loaded from: classes.dex */
public abstract class e implements o {

    /* renamed from: f  reason: collision with root package name */
    protected final o f2206f;

    /* renamed from: e  reason: collision with root package name */
    private final Object f2205e = new Object();

    /* renamed from: g  reason: collision with root package name */
    private final Set<a> f2207g = new HashSet();

    /* loaded from: classes.dex */
    public interface a {
        void a(o oVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e(o oVar) {
        this.f2206f = oVar;
    }

    @Override // androidx.camera.core.o
    public Image E() {
        return this.f2206f.E();
    }

    public void a(a aVar) {
        synchronized (this.f2205e) {
            this.f2207g.add(aVar);
        }
    }

    protected void b() {
        HashSet<a> hashSet;
        synchronized (this.f2205e) {
            hashSet = new HashSet(this.f2207g);
        }
        for (a aVar : hashSet) {
            aVar.a(this);
        }
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        this.f2206f.close();
        b();
    }

    @Override // androidx.camera.core.o
    public o.a[] e() {
        return this.f2206f.e();
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        return this.f2206f.getFormat();
    }

    @Override // androidx.camera.core.o
    public int getHeight() {
        return this.f2206f.getHeight();
    }

    @Override // androidx.camera.core.o
    public int getWidth() {
        return this.f2206f.getWidth();
    }

    @Override // androidx.camera.core.o
    public void w(Rect rect) {
        this.f2206f.w(rect);
    }

    @Override // androidx.camera.core.o
    public k0 x() {
        return this.f2206f.x();
    }
}
