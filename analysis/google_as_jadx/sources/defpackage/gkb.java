package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.provider.Settings;
import android.util.TypedValue;
import android.widget.ImageView;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gkb  reason: default package */
/* loaded from: classes.dex */
public final class gkb {
    public static volatile njz a;
    private static volatile njc b;
    private static volatile njc c;
    private static volatile njc d;
    private static volatile njc e;
    private static volatile njc f;

    public static njc a() {
        njc njcVar = b;
        if (njcVar == null) {
            synchronized (gkb.class) {
                njcVar = b;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader", "DownloadLanguagePack");
                    a2.b();
                    gjs gjsVar = gjs.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(gjsVar);
                    a2.b = new oal(gjt.a);
                    njcVar = a2.a();
                    b = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static njc b() {
        njc njcVar = e;
        if (njcVar == null) {
            synchronized (gkb.class) {
                njcVar = e;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader", "GetBackgroundDownloadCondition");
                    a2.b();
                    gjw gjwVar = gjw.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(gjwVar);
                    a2.b = new oal(gjx.a);
                    njcVar = a2.a();
                    e = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static njc c() {
        njc njcVar = d;
        if (njcVar == null) {
            synchronized (gkb.class) {
                njcVar = d;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader", "QueryLanguagePacks");
                    a2.b();
                    gkl gklVar = gkl.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(gklVar);
                    a2.b = new oal(gkm.a);
                    njcVar = a2.a();
                    d = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static njc d() {
        njc njcVar = f;
        if (njcVar == null) {
            synchronized (gkb.class) {
                njcVar = f;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader", "SetBackgroundDownloadCondition");
                    a2.b();
                    gkn gknVar = gkn.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(gknVar);
                    a2.b = new oal(gko.a);
                    njcVar = a2.a();
                    f = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static njc e() {
        njc njcVar = c;
        if (njcVar == null) {
            synchronized (gkb.class) {
                njcVar = c;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader", "UninstallLanguagePack");
                    a2.b();
                    gkp gkpVar = gkp.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(gkpVar);
                    a2.b = new oal(gkq.a);
                    njcVar = a2.a();
                    c = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static final void f(int i, jtg jtgVar) {
        jtgVar.d(i);
    }

    public static int g(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case 8:
                return 9;
            case Barcode.WIFI /* 9 */:
                return 10;
            case Barcode.GEO /* 10 */:
                return 11;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 12;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 13;
            case Barcode.BOARDING_PASS /* 13 */:
                return 14;
            case 14:
                return 15;
            default:
                return 0;
        }
    }

    public static final String h(bpg bpgVar) {
        return doz.y(bpgVar).name().toLowerCase(Locale.ENGLISH);
    }

    public static jtf i(nco ncoVar, nco ncoVar2, hdy hdyVar) {
        if (((gjm) hdyVar.f()).i) {
            return (jtf) ncoVar2.a();
        }
        return (jtf) ncoVar.a();
    }

    public static ako j(Context context) {
        ako akoVar = new ako(context);
        akn aknVar = akoVar.a;
        float f2 = akoVar.b.getDisplayMetrics().density;
        aknVar.d(2.5f * f2);
        aknVar.n = 7.5f * f2;
        aknVar.g();
        aknVar.o = (int) (f2 * 10.0f);
        akoVar.invalidateSelf();
        akoVar.a.c(new int[]{context.getResources().getColor(R.color.primary_blue)});
        akoVar.a.g();
        akoVar.invalidateSelf();
        akoVar.start();
        return akoVar;
    }

    public static Optional k(Context context, gkk gkkVar) {
        String str;
        String str2 = "";
        if (gkkVar.f == 0) {
            str = "";
        } else {
            str = String.format(Locale.US, "%d MB", Long.valueOf(gkkVar.f / 1000000));
        }
        if (Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
            str2 = String.format(Locale.US, "[v%d]", Integer.valueOf(gkkVar.d));
        }
        StringBuilder sb = new StringBuilder();
        Iterator<E> it = ((lgq) Collection.EL.stream(lgq.n(str, str2)).filter(new Predicate() { // from class: gmb
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r1 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (r1 != 0) {
                    if (!((String) obj).isEmpty()) {
                        return true;
                    }
                    return false;
                } else if (!((String) obj).isEmpty()) {
                    return true;
                } else {
                    return false;
                }
            }
        }).collect(led.a)).iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " ");
            }
        }
        return Optional.of(sb.toString()).filter(new Predicate() { // from class: gmb
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r1 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (r1 != 0) {
                    if (!((String) obj).isEmpty()) {
                        return true;
                    }
                    return false;
                } else if (!((String) obj).isEmpty()) {
                    return true;
                } else {
                    return false;
                }
            }
        });
    }

    public static void l(Context context, ImageView imageView) {
        imageView.setMinimumWidth(n(context));
        imageView.setMinimumHeight(n(context));
    }

    public static void m(ct ctVar, DialogInterface.OnClickListener onClickListener, String str, String str2, String str3, String str4) {
        ctVar.i(str);
        ctVar.d(str2);
        ctVar.h(str3, onClickListener);
        ctVar.f(str4, onClickListener);
    }

    private static int n(Context context) {
        return (int) TypedValue.applyDimension(1, 25.0f, context.getResources().getDisplayMetrics());
    }
}
