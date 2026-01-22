package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gcz  reason: default package */
/* loaded from: classes.dex */
public final class gcz implements gcr {
    private static final lph d = flm.a;
    public final Context a;
    public long b;
    public boolean c;
    private final BroadcastReceiver e;
    private final hdy f;
    private final Optional g;

    public gcz(Context context, hdy hdyVar, Optional optional) {
        gcy gcyVar = new gcy(this);
        this.e = gcyVar;
        this.b = 0L;
        this.c = false;
        this.a = context;
        this.f = hdyVar;
        this.g = optional;
        this.b = e(context);
        this.c = f(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_DATA_CLEARED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart("com.google.android.googlequicksearchbox", 0);
        context.registerReceiver(gcyVar, intentFilter);
    }

    public static long e(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.googlequicksearchbox", 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException unused) {
            return -1L;
        }
    }

    public static boolean f(Context context) {
        if (context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW").setData(gbt.a(gcs.OVERVIEW_VISUAL_SEARCH_CHIP, Optional.empty())).addFlags(270565376), 131072) != null) {
            return true;
        }
        return false;
    }

    private static boolean g(long j, long j2) {
        if (j >= j2) {
            return true;
        }
        return false;
    }

    @Override // defpackage.gcr
    public final fpt a(gcs gcsVar) {
        Drawable drawable = this.a.getDrawable(R.drawable.product_logo_lens_2023q2_color_24);
        String d2 = d(gcsVar);
        Uri a = gbt.a(gcsVar, Optional.empty());
        int i = gda.a;
        Intent className = new Intent("android.intent.action.VIEW").setFlags(268435456).setData(a).setClassName("com.google.android.as", "com.google.android.apps.miphone.aiai.matchmaker.LensIntentReceiver");
        oto otoVar = new oto(null, null, null, null);
        otoVar.j(className);
        otoVar.i(drawable);
        return new fpm(d2, lgq.m(otoVar.h()), false);
    }

    @Override // defpackage.gcr
    public final gcu b() {
        gcu gcuVar = ((fte) this.f.f()).d;
        if (this.c && g(this.b, gcuVar.f)) {
            return gcuVar;
        }
        return gcu.a;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, hdy] */
    @Override // defpackage.gcr
    public final gcw c() {
        if (this.g.isEmpty()) {
            return gcw.a;
        }
        gcw gcwVar = ((gem) this.g.get().f()).f;
        if (this.c && g(this.b, gcwVar.b)) {
            return gcwVar;
        }
        return gcw.a;
    }

    @Override // defpackage.gcr
    public final String d(gcs gcsVar) {
        ((lpe) d.l().j("com/google/android/apps/miphone/aiai/screencontent/lens/impl/LensFeatureHelperImpl", "getLensChipDisplayText", 120, "LensFeatureHelperImpl.java")).v("#getLensChipDisplayText [intentType: %s]", gcsVar);
        if (!gcsVar.equals(gcs.OVERVIEW_TRANSLATE) && !gcsVar.equals(gcs.SCREENSHOT_TRANSLATE)) {
            return this.a.getString(R.string.lens_visual_search_action_label);
        }
        return this.a.getString(R.string.lens_translate_action_label);
    }
}
