package defpackage;
/* compiled from: PG */
/* renamed from: nee  reason: default package */
/* loaded from: classes.dex */
public final class nee implements ned, nco {
    public final Object a;

    private nee(Object obj) {
        this.a = obj;
    }

    public static ned b(Object obj) {
        if (obj != null) {
            return new nee(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        return this.a;
    }
}
