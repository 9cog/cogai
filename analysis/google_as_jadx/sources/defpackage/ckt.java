package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ckt  reason: default package */
/* loaded from: classes.dex */
public final class ckt extends bjp implements cku {
    final /* synthetic */ clp a;

    public ckt() {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsLanguageResourcesDeletionErrorListener");
    }

    @Override // defpackage.cku
    public final void e() {
        this.a.a();
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            e();
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckt(clp clpVar) {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsLanguageResourcesDeletionErrorListener");
        this.a = clpVar;
    }
}
