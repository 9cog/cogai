package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: nuu  reason: default package */
/* loaded from: classes.dex */
public final class nuu extends nij {
    static final boolean a = nrh.i("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST");
    public static final /* synthetic */ int b = 0;

    @Override // defpackage.nhy
    public final nii a(nia niaVar) {
        if (a) {
            return new nun(niaVar);
        }
        return new nut(niaVar);
    }

    @Override // defpackage.nij
    public final nje b(Map map) {
        Object nupVar;
        try {
            Boolean a2 = nsg.a(map, "shuffleAddressList");
            if (a) {
                nupVar = new nuj(a2);
            } else {
                nupVar = new nup(a2);
            }
            return new nje(nupVar);
        } catch (RuntimeException e) {
            return new nje(nkf.k.e(e).f("Failed parsing configuration for pick_first"));
        }
    }

    @Override // defpackage.nij
    public final String c() {
        return "pick_first";
    }

    @Override // defpackage.nij
    public final void d() {
    }

    @Override // defpackage.nij
    public final void e() {
    }
}
