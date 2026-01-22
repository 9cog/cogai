package defpackage;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hrz  reason: default package */
/* loaded from: classes.dex */
public final class hrz implements Serializable, hsc {
    private static final TimeUnit a = TimeUnit.MINUTES;
    private static final long serialVersionUID = 0;

    @Override // defpackage.hsc
    public final int a() {
        return 1;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return hsc.class;
    }

    @Override // defpackage.hsc
    public final int b() {
        return 1000;
    }

    @Override // defpackage.hsc
    public final int c() {
        return 1;
    }

    @Override // defpackage.hsc
    public final int d() {
        return 1;
    }

    @Override // defpackage.hsc
    public final int e() {
        return 1000;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsc) {
            hsc hscVar = (hsc) obj;
            hscVar.d();
            hscVar.e();
            hscVar.a();
            hscVar.b();
            hscVar.c();
            hscVar.f();
            if (a.equals(hscVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hsc
    public final long f() {
        return 1L;
    }

    @Override // defpackage.hsc
    public final TimeUnit g() {
        return a;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (a.hashCode() ^ (-810573619)) - 1944263094;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.android.libraries.concurrent.monitoring.ThreadMonitoringConfiguration()";
    }
}
