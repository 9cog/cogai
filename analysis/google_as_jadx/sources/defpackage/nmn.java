package defpackage;

import android.os.Parcel;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nmn  reason: default package */
/* loaded from: classes.dex */
public final class nmn extends nmp {
    private final njc a;
    private final niy b;
    private final nxr c;

    public nmn(nlp nlpVar, int i, njc njcVar, niy niyVar, nxr nxrVar) {
        super(nlpVar, i, nxrVar);
        this.a = njcVar;
        this.b = niyVar;
        this.c = nxrVar;
    }

    @Override // defpackage.nmp
    protected final int a(Parcel parcel) {
        parcel.writeString(this.a.b);
        nmg.b(parcel, this.b);
        nxr.d(this.c);
        if (this.a.a.b()) {
            return 16;
        }
        return 0;
    }

    @Override // defpackage.nmp
    protected final int b(Parcel parcel) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(ngu nguVar) {
        this.b.d(nrh.b);
        long max = Math.max(0L, nguVar.b(TimeUnit.NANOSECONDS));
        this.b.f(nrh.b, Long.valueOf(max));
    }
}
