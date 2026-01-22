package defpackage;

import com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase_Impl;
/* compiled from: PG */
/* renamed from: evv  reason: default package */
/* loaded from: classes.dex */
public final class evv extends ogp implements ofi {
    final /* synthetic */ CellDatabase_Impl a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evv(CellDatabase_Impl cellDatabase_Impl, int i) {
        super(0);
        this.b = i;
        this.a = cellDatabase_Impl;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return new eva(this.a);
                        }
                        return new euq(this.a);
                    }
                    return new euj(this.a);
                }
                return new ety(this.a);
            }
            return new etk(this.a);
        }
        return new etr(this.a);
    }
}
