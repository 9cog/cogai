package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: inp  reason: default package */
/* loaded from: classes.dex */
public final class inp implements ima {
    public final Map a;
    public lgq b = ino.o;
    public byte[] c;
    public boolean d;

    public inp(Map map) {
        this.a = map;
    }

    @Override // defpackage.ima
    public final /* bridge */ /* synthetic */ ima a() {
        ina.o(this.d);
        return new inp(inq.d(this.a));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.d) {
            for (Map.Entry entry : this.a.entrySet()) {
                ((inl) entry.getValue()).close();
            }
        }
        this.d = true;
    }
}
