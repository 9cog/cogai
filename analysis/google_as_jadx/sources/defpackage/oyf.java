package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: oyf  reason: default package */
/* loaded from: classes.dex */
public final class oyf implements ozg {
    final /* synthetic */ oyh a;
    final /* synthetic */ ozg b;

    public oyf(oyh oyhVar, ozg ozgVar) {
        this.a = oyhVar;
        this.b = ozgVar;
    }

    @Override // defpackage.ozg
    public final /* synthetic */ ozk a() {
        return this.a;
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        nxl.v(oyjVar.b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                ozd ozdVar = oyjVar.a;
                ogo.b(ozdVar);
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += ozdVar.c - ozdVar.b;
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        ozdVar = ozdVar.f;
                        ogo.b(ozdVar);
                    }
                }
                oyh oyhVar = this.a;
                ozg ozgVar = this.b;
                oyhVar.e();
                try {
                    ozgVar.bV(oyjVar, j2);
                    if (!oyhVar.f()) {
                        j -= j2;
                    } else {
                        throw oyhVar.d(null);
                    }
                } catch (IOException e) {
                    if (oyhVar.f()) {
                        throw oyhVar.d(e);
                    }
                    throw e;
                } finally {
                    oyhVar.f();
                }
            } else {
                return;
            }
        }
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        oyh oyhVar = this.a;
        oyhVar.e();
        try {
            this.b.flush();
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
        return "AsyncTimeout.sink(" + this.b + ")";
    }
}
