package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.UserProperties;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: faj  reason: default package */
/* loaded from: classes.dex */
public final class faj extends BroadcastReceiver {
    public static final /* synthetic */ int c = 0;
    private static final lph d = fli.a;
    private static final Set e;
    private static final Set f;
    private static final Set g;
    private static final Set h;
    private static final Set i;
    private static final Set j;
    private static final Set k;
    public final nco a;
    public final eyv b;
    private final Optional l;
    private final nco m;
    private final okh n;
    private final hdy o;
    private final hdy p;
    private final UserManager q;
    private final llh r;

    static {
        Set set;
        Set aW = obr.aW(new String[]{"android.intent.action.MANAGED_PROFILE_UNAVAILABLE", "android.intent.action.MANAGED_PROFILE_AVAILABLE", "android.intent.action.MANAGED_PROFILE_REMOVED"});
        e = aW;
        if (Build.VERSION.SDK_INT >= 35) {
            set = obr.aW(new String[]{"android.intent.action.PROFILE_AVAILABLE", "android.intent.action.PROFILE_UNAVAILABLE"});
        } else {
            set = ode.a;
        }
        f = set;
        Set aW2 = obr.aW(new String[]{"android.intent.action.SCREEN_ON", "android.intent.action.SCREEN_OFF"});
        g = aW2;
        Set aW3 = obr.aW(new String[]{"android.intent.action.HEADSET_PLUG", "android.bluetooth.adapter.action.STATE_CHANGED", "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"});
        h = aW3;
        Set aW4 = obr.aW(new String[]{"android.net.wifi.STATE_CHANGE", "android.net.conn.CONNECTIVITY_CHANGE"});
        i = aW4;
        Set y = obr.y("android.intent.action.LOCALE_CHANGED");
        j = y;
        k = obr.z(obr.z(obr.z(obr.z(obr.z(aW, set), aW2), aW3), aW4), y);
    }

    public faj(Optional optional, nco ncoVar, nco ncoVar2, eyv eyvVar, okh okhVar, hdy hdyVar, hdy hdyVar2, UserManager userManager) {
        ogo.e(optional, "echoContextManager");
        ogo.e(ncoVar, "predictionTrigger");
        ogo.e(ncoVar2, "predictionTriggerForUiSurface");
        ogo.e(eyvVar, "eventBufferAdmin");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(hdyVar, "configReader");
        ogo.e(hdyVar2, "appPredictionConfigReader");
        this.l = optional;
        this.a = ncoVar;
        this.m = ncoVar2;
        this.b = eyvVar;
        this.n = okhVar;
        this.o = hdyVar;
        this.p = hdyVar2;
        this.q = userManager;
        this.r = new lfz();
    }

