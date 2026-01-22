package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
/* compiled from: PG */
/* renamed from: atu  reason: default package */
/* loaded from: classes.dex */
final class atu {
    public final ComponentName a;

    static {
        apt.a("SystemJobInfoConverter");
    }

    public atu(Context context) {
        this.a = new ComponentName(context.getApplicationContext(), SystemJobService.class);
    }
}
