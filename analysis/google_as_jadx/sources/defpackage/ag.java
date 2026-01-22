package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ag  reason: default package */
/* loaded from: classes.dex */
public final class ag extends am implements ty, tz, bx, by, ack, ny, om, ajg, bi, vz {
    final /* synthetic */ ah a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(ah ahVar) {
        super(ahVar, ahVar, new Handler());
        this.a = ahVar;
    }

    @Override // defpackage.abc
    public final aaz J() {
        return this.a.d;
    }

    @Override // defpackage.am, defpackage.aj
    public final View a(int i) {
        return this.a.findViewById(i);
    }

    @Override // defpackage.ajg
    public final chy au() {
        return this.a.au();
    }

    @Override // defpackage.ack
    public final bdx av() {
        return this.a.av();
    }

    @Override // defpackage.am, defpackage.aj
    public final boolean b() {
        Window window = this.a.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override // defpackage.am
    public final void c() {
        this.a.invalidateOptionsMenu();
    }

    @Override // defpackage.bi
    public final void d() {
    }
}
