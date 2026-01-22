package q2;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import k2.o;
import k2.t;
import l2.m;
import r2.x;
import t2.b;
/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: f  reason: collision with root package name */
    private static final Logger f12775f = Logger.getLogger(t.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final x f12776a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f12777b;

    /* renamed from: c  reason: collision with root package name */
    private final l2.e f12778c;

    /* renamed from: d  reason: collision with root package name */
    private final s2.d f12779d;

    /* renamed from: e  reason: collision with root package name */
    private final t2.b f12780e;

    public c(Executor executor, l2.e eVar, x xVar, s2.d dVar, t2.b bVar) {
        this.f12777b = executor;
        this.f12778c = eVar;
        this.f12776a = xVar;
        this.f12779d = dVar;
        this.f12780e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(o oVar, k2.i iVar) {
        this.f12779d.A(oVar, iVar);
        this.f12776a.b(oVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final o oVar, i2.h hVar, k2.i iVar) {
        try {
            m a10 = this.f12778c.a(oVar.b());
            if (a10 == null) {
                String format = String.format("Transport backend '%s' is not registered", oVar.b());
                f12775f.warning(format);
                hVar.a(new IllegalArgumentException(format));
                return;
            }
            final k2.i b10 = a10.b(iVar);
            this.f12780e.g(new b.a() { // from class: q2.b
                @Override // t2.b.a
                public final Object a() {
                    Object d10;
                    d10 = c.this.d(oVar, b10);
                    return d10;
                }
            });
            hVar.a(null);
        } catch (Exception e10) {
            Logger logger = f12775f;
            logger.warning("Error scheduling event " + e10.getMessage());
            hVar.a(e10);
        }
    }

    @Override // q2.e
    public void a(final o oVar, final k2.i iVar, final i2.h hVar) {
        this.f12777b.execute(new Runnable() { // from class: q2.a
            @Override // java.lang.Runnable
            public final void run() {
                c.this.e(oVar, hVar, iVar);
            }
        });
    }
}
