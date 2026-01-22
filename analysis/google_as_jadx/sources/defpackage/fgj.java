package defpackage;

import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.net.Uri;
import android.os.UserHandle;
import android.util.Range;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fgj  reason: default package */
/* loaded from: classes.dex */
public final class fgj implements fft, eyt {
    public final eyu a;
    public final Map b;
    public ocg c;
    private final fjf d;
    private final LauncherApps e;
    private final okh f;
    private final ffu g;
    private final lph h;
    private final Map i;

    public fgj(fjf fjfVar, eyu eyuVar, LauncherApps launcherApps, okh okhVar, fam famVar) {
        ogo.e(fjfVar, "sharesheetManager");
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(okhVar, "echoScope");
        ogo.e(famVar, "onPackageChangedListener");
        this.d = fjfVar;
        this.a = eyuVar;
        this.e = launcherApps;
        this.f = okhVar;
        this.g = ffu.j;
        this.h = fli.a;
        this.i = new LinkedHashMap();
        this.b = new LinkedHashMap();
        ogl.s(okhVar, null, null, new fge(this, null), 3);
        famVar.a(new fgf(this));
    }

    private final void i(ewq ewqVar) {
        Object next;
        ArrayList<ocb> arrayList = new ArrayList();
        for (Uri uri : ewqVar.d) {
            ocb ocbVar = (ocb) this.i.get(uri);
            if (ocbVar != null) {
                arrayList.add(ocbVar);
            }
        }
        List<ShortcutInfo> shortcuts = this.e.getShortcuts(new LauncherApps.ShortcutQuery().setPackage(ewqVar.b.b).setQueryFlags(1), UserHandle.of(ewqVar.b.d));
        for (ocb ocbVar2 : arrayList) {
            Map map = this.b;
            Object obj = map.get(ocbVar2);
            if (obj == null) {
                obj = new fqf();
                map.put(ocbVar2, obj);
            }
            fqf fqfVar = (fqf) obj;
            fqfVar.b(ewqVar.b, ewqVar.g);
            if (shortcuts != null && !shortcuts.isEmpty()) {
                ewi ewiVar = ewqVar.b;
                Iterator<T> it = shortcuts.iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        long lastChangedTimestamp = ((ShortcutInfo) next).getLastChangedTimestamp();
                        do {
                            Object next2 = it.next();
                            long lastChangedTimestamp2 = ((ShortcutInfo) next2).getLastChangedTimestamp();
                            int i = (lastChangedTimestamp > lastChangedTimestamp2 ? 1 : (lastChangedTimestamp == lastChangedTimestamp2 ? 0 : -1));
                            if (i < 0) {
                                lastChangedTimestamp = lastChangedTimestamp2;
                            }
                            if (i < 0) {
                                next = next2;
                            }
                        } while (it.hasNext());
                    }
                }
                fqfVar.b(ewi.e(ewiVar, null, (ShortcutInfo) next, 0.0f, 47), ewqVar.g);
            }
        }
        this.c = new ocg(ewqVar.b, arrayList, ewqVar.g);
    }

    @Override // defpackage.ffs
    public final int a() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.fft
    public final ewx b(ewx ewxVar) {
        List au;
        int i;
        if (this.d.b().isEmpty()) {
            return new ewx("share");
        }
        lnr listIterator = this.d.b().listIterator();
        ogo.d(listIterator, "iterator(...)");
        while (listIterator.hasNext()) {
            ocb ocbVar = (ocb) this.i.get((Uri) listIterator.next());
            if (ocbVar != null) {
                Map map = this.b;
                Object obj = map.get(ocbVar);
                if (obj == null) {
                    obj = new fqf();
                    map.put(ocbVar, obj);
                }
                String str = ewxVar.a;
                fqf fqfVar = (fqf) obj;
                if (fqfVar.b.isEmpty()) {
                    au = new ArrayList();
                } else {
                    List list = ewxVar.b;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 instanceof ewi) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
                    Iterator it = arrayList.iterator();
                    while (true) {
                        int i2 = 0;
                        if (!it.hasNext()) {
                            break;
                        }
                        ewi ewiVar = (ewi) it.next();
                        ogo.e(ewiVar, "target");
                        Set set = (Set) fqfVar.b.get(ewiVar);
                        if (set != null) {
                            i = set.size();
                        } else {
                            i = 0;
                        }
                        for (Map.Entry entry : fqfVar.b.entrySet()) {
                            i2 += ((Set) entry.getValue()).size();
                        }
                        arrayList2.add(ewi.e(ewiVar, null, null, i / i2, 31));
                    }
                    au = obr.au(obr.ap(arrayList2, new fgi(0)));
                }
                return new ewx(str, au);
            }
        }
        return new ewx("share");
    }

    @Override // defpackage.fft
    public final ewx c() {
        ewx ewxVar = new ewx("share");
        if (!this.d.b().isEmpty()) {
            lgq<Uri> b = this.d.b();
            ogo.d(b, "getSharedContentUris(...)");
            for (Uri uri : b) {
                ocb ocbVar = (ocb) this.i.get(uri);
                if (ocbVar != null) {
                    Map map = this.b;
                    Object obj = map.get(ocbVar);
                    if (obj == null) {
                        obj = new fqf();
                        map.put(ocbVar, obj);
                    }
                    fqf fqfVar = (fqf) obj;
                    List a = fqfVar.a();
                    if (!fqfVar.a().isEmpty()) {
                        return new ewx(ewxVar.a, a);
                    }
                }
            }
            return ewxVar;
        }
        return ewxVar;
    }

    @Override // defpackage.ffs
    public final ffu d() {
        return this.g;
    }

    @Override // defpackage.ffs
    public final void e() {
        this.b.clear();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.ffs
    public final void f(long j, long j2) {
        for (fqf fqfVar : this.b.values()) {
            Instant ofEpochMilli = Instant.ofEpochMilli(j);
            Instant ofEpochMilli2 = Instant.ofEpochMilli(j2);
            ogo.d(ofEpochMilli2, "ofEpochMilli(...)");
            Range range = new Range(ofEpochMilli, ofEpochMilli2);
            for (Map.Entry entry : fqfVar.b.entrySet()) {
                obr.aG((Iterable) entry.getValue(), new fgg(range));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.ffs
    public final void g(String str, int i) {
        ogo.e(str, "packageName");
        for (fqf fqfVar : this.b.values()) {
            obr.aG(fqfVar.b.entrySet(), new fgh(str, i));
        }
    }

    @Override // defpackage.fft
    public final void h(Consumer consumer) {
        consumer.accept(c());
    }

    @Override // defpackage.ffs
    public final void j() {
        List c = this.a.c();
        ArrayList<fhf> arrayList = new ArrayList();
        for (Object obj : c) {
            if (obj instanceof fhf) {
                arrayList.add(obj);
            }
        }
        for (fhf fhfVar : arrayList) {
            this.i.put(fhfVar.b, new ocb(fhfVar.c, Integer.valueOf(fhfVar.d)));
        }
        List c2 = this.a.c();
        ArrayList<ewq> arrayList2 = new ArrayList();
        for (Object obj2 : c2) {
            if (obj2 instanceof ewq) {
                arrayList2.add(obj2);
            }
        }
        for (ewq ewqVar : arrayList2) {
            i(ewqVar);
        }
    }

    @Override // defpackage.ffs
    public final /* synthetic */ void k() {
        throw null;
    }

    @Override // defpackage.ffs
    public final void l(String str) {
        ogo.e(str, "uiSurface");
    }

    @Override // defpackage.eyt
    public final void o(ewl ewlVar) {
        ews a = ewlVar.a();
        ews ewsVar = ews.APP_TARGET;
        int ordinal = a.ordinal();
        if (ordinal != 5) {
            if (ordinal != 6) {
                ((lpe) this.h.h()).v("Unexpected event type: %s", ewlVar.a());
                return;
            }
            fhf fhfVar = (fhf) ewlVar;
            String str = fhfVar.c;
            int i = fhfVar.d;
            this.i.put(fhfVar.b, new ocb(str, Integer.valueOf(i)));
            return;
        }
        i((ewq) ewlVar);
    }

    @Override // defpackage.eyt
    public final void n() {
    }

    @Override // defpackage.eyt
    public final void p() {
    }

    @Override // defpackage.eyt
    public final void q() {
    }
}
