package defpackage;

import j$.util.stream.Stream;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lun  reason: default package */
/* loaded from: classes.dex */
public final class lun extends luq {
    public final /* synthetic */ Stream a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lun(Stream stream, Function function, Function function2, Stream stream2) {
        super(stream, function, function2);
        this.a = stream2;
    }

    @Override // defpackage.luq
    public final Stream a() {
        return this.a;
    }
}
