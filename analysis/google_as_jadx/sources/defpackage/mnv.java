package defpackage;
/* compiled from: PG */
/* renamed from: mnv  reason: default package */
/* loaded from: classes.dex */
public abstract class mnv extends mnz implements mpl {
    public mnn i = mnn.a;

    public final mnn b() {
        mnn mnnVar = this.i;
        if (mnnVar.c) {
            this.i = mnnVar.clone();
        }
        return this.i;
    }

    public final void c(mnx mnxVar) {
        if (mnxVar.a == getDefaultInstanceForType()) {
            return;
        }
        throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }
}
