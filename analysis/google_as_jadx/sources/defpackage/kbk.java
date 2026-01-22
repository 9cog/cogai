package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: kbk  reason: default package */
/* loaded from: classes.dex */
public final class kbk {
    public static final kbk a;
    public static final AtomicBoolean b;
    public kbs d;
    public String e;
    public lgq f;
    public long g;
    public String h;
    public long i;
    public pac l;
    public final hnd k = new hnd();
    public final String j = "com.google.android.libraries.surveys.internal.view.SurveyActivity";
    public final kbl c = kbl.a;

    static {
        Arrays.asList("com.google.android.surveys.testapp", "com.google.android.maps", "com.google.android.apps.tv.launcherx", "com.google.android.tvrecommendations");
        a = new kbk();
        b = new AtomicBoolean(false);
    }

    private kbk() {
        hfc.e = new pac(this, null);
        this.g = 0L;
        this.i = hnd.K().toEpochMilli();
    }

    public static void a() {
        AtomicBoolean atomicBoolean = b;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                Log.e("SurveyController", "Notified that survey was destroyed when it wasn't marked as running.");
            }
            atomicBoolean.set(false);
        }
    }

    public static void b() {
        AtomicBoolean atomicBoolean = b;
        synchronized (atomicBoolean) {
            atomicBoolean.set(true);
        }
    }

    public final void c(mtw mtwVar, kcs kcsVar, Context context) {
        TextUtils.isEmpty(this.e);
        kgj kgjVar = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        lzt e = lzt.e();
        mns createBuilder = mtz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mtz mtzVar = (mtz) createBuilder.b;
        mtwVar.getClass();
        mtzVar.c = mtwVar;
        mtzVar.b = 4;
        e.c((mtz) createBuilder.m(), kcsVar.b(), kcsVar.a(), context);
    }

    public final void d(kbc kbcVar, kbs kbsVar) {
        pac pacVar = this.l;
        if (pacVar != null) {
            kbsVar.b();
            ((lpe) ((lpe) eqe.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3", "onPresentSurveyFailed", 165, "SurveyManagerImpl.java")).v("onPresentSurveyFailed errorType = %s", kbcVar);
            eqe.a(((eps) pacVar.a).b, 5);
        }
    }

    public final kcj e(mpe mpeVar, String str) {
        kcj v = kbi.a.c.v((Context) mpeVar.d, (String) mpeVar.b, "", str);
        v.f = (eqc) mpeVar.a;
        return v;
    }
}
