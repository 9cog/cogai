package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: oyg  reason: default package */
/* loaded from: classes.dex */
public final class oyg implements ozi {
    final /* synthetic */ oyh a;
    final /* synthetic */ ozi b;

    public oyg(oyh oyhVar, ozi oziVar) {
        this.a = oyhVar;
        this.b = oziVar;
    }

    @Override // defpackage.ozi
    public final /* synthetic */ ozk a() {
        return this.a;
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        oyh oyhVar = this.a;
        oyhVar.e();
        try {
            long b = this.b.b(oyjVar, j);
            if (!oyhVar.f()) {
                return b;
            }
            throw oyhVar.d(null);
        } catch (IOException e) {
            if (oyhVar.f()) {
                throw oyhVar.d(e);
            }
            throw e;
        } finally {
            oyhVar.f();
        }
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        oyh oyhVar = this.a;
        oyhVar.e();
        try {
            this.b.close();
            if (!oyhVar.f()) {
                return;
            }
            throw oyhVar.d(null);
        } catch (IOException e) {
            if (oyhVar.f()) {
                throw oyhVar.d(e);
            }
        } finally {
            oyhVar.f();
        }
    }

    public final String toString() {
        return "AsyncTimeout.source(" + this.b + ")";
    }
}
