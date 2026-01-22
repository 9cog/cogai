package defpackage;

import android.view.contentcapture.DataRemovalRequest;
/* compiled from: PG */
/* renamed from: hbq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hbq implements Runnable {
    public final /* synthetic */ hbv a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hbq(hbv hbvVar, Object obj, int i) {
        this.c = i;
        this.a = hbvVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            ((hcl) this.a.b.a()).h((pac) this.b);
        } else {
            ((hcl) this.a.b.a()).b(((DataRemovalRequest) this.b).getPackageName());
        }
    }
}
