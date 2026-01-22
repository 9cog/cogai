package defpackage;
/* compiled from: PG */
/* renamed from: beo  reason: default package */
/* loaded from: classes.dex */
public final class beo implements bfi {
    public static final beo a = new beo();

    private beo() {
    }

    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        return Integer.valueOf(Math.round(bep.a(bflVar) * f));
    }
}
