package defpackage;

import com.google.android.apps.miphone.astrea.http.api.proto.UnrecognizedUrlException;
import j$.util.Optional;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: hfn  reason: default package */
/* loaded from: classes.dex */
public final class hfn {
    public long a = 0;
    public final /* synthetic */ hfp b;

    public hfn(hfp hfpVar) {
        this.b = hfpVar;
    }

    public final void a(Throwable th) {
        URL url;
        url = this.b.url;
        ((lnz) ((lnz) ((lnz) hfp.a.g()).i(th)).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onClientError", 233, "AstreaHttpConnection.java")).v("Client-side error while downloading from url='%s'", url);
        this.b.h();
    }

    public final void b(Throwable th) {
        URL url;
        Optional of;
        Optional empty;
        URL url2;
        url = this.b.url;
        ((lnz) ((lnz) ((lnz) hfp.a.g()).i(th)).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onError", 208, "AstreaHttpConnection.java")).v("Service error while downloading from url='%s'", url);
        lob lobVar = hes.a;
        niy a = nkf.a(th);
        if (a != null && a.b(hes.b) != null) {
            of = Optional.of((mvf) a.b(hes.b));
        } else {
            nkf d = nkf.d(th);
            if (nkc.UNKNOWN.equals(d.n)) {
                of = Optional.empty();
            } else {
                String str = d.o;
                mns createBuilder = mvf.a.createBuilder();
                int i = d.n.r;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar = createBuilder.b;
                ((mvf) mnzVar).b = i;
                String ax = hgz.ax(str);
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                ((mvf) createBuilder.b).c = ax;
                of = Optional.of((mvf) createBuilder.m());
            }
        }
        if (of.isPresent()) {
            Object obj = of.get();
            UnrecognizedUrlException defaultInstance = UnrecognizedUrlException.getDefaultInstance();
            mpr parserForType = defaultInstance.getParserForType();
            String valueOf = String.valueOf(defaultInstance.getClass().getCanonicalName());
            Iterator it = ((mvf) obj).d.iterator();
            while (true) {
                if (it.hasNext()) {
                    String concat = "type.googleapis.com/".concat(valueOf);
                    mmm mmmVar = (mmm) it.next();
                    if (mmmVar.b.equals(concat)) {
                        try {
                            empty = Optional.of(parserForType.d(mmmVar.c));
                            break;
                        } catch (mor e) {
                            ((lnz) ((lnz) ((lnz) hes.a.g()).i(e)).j("com/google/android/apps/miphone/astrea/grpc/GrpcStatusProto", "findDetail", 89, "GrpcStatusProto.java")).v("Failed to parse %s.", concat);
                            empty = Optional.empty();
                        }
                    }
                } else {
                    empty = Optional.empty();
                    break;
                }
            }
            if (empty.isPresent()) {
                ((lnz) ((lnz) hfp.a.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onError", 217, "AstreaHttpConnection.java")).s("Found unrecognized url exception - setting failure as non-retriable.");
                hfp hfpVar = this.b;
                url2 = hfpVar.url;
                hfpVar.b.set(new iyf(String.format("Connection failed for url=[%s]", url2), th));
            }
        }
        hfp hfpVar2 = this.b;
        a.r(hfpVar2.b, new IOException(th));
        this.b.g.countDown();
        this.b.h();
    }
}
