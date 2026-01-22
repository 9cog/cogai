package q5;

import java.sql.Timestamp;
import java.util.Date;
import k5.x;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f14047a;

    /* renamed from: b  reason: collision with root package name */
    public static final n5.d<? extends Date> f14048b;

    /* renamed from: c  reason: collision with root package name */
    public static final n5.d<? extends Date> f14049c;

    /* renamed from: d  reason: collision with root package name */
    public static final x f14050d;

    /* renamed from: e  reason: collision with root package name */
    public static final x f14051e;

    /* renamed from: f  reason: collision with root package name */
    public static final x f14052f;

    /* loaded from: classes.dex */
    class a extends n5.d<java.sql.Date> {
        a(Class cls) {
            super(cls);
        }
    }

    /* loaded from: classes.dex */
    class b extends n5.d<Timestamp> {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z9;
        x xVar;
        try {
            Class.forName("java.sql.Date");
            z9 = true;
        } catch (ClassNotFoundException unused) {
            z9 = false;
        }
        f14047a = z9;
        if (z9) {
            f14048b = new a(java.sql.Date.class);
            f14049c = new b(Timestamp.class);
            f14050d = q5.a.f14041b;
            f14051e = q5.b.f14043b;
            xVar = c.f14045b;
        } else {
            xVar = null;
            f14048b = null;
            f14049c = null;
            f14050d = null;
            f14051e = null;
        }
        f14052f = xVar;
    }
}
