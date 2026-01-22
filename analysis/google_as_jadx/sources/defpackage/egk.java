package defpackage;

import android.location.Location;
import com.google.android.apps.miphone.aiai.common.location.impl.AndroidLocationTracker;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: egk  reason: default package */
/* loaded from: classes.dex */
public final class egk extends ogp implements oft {
    final /* synthetic */ AndroidLocationTracker a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egk(AndroidLocationTracker androidLocationTracker) {
        super(1);
        this.a = androidLocationTracker;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        ftc ftcVar = (ftc) obj;
        ogo.e(ftcVar, "$this$writeStatusReport");
        ftcVar.a.add(new efj(1, "Location status report"));
        ftc.M(ftcVar, obr.D(new ocb("Config", this.a.b.f()), new ocb("Tracking", Boolean.valueOf(this.a.e))), false, 6);
        ftcVar.E();
        ftcVar.F("Last locations received");
        dyj dyjVar = this.a.c;
        ogo.d(dyjVar, "access$getLastLocationsReceived$p(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(dyjVar)), 16));
        dyi dyiVar = new dyi(dyjVar);
        while (dyiVar.hasNext()) {
            Object next = dyiVar.next();
            Location location = (Location) next;
            linkedHashMap.put(new ocb(new Date(location.getTime()), location), next);
        }
        TreeMap treeMap = new TreeMap(new Comparator() { // from class: egj
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                ocb ocbVar = (ocb) obj2;
                ocb ocbVar2 = (ocb) obj3;
                ogo.e(ocbVar, "a");
                ogo.e(ocbVar2, "b");
                return ((Date) ocbVar.a).compareTo((Date) ocbVar2.a);
            }
        });
        treeMap.putAll(linkedHashMap);
        ftc.M(ftcVar, treeMap, true, 2);
        ftcVar.E();
        ftcVar.F("Last locations requested");
        dyj dyjVar2 = this.a.d;
        ogo.d(dyjVar2, "access$getLastLocationRequests$p(...)");
        ogo.e(dyjVar2, "list");
        dyi dyiVar2 = new dyi(dyjVar2);
        while (dyiVar2.hasNext()) {
            ftcVar.a.add(new efk(dyiVar2.next()));
        }
        return ocn.a;
    }
}
