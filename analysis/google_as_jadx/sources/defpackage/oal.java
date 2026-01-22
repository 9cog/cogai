package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: oal  reason: default package */
/* loaded from: classes.dex */
public final class oal implements nja {
    private static final ThreadLocal a = new ThreadLocal();
    private final mpr b;
    private final mpk c;

    public oal(mpk mpkVar) {
        a.x(mpkVar, "defaultInstance cannot be null");
        this.c = mpkVar;
        this.b = mpkVar.getParserForType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nja
    public final /* bridge */ /* synthetic */ InputStream a(Object obj) {
        return new oak(obj, this.b);
    }

    @Override // defpackage.nja
    public final /* bridge */ /* synthetic */ Object b(InputStream inputStream) {
        byte[] bArr;
        if (inputStream instanceof oak) {
            oak oakVar = (oak) inputStream;
            if (oakVar.b == this.b) {
                try {
                    mpk mpkVar = oakVar.a;
                    if (mpkVar == null) {
                        throw new IllegalStateException("message not available");
                    }
                    return mpkVar;
                } catch (IllegalStateException unused) {
                }
            }
        }
        try {
            mnc mncVar = null;
            if (inputStream instanceof nhu) {
                int available = inputStream.available();
                if (available > 0 && available <= 4194304) {
                    ThreadLocal threadLocal = a;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < available) {
                        bArr = new byte[available];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = available;
                    while (i > 0) {
                        int read = inputStream.read(bArr, available - i, i);
                        if (read == -1) {
                            break;
                        }
                        i -= read;
                    }
                    if (i == 0) {
                        mncVar = mnc.K(bArr, available);
                    } else {
                        int i2 = available - i;
                        throw new RuntimeException("size inaccurate: " + available + " != " + i2);
                    }
                } else if (available == 0) {
                    return this.c;
                }
            }
            if (mncVar == null) {
                mncVar = mnc.H(inputStream);
            }
            mncVar.c = Integer.MAX_VALUE;
            try {
                Object f = this.b.f(mncVar, oam.a);
                try {
                    mncVar.z(0);
                    return f;
                } catch (mor e) {
                    throw e;
                }
            } catch (mor e2) {
                throw new nki(nkf.j.f("Invalid protobuf byte sequence").e(e2));
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
