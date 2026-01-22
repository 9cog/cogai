package defpackage;
/* compiled from: PG */
/* renamed from: oap  reason: default package */
/* loaded from: classes.dex */
public class oap {
    public final nfx a;
    public final nfw b;

    public oap(nfx nfxVar, nfw nfwVar, char[] cArr) {
        this(nfxVar, nfwVar, (byte[]) null);
    }

    public static oap c(oao oaoVar, nfx nfxVar) {
        return oaoVar.a(nfxVar, nfw.a.d(oax.a, oav.ASYNC));
    }

    public oap(nfx nfxVar, nfw nfwVar, short[] sArr) {
        this(nfxVar, nfwVar, (byte[]) null);
    }

    public oap(nfx nfxVar, nfw nfwVar, boolean[] zArr) {
        this(nfxVar, nfwVar, (byte[]) null);
    }

    public oap(nfx nfxVar, nfw nfwVar, int[] iArr) {
        this(nfxVar, nfwVar, (byte[]) null);
    }

    protected oap(nfx nfxVar, nfw nfwVar, byte[] bArr) {
        this(nfxVar, nfwVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public oap(nfx nfxVar, nfw nfwVar) {
        a.x(nfxVar, "channel");
        this.a = nfxVar;
        this.b = nfwVar;
    }
}
