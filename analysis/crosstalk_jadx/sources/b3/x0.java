package b3;

import android.util.Log;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: a  reason: collision with root package name */
    private Object f5696a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5697b = false;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ c f5698c;

    public x0(c cVar, Object obj) {
        this.f5698c = cVar;
        this.f5696a = obj;
    }

    protected abstract void a(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            obj = this.f5696a;
            if (this.f5697b) {
                String obj2 = toString();
                Log.w("GmsClient", "Callback proxy " + obj2 + " being reused. This is not safe.");
            }
        }
        if (obj != null) {
            try {
                a(obj);
            } catch (RuntimeException e10) {
                throw e10;
            }
        }
        synchronized (this) {
            this.f5697b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f5696a = null;
        }
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        d();
        arrayList = this.f5698c.f5554r;
        synchronized (arrayList) {
            arrayList2 = this.f5698c.f5554r;
            arrayList2.remove(this);
        }
    }
}
