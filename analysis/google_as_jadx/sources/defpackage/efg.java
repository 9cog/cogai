package defpackage;

import android.content.Context;
import java.io.File;
/* compiled from: PG */
/* renamed from: efg  reason: default package */
/* loaded from: classes.dex */
public final class efg implements eff {
    public static final lph a = fkx.a;
    public final String b;

    public efg(Context context) {
        File file = new File(context.getCacheDir(), "hprof");
        file.mkdir();
        this.b = String.valueOf(file.getAbsolutePath()).concat("/aiai_heap_dump.hprof");
    }
}
