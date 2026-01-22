package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: elg  reason: default package */
/* loaded from: classes.dex */
public final class elg extends bjp implements elh {
    final /* synthetic */ emj a;

    public elg() {
        super("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback");
    }

    @Override // defpackage.elh
    public final void e(int i, boolean z) {
        if (!z) {
            ((lpe) ((lpe) emj.a.h()).j("com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl$1", "onClearDataResult", 44, "ClearDataPresenterImpl.java")).t("Unable to clear data for area: %d", i);
        }
        emp empVar = this.a.i;
        if (empVar != null) {
            empVar.a();
        }
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            boolean f = bjq.f(parcel);
            bjq.b(parcel);
            e(readInt, f);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elg(emj emjVar) {
        super("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback");
        this.a = emjVar;
    }
}
