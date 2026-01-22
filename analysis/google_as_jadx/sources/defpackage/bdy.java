package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.AudioRecord;
import android.os.RemoteException;
import android.os.SystemClock;
import android.service.autofill.augmented.FillWindow;
import android.util.Log;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
/* compiled from: PG */
/* renamed from: bdy  reason: default package */
/* loaded from: classes.dex */
public final class bdy {
    public final Object a;

    public bdy(AudioRecord audioRecord) {
        ogo.e(audioRecord, "audioRecord");
        this.a = audioRecord;
    }

    public static void h(man manVar, lph lphVar, Executor executor) {
        mgb.Q(manVar, new dyo(lphVar, manVar), executor);
    }

    public final void A() {
        ((Optional) this.a).ifPresent(new jqp(5));
    }

    public final void B(int i) {
        ((Optional) this.a).ifPresent(new jqu(i, 1));
    }

    public final /* synthetic */ jno C() {
        mnz m = ((mns) this.a).m();
        ogo.d(m, "build(...)");
        return (jno) m;
    }

    public final void D(String str) {
        ogo.e(str, "value");
        mns mnsVar = (mns) this.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        jno jnoVar = (jno) mnsVar.b;
        mog mogVar = jno.a;
        str.getClass();
        jnoVar.c |= 1;
        jnoVar.d = str;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [btw, java.lang.Object] */
    public final void a(int i) {
        try {
            this.a.e(i);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) AttentionCheckService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService$AttentionCheckCallback", "onFailure", (char) 155, "AttentionCheckService.java")).s("Failed to send failure result back.");
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [btw, java.lang.Object] */
    public final void b(int i, long j) {
        try {
            this.a.f(i, j);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) AttentionCheckService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService$AttentionCheckCallback", "onSuccess", (char) 147, "AttentionCheckService.java")).s("Failed to send success result back.");
        }
    }

    public final void c() {
        ((FillWindow) this.a).destroy();
    }

    public final long d() {
        bdy bdyVar = (bdy) this.a;
        if (!((ebv) bdyVar.a).equals(ebv.B0)) {
            if (!((ebv) bdyVar.a).equals(ebv.C0)) {
                if (!((ebv) bdyVar.a).equals(ebv.D0)) {
                    return 62914560L;
                }
                return 262144000L;
            }
            return 262144000L;
        }
        return 262144000L;
    }

    public final int e() {
        return ((Context) this.a).getResources().getDisplayMetrics().heightPixels;
    }

    public final int f() {
        return ((Context) this.a).getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void g(man manVar, lph lphVar) {
        h(manVar, lphVar, this.a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [obt, java.lang.Object] */
    public final /* bridge */ /* synthetic */ dgn i(dgk dgkVar) {
        dgkVar.getClass();
        cpc cpcVar = (cpc) this.a.a();
        cpcVar.getClass();
        return new dhf(dgkVar, cpcVar);
    }

    public final ocn j(SettingsFragment settingsFragment, Activity activity) {
        final ListPreference listPreference = (ListPreference) settingsFragment.a(activity.getResources().getString(R.string.captions_settings_enable_for_calls_key));
        if (listPreference != null) {
            listPreference.m = new aec() { // from class: dal
                /* JADX WARN: Type inference failed for: r1v2, types: [cnt, java.lang.Object] */
                @Override // defpackage.aec
                public final boolean a(Preference preference, Object obj) {
                    listPreference.o((String) obj);
                    bdy.this.a.w(preference.q, dor.u(preference));
                    return true;
                }
            };
        }
        return ocn.a;
    }

    public final Object k(Object obj) {
        ljl b;
        Object c;
        do {
            Object obj2 = this.a;
            if (obj == null) {
                b = null;
            } else {
                lkp lkpVar = (lkp) obj2;
                int a = lkpVar.a(obj);
                b = lkpVar.c(a).b(obj, a);
            }
            if (b != null && (c = b.c()) != null) {
                return c;
            }
        } while (((ljb) ((lkp) this.a).putIfAbsent(obj, ljb.a)) != null);
        return obj;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    public final void l(llu lluVar) {
        hgz.af(!lluVar.h(), "range must not be empty, but was %s", lluVar);
        this.a.add(lluVar);
    }

    public final man m(Callable callable, Executor executor) {
        return ((ngw) this.a).a(kwy.e(callable), executor);
    }

    public final man n(lzb lzbVar, Executor executor) {
        return ((ngw) this.a).b(kwy.b(lzbVar), executor);
    }

    public final man o(Callable callable, Executor executor) {
        Callable e = kwy.e(callable);
        hgz.at(executor);
        return ((lzt) this.a).a(new lzp(e), executor);
    }

    public final man p(lzb lzbVar, Executor executor) {
        return ((lzt) this.a).a(kwy.b(lzbVar), executor);
    }

    public final void q(String str) {
        if (Log.isLoggable("SetupLibrary", 4)) {
            Log.i("SetupLibrary", ((String) this.a).concat(str));
        }
    }

    public final void r(String str) {
        Log.e("SetupLibrary", ((String) this.a).concat(str));
    }

    public final void s(String str, Throwable th) {
        Log.e("SetupLibrary", ((String) this.a).concat(str), th);
    }

    public final void t(String str) {
        Log.w("SetupLibrary", ((String) this.a).concat(str));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    public final synchronized void u(long j) {
        this.a.remove(Long.valueOf(j));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [kaz, java.lang.Object] */
    public final kcj v(Context context, String str, String str2, String str3) {
        return new kcj(context, str, str2, str3, this.a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.SharedPreferences, java.lang.Object] */
    public final lgy w() {
        hgz.ab(true, "SharedPreferencesView#getAll() not available on key migration");
        return lgy.h(this.a.getAll());
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.SharedPreferences, java.lang.Object] */
    public final long x(String str) {
        return this.a.getLong(str, 0L);
    }

    public final man y(final IOException iOException, jzd jzdVar) {
        if (!(iOException.getCause() instanceof mor)) {
            return mgb.H(iOException);
        }
        return lxz.h(jzdVar.a(mgb.I(this.a)), IOException.class, new lzc() { // from class: kav
            @Override // defpackage.lzc
            public final man a(Object obj) {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, lzj.a);
    }

    public final void z() {
        ((Optional) this.a).ifPresent(new jqp(6));
    }

    public bdy(Object obj) {
        this.a = obj;
    }

    public bdy(Object obj, byte[] bArr) {
        this.a = obj;
    }

    public bdy() {
        this.a = new FillWindow();
    }

    public bdy(obt obtVar, byte[] bArr) {
        obtVar.getClass();
        this.a = obtVar;
    }

    public bdy(byte[] bArr, char[] cArr) {
        this.a = new jkj();
    }

    public bdy(obt obtVar) {
        obtVar.getClass();
        this.a = obtVar;
    }

    public bdy(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.a = new HashMap();
    }

    public bdy(Class cls) {
        this(cls.getSimpleName());
    }

    public bdy(byte[] bArr) {
        this.a = new AtomicLong(SystemClock.elapsedRealtime());
    }

    public bdy(String str) {
        this.a = a.am(str, "[", "] ");
    }

    public bdy(char[] cArr, byte[] bArr) {
        this.a = new lzt();
    }

    public bdy(Matcher matcher) {
        hgz.at(matcher);
        this.a = matcher;
    }

    public bdy(char[] cArr) {
        this.a = new ArrayList();
    }

    public bdy(ljc ljcVar) {
        lkp lkpVar;
        ljcVar.e(kyw.a);
        int i = lkp.k;
        if (ljcVar.c() == ljr.STRONG && ljcVar.d() == ljr.STRONG) {
            lkpVar = new lkp(ljcVar, lju.b);
        } else if (ljcVar.c() == ljr.WEAK && ljcVar.d() == ljr.STRONG) {
            lkpVar = new lkp(ljcVar, lju.d);
        } else if (ljcVar.d() == ljr.WEAK) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        } else {
            throw new AssertionError();
        }
        this.a = lkpVar;
    }
}
