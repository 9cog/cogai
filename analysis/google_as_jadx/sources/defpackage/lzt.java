package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarTimeZone;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: lzt  reason: default package */
/* loaded from: classes.dex */
public final class lzt {
    private static lzt c;
    public Object a;
    private final Object b;

    private lzt(byte[] bArr) {
        long nextLong = new SecureRandom().nextLong();
        int i = (nextLong > Long.MIN_VALUE ? 1 : (nextLong == Long.MIN_VALUE ? 0 : -1));
        long currentTimeMillis = System.currentTimeMillis();
        long abs = i == 0 ? 0L : Math.abs(nextLong);
        this.b = currentTimeMillis + "_" + abs;
    }

    public static lzt e() {
        if (c == null) {
            c = new lzt(null);
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f(mns mnsVar, mqg mqgVar, mnj mnjVar, Context context) {
        PackageManager.NameNotFoundException e;
        String str;
        String str2;
        PackageInfo packageInfo;
        mns createBuilder;
        mnz mnzVar;
        mnz mnzVar2;
        mnz mnzVar3;
        mnz mnzVar4;
        mns createBuilder2;
        mns createBuilder3;
        mnz mnzVar5;
        mns createBuilder4;
        mnz mnzVar6;
        mof mofVar;
        mns createBuilder5;
        mnz mnzVar7;
        kgj kgjVar = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        Object obj = this.b;
        muz muzVar = muz.a;
        ((muz) mnsVar.b).c = (String) obj;
        mns createBuilder6 = mtc.a.createBuilder();
        if (!createBuilder6.b.isMutable()) {
            createBuilder6.o();
        }
        mnz mnzVar8 = createBuilder6.b;
        mtc mtcVar = (mtc) mnzVar8;
        mqgVar.getClass();
        mtcVar.c = mqgVar;
        mtcVar.b |= 1;
        if (!mnzVar8.isMutable()) {
            createBuilder6.o();
        }
        mtc mtcVar2 = (mtc) createBuilder6.b;
        mnjVar.getClass();
        mtcVar2.d = mnjVar;
        mtcVar2.b |= 2;
        Locale.getDefault().getLanguage();
        kgj kgjVar2 = kcr.c;
        Context context3 = kcr.b;
        kcr.b();
        String languageTag = Locale.getDefault().toLanguageTag();
        mns createBuilder7 = mux.a.createBuilder();
        if (!createBuilder7.b.isMutable()) {
            createBuilder7.o();
        }
        languageTag.getClass();
        ((mux) createBuilder7.b).b = languageTag;
        mux muxVar = (mux) createBuilder7.m();
        if (!createBuilder6.b.isMutable()) {
            createBuilder6.o();
        }
        mtc mtcVar3 = (mtc) createBuilder6.b;
        muxVar.getClass();
        mtcVar3.e = muxVar;
        mtcVar3.b |= 4;
        PackageManager packageManager = context.getPackageManager();
        String str3 = "Unknown";
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                e = e2;
                str = "Unknown";
            }
            if (packageInfo != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                if (TextUtils.isEmpty(applicationLabel)) {
                    str = "Unknown";
                } else {
                    str = applicationLabel.toString();
                }
                try {
                    if (!TextUtils.isEmpty(packageInfo.versionName)) {
                        str2 = packageInfo.versionName;
                    } else {
                        str2 = Integer.toString(packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    e = e3;
                    Log.e("SurveyMetricsLogger", "Exception while retrieving application information.", e);
                    str2 = "Unknown";
                    if (!TextUtils.isEmpty(context.getPackageName())) {
                    }
                    createBuilder = msy.a.createBuilder();
                    String str4 = Build.MODEL;
                    if (!createBuilder.b.isMutable()) {
                    }
                    mnzVar = createBuilder.b;
                    str4.getClass();
                    ((msy) mnzVar).b = str4;
                    if (!mnzVar.isMutable()) {
                    }
                    ((msy) createBuilder.b).c = a.I(3);
                    String str5 = Build.VERSION.RELEASE;
                    if (!createBuilder.b.isMutable()) {
                    }
                    mnzVar2 = createBuilder.b;
                    str5.getClass();
                    ((msy) mnzVar2).d = str5;
                    if (!mnzVar2.isMutable()) {
                    }
                    mnzVar3 = createBuilder.b;
                    str.getClass();
                    ((msy) mnzVar3).e = str;
                    if (!mnzVar3.isMutable()) {
                    }
                    mnzVar4 = createBuilder.b;
                    str3.getClass();
                    ((msy) mnzVar4).f = str3;
                    if (!mnzVar4.isMutable()) {
                    }
                    str2.getClass();
                    ((msy) createBuilder.b).g = str2;
                    msy msyVar = (msy) createBuilder.m();
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                    createBuilder2 = mnj.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    ((mnj) createBuilder2.b).b = seconds;
                    mnj mnjVar2 = (mnj) createBuilder2.m();
                    createBuilder3 = msz.a.createBuilder();
                    if (!createBuilder3.b.isMutable()) {
                    }
                    mnzVar5 = createBuilder3.b;
                    msz mszVar = (msz) mnzVar5;
                    msyVar.getClass();
                    mszVar.c = msyVar;
                    mszVar.b |= 1;
                    if (!mnzVar5.isMutable()) {
                    }
                    msz mszVar2 = (msz) createBuilder3.b;
                    mnjVar2.getClass();
                    mszVar2.d = mnjVar2;
                    mszVar2.b |= 2;
                    msz mszVar3 = (msz) createBuilder3.m();
                    createBuilder4 = mta.a.createBuilder();
                    if (!createBuilder4.b.isMutable()) {
                    }
                    ((mta) createBuilder4.b).b = a.H(4);
                    String concat = kcu.g().concat("");
                    if (!createBuilder4.b.isMutable()) {
                    }
                    mnzVar6 = createBuilder4.b;
                    ((mta) mnzVar6).c = concat;
                    if (!mnzVar6.isMutable()) {
                    }
                    mta mtaVar = (mta) createBuilder4.b;
                    mofVar = mtaVar.d;
                    if (!mofVar.c()) {
                    }
                    mtaVar.d.g(a.I(3));
                    int a = kcu.a();
                    if (!createBuilder4.b.isMutable()) {
                    }
                    ((mta) createBuilder4.b).e = a;
                    mta mtaVar2 = (mta) createBuilder4.m();
                    createBuilder5 = mtb.a.createBuilder();
                    if (!createBuilder5.b.isMutable()) {
                    }
                    mnzVar7 = createBuilder5.b;
                    mtb mtbVar = (mtb) mnzVar7;
                    mszVar3.getClass();
                    mtbVar.c = mszVar3;
                    mtbVar.b |= 1;
                    if (!mnzVar7.isMutable()) {
                    }
                    mtb mtbVar2 = (mtb) createBuilder5.b;
                    mtaVar2.getClass();
                    mtbVar2.d = mtaVar2;
                    mtbVar2.b |= 2;
                    mtb mtbVar3 = (mtb) createBuilder5.m();
                    if (!createBuilder6.b.isMutable()) {
                    }
                    mtc mtcVar4 = (mtc) createBuilder6.b;
                    mtbVar3.getClass();
                    mtcVar4.f = mtbVar3;
                    mtcVar4.b |= 32;
                    mtc mtcVar5 = (mtc) createBuilder6.m();
                    if (!mnsVar.b.isMutable()) {
                    }
                    muz muzVar2 = (muz) mnsVar.b;
                    mtcVar5.getClass();
                    muzVar2.d = mtcVar5;
                    muzVar2.b |= 1;
                    if (this.a != null) {
                    }
                }
                if (!TextUtils.isEmpty(context.getPackageName())) {
                    str3 = context.getPackageName();
                }
                createBuilder = msy.a.createBuilder();
                String str42 = Build.MODEL;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnzVar = createBuilder.b;
                str42.getClass();
                ((msy) mnzVar).b = str42;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                ((msy) createBuilder.b).c = a.I(3);
                String str52 = Build.VERSION.RELEASE;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnzVar2 = createBuilder.b;
                str52.getClass();
                ((msy) mnzVar2).d = str52;
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                mnzVar3 = createBuilder.b;
                str.getClass();
                ((msy) mnzVar3).e = str;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                mnzVar4 = createBuilder.b;
                str3.getClass();
                ((msy) mnzVar4).f = str3;
                if (!mnzVar4.isMutable()) {
                    createBuilder.o();
                }
                str2.getClass();
                ((msy) createBuilder.b).g = str2;
                msy msyVar2 = (msy) createBuilder.m();
                long seconds2 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                createBuilder2 = mnj.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                ((mnj) createBuilder2.b).b = seconds2;
                mnj mnjVar22 = (mnj) createBuilder2.m();
                createBuilder3 = msz.a.createBuilder();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnzVar5 = createBuilder3.b;
                msz mszVar4 = (msz) mnzVar5;
                msyVar2.getClass();
                mszVar4.c = msyVar2;
                mszVar4.b |= 1;
                if (!mnzVar5.isMutable()) {
                    createBuilder3.o();
                }
                msz mszVar22 = (msz) createBuilder3.b;
                mnjVar22.getClass();
                mszVar22.d = mnjVar22;
                mszVar22.b |= 2;
                msz mszVar32 = (msz) createBuilder3.m();
                createBuilder4 = mta.a.createBuilder();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                ((mta) createBuilder4.b).b = a.H(4);
                String concat2 = kcu.g().concat("");
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                mnzVar6 = createBuilder4.b;
                ((mta) mnzVar6).c = concat2;
                if (!mnzVar6.isMutable()) {
                    createBuilder4.o();
                }
                mta mtaVar3 = (mta) createBuilder4.b;
                mofVar = mtaVar3.d;
                if (!mofVar.c()) {
                    mtaVar3.d = mnz.mutableCopy(mofVar);
                }
                mtaVar3.d.g(a.I(3));
                int a2 = kcu.a();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                ((mta) createBuilder4.b).e = a2;
                mta mtaVar22 = (mta) createBuilder4.m();
                createBuilder5 = mtb.a.createBuilder();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                mnzVar7 = createBuilder5.b;
                mtb mtbVar4 = (mtb) mnzVar7;
                mszVar32.getClass();
                mtbVar4.c = mszVar32;
                mtbVar4.b |= 1;
                if (!mnzVar7.isMutable()) {
                    createBuilder5.o();
                }
                mtb mtbVar22 = (mtb) createBuilder5.b;
                mtaVar22.getClass();
                mtbVar22.d = mtaVar22;
                mtbVar22.b |= 2;
                mtb mtbVar32 = (mtb) createBuilder5.m();
                if (!createBuilder6.b.isMutable()) {
                    createBuilder6.o();
                }
                mtc mtcVar42 = (mtc) createBuilder6.b;
                mtbVar32.getClass();
                mtcVar42.f = mtbVar32;
                mtcVar42.b |= 32;
                mtc mtcVar52 = (mtc) createBuilder6.m();
                if (!mnsVar.b.isMutable()) {
                    mnsVar.o();
                }
                muz muzVar22 = (muz) mnsVar.b;
                mtcVar52.getClass();
                muzVar22.d = mtcVar52;
                muzVar22.b |= 1;
                if (this.a != null) {
                    mnsVar.m();
                    return;
                } else {
                    Log.w("SurveyMetricsLogger", "No logger provider exists, skipped");
                    return;
                }
            }
        }
        str = "Unknown";
        str2 = str;
        if (!TextUtils.isEmpty(context.getPackageName())) {
        }
        createBuilder = msy.a.createBuilder();
        String str422 = Build.MODEL;
        if (!createBuilder.b.isMutable()) {
        }
        mnzVar = createBuilder.b;
        str422.getClass();
        ((msy) mnzVar).b = str422;
        if (!mnzVar.isMutable()) {
        }
        ((msy) createBuilder.b).c = a.I(3);
        String str522 = Build.VERSION.RELEASE;
        if (!createBuilder.b.isMutable()) {
        }
        mnzVar2 = createBuilder.b;
        str522.getClass();
        ((msy) mnzVar2).d = str522;
        if (!mnzVar2.isMutable()) {
        }
        mnzVar3 = createBuilder.b;
        str.getClass();
        ((msy) mnzVar3).e = str;
        if (!mnzVar3.isMutable()) {
        }
        mnzVar4 = createBuilder.b;
        str3.getClass();
        ((msy) mnzVar4).f = str3;
        if (!mnzVar4.isMutable()) {
        }
        str2.getClass();
        ((msy) createBuilder.b).g = str2;
        msy msyVar22 = (msy) createBuilder.m();
        long seconds22 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
        createBuilder2 = mnj.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
        }
        ((mnj) createBuilder2.b).b = seconds22;
        mnj mnjVar222 = (mnj) createBuilder2.m();
        createBuilder3 = msz.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
        }
        mnzVar5 = createBuilder3.b;
        msz mszVar42 = (msz) mnzVar5;
        msyVar22.getClass();
        mszVar42.c = msyVar22;
        mszVar42.b |= 1;
        if (!mnzVar5.isMutable()) {
        }
        msz mszVar222 = (msz) createBuilder3.b;
        mnjVar222.getClass();
        mszVar222.d = mnjVar222;
        mszVar222.b |= 2;
        msz mszVar322 = (msz) createBuilder3.m();
        createBuilder4 = mta.a.createBuilder();
        if (!createBuilder4.b.isMutable()) {
        }
        ((mta) createBuilder4.b).b = a.H(4);
        String concat22 = kcu.g().concat("");
        if (!createBuilder4.b.isMutable()) {
        }
        mnzVar6 = createBuilder4.b;
        ((mta) mnzVar6).c = concat22;
        if (!mnzVar6.isMutable()) {
        }
        mta mtaVar32 = (mta) createBuilder4.b;
        mofVar = mtaVar32.d;
        if (!mofVar.c()) {
        }
        mtaVar32.d.g(a.I(3));
        int a22 = kcu.a();
        if (!createBuilder4.b.isMutable()) {
        }
        ((mta) createBuilder4.b).e = a22;
        mta mtaVar222 = (mta) createBuilder4.m();
        createBuilder5 = mtb.a.createBuilder();
        if (!createBuilder5.b.isMutable()) {
        }
        mnzVar7 = createBuilder5.b;
        mtb mtbVar42 = (mtb) mnzVar7;
        mszVar322.getClass();
        mtbVar42.c = mszVar322;
        mtbVar42.b |= 1;
        if (!mnzVar7.isMutable()) {
        }
        mtb mtbVar222 = (mtb) createBuilder5.b;
        mtaVar222.getClass();
        mtbVar222.d = mtaVar222;
        mtbVar222.b |= 2;
        mtb mtbVar322 = (mtb) createBuilder5.m();
        if (!createBuilder6.b.isMutable()) {
        }
        mtc mtcVar422 = (mtc) createBuilder6.b;
        mtbVar322.getClass();
        mtcVar422.f = mtbVar322;
        mtcVar422.b |= 32;
        mtc mtcVar522 = (mtc) createBuilder6.m();
        if (!mnsVar.b.isMutable()) {
        }
        muz muzVar222 = (muz) mnsVar.b;
        mtcVar522.getClass();
        muzVar222.d = mtcVar522;
        muzVar222.b |= 1;
        if (this.a != null) {
        }
    }

