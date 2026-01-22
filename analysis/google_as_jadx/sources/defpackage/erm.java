package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Process;
import j$.time.Instant;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: erm  reason: default package */
/* loaded from: classes.dex */
public final class erm {
    public final okh a;
    public final hdy b;
    public final lfy c;
    public final lmp d;
    public final lfy e;
    public final List f;
    public final int g;
    public final fjp h;
    private final Context i;
    private final Map j;

    public erm(fjp fjpVar, Context context, okh okhVar, fam famVar, lxu lxuVar, hdy hdyVar) {
        ogo.e(fjpVar, "systemRequest");
        ogo.e(context, "context");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(lxuVar, "timeSource");
        ogo.e(hdyVar, "configReader");
        this.h = fjpVar;
        this.i = context;
        this.a = okhVar;
        this.b = hdyVar;
        this.c = lfy.j();
        this.d = new lfz();
        this.j = new LinkedHashMap();
        this.e = lfy.j();
        this.f = new ArrayList();
        this.g = Process.myUserHandle().getIdentifier();
        synchronized (this) {
            ogl.s(okhVar, null, null, new erj(this, (oei) null, 1, (byte[]) null), 3);
        }
        famVar.a(new erh(this));
    }

    public static final erf c(AppWidgetProviderInfo appWidgetProviderInfo, Instant instant) {
        String packageName = appWidgetProviderInfo.provider.getPackageName();
        ogo.d(packageName, "getPackageName(...)");
        String className = appWidgetProviderInfo.provider.getClassName();
        ogo.d(className, "getClassName(...)");
        return new erf(packageName, className, appWidgetProviderInfo.getProfile().getIdentifier(), appWidgetProviderInfo.widgetCategory, instant);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01aa A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(oei oeiVar) {
        erk erkVar;
        int i;
        fgt fgtVar;
        String str;
        ewi ewiVar;
        String str2;
        ewi ewiVar2;
        Map map;
        if (oeiVar instanceof erk) {
            erkVar = (erk) oeiVar;
            int i2 = erkVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                erkVar.c = i2 - Integer.MIN_VALUE;
                Object obj = erkVar.a;
                oeq oeqVar = oeq.a;
                i = erkVar.c;
                if (i == 0) {
                    if (i == 1) {
                        this = erkVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    this.e.f();
                    erkVar.d = this;
                    erkVar.c = 1;
                    try {
                        InputStream open = this.i.getAssets().open("cooccurrence/global_cooccurrence_proto_20200710.bin");
                        ogo.d(open, "open(...)");
                        ogo.e(open, "<this>");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, open.available()));
                        ogo.e(open, "<this>");
                        byte[] bArr = new byte[8192];
                        for (int read = open.read(bArr); read >= 0; read = open.read(bArr)) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        ogo.d(byteArray, "toByteArray(...)");
                        try {
                            obj = (fgt) mnz.parseFrom(fgt.a, byteArray);
                        } catch (mor unused) {
                            ((lpe) fli.a.g()).s("Failed to parse global cooccurrence file");
                            obj = null;
                            if (obj == oeqVar) {
                            }
                            fgtVar = (fgt) obj;
                            if (fgtVar != null) {
                            }
                            return ocn.a;
                        }
                    } catch (IOException unused2) {
                        ((lpe) fli.a.g()).s("Failed to load global cooccurrence file");
                    }
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                fgtVar = (fgt) obj;
                if (fgtVar != null) {
                    Map unmodifiableMap = DesugarCollections.unmodifiableMap(fgtVar.b);
                    ogo.d(unmodifiableMap, "getPackageNamesMap(...)");
                    List<String> as = obr.as(unmodifiableMap.values());
                    int i3 = this.g;
                    ogo.e(as, "packageList");
                    synchronized (this) {
                        for (String str3 : as) {
                            lfy lfyVar = this.c;
                            Integer valueOf = Integer.valueOf(i3);
                            if (str3 == null || (map = (Map) hie.H(lfyVar.n(), valueOf)) == null || !hie.M(map, str3)) {
                                ewi c = this.h.c(str3, i3, 0.0f);
                                if (c != null) {
                                    this.c.k(valueOf, str3, c);
                                }
                            }
                        }
                        this.d.z(Integer.valueOf(i3), as);
                    }
                    Map unmodifiableMap2 = DesugarCollections.unmodifiableMap(fgtVar.c);
                    ogo.d(unmodifiableMap2, "getCooccurringAppsMap(...)");
                    for (Map.Entry entry : unmodifiableMap2.entrySet()) {
                        Long l = (Long) entry.getKey();
                        fgq fgqVar = (fgq) entry.getValue();
                        if (l != null && fgqVar != null && (str = (String) unmodifiableMap.get(l)) != null && (ewiVar = (ewi) this.c.a(new Integer(this.g), str)) != null) {
                            Map unmodifiableMap3 = DesugarCollections.unmodifiableMap(fgqVar.b);
                            ogo.d(unmodifiableMap3, "getDestinationAppScoresMap(...)");
                            for (Map.Entry entry2 : unmodifiableMap3.entrySet()) {
                                Long l2 = (Long) entry2.getKey();
                                Float f = (Float) entry2.getValue();
                                if (l2 != null && f != null && (str2 = (String) unmodifiableMap.get(l2)) != null && (ewiVar2 = (ewi) this.c.a(new Integer(this.g), str2)) != null) {
                                    this.e.k(ewiVar, ewiVar2, f);
                                }
                            }
                        }
                    }
                }
                return ocn.a;
            }
        }
        erkVar = new erk(this, oeiVar);
        Object obj2 = erkVar.a;
        oeq oeqVar2 = oeq.a;
        i = erkVar.c;
        if (i == 0) {
        }
        fgtVar = (fgt) obj2;
        if (fgtVar != null) {
        }
        return ocn.a;
    }

    public final void b(String str, int i) {
        Set keySet = this.j.keySet();
        ArrayList<ewc> arrayList = new ArrayList();
        for (Object obj : keySet) {
            ewc ewcVar = (ewc) obj;
            if (ewcVar.e == i && ewcVar.d.contains(str)) {
                arrayList.add(obj);
            }
        }
        for (ewc ewcVar2 : arrayList) {
            Map map = this.j;
            lgq lgqVar = ewcVar2.d;
            int i2 = ewcVar2.e;
            ArrayList arrayList2 = new ArrayList();
            lnr listIterator = lgqVar.listIterator();
            while (listIterator.hasNext()) {
                ewi ewiVar = (ewi) this.c.a(Integer.valueOf(i2), (String) listIterator.next());
                if (ewiVar != null) {
                    arrayList2.add(ewiVar);
                }
            }
            map.put(ewcVar2, obr.as(arrayList2));
        }
    }
}