    public final void a(fad fadVar, oft oftVar) {
        ogo.e(fadVar, "broadcastType");
        this.r.q(fadVar, oftVar);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        UserHandle userHandle;
        Object obj;
        WifiInfo connectionInfo;
        if (!isInitialStickyBroadcast() && intent != null && obr.az(k, intent.getAction())) {
            if (((exb) this.o.f()).y || ((exb) this.o.f()).t) {
                Optional optional = this.l;
                final fag fagVar = new fag(intent);
                optional.ifPresent(new Consumer() { // from class: fae
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        int i2 = faj.c;
                        oft.this.a(obj2);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            String action = intent.getAction();
            if (!ogo.i(action, "android.intent.action.PROFILE_AVAILABLE") && !ogo.i(action, "android.intent.action.PROFILE_UNAVAILABLE")) {
                if (ogo.i(action, "android.intent.action.MANAGED_PROFILE_AVAILABLE")) {
                    for (oft oftVar : ((lds) this.r).b(fad.b)) {
                        oftVar.a(true);
                    }
                    ((ofi) this.a.a()).a();
                } else if (ogo.i(action, "android.intent.action.MANAGED_PROFILE_UNAVAILABLE")) {
                    for (oft oftVar2 : ((lds) this.r).b(fad.b)) {
                        oftVar2.a(false);
                    }
                    ((ofi) this.a.a()).a();
                } else {
                    SupplicantState supplicantState = null;
                    if (ogo.i(action, "android.intent.action.MANAGED_PROFILE_REMOVED")) {
                        for (oft oftVar3 : ((lds) this.r).b(fad.b)) {
                            oftVar3.a(false);
                        }
                        UserHandle userHandle2 = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER");
                        if (userHandle2 != null) {
                            ogl.s(this.n, null, null, new fai(this, userHandle2.getIdentifier(), null), 3);
                        }
                    } else if (ogo.i(action, "android.intent.action.SCREEN_ON")) {
                        for (oft oftVar4 : ((lds) this.r).b(fad.c)) {
                            oftVar4.a(true);
                        }
                        ((oft) this.m.a()).a("hotseat");
                    } else if (ogo.i(action, "android.intent.action.SCREEN_OFF")) {
                        for (oft oftVar5 : ((lds) this.r).b(fad.c)) {
                            oftVar5.a(false);
                        }
                    } else if (ogo.i(action, "android.intent.action.HEADSET_PLUG")) {
                        int intExtra = intent.getIntExtra("state", -1);
                        if (intExtra != 0) {
                            if (intExtra == 1) {
                                for (oft oftVar6 : ((lds) this.r).b(fad.e)) {
                                    oftVar6.a(true);
                                }
                            } else {
                                return;
                            }
                        } else {
                            for (oft oftVar7 : ((lds) this.r).b(fad.e)) {
                                oftVar7.a(false);
                            }
                        }
                        ((ofi) this.a.a()).a();
                    } else if (ogo.i(action, "android.bluetooth.adapter.action.STATE_CHANGED")) {
                        if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 10) {
                            for (oft oftVar8 : ((lds) this.r).b(fad.e)) {
                                oftVar8.a(false);
                            }
                            ((ofi) this.a.a()).a();
                        }
                    } else if (ogo.i(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        if (intExtra2 != 0) {
                            if (intExtra2 == 2) {
                                for (oft oftVar9 : ((lds) this.r).b(fad.e)) {
                                    oftVar9.a(true);
                                }
                            } else {
                                return;
                            }
                        } else {
                            for (oft oftVar10 : ((lds) this.r).b(fad.e)) {
                                oftVar10.a(false);
                            }
                        }
                        ((ofi) this.a.a()).a();
                    } else if (obr.az(i, action)) {
                        if (context != null) {
                            obj = context.getSystemService("wifi");
                        } else {
                            obj = null;
                        }
                        WifiManager wifiManager = (WifiManager) obj;
                        if (((exb) this.o.f()).t) {
                            if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                                supplicantState = connectionInfo.getSupplicantState();
                            }
                            if (supplicantState != null) {
                                int i2 = faf.a[supplicantState.ordinal()];
                                if (i2 == 1 || i2 == 2) {
                                    ((oft) this.m.a()).a("hotseat");
                                    ((oft) this.m.a()).a("home");
                                }
                            }
                        }
                    } else if (ogo.i(action, "android.intent.action.LOCALE_CHANGED")) {
                        for (oft oftVar11 : ((lds) this.r).b(fad.f)) {
                            oftVar11.a(true);
                        }
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 35 && ((fjw) this.p.f()).f && (extras = intent.getExtras()) != null && (userHandle = (UserHandle) extras.getParcelable("android.intent.extra.USER", UserHandle.class)) != null) {
                if (((fjw) this.p.f()).a) {
                    ((lpe) d.f()).G("profile changed broadcast received, %s,  %s", intent.getAction(), userHandle);
                }
                UserProperties userProperties = this.q.getUserProperties(userHandle);
                ogo.d(userProperties, "getUserProperties(...)");
                if (userProperties.getShowInQuietMode() == 1) {
                    for (oft oftVar12 : ((lds) this.r).b(fad.a)) {
                        oftVar12.a(Boolean.valueOf(ogo.i(intent.getAction(), "android.intent.action.PROFILE_UNAVAILABLE")));
                    }
                    ((ofi) this.a.a()).a();
                }
            }
        }
    }
}
