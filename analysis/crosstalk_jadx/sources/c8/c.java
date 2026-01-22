package c8;

import java.io.Serializable;
import kotlin.jvm.internal.g;
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: e  reason: collision with root package name */
    public static final a f5914e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private static final c f5915f = t7.b.f15585a.b();

    /* loaded from: classes.dex */
    public static final class a extends c implements Serializable {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @Override // c8.c
        public int b() {
            return c.f5915f.b();
        }

        @Override // c8.c
        public int c(int i10) {
            return c.f5915f.c(i10);
        }
    }

    public abstract int b();

    public abstract int c(int i10);
}