    public final man a(lzb lzbVar, Executor executor) {
        hgz.at(executor);
        final lzs lzsVar = new lzs(executor, this);
        lzq lzqVar = new lzq(lzsVar, lzbVar);
        final mbc mbcVar = new mbc();
        final man manVar = (man) ((AtomicReference) this.b).getAndSet(mbcVar);
        final mbj mbjVar = new mbj(lzqVar);
        manVar.c(mbjVar, lzsVar);
        final man J = mgb.J(mbjVar);
        Runnable runnable = new Runnable() { // from class: lzo
            @Override // java.lang.Runnable
            public final void run() {
                mbj mbjVar2 = mbj.this;
                if (mbjVar2.isDone()) {
                    mbcVar.p(manVar);
                } else if (J.isCancelled() && lzsVar.compareAndSet(lzr.NOT_RUN, lzr.CANCELLED)) {
                    mbjVar2.cancel(false);
                }
            }
        };
        J.c(runnable, lzj.a);
        mbjVar.c(runnable, lzj.a);
        return J;
    }

    public final void b(mtr mtrVar, mqg mqgVar, mnj mnjVar, Context context) {
        mns createBuilder = muz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        muz muzVar = (muz) createBuilder.b;
        mtrVar.getClass();
        muzVar.e = mtrVar;
        muzVar.b |= 2;
        f(createBuilder, mqgVar, mnjVar, context);
    }

    public final void c(mtz mtzVar, mqg mqgVar, mnj mnjVar, Context context) {
        mns createBuilder = muz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        muz muzVar = (muz) createBuilder.b;
        mtzVar.getClass();
        muzVar.g = mtzVar;
        muzVar.b |= 8;
        f(createBuilder, mqgVar, mnjVar, context);
    }

    public final void d(muy muyVar, mqg mqgVar, mnj mnjVar, Context context) {
        mns createBuilder = muz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        muz muzVar = (muz) createBuilder.b;
        muyVar.getClass();
        muzVar.f = muyVar;
        muzVar.b |= 4;
        f(createBuilder, mqgVar, mnjVar, context);
    }

    public lzt() {
        this.b = new AtomicReference(mai.a);
        this.a = new nqj();
    }
}
