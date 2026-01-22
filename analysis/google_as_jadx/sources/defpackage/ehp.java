package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: ehp  reason: default package */
/* loaded from: classes.dex */
public final class ehp {
    public static final lph a = fmc.a;
    public final ehf b;
    public final egr c;
    private final Context d;

    public ehp(Context context, ehf ehfVar, egr egrVar) {
        this.d = context;
        this.b = ehfVar;
        this.c = egrVar;
    }

    public final long a() {
        try {
            return this.d.getPackageManager().getPackageInfo(this.d.getPackageName(), 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ActiveUsersLoggerAtomUploader", "getAiAiVersionCode", 'q', "ActiveUsersLoggerAtomUploader.java")).s("Cannot get AiAi app package name.");
            return -1L;
        }
    }
}
