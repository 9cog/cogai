package defpackage;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fjk  reason: default package */
/* loaded from: classes.dex */
public final class fjk implements fjf {
    public static final Duration a;
    private static final String n = "intent_filter";
    private static final long o;
    public final ShortcutManager b;
    public final Context c;
    public final eyv d;
    public final fck e;
    public final UsageStatsManager f;
    public final okh g;
    public final Optional h;
    public final Optional i;
    public final Optional j;
    public List k;
    public final long l;
    public final lxu m;
    private final hdy p;
    private List q;
    private String r;
    private boolean s;
    private List t;
    private final Map u;
    private IntentFilter v;

    static {
        Duration ofDays = Duration.ofDays(14L);
        ogo.d(ofDays, "ofDays(...)");
        a = ofDays;
        o = 30000L;
    }

    public fjk(ShortcutManager shortcutManager, Context context, eyv eyvVar, fck fckVar, lxu lxuVar, UsageStatsManager usageStatsManager, okh okhVar, Optional optional, hdy hdyVar, Optional optional2, Optional optional3) {
        ogo.e(context, "context");
        ogo.e(eyvVar, "eventBuffer");
        ogo.e(fckVar, "echoEventDao");
        ogo.e(lxuVar, "timeSource");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(optional, "screenshotSharingEnabled");
        ogo.e(hdyVar, "configReader");
        ogo.e(optional2, "pecanEventsReader");
        ogo.e(optional3, "sharesheetConfigReader");
        this.b = shortcutManager;
        this.c = context;
        this.d = eyvVar;
        this.e = fckVar;
        this.m = lxuVar;
        this.f = usageStatsManager;
        this.g = okhVar;
        this.h = optional;
        this.p = hdyVar;
        this.i = optional2;
        this.j = optional3;
        odc odcVar = odc.a;
        this.q = odcVar;
        this.k = odcVar;
        this.t = odcVar;
        this.u = new LinkedHashMap();
        this.l = o;
    }

    public static final String i(ewi ewiVar) {
        CharSequence charSequence;
        ShortcutInfo shortcutInfo = ewiVar.e;
        if (shortcutInfo != null) {
            charSequence = shortcutInfo.getShortLabel();
        } else {
            charSequence = null;
        }
        String format = String.format("%s/%s/%s/%s", Arrays.copyOf(new Object[]{charSequence, ewiVar.b, ewiVar.c, "chooser_target"}, 4));
        ogo.d(format, "format(...)");
        return format;
    }

    private final void j() {
        odc odcVar = odc.a;
        this.q = odcVar;
        this.r = null;
        this.k = odcVar;
        this.t = odcVar;
        this.s = false;
        this.u.clear();
    }

    @Override // defpackage.fjf
    public final lgq a() {
        if (((exb) this.p.f()).r) {
            IntentFilter intentFilter = this.v;
            if (intentFilter == null) {
                return hgz.C(this.k);
            }
            if (this.k.isEmpty()) {
                List<ShortcutManager.ShareShortcutInfo> shareTargets = this.b.getShareTargets(intentFilter);
                ogo.d(shareTargets, "getShareTargets(...)");
                ArrayList arrayList = new ArrayList();
                for (ShortcutManager.ShareShortcutInfo shareShortcutInfo : shareTargets) {
                    evx evxVar = evx.c;
                    String packageName = shareShortcutInfo.getTargetComponent().getPackageName();
                    ogo.d(packageName, "getPackageName(...)");
                    String className = shareShortcutInfo.getTargetComponent().getClassName();
                    ogo.d(className, "getClassName(...)");
                    arrayList.add(new ewi(evxVar, packageName, className, Process.myUserHandle().getIdentifier(), shareShortcutInfo.getShortcutInfo(), 0.0f));
                }
                return hgz.C(arrayList);
            }
            lgq C = hgz.C(this.k);
            this.k = odc.a;
            return C;
        }
        return hgz.C(this.k);
    }

    @Override // defpackage.fjf
    public final lgq b() {
        return hgz.C(this.q);
    }

    @Override // defpackage.fjf
    public final lgy c() {
        lgy h = lgy.h(this.u);
        ogo.d(h, "copyOf(...)");
        return h;
    }

    @Override // defpackage.fjf
    public final String d() {
        return this.r;
    }

    @Override // defpackage.fjf
    public final void e(String str, Bundle bundle) {
        String str2;
        List list;
        ogo.e(str, "uiSurface");
        if (ogo.i(str, "share") && bundle != null) {
            IntentFilter intentFilter = (IntentFilter) bundle.getParcelable(n);
            this.v = intentFilter;
            if (intentFilter == null) {
                j();
                return;
            }
            if (intentFilter.countDataTypes() > 0) {
                str2 = intentFilter.getDataType(0);
            } else {
                str2 = null;
            }
            this.r = str2;
            if (intentFilter.countDataPaths() == 0) {
                list = odc.a;
            } else {
                String dataScheme = intentFilter.getDataScheme(0);
                String host = intentFilter.getDataAuthority(0).getHost();
                ArrayList arrayList = new ArrayList();
                int countDataPaths = intentFilter.countDataPaths();
                for (int i = 0; i < countDataPaths; i++) {
                    Uri build = new Uri.Builder().scheme(dataScheme).encodedAuthority(host).path(intentFilter.getDataPath(i).getPath()).build();
                    ogo.d(build, "build(...)");
                    arrayList.add(build);
                }
                list = arrayList;
            }
            this.q = list;
            ogl.s(this.g, null, null, new fji(this, intentFilter, null), 3);
            ((lpe) fli.a.f()).s("SharesheetManagerImpl#onCreatePredictionSession finished.");
            return;
        }
        j();
    }

    @Override // defpackage.fjf
    public final void f() {
        j();
    }

    @Override // defpackage.fjf
    public final void g(String str, List list) {
        ogo.e(str, "launchLocation");
        if (ogo.i("direct_share", str)) {
            this.t = obr.au(list);
        }
    }

    @Override // defpackage.fjf
    public final void h(String str, ewk ewkVar) {
        ocb ocbVar;
        List list;
        ogo.e(str, "uiSurface");
        if (ogo.i(str, "share")) {
            if (ogo.i(ewkVar.d, "direct_share")) {
                ocbVar = new ocb(ewz.b, odc.a);
            } else {
                ocbVar = new ocb(ewz.c, this.t);
            }
            ewz ewzVar = (ewz) ocbVar.a;
            List list2 = (List) ocbVar.b;
            if (ewzVar == ewz.b) {
                this.s = true;
            }
            ewi ewiVar = ewkVar.c;
            String str2 = this.r;
            if (((Boolean) ogy.d(this.h, false)).booleanValue()) {
                list = this.q;
            } else {
                list = odc.a;
            }
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            ewq ewqVar = new ewq(ewiVar, str2, list, list2, ewzVar, now);
            this.d.e(ewqVar);
            if (((exb) this.p.f()).p && !this.s) {
                if (ewd.w.contains(ewkVar.c.b)) {
                    ogl.s(this.g, null, null, new fjj(this, ewqVar, ewkVar, null), 3);
                }
            }
        }
    }
}
