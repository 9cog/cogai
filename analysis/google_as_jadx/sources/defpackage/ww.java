package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ww  reason: default package */
/* loaded from: classes.dex */
public final class ww implements oib {
    final /* synthetic */ ViewGroup a;
    private final /* synthetic */ int b;

    public ww(ViewGroup viewGroup, int i) {
        this.b = i;
        this.a = viewGroup;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        if (this.b != 0) {
            return new wv(this.a);
        }
        return new wi(new ww(this.a, 1).a(), wu.a);
    }
}
