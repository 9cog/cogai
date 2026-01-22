package defpackage;

import android.app.prediction.AppTarget;
import android.app.prediction.AppTargetId;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.UserProperties;
import android.os.Build;
import android.os.Parcel;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fha */
/* loaded from: classes.dex */
public final class fha {
    public static /* synthetic */ void a(izc izcVar) {
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("isEmpty", izg.c);
        izcVar.l("isValidUtf8", izg.c);
        izcVar.l("treeDepth", izp.c);
        izcVar.l("isBalanced", izg.c);
    }

    public static final void c(ekh ekhVar) {
        ogo.e(ekhVar, "echoSettingsRepository");
    }

    public static final boolean d(ewk ewkVar) {
        return ogo.i(ewkVar.d, ewe.q.s);
    }

    public static /* synthetic */ int e(Object obj, Object obj2) {
        float f;
        ewi ewiVar = (ewi) obj2;
        float f2 = 0.0f;
        if (ewiVar instanceof ewi) {
            f = ewiVar.f;
        } else {
            f = 0.0f;
        }
        Float valueOf = Float.valueOf(f);
        ewi ewiVar2 = (ewi) obj;
        if (ewiVar2 instanceof ewi) {
            f2 = ewiVar2.f;
        }
        return obr.n(valueOf, Float.valueOf(f2));
    }

    public static final List f(List list, fjp fjpVar) {
        ArrayList arrayList = new ArrayList();
        lnr listIterator = ((lgq) list).listIterator();
        while (listIterator.hasNext()) {
            ewi c = fjpVar.c((String) listIterator.next(), Process.myUserHandle().getIdentifier(), 0.0f);
            if (c != null) {
                arrayList.add(c);
            }
        }
        return obr.as(arrayList);
    }

    public static final int g(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return 1;
        }
        if (i == 4 || i == 5) {
            return 2;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004a, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object h(fck fckVar, oft oftVar, oei oeiVar) {
        fcj fcjVar;
        int i;
        oft oftVar2;
        Object o;
        if (oeiVar instanceof fcj) {
            fcjVar = (fcj) oeiVar;
            int i2 = fcjVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fcjVar.c = i2 - Integer.MIN_VALUE;
                Object obj = fcjVar.b;
                oeq oeqVar = oeq.a;
                i = fcjVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fckVar = fcjVar.d;
                    Object obj2 = fcjVar.a;
                    obr.k(obj);
                    oftVar2 = obj2;
                } else {
                    obr.k(obj);
                    fcjVar.a = oftVar;
                    fcjVar.d = (fcr) fckVar;
                    fcjVar.c = 1;
                    obj = fckVar.f(fcjVar);
                    oftVar2 = oftVar;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : (Iterable) obj) {
                    if (((Boolean) oftVar2.a((fcs) obj3)).booleanValue()) {
                        arrayList.add(obj3);
                    }
                }
                fcjVar.a = null;
                fcjVar.d = null;
                fcjVar.c = 2;
                fcr fcrVar = (fcr) fckVar;
                o = wl.o(fcrVar.a, false, true, new fcq(fcrVar, arrayList, 1), fcjVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        fcjVar = new fcj(fckVar, oeiVar);
        Object obj4 = fcjVar.b;
        oeq oeqVar2 = oeq.a;
        i = fcjVar.c;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        fcjVar.a = null;
        fcjVar.d = null;
        fcjVar.c = 2;
        fcr fcrVar2 = (fcr) fckVar;
        o = wl.o(fcrVar2.a, false, true, new fcq(fcrVar2, arrayList2, 1), fcjVar);
        if (o != oeq.a) {
        }
    }

    public static void i(String str, List list) {
        ogo.e(str, "packageName");
        ogo.e(list, "shortcuts");
    }

    public static final Comparable j(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        if (comparable.compareTo(comparable2) >= 0 && comparable.compareTo(comparable3) <= 0) {
            return comparable;
        }
        flv.a.l().L("Bad value (%s); must be in [%s, %s]; applying default (%s).", comparable, comparable2, comparable3, comparable4);
        return comparable4;
    }

    public static final UserHandle k(UserManager userManager) {
        if (Build.VERSION.SDK_INT < 35) {
            return null;
        }
        try {
            for (UserHandle userHandle : userManager.getUserProfiles()) {
                UserProperties userProperties = userManager.getUserProperties(userHandle);
                if (userProperties != null && userProperties.getShowInQuietMode() == 1) {
                    return userHandle;
                }
            }
        } catch (NoSuchMethodError unused) {
        }
        return null;
    }

    public static final UserHandle l(UserManager userManager) {
        try {
            for (UserHandle userHandle : userManager.getUserProfiles()) {
                if (userManager.isManagedProfile(userHandle.getIdentifier())) {
                    return userHandle;
                }
            }
            return null;
        } catch (Throwable th) {
            obr.j(th);
            return null;
        }
    }

    public static final String m(AppTargetId appTargetId, Parcel parcel) {
        int dataSize = parcel.dataSize();
        appTargetId.writeToParcel(parcel, 0);
        parcel.setDataPosition(dataSize);
        return parcel.readString();
    }

    public static final ewv n(int i) {
        ewv ewvVar;
        ewv[] values = ewv.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                ewvVar = values[i2];
                if (ewvVar.d == i) {
                    break;
                }
                i2++;
            } else {
                ewvVar = null;
                break;
            }
        }
        if (ewvVar == null) {
            return ewv.a;
        }
        return ewvVar;
    }

