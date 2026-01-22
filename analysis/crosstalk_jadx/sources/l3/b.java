package l3;

import android.os.Looper;
import android.util.Log;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static ClassLoader f11574a;

    /* renamed from: b  reason: collision with root package name */
    private static Thread f11575b;

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a1, code lost:
        if (r1 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader a() {
        ClassLoader classLoader;
        SecurityException e10;
        a aVar;
        ThreadGroup threadGroup;
        a aVar2;
        synchronized (b.class) {
            if (f11574a == null) {
                a aVar3 = f11575b;
                ClassLoader classLoader2 = null;
                if (aVar3 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        aVar3 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                int activeGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i10 = 0;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= activeGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i11];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i11++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int activeCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[activeCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i10 >= activeCount) {
                                        aVar = null;
                                        break;
                                    }
                                    aVar = threadArr[i10];
                                    if ("GmsDynamite".equals(aVar.getName())) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (aVar == null) {
                                    try {
                                        aVar2 = new a(threadGroup, "GmsDynamite");
                                    } catch (SecurityException e11) {
                                        e10 = e11;
                                    }
                                    try {
                                        aVar2.setContextClassLoader(null);
                                        aVar2.start();
                                        aVar = aVar2;
                                    } catch (SecurityException e12) {
                                        e10 = e12;
                                        aVar = aVar2;
                                        Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e10.getMessage());
                                        aVar3 = aVar;
                                        f11575b = aVar3;
                                    }
                                }
                            } catch (SecurityException e13) {
                                e10 = e13;
                                aVar = null;
                            }
                        }
                        aVar3 = aVar;
                    }
                    f11575b = aVar3;
                }
                synchronized (aVar3) {
                    try {
                        classLoader2 = f11575b.getContextClassLoader();
                    } catch (SecurityException e14) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e14.getMessage());
                    }
                }
                f11574a = classLoader2;
            }
            classLoader = f11574a;
        }
        return classLoader;
    }
}
