package defpackage;

import com.google.android.apps.miphone.aiai.echo.persistence.EchoDatabase_Impl;
/* compiled from: PG */
/* renamed from: fch  reason: default package */
/* loaded from: classes.dex */
public final class fch extends ogp implements ofi {
    final /* synthetic */ EchoDatabase_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fch(EchoDatabase_Impl echoDatabase_Impl) {
        super(0);
        this.a = echoDatabase_Impl;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        return new fcr(this.a);
    }
}