    public static /* synthetic */ ewi o(String str, AppTarget appTarget, hdy hdyVar, int i) {
        List N;
        Object obj;
        evx evxVar;
        ocg ocgVar;
        hdy hdyVar2;
        String str2;
        evx evxVar2;
        ogo.e(str, "uiSurface");
        if (appTarget == null) {
            return null;
        }
        if (ogo.i(str, "share")) {
            if (appTarget.getShortcutInfo() == null) {
                evxVar2 = evx.b;
            } else {
                ShortcutInfo shortcutInfo = appTarget.getShortcutInfo();
                if (shortcutInfo != null) {
                    str2 = shortcutInfo.getId();
                } else {
                    str2 = null;
                }
                if ("chooser_target".equals(str2)) {
                    evxVar2 = evx.g;
                } else {
                    evxVar2 = evx.c;
                }
            }
            evx evxVar3 = evxVar2;
            String packageName = appTarget.getPackageName();
            ogo.d(packageName, "getPackageName(...)");
            String className = appTarget.getClassName();
            if (className == null) {
                return null;
            }
            return new ewi(evxVar3, packageName, className, appTarget.getUser().getIdentifier(), appTarget.getShortcutInfo(), 0.0f, 32);
        }
        AppTargetId id = appTarget.getId();
        ogo.d(id, "getId(...)");
        ogo.e(id, "<this>");
        Parcel obtain = Parcel.obtain();
        ogo.d(obtain, "obtain(...)");
        String m = m(id, obtain);
        obtain.recycle();
        if (m == null || (N = ogy.N(m, new char[]{':'})) == null) {
            return null;
        }
        evx evxVar4 = evx.a;
        if (N.size() > 0) {
            obj = N.get(0);
        } else {
            obj = null;
        }
        String str3 = (String) obj;
        if (str3 == null) {
            return null;
        }
        evx[] values = evx.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                evxVar = values[i2];
                if (ogo.i(evxVar.i, str3)) {
                    break;
                }
                i2++;
            } else {
                evxVar = null;
                break;
            }
        }
        if (evxVar == null) {
            evxVar = evx.a;
        }
        evx evxVar5 = evxVar;
        if (evxVar5 == evx.a) {
            return null;
        }
        switch (evxVar5.ordinal()) {
            case 0:
                return null;
            case 1:
            case 4:
            case Barcode.SMS /* 6 */:
                String packageName2 = appTarget.getPackageName();
                String className2 = appTarget.getClassName();
                if (className2 == null) {
                    return null;
                }
                ocgVar = new ocg(packageName2, className2, Integer.valueOf(appTarget.getUser().getIdentifier()));
                break;
            case 2:
                String packageName3 = appTarget.getPackageName();
                if (N.size() < 2) {
                    return null;
                }
                ocgVar = new ocg(packageName3, (String) N.get(1), Integer.valueOf(appTarget.getUser().getIdentifier()));
                break;
            case 3:
                if (N.size() < 2) {
                    return null;
                }
                ocgVar = new ocg("", (String) N.get(1), 0);
                break;
            case Barcode.PRODUCT /* 5 */:
                ocgVar = new ocg("", "", 0);
                break;
            case Barcode.TEXT /* 7 */:
                if ((i & 4) != 0) {
                    hdyVar2 = null;
                } else {
                    hdyVar2 = hdyVar;
                }
                if (hdyVar2 == null || !((exb) hdyVar2.f()).j) {
                    return null;
                }
                String packageName4 = appTarget.getPackageName();
                if (N.size() < 2) {
                    return null;
                }
                ocgVar = new ocg(packageName4, (String) N.get(1), Integer.valueOf(appTarget.getUser().getIdentifier()));
                break;
            default:
                throw new obz();
        }
        Object obj2 = ocgVar.a;
        ogo.d(obj2, "component1(...)");
        return new ewi(evxVar5, (String) obj2, (String) ocgVar.b, ((Number) ocgVar.c).intValue(), appTarget.getShortcutInfo(), 0.0f, 32);
    }

    public static final ewe q(String str) {
        ewe eweVar;
        ogo.e(str, "containerStr");
        ewe[] values = ewe.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i < length) {
                eweVar = values[i];
                if (ogo.i(eweVar.t, str)) {
                    break;
                }
                i++;
            } else {
                eweVar = null;
                break;
            }
        }
        if (eweVar == null) {
            return ewe.a;
        }
        return eweVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x002b, code lost:
        if (r3 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005c, code lost:
        if (r4 == null) goto L34;
     */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, hdy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ewi r(Context context, fgl fglVar, fau fauVar) {
        evx evxVar;
        String str;
        String str2;
        ShortcutInfo shortcutInfo;
        ComponentName unflattenFromString;
        ogo.e(context, "context");
        ogo.e(fglVar, "appTargetProto");
        if ((fglVar.b & 16) != 0) {
            evx evxVar2 = evx.a;
            evxVar = s(fglVar.g);
        } else {
            evxVar = evx.b;
        }
        evx evxVar3 = evxVar;
        if (fauVar != null) {
            String str3 = fglVar.c;
            ogo.d(str3, "getPackageName(...)");
            str = fauVar.f(str3);
        }
        str = fglVar.c;
        ogo.d(str, "getPackageName(...)");
        if (fauVar != null) {
            str2 = fglVar.d;
            ogo.d(str2, "getClassName(...)");
            ogo.e(str2, "str");
            if (((exb) fauVar.a.f()).B) {
                Object k = ((bdy) fauVar.d).k(str2);
                ogo.d(k, "intern(...)");
                str2 = (String) k;
            }
        }
        String str4 = fglVar.d;
        ogo.d(str4, "getClassName(...)");
        str2 = str4;
        int i = fglVar.e;
        fgm fgmVar = fglVar.f;
        if (fgmVar == null) {
            fgmVar = fgm.a;
        }
        ogo.d(fgmVar, "getShortcutInfo(...)");
        if ((fgmVar.b & 1) != 0) {
            ShortcutInfo.Builder builder = new ShortcutInfo.Builder(context, fgmVar.c);
            if ((fgmVar.b & 2) != 0 && (unflattenFromString = ComponentName.unflattenFromString(fgmVar.d)) != null) {
                builder.setActivity(unflattenFromString);
            }
            if ((fgmVar.b & 4) != 0 && !TextUtils.isEmpty(fgmVar.e)) {
                builder.setShortLabel(fgmVar.e);
            }
            shortcutInfo = builder.build();
        } else {
            shortcutInfo = null;
        }
        return new ewi(evxVar3, str, str2, i, shortcutInfo, 0.0f, 32);
    }

    public static final evx s(int i) {
        evx evxVar;
        evx[] values = evx.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                evxVar = values[i2];
                if (evxVar.j == i) {
                    break;
                }
                i2++;
            } else {
                evxVar = null;
                break;
            }
        }
        if (evxVar == null) {
            return evx.a;
        }
        return evxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object t(euw euwVar, oft oftVar, oei oeiVar) {
        euv euvVar;
        int i;
        Object o;
        if (oeiVar instanceof euv) {
            euvVar = (euv) oeiVar;
            int i2 = euvVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                euvVar.b = i2 - Integer.MIN_VALUE;
                Object obj = euvVar.a;
                oeq oeqVar = oeq.a;
                i = euvVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    euwVar = euvVar.c;
                    oftVar = euvVar.e;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    euvVar.e = (esg) oftVar;
                    euvVar.c = (eva) euwVar;
                    euvVar.b = 1;
                    obj = euwVar.b(euvVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                euvVar.e = null;
                euvVar.c = null;
                euvVar.b = 2;
                eva evaVar = (eva) euwVar;
                o = wl.o(evaVar.a, false, true, new euy(evaVar, arrayList), euvVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        euvVar = new euv(euwVar, oeiVar);
        Object obj3 = euvVar.a;
        oeq oeqVar2 = oeq.a;
        i = euvVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        euvVar.e = null;
        euvVar.c = null;
        euvVar.b = 2;
        eva evaVar2 = (eva) euwVar;
        o = wl.o(evaVar2.a, false, true, new euy(evaVar2, arrayList2), euvVar);
        if (o != oeq.a) {
        }
    }
}
