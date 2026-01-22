package defpackage;
/* compiled from: PG */
/* renamed from: mjw  reason: default package */
/* loaded from: classes.dex */
public final class mjw {
    public static final lgy a;
    public final kzi b;
    public final boolean c;
    public final mpe d;

    static {
        mke[] values;
        lgu lguVar = new lgu();
        for (mke mkeVar : mke.values()) {
            lguVar.h(Integer.valueOf(mkeVar.c), mkeVar);
        }
        a = lguVar.b();
    }

    public mjw(mpe mpeVar, kzi kziVar, boolean z) {
        this.d = mpeVar;
        this.b = kziVar;
        this.c = z;
    }
}
