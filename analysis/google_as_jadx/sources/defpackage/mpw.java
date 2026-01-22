package defpackage;

import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: mpw  reason: default package */
/* loaded from: classes.dex */
final class mpw extends mmt {
    final mpx a;
    mmv b = b();
    final /* synthetic */ mpy c;

    public mpw(mpy mpyVar) {
        this.c = mpyVar;
        this.a = new mpx(mpyVar);
    }

    private final mmv b() {
        mpx mpxVar = this.a;
        if (mpxVar.hasNext()) {
            return mpxVar.next().iterator();
        }
        return null;
    }

    @Override // defpackage.mmv
    public final byte a() {
        mmv mmvVar = this.b;
        if (mmvVar != null) {
            byte a = mmvVar.a();
            if (!this.b.hasNext()) {
                this.b = b();
            }
            return a;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }
}
