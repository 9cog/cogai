package defpackage;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import com.google.android.as.R;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fqf  reason: default package */
/* loaded from: classes.dex */
public final class fqf {
    public final Object a;
    public final Object b;

    public fqf(eya eyaVar, okh okhVar) {
        ogo.e(eyaVar, "inputConnector");
        ogo.e(okhVar, "echoCoroutineScope");
        this.a = eyaVar;
        this.b = okhVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map, java.lang.Object] */
    public final List a() {
        List<Map.Entry> ap = obr.ap(this.a.entrySet(), new fgi(1));
        ArrayList arrayList = new ArrayList(obr.aC(ap));
        for (Map.Entry entry : ap) {
            ewi ewiVar = (ewi) entry.getKey();
            float size = ((Set) entry.getValue()).size();
            int i = 0;
            for (Map.Entry entry2 : this.a.entrySet()) {
                i += ((Set) entry2.getValue()).size();
            }
            arrayList.add(ewi.e(ewiVar, null, null, size / i, 31));
        }
        return obr.au(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void b(ewi ewiVar, Instant instant) {
        ogo.e(ewiVar, "appTarget");
        ogo.e(instant, "triggerTime");
        ?? r0 = this.b;
        Object obj = r0.get(ewiVar);
        if (obj == null) {
            obj = new LinkedHashSet();
            r0.put(ewiVar, obj);
        }
        ((Set) obj).add(instant);
        ShortcutInfo shortcutInfo = ewiVar.e;
        if (shortcutInfo != null && shortcutInfo.getShortLabel() != null) {
            ?? r2 = this.a;
            Object obj2 = r2.get(ewiVar);
            if (obj2 == null) {
                obj2 = new LinkedHashSet();
                r2.put(ewiVar, obj2);
            }
            ((Set) obj2).add(instant);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, lab] */
    public final boolean c(String str) {
        if (!d() && ((lhz) this.a.a()).contains(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, lab] */
    public final boolean d() {
        if (hnd.K().toEpochMilli() > ((Instant) this.b.a()).toEpochMilli()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [egr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Set, java.lang.Object] */
    public final synchronized void e(int i) {
        mrz mrzVar;
        mns createBuilder = bgp.a.createBuilder();
        if (i != 5) {
            if (i != 10) {
                if (i != 15) {
                    mrzVar = mrz.AIAI_ON_TRIM_MEMORY_UNKNOWN;
                } else {
                    mrzVar = mrz.AIAI_ON_TRIM_MEMORY_CRITICAL;
                }
            } else {
                mrzVar = mrz.AIAI_ON_TRIM_MEMORY_LOW;
            }
        } else {
            mrzVar = mrz.AIAI_ON_TRIM_MEMORY_MODERATE;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ?? r1 = this.a;
        bgp bgpVar = (bgp) createBuilder.b;
        bgpVar.c = mrzVar.bu;
        bgpVar.b |= 1;
        r1.s((bgp) createBuilder.m());
        for (eee eeeVar : this.b) {
            eeeVar.a();
        }
    }

    public fqf(nco ncoVar, fqo fqoVar) {
        this.a = ncoVar;
        this.b = fqoVar;
    }

    public fqf(egr egrVar) {
        this.b = new HashSet();
        this.a = egrVar;
    }

    public fqf(ndp ndpVar, lxu lxuVar) {
        ogo.e(ndpVar, "audioDeviceSignal");
        ogo.e(lxuVar, "timeSource");
        this.a = ndpVar;
        this.b = obr.P("android.intent.action.HEADSET_PLUG", "android.bluetooth.adapter.action.STATE_CHANGED", "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
    }

    public fqf() {
        this.b = new LinkedHashMap();
        this.a = new LinkedHashMap();
    }

    public fqf(final Context context) {
        this.a = hgz.W(new lab() { // from class: eid
            @Override // defpackage.lab
            public final Object a() {
                if (r2 != 0) {
                    lhx lhxVar = new lhx();
                    Context context2 = context;
                    lhxVar.c(context2.getPackageName());
                    lhxVar.h(context2.getResources().getStringArray(R.array.app_logging_allowlist));
                    return lhxVar.f();
                }
                return Instant.parse(context.getResources().getString(R.string.app_logging_allowlist_exp));
            }
        });
        this.b = hgz.W(new lab() { // from class: eid
            @Override // defpackage.lab
            public final Object a() {
                if (r2 != 0) {
                    lhx lhxVar = new lhx();
                    Context context2 = context;
                    lhxVar.c(context2.getPackageName());
                    lhxVar.h(context2.getResources().getStringArray(R.array.app_logging_allowlist));
                    return lhxVar.f();
                }
                return Instant.parse(context.getResources().getString(R.string.app_logging_allowlist_exp));
            }
        });
    }
}
