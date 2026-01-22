package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: at  reason: default package */
/* loaded from: classes.dex */
public final class at implements Runnable {
    final /* synthetic */ bd a;
    private final /* synthetic */ int b;

    public at(bd bdVar, int i) {
        this.b = i;
        this.a = bdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ArrayList arrayList = this.a.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((az) arrayList.get(i)).a();
            }
            return;
        }
        this.a.ag(true);
    }

    public /* synthetic */ at(bd bdVar, int i, byte[] bArr) {
        this.b = i;
        this.a = bdVar;
    }
}
