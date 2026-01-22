package defpackage;
/* compiled from: PG */
/* renamed from: uy  reason: default package */
/* loaded from: classes.dex */
public final class uy implements Runnable {
    final /* synthetic */ bdx a;

    public uy(bdx bdxVar) {
        this.a = bdxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.a.a;
        if (obj != null) {
            ((ui) obj).b();
        }
    }
}
