package defpackage;

import android.app.prediction.AppTarget;
import android.app.prediction.AppTargetEvent;
import android.content.Context;
import android.os.UserHandle;
import j$.time.Instant;
import java.util.List;
import java.util.regex.Matcher;
/* compiled from: PG */
/* renamed from: ewj  reason: default package */
/* loaded from: classes.dex */
public final class ewj implements ewm {
    public static final ewk a(AppTargetEvent appTargetEvent, String str, Instant instant, fjp fjpVar, eww ewwVar, hdy hdyVar) {
        String str2;
        ewi o;
        String packageName;
        AppTarget target;
        UserHandle user;
        ogo.e(appTargetEvent, "appTargetEvent");
        ogo.e(str, "uiSurface");
        ogo.e(instant, "triggerTime");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(ewwVar, "posture");
        ogo.e(str, "uiSurface");
        ogo.e(appTargetEvent, "appTargetEvent");
        String launchLocation = appTargetEvent.getLaunchLocation();
        if (launchLocation == null) {
            str2 = "";
        } else {
            if (!ogo.i(str, "share") && appTargetEvent.getAction() == 1) {
                Matcher matcher = ewd.n.matcher(appTargetEvent.getLaunchLocation());
                if (matcher.find()) {
                    launchLocation = matcher.group(1);
                    if (launchLocation == null) {
                        launchLocation = "";
                    }
                } else {
                    List N = ogy.N(launchLocation, new char[]{'/'});
                    if (!N.isEmpty() && ogo.i(N.get(0), ewe.d.t)) {
                        launchLocation = ewe.d.t;
                    }
                }
                if (!ogo.i(launchLocation, ewe.b.t) && !ogo.i(launchLocation, ewe.d.t)) {
                    if (!ogo.i(launchLocation, ewe.c.t) && !ogo.i(launchLocation, ewe.r.t)) {
                        if (ogo.i(launchLocation, ewe.m.t) || ogo.i(launchLocation, ewe.i.t) || ogo.i(launchLocation, ewe.e.t) || ogo.i(launchLocation, ewe.h.t) || ogo.i(launchLocation, ewe.j.t)) {
                            launchLocation = fha.q(launchLocation).s;
                        }
                    } else {
                        launchLocation = ewe.c.s;
                    }
                } else {
                    launchLocation = ewe.b.s;
                }
            }
            str2 = launchLocation;
        }
        if (!ogo.i(str, "share") && appTargetEvent.getAction() == 1 && ogo.i(str2, ewe.g.s)) {
            AppTarget target2 = appTargetEvent.getTarget();
            if (target2 == null || (packageName = target2.getPackageName()) == null || (target = appTargetEvent.getTarget()) == null || (user = target.getUser()) == null || (o = fha.b(fjpVar, packageName, user.getIdentifier())) == null) {
                return null;
            }
        } else {
            o = fha.o(str, appTargetEvent.getTarget(), hdyVar, 8);
        }
        ewi ewiVar = o;
        int action = appTargetEvent.getAction();
        if (ewiVar != null) {
            return new ewk(action, ewiVar, str2, instant, ewwVar);
        }
        return null;
    }

    @Override // defpackage.ewm
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        eww ewwVar;
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgk fgkVar = (fgk) mnz.parseFrom(fgk.a, bArr);
        ogo.d(fgkVar, "parseFrom(...)");
        int i = fgkVar.c;
        fgl fglVar = fgkVar.d;
        if (fglVar == null) {
            fglVar = fgl.a;
        }
        ogo.d(fglVar, "getAppTarget(...)");
        ewi p = fha.p(context, fglVar);
        String str = fgkVar.e;
        ogo.d(str, "getLaunchLocation(...)");
        Instant ofEpochMilli = Instant.ofEpochMilli(fgkVar.f);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        int i2 = fgkVar.g;
        eww[] values = eww.values();
        int length = values.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                ewwVar = values[i3];
                if (ewwVar.d == i2) {
                    break;
                }
                i3++;
            } else {
                ewwVar = null;
                break;
            }
        }
        if (ewwVar == null) {
            ewwVar = eww.a;
        }
        return new ewk(i, p, str, ofEpochMilli, ewwVar);
    }
}
