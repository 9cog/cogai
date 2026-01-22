package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mnz  reason: default package */
/* loaded from: classes.dex */
public abstract class mnz extends mmh {
    public static final /* synthetic */ int aB = 0;
    private static Map defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected mqj unknownFields = mqj.a;

    private static mnz checkMessageInitialized(mnz mnzVar) {
        if (mnzVar != null && !mnzVar.isInitialized()) {
            throw mnzVar.newUninitializedMessageException().a();
        }
        return mnzVar;
    }

    private int computeSerializedSize(mpz mpzVar) {
        if (mpzVar == null) {
            return mpt.a.b(this).a(this);
        }
        return mpzVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static moe emptyFloatList() {
        return mnp.b;
    }

    public static mof emptyIntList() {
        return moa.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static moi emptyLongList() {
        return mpa.a;
    }

    public static moo emptyProtobufList() {
        return mpu.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static mnz getDefaultInstance(Class cls) {
        mnz mnzVar = (mnz) defaultInstanceMap.get(cls);
        if (mnzVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mnzVar = (mnz) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (mnzVar == null) {
            mnzVar = ((mnz) mqo.g(cls)).getDefaultInstanceForType();
            if (mnzVar != null) {
                defaultInstanceMap.put(cls, mnzVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return mnzVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static moe mutableCopy(moe moeVar) {
        int size = moeVar.size();
        return moeVar.f(size + size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object newMessageInfo(mpk mpkVar, String str, Object[] objArr) {
        return new mpv(mpkVar, str, objArr);
    }

    public static mnx newRepeatedGeneratedExtension(mpk mpkVar, mpk mpkVar2, moc mocVar, int i, mqr mqrVar, boolean z, Class cls) {
        return new mnx(mpkVar, mpu.b, mpkVar2, new mnw(386458583, mqrVar, true));
    }

    public static mnx newSingularGeneratedExtension(mpk mpkVar, Object obj, mpk mpkVar2, moc mocVar, int i, mqr mqrVar, Class cls) {
        return new mnx(mpkVar, obj, mpkVar2, new mnw(i, mqrVar, false));
    }

    public static mnz parseFrom(mnz mnzVar, InputStream inputStream, mnl mnlVar) {
        mnz parsePartialFrom = parsePartialFrom(mnzVar, mnc.H(inputStream), mnlVar);
        checkMessageInitialized(parsePartialFrom);
        return parsePartialFrom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static mnz parsePartialFrom(mnz mnzVar, mnc mncVar, mnl mnlVar) {
        mnz newMutableInstance = mnzVar.newMutableInstance();
        try {
            mpz b = mpt.a.b(newMutableInstance);
            b.l(newMutableInstance, mnd.p(mncVar), mnlVar);
            b.g(newMutableInstance);
            return newMutableInstance;
        } catch (mor e) {
            if (e.a) {
                throw new mor(e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof mor) {
                throw ((mor) e2.getCause());
            }
            throw new mor(e2);
        } catch (mqh e3) {
            throw e3.a();
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof mor) {
                throw ((mor) e4.getCause());
            }
            throw e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void registerDefaultInstance(Class cls, mnz mnzVar) {
        mnzVar.markImmutable();
        defaultInstanceMap.put(cls, mnzVar);
    }

    public Object buildMessageInfo() {
        return dynamicMethod(mny.BUILD_MESSAGE_INFO, null, null);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        return mpt.a.b(this).b(this);
    }

    public final mns createBuilder() {
        return (mns) dynamicMethod(mny.NEW_BUILDER, null, null);
    }

    protected abstract Object dynamicMethod(mny mnyVar, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return mpt.a.b(this).j(this, (mnz) obj);
    }

    @Override // defpackage.mpl
    public final mnz getDefaultInstanceForType() {
        return (mnz) dynamicMethod(mny.GET_DEFAULT_INSTANCE, null, null);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // defpackage.mpk
    public final mpr getParserForType() {
        return (mpr) dynamicMethod(mny.GET_PARSER, null, null);
    }

    @Override // defpackage.mpk
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        if (getMemoizedHashCode() == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.mpl
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void makeImmutable() {
        mpt.a.b(this).g(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // defpackage.mpk
    public final mns newBuilderForType() {
        return (mns) dynamicMethod(mny.NEW_BUILDER, null, null);
    }

    public mnz newMutableInstance() {
        return (mnz) dynamicMethod(mny.NEW_MUTABLE_INSTANCE, null, null);
    }

    public void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    public void setMemoizedSerializedSize(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = i | (this.memoizedSerializedSize & Integer.MIN_VALUE);
            return;
        }
        throw new IllegalStateException(a.ak(i, "serialized size must be non-negative, was "));
    }

    @Override // defpackage.mpk
    public final mns toBuilder() {
        mns mnsVar = (mns) dynamicMethod(mny.NEW_BUILDER, null, null);
        mnsVar.q(this);
        return mnsVar;
    }

    public String toString() {
        String obj = super.toString();
        int i = mpm.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mpm.b(this, sb, 0);
        return sb.toString();
    }

    @Override // defpackage.mpk
    public void writeTo(mnh mnhVar) {
        mpz b = mpt.a.b(this);
        nzl nzlVar = mnhVar.f;
        if (nzlVar == null) {
            nzlVar = new nzl(mnhVar);
        }
        b.m(this, nzlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInitialized(mnz mnzVar, boolean z) {
        byte byteValue = ((Byte) mnzVar.dynamicMethod(mny.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean k = mpt.a.b(mnzVar).k(mnzVar);
        if (z) {
            mnzVar.dynamicMethod(mny.SET_MEMOIZED_IS_INITIALIZED, true != k ? null : mnzVar, null);
        }
        return k;
    }

    public final mns createBuilder(mnz mnzVar) {
        mns createBuilder = createBuilder();
        createBuilder.q(mnzVar);
        return createBuilder;
    }

    @Override // defpackage.mmh
    public int getSerializedSize(mpz mpzVar) {
        if (isMutable()) {
            int computeSerializedSize = computeSerializedSize(mpzVar);
            if (computeSerializedSize >= 0) {
                return computeSerializedSize;
            }
            throw new IllegalStateException(a.ak(computeSerializedSize, "serialized size must be non-negative, was "));
        } else if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        } else {
            int computeSerializedSize2 = computeSerializedSize(mpzVar);
            setMemoizedSerializedSize(computeSerializedSize2);
            return computeSerializedSize2;
        }
    }

    public static mof mutableCopy(mof mofVar) {
        int size = mofVar.size();
        return mofVar.f(size + size);
    }

    public static mnz parseFrom(mnz mnzVar, byte[] bArr) {
        int length = bArr.length;
        mnl mnlVar = mnl.a;
        mpt mptVar = mpt.a;
        mnz parsePartialFrom = parsePartialFrom(mnzVar, bArr, 0, length, mnl.a);
        checkMessageInitialized(parsePartialFrom);
        return parsePartialFrom;
    }

    public static moi mutableCopy(moi moiVar) {
        int size = moiVar.size();
        return moiVar.e(size + size);
    }

    public static moo mutableCopy(moo mooVar) {
        int size = mooVar.size();
        return mooVar.d(size + size);
    }

    public static mnz parseFrom(mnz mnzVar, byte[] bArr, mnl mnlVar) {
        mnz parsePartialFrom = parsePartialFrom(mnzVar, bArr, 0, bArr.length, mnlVar);
        checkMessageInitialized(parsePartialFrom);
        return parsePartialFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static mnz parsePartialFrom(mnz mnzVar, byte[] bArr, int i, int i2, mnl mnlVar) {
        if (i2 == 0) {
            return mnzVar;
        }
        mnz newMutableInstance = mnzVar.newMutableInstance();
        try {
            mpz b = mpt.a.b(newMutableInstance);
            b.i(newMutableInstance, bArr, i, i + i2, new mmn(mnlVar));
            b.g(newMutableInstance);
            return newMutableInstance;
        } catch (IOException e) {
            if (e.getCause() instanceof mor) {
                throw ((mor) e.getCause());
            }
            throw new mor(e);
        } catch (IndexOutOfBoundsException unused) {
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (mor e2) {
            if (e2.a) {
                throw new mor(e2);
            }
            throw e2;
        } catch (mqh e3) {
            throw e3.a();
        }
    }
}
