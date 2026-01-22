package defpackage;

import android.os.Binder;
import android.provider.DeviceConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hen  reason: default package */
/* loaded from: classes.dex */
public final class hen extends hdx {
    public static final lob a = lob.m("com/google/android/apps/miphone/astrea/common/config/impl/DeviceFlagManager");
    public static final Object b = new Object();
    public static final ndp c = new ndp((byte[]) null);
    public final nzn d = new nzn(lzj.a, (byte[]) null);
    private final String e;
    private final pac f;

    public hen(hej hejVar, Executor executor, pac pacVar) {
        this.e = hejVar.e;
        this.f = pacVar;
        String str = hejVar.e;
        DeviceConfig.OnPropertiesChangedListener onPropertiesChangedListener = new DeviceConfig.OnPropertiesChangedListener() { // from class: hem
            /* JADX WARN: Type inference failed for: r3v1, types: [java.util.concurrent.Executor, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
            public final void onPropertiesChanged(DeviceConfig.Properties properties) {
                final pac pacVar2 = new pac(lgq.j(properties.getKeyset()));
                nzn nznVar = hen.this.d;
                synchronized (nznVar.b) {
                    Iterator it = ((CopyOnWriteArrayList) nznVar.b).iterator();
                    while (it.hasNext()) {
                        final Object next = it.next();
                        nznVar.a.execute(new Runnable() { // from class: hek
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (r3 != 0) {
                                    pacVar2.u(next);
                                    return;
                                }
                                pacVar2.u(((WeakReference) next).get());
                            }
                        });
                    }
                }
                synchronized (nznVar.c) {
                    Iterator it2 = ((CopyOnWriteArrayList) nznVar.c).iterator();
                    while (it2.hasNext()) {
                        final WeakReference weakReference = (WeakReference) it2.next();
                        if (weakReference.get() != null) {
                            nznVar.a.execute(new Runnable() { // from class: hek
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (r3 != 0) {
                                        pacVar2.u(weakReference);
                                        return;
                                    }
                                    pacVar2.u(((WeakReference) weakReference).get());
                                }
                            });
                        }
                    }
                    int size = ((CopyOnWriteArrayList) nznVar.c).size();
                    while (true) {
                        size--;
                        if (size >= 0) {
                            if (((WeakReference) ((CopyOnWriteArrayList) nznVar.c).get(size)).get() == null) {
                                ((CopyOnWriteArrayList) nznVar.c).remove(size);
                            }
                        }
                    }
                }
            }
        };
        if (!pacVar.t()) {
            return;
        }
        DeviceConfig.addOnPropertiesChangedListener(str, executor, onPropertiesChangedListener);
    }

    @Override // defpackage.hdx
    public final String o(String str) {
        String property;
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            pac pacVar = this.f;
            String str2 = this.e;
            if (!pacVar.t()) {
                property = null;
            } else {
                property = DeviceConfig.getProperty(str2, str);
            }
            return property;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
