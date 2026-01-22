package defpackage;

import java.io.Closeable;
import java.io.Flushable;
/* compiled from: PG */
/* renamed from: ozg  reason: default package */
/* loaded from: classes.dex */
public interface ozg extends Closeable, Flushable {
    ozk a();

    void bV(oyj oyjVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
