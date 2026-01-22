package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hlc  reason: default package */
/* loaded from: classes.dex */
public final class hlc implements Runnable {
    final /* synthetic */ hle a;

    public hlc(hle hleVar) {
        this.a = hleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f.b(new his(4));
    }
}
