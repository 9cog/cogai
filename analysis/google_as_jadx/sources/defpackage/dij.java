package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dij  reason: default package */
/* loaded from: classes.dex */
public final class dij extends dis {
    final /* synthetic */ dit a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dij(dit ditVar, Context context, dki dkiVar, Optional optional, dir dirVar) {
        super(context, dkiVar, optional, dirVar, R.string.captions_live_transcribe_launch_hint, 1);
        this.a = ditVar;
    }

    @Override // defpackage.dis
    public final void a() {
        this.a.i.P();
        this.a.O();
        this.a.T();
    }

    @Override // defpackage.dis
    public final boolean b() {
        return this.a.g.v();
    }

    @Override // defpackage.dis
    public final boolean c() {
        return this.a.i.E();
    }
}
