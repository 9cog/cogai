package f7;

import f7.r;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public final class s implements l {

    /* renamed from: b  reason: collision with root package name */
    public static final s f8878b = new s(r.f8875a);

    /* renamed from: a  reason: collision with root package name */
    private final r f8879a;

    public s(r rVar) {
        this.f8879a = rVar;
    }

    @Override // f7.l
    public j a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        Object f10 = this.f8879a.f(byteBuffer);
        Object f11 = this.f8879a.f(byteBuffer);
        if (!(f10 instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new j((String) f10, f11);
    }

    @Override // f7.l
    public ByteBuffer b(Object obj) {
        r.a aVar = new r.a();
        aVar.write(0);
        this.f8879a.p(aVar, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // f7.l
    public ByteBuffer c(String str, String str2, Object obj, String str3) {
        r.a aVar = new r.a();
        aVar.write(1);
        this.f8879a.p(aVar, str);
        this.f8879a.p(aVar, str2);
        if (obj instanceof Throwable) {
            this.f8879a.p(aVar, r6.b.d((Throwable) obj));
        } else {
            this.f8879a.p(aVar, obj);
        }
        this.f8879a.p(aVar, str3);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // f7.l
    public ByteBuffer d(j jVar) {
        r.a aVar = new r.a();
        this.f8879a.p(aVar, jVar.f8863a);
        this.f8879a.p(aVar, jVar.f8864b);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    @Override // f7.l
    public ByteBuffer e(String str, String str2, Object obj) {
        r.a aVar = new r.a();
        aVar.write(1);
        this.f8879a.p(aVar, str);
        this.f8879a.p(aVar, str2);
        if (obj instanceof Throwable) {
            this.f8879a.p(aVar, r6.b.d((Throwable) obj));
        } else {
            this.f8879a.p(aVar, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.size());
        allocateDirect.put(aVar.a(), 0, aVar.size());
        return allocateDirect;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (r0 == 1) goto L8;
     */
    @Override // f7.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b10 = byteBuffer.get();
        if (b10 == 0) {
            Object f10 = this.f8879a.f(byteBuffer);
            if (!byteBuffer.hasRemaining()) {
                return f10;
            }
        }
        Object f11 = this.f8879a.f(byteBuffer);
        Object f12 = this.f8879a.f(byteBuffer);
        Object f13 = this.f8879a.f(byteBuffer);
        if ((f11 instanceof String) && ((f12 == null || (f12 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new e((String) f11, (String) f12, f13);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}
