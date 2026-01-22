package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dii  reason: default package */
/* loaded from: classes.dex */
public final class dii extends dis {
    final /* synthetic */ dit a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dii(dit ditVar, Context context, dki dkiVar, Optional optional, dir dirVar) {
        super(context, dkiVar, optional, dirVar, R.string.captions_drag_bar_hint, 2);
        this.a = ditVar;
    }

    @Override // defpackage.dis
    public final void a() {
        this.a.i.L();
        this.a.O();
        this.a.T();
    }

    @Override // defpackage.dis
    public final boolean b() {
        return this.a.g.w();
    }

    @Override // defpackage.dis
    public final boolean c() {
        return this.a.i.B();
    }
}
