package defpackage;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nyb  reason: default package */
/* loaded from: classes.dex */
public abstract class nyb implements Runnable {
    final /* synthetic */ nyc b;

    public nyb(nyc nycVar) {
        this.b = nycVar;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.b.f != null) {
                a();
                return;
            }
            throw new IOException("Unable to perform write due to unavailable sink.");
        } catch (Exception e) {
            this.b.c.a(e);
        }
    }
}
