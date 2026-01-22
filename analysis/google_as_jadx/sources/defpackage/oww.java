package defpackage;

import java.io.IOException;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: oww  reason: default package */
/* loaded from: classes.dex */
public final class oww extends IOException {
    public final ovo a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oww(ovo ovoVar) {
        super("stream was reset: ".concat(String.valueOf(ovoVar)));
        ogo.e(ovoVar, "errorCode");
        Objects.toString(ovoVar);
        this.a = ovoVar;
    }
}
