package x5;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ReferenceQueue f16332a = new ReferenceQueue();

    /* renamed from: b  reason: collision with root package name */
    private final Set f16333b = Collections.synchronizedSet(new HashSet());

    /* renamed from: x5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0226a {
        void a();
    }

    private a() {
    }

    public static a a() {
        a aVar = new a();
        aVar.b(aVar, new Runnable() { // from class: x5.q
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = aVar.f16332a;
        final Set set = aVar.f16333b;
        Thread thread = new Thread(new Runnable() { // from class: x5.p
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                Set set2 = set;
                while (!set2.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    public InterfaceC0226a b(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.f16332a, this.f16333b, runnable, null);
        this.f16333b.add(sVar);
        return sVar;
    }
}
