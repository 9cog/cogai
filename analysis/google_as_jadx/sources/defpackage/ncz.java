package defpackage;

import android.os.Looper;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ncz  reason: default package */
/* loaded from: classes.dex */
public final class ncz implements ncp {
    private final Set a = new HashSet();

    public final void a() {
        if (ogl.t == null) {
            ogl.t = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() == ogl.t) {
            for (ndv ndvVar : this.a) {
                ndvVar.a();
            }
            return;
        }
        throw new IllegalStateException("Must be called on the Main thread.");
    }
}
