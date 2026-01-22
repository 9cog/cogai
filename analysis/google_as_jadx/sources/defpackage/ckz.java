package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ckz  reason: default package */
/* loaded from: classes.dex */
public final class ckz {
    public static final lph a = flc.a;

    public static man a(Context context) {
        return b(context, Optional.empty());
    }

    public static man b(Context context, Optional optional) {
        mbc mbcVar = new mbc();
        ckw ckwVar = new ckw(mbcVar, optional);
        Intent intent = new Intent();
        intent.setClassName(context, CaptionsDownloadService.class.getName());
        if (!context.bindService(intent, ckwVar, 1)) {
            return mgb.H(new RuntimeException(String.format(Locale.US, "Failed to bind '%s'", CaptionsDownloadService.class.getName())));
        }
        return mbcVar;
    }

    public static void c(Context context, cky ckyVar) {
        context.unbindService(ckyVar.a);
    }
}
