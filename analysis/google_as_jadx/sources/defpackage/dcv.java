package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* compiled from: PG */
/* renamed from: dcv  reason: default package */
/* loaded from: classes.dex */
public final class dcv implements dct {
    public static final lph a = flc.a;
    private final Context b;
    private volatile boolean c = false;

    public dcv(Context context) {
        this.b = context;
    }

    private final void e(String str) {
        hgz.an(this.c, "Broadcast receiver is not registered, did you call init()?");
        adg.a(this.b).f(new Intent(str));
    }

    @Override // defpackage.dct
    public final synchronized void a() {
        if (this.c) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/toasts/impl/PersistentProcessIntentBasedToastManager", "init", 42, "PersistentProcessIntentBasedToastManager.java")).s("init(): toast intent receiver already registered");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_SERVICE_REMINDER_TOAST");
        intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_STREAM_OPTED_OUT_TOAST");
        intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_FOREGROUND_DOWNLOAD_FAILED_TOAST");
        adg.a(this.b).c(new dcu(), intentFilter);
        this.c = true;
    }

    @Override // defpackage.dct
    public final void b() {
        e("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_FOREGROUND_DOWNLOAD_FAILED_TOAST");
    }

    @Override // defpackage.dct
    public final void c() {
        e("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_STREAM_OPTED_OUT_TOAST");
    }

    @Override // defpackage.dct
    public final void d() {
        e("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_SERVICE_REMINDER_TOAST");
    }
}
