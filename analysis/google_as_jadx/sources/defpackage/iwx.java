package defpackage;

import android.media.AudioFormat;
/* compiled from: PG */
/* renamed from: iwx  reason: default package */
/* loaded from: classes.dex */
public final class iwx implements ixb {
    private final ixb a;
    private iww b;

    public iwx(ixb ixbVar) {
        this.a = ixbVar;
    }

    @Override // defpackage.ixb
    public final synchronized ixa a(AudioFormat audioFormat) {
        iww iwwVar = this.b;
        if (iwwVar != null) {
            if (iwwVar.j()) {
                if (((iwv) iwwVar.a).a.getFormat().equals(audioFormat)) {
                    this.b.h();
                    return this.b;
                }
                this.b.g();
                this.b = null;
            } else {
                iwwVar.i();
                this.b = null;
            }
        }
        iww iwwVar2 = new iww(this.a.a(audioFormat));
        this.b = iwwVar2;
        return iwwVar2;
    }

    @Override // defpackage.ixb
    public final synchronized void b() {
        synchronized (this) {
            iww iwwVar = this.b;
            if (iwwVar != null) {
                iwwVar.g();
                this.b = null;
            }
        }
    }
}
