package defpackage;

import android.util.LruCache;
/* compiled from: PG */
/* renamed from: hcc  reason: default package */
/* loaded from: classes.dex */
public final class hcc {
    public static final lph a = fmi.a;
    public final LruCache b = new LruCache(40);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str) {
        map mapVar = (map) this.b.remove(str);
        if (mapVar != null) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/visualcortex/connector/ViewTreeEventProcessor", "clearCache", 65, "ViewTreeEventProcessor.java")).s("ViewTreeEventProcessor cancel future");
            mapVar.cancel(false);
        }
    }
}
