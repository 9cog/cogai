package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ckg  reason: default package */
/* loaded from: classes.dex */
public final class ckg extends bjp implements ckh {
    final /* synthetic */ clm a;

    public ckg() {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadFinishedListener");
    }

    @Override // defpackage.ckh
    public final void e(String str) {
        char c;
        try {
            clm clmVar = this.a;
            int hashCode = str.hashCode();
            int i = 2;
            if (hashCode != -1149187101) {
                if (hashCode != -1031784143) {
                    if (hashCode == -368591510 && str.equals("FAILURE")) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (str.equals("CANCELLED")) {
                        c = 2;
                    }
                    c = 65535;
                }
            } else {
                if (str.equals("SUCCESS")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        i = 3;
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
            } else {
                i = 1;
            }
            clmVar.a(i);
        } catch (IllegalArgumentException e) {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$7", "onDownloadFinished", 763, "RemoteLanguageManagerImpl.java")).v("Couldn't update listener with download result '%s'", str);
        }
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String readString = parcel.readString();
            bjq.b(parcel);
            e(readString);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckg(clm clmVar) {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadFinishedListener");
        this.a = clmVar;
    }
}
