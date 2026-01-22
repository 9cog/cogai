package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import j$.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: eyg  reason: default package */
/* loaded from: classes.dex */
public final class eyg implements eyf {
    private static final Set a = obr.aW(new String[]{"android.intent.action.HEADSET_PLUG", "android.bluetooth.adapter.action.STATE_CHANGED", "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"});
    private final eyu b;
    private final hdy c;
    private final Map d;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Iterable] */
    public eyg(eyu eyuVar, hdy hdyVar, Set set) {
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(hdyVar, "configReader");
        this.b = eyuVar;
        this.c = hdyVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        lnq it = ((lmy) set).iterator();
        while (it.hasNext()) {
            fqf fqfVar = (fqf) it.next();
            for (String str : fqfVar.b) {
                linkedHashMap.put(str, fqfVar);
            }
        }
        this.d = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.eyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Intent intent) {
        fqf fqfVar;
        String address;
        Object eyjVar;
        ndp ndpVar;
        if (((obr.az(a, intent.getAction()) && ((exb) this.c.f()).y) || ((exb) this.c.f()).t) && (fqfVar = (fqf) this.d.get(intent.getAction())) != null) {
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            String action = intent.getAction();
            ewl ewlVar = null;
            ewlVar = null;
            ewlVar = null;
            ewlVar = null;
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -1676458352) {
                    if (hashCode == -1530327060 && action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 10) {
                            eyjVar = new eyj(now);
                            ndpVar = (ndp) fqfVar.a;
                            if ((ndpVar.a instanceof eyj) || !(eyjVar instanceof eyj)) {
                                ndpVar.a = eyjVar;
                                ewlVar = ndpVar.a;
                            }
                        }
                        if (ewlVar != null) {
                            this.b.e(ewlVar);
                            return;
                        }
                        return;
                    }
                } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                    int intExtra = intent.getIntExtra("state", -1);
                    if (intExtra != 0) {
                        if (intExtra == 1) {
                            eyjVar = new eyi("HEADPHONES", now);
                        }
                        if (ewlVar != null) {
                        }
                    } else {
                        eyjVar = new eyj(now);
                    }
                    ndpVar = (ndp) fqfVar.a;
                    if (ndpVar.a instanceof eyj) {
                    }
                    ndpVar.a = eyjVar;
                    ewlVar = ndpVar.a;
                    if (ewlVar != null) {
                    }
                }
            }
            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                address = "UNKNOWN";
            } else {
                address = bluetoothDevice.getAddress();
            }
            if (intExtra2 != 0) {
                if (intExtra2 == 2) {
                    ogo.b(address);
                    eyjVar = new eyi(address, now);
                }
                if (ewlVar != null) {
                }
            } else {
                eyjVar = new eyj(now);
            }
            ndpVar = (ndp) fqfVar.a;
            if (ndpVar.a instanceof eyj) {
            }
            ndpVar.a = eyjVar;
            ewlVar = ndpVar.a;
            if (ewlVar != null) {
            }
        }
    }
}
