package defpackage;

import android.content.Intent;
import android.telecom.Call;
import com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl.CIS;
/* compiled from: PG */
/* renamed from: ddl  reason: default package */
/* loaded from: classes.dex */
public final class ddl extends Call.Callback {
    final /* synthetic */ CIS a;

    public ddl(CIS cis) {
        this.a = cis;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // android.telecom.Call.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStateChanged(Call call, int i) {
        lgq lgqVar;
        Integer valueOf;
        ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 220, "CIS.java")).t("TelecomCallCallback.onStateChanged(): New state: %d", i);
        int i2 = 7;
        if (i == 3) {
            i = 7;
        }
        if (i == 4) {
            this.a.e.add(call);
            if (this.a.e.size() > 1) {
                ((lpe) ((lpe) CIS.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 234, "CIS.java")).s("TelecomCallCallback.onStateChanged(): active call exists, skipping");
                return;
            }
        } else if (i == 7) {
            if (!this.a.e.remove(call)) {
                ((lpe) ((lpe) CIS.a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 240, "CIS.java")).s("TelecomCallCallback.onStateChanged(): call is not in active calls list");
                return;
            }
            if (!this.a.e.isEmpty()) {
                ((lpe) ((lpe) CIS.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 246, "CIS.java")).s("TelecomCallCallback.onStateChanged(): active call exists, skipping");
                return;
            }
            lgqVar = ddn.a;
            valueOf = Integer.valueOf(i2);
            if (lgqVar.contains(valueOf)) {
                ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 252, "CIS.java")).t("TelecomCallCallback.onStateChanged(): Notifying IPC listeners on new state: %d", i2);
                CIS cis = this.a;
                Intent intent = new Intent("com.google.android.apps.miphone.aiai.captions.INCALL_SERVICE_CALL_STATE_ACTION");
                intent.setPackage(cis.c);
                intent.putExtra("extra_call_state", i2);
                cis.f.sendBroadcast(intent);
            }
            if (!ddp.a.contains(valueOf)) {
                ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS$TelecomCallCallback", "onStateChanged", 258, "CIS.java")).t("TelecomCallCallback.onStateChanged(): Notifying local listener on new state: %d", i2);
                this.a.g.a(i2);
                return;
            }
            return;
        }
        i2 = i;
        lgqVar = ddn.a;
        valueOf = Integer.valueOf(i2);
        if (lgqVar.contains(valueOf)) {
        }
        if (!ddp.a.contains(valueOf)) {
        }
    }
}
