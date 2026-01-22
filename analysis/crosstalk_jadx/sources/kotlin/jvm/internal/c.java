package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class c implements f8.b, Serializable {
    public static final Object NO_RECEIVER = a.f11453e;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient f8.b reflected;
    private final String signature;

    /* loaded from: classes.dex */
    private static class a implements Serializable {

        /* renamed from: e  reason: collision with root package name */
        private static final a f11453e = new a();

        private a() {
        }
    }

    public c() {
        this(NO_RECEIVER);
    }

    protected c(Object obj) {
        this(obj, null, null, null, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(Object obj, Class cls, String str, String str2, boolean z9) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z9;
    }

    @Override // f8.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // f8.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public f8.b compute() {
        f8.b bVar = this.reflected;
        if (bVar == null) {
            f8.b computeReflected = computeReflected();
            this.reflected = computeReflected;
            return computeReflected;
        }
        return bVar;
    }

    protected abstract f8.b computeReflected();

    @Override // f8.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public f8.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? u.c(cls) : u.b(cls);
    }

    @Override // f8.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f8.b getReflected() {
        f8.b compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new x7.b();
    }

    @Override // f8.b
    public f8.i getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // f8.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // f8.b
    public f8.j getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // f8.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // f8.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // f8.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // f8.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
