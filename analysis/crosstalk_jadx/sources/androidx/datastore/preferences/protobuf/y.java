package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.r0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.y;
import androidx.datastore.preferences.protobuf.y.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public abstract class y<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected o1 unknownFields = o1.e();
    protected int memoizedSerializedSize = -1;

    /* loaded from: classes.dex */
    public static abstract class a<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0044a<MessageType, BuilderType> {

        /* renamed from: e  reason: collision with root package name */
        private final MessageType f4016e;

        /* renamed from: f  reason: collision with root package name */
        protected MessageType f4017f;

        /* renamed from: g  reason: collision with root package name */
        protected boolean f4018g = false;

        /* JADX INFO: Access modifiers changed from: protected */
        public a(MessageType messagetype) {
            this.f4016e = messagetype;
            this.f4017f = (MessageType) messagetype.u(f.NEW_MUTABLE_INSTANCE);
        }

        private void A(MessageType messagetype, MessageType messagetype2) {
            c1.a().e(messagetype).a(messagetype, messagetype2);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* renamed from: t */
        public final MessageType build() {
            MessageType m10 = m();
            if (m10.k()) {
                return m10;
            }
            throw a.AbstractC0044a.r(m10);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* renamed from: u */
        public MessageType m() {
            if (this.f4018g) {
                return this.f4017f;
            }
            this.f4017f.C();
            this.f4018g = true;
            return this.f4017f;
        }

        /* renamed from: v */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) c().i();
            buildertype.z(m());
            return buildertype;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void w() {
            if (this.f4018g) {
                MessageType messagetype = (MessageType) this.f4017f.u(f.NEW_MUTABLE_INSTANCE);
                A(messagetype, this.f4017f);
                this.f4017f = messagetype;
                this.f4018g = false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        /* renamed from: x */
        public MessageType c() {
            return this.f4016e;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0044a
        /* renamed from: y */
        public BuilderType p(MessageType messagetype) {
            return z(messagetype);
        }

        public BuilderType z(MessageType messagetype) {
            w();
            A(this.f4017f, messagetype);
            return this;
        }
    }

    /* loaded from: classes.dex */
    protected static class b<T extends y<T, ?>> extends androidx.datastore.preferences.protobuf.b<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f4019b;

        public b(T t9) {
            this.f4019b = t9;
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        /* renamed from: g */
        public T b(i iVar, p pVar) {
            return (T) y.H(this.f4019b, iVar, pVar);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends y<MessageType, BuilderType> implements s0 {
        protected u<d> extensions = u.h();

        /* JADX INFO: Access modifiers changed from: package-private */
        public u<d> K() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.s0
        public /* bridge */ /* synthetic */ r0 c() {
            return super.c();
        }

        @Override // androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.r0
        public /* bridge */ /* synthetic */ r0.a d() {
            return super.d();
        }

        @Override // androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.r0
        public /* bridge */ /* synthetic */ r0.a i() {
            return super.i();
        }
    }

    /* loaded from: classes.dex */
    static final class d implements u.b<d> {

        /* renamed from: e  reason: collision with root package name */
        final a0.d<?> f4020e;

        /* renamed from: f  reason: collision with root package name */
        final int f4021f;

        /* renamed from: g  reason: collision with root package name */
        final t1.b f4022g;

        /* renamed from: h  reason: collision with root package name */
        final boolean f4023h;

        /* renamed from: i  reason: collision with root package name */
        final boolean f4024i;

        @Override // androidx.datastore.preferences.protobuf.u.b
        public int d() {
            return this.f4021f;
        }

        @Override // java.lang.Comparable
        /* renamed from: g */
        public int compareTo(d dVar) {
            return this.f4021f - dVar.f4021f;
        }

        @Override // androidx.datastore.preferences.protobuf.u.b
        public boolean h() {
            return this.f4023h;
        }

        public a0.d<?> i() {
            return this.f4020e;
        }

        @Override // androidx.datastore.preferences.protobuf.u.b
        public t1.b j() {
            return this.f4022g;
        }

        @Override // androidx.datastore.preferences.protobuf.u.b
        public t1.c s() {
            return this.f4022g.g();
        }

        @Override // androidx.datastore.preferences.protobuf.u.b
        public boolean t() {
            return this.f4024i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.u.b
        public r0.a v(r0.a aVar, r0 r0Var) {
            return ((a) aVar).z((y) r0Var);
        }
    }

    /* loaded from: classes.dex */
    public static class e<ContainingType extends r0, Type> extends n<ContainingType, Type> {

        /* renamed from: a  reason: collision with root package name */
        final r0 f4025a;

        /* renamed from: b  reason: collision with root package name */
        final d f4026b;

        public t1.b a() {
            return this.f4026b.j();
        }

        public r0 b() {
            return this.f4025a;
        }

        public int c() {
            return this.f4026b.d();
        }

        public boolean d() {
            return this.f4026b.f4023h;
        }
    }

    /* loaded from: classes.dex */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object A(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends y<T, ?>> boolean B(T t9, boolean z9) {
        byte byteValue = ((Byte) t9.u(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d10 = c1.a().e(t9).d(t9);
        if (z9) {
            t9.v(f.SET_MEMOIZED_IS_INITIALIZED, d10 ? t9 : null);
        }
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> a0.i<E> D(a0.i<E> iVar) {
        int size = iVar.size();
        return iVar.i(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object F(r0 r0Var, String str, Object[] objArr) {
        return new e1(r0Var, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends y<T, ?>> T G(T t9, InputStream inputStream) {
        return (T) s(H(t9, i.f(inputStream), p.b()));
    }

    static <T extends y<T, ?>> T H(T t9, i iVar, p pVar) {
        T t10 = (T) t9.u(f.NEW_MUTABLE_INSTANCE);
        try {
            g1 e10 = c1.a().e(t10);
            e10.b(t10, j.Q(iVar), pVar);
            e10.c(t10);
            return t10;
        } catch (IOException e11) {
            if (e11.getCause() instanceof b0) {
                throw ((b0) e11.getCause());
            }
            throw new b0(e11.getMessage()).i(t10);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof b0) {
                throw ((b0) e12.getCause());
            }
            throw e12;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends y<?, ?>> void I(Class<T> cls, T t9) {
        defaultInstanceMap.put(cls, t9);
    }

    private static <T extends y<T, ?>> T s(T t9) {
        if (t9 == null || t9.k()) {
            return t9;
        }
        throw t9.o().a().i(t9);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> a0.i<E> x() {
        return d1.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends y<?, ?>> T y(Class<T> cls) {
        y<?, ?> yVar = defaultInstanceMap.get(cls);
        if (yVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (yVar == null) {
            yVar = (T) ((y) r1.i(cls)).c();
            if (yVar == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, yVar);
        }
        return (T) yVar;
    }

    protected void C() {
        c1.a().e(this).c(this);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* renamed from: E */
    public final BuilderType i() {
        return (BuilderType) u(f.NEW_BUILDER);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* renamed from: J */
    public final BuilderType d() {
        BuilderType buildertype = (BuilderType) u(f.NEW_BUILDER);
        buildertype.z(this);
        return buildertype;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    int b() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (c().getClass().isInstance(obj)) {
            return c1.a().e(this).f(this, (y) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public int f() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = c1.a().e(this).g(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void h(k kVar) {
        c1.a().e(this).e(this, l.P(kVar));
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int i11 = c1.a().e(this).i(this);
        this.memoizedHashCode = i11;
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public final z0<MessageType> j() {
        return (z0) u(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    public final boolean k() {
        return B(this, true);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    void p(int i10) {
        this.memoizedSerializedSize = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object r() {
        return u(f.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType t() {
        return (BuilderType) u(f.NEW_BUILDER);
    }

    public String toString() {
        return t0.e(this, super.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object u(f fVar) {
        return w(fVar, null, null);
    }

    protected Object v(f fVar, Object obj) {
        return w(fVar, obj, null);
    }

    protected abstract Object w(f fVar, Object obj, Object obj2);

    @Override // androidx.datastore.preferences.protobuf.s0
    /* renamed from: z */
    public final MessageType c() {
        return (MessageType) u(f.GET_DEFAULT_INSTANCE);
    }
}
