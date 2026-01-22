package f;

import g.d;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private d.f f8596a = d.b.f8943a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private d.f f8597a = d.b.f8943a;

        public final h a() {
            h hVar = new h();
            hVar.b(this.f8597a);
            return hVar;
        }

        public final a b(d.f mediaType) {
            k.e(mediaType, "mediaType");
            this.f8597a = mediaType;
            return this;
        }
    }

    public final d.f a() {
        return this.f8596a;
    }

    public final void b(d.f fVar) {
        k.e(fVar, "<set-?>");
        this.f8596a = fVar;
    }
}
