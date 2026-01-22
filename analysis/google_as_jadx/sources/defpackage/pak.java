package defpackage;

import j$.util.Objects;
import j$.util.stream.BaseStream;
import j$.util.stream.Stream;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: pak  reason: default package */
/* loaded from: classes.dex */
public final class pak implements Closeable {
    public final BaseStream a;

    public pak(BaseStream baseStream) {
        this.a = (BaseStream) Objects.requireNonNull(baseStream, "delegate");
    }

    public static pak a(Stream stream) {
        if (stream != null) {
            return new pak(stream);
        }
        return a(Stream.CC.empty());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.a.close();
    }
}
