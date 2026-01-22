package i8;

import java.io.Closeable;
import q7.g;
/* loaded from: classes.dex */
public abstract class g1 extends g0 implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final a f9724g = new a(null);

    /* loaded from: classes.dex */
    public static final class a extends q7.b<g0, g1> {

        /* renamed from: i8.g1$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0139a extends kotlin.jvm.internal.l implements y7.l<g.b, g1> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0139a f9725e = new C0139a();

            C0139a() {
                super(1);
            }

            @Override // y7.l
            /* renamed from: a */
            public final g1 invoke(g.b bVar) {
                if (bVar instanceof g1) {
                    return (g1) bVar;
                }
                return null;
            }
        }

        private a() {
            super(g0.f9722f, C0139a.f9725e);
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
