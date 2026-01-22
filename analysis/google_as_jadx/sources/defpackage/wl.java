package defpackage;

import android.content.ContentProviderClient;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SubMenu;
import android.view.View;
import android.view.WindowInsets;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: wl  reason: default package */
/* loaded from: classes.dex */
public class wl {
    public static void A(bdx bdxVar) {
        odo odoVar = new odo((byte[]) null);
        aih l = bdxVar.l("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (l.m()) {
            try {
                odoVar.add(l.e(0));
            } catch (Throwable th) {
                l.j();
                throw th;
            }
        }
        l.j();
        for (String str : obr.M(odoVar)) {
            if (ogy.Q(str, "room_fts_content_sync_")) {
                wp.x(bdxVar, "DROP TRIGGER IF EXISTS ".concat(String.valueOf(str)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void i(View view) {
        view.requestApplyInsets();
    }

    public static boolean j(MotionEvent motionEvent, int i) {
        if ((motionEvent.getSource() & i) == i) {
            return true;
        }
        return false;
    }

    public static boolean k(vy vyVar, KeyEvent keyEvent) {
        if (vyVar == null) {
            return false;
        }
        return vyVar.bi(keyEvent);
    }

    public static Object l(Class cls) {
        String str;
        String str2;
        ogo.e(cls, "klass");
        Package r0 = cls.getPackage();
        if (r0 != null) {
            str = r0.getName();
        } else {
            str = null;
        }
        String canonicalName = cls.getCanonicalName();
        ogo.b(canonicalName);
        if (str == null) {
            str = "";
        }
        if (str.length() != 0) {
            canonicalName = canonicalName.substring(str.length() + 1);
            ogo.d(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String concat = String.valueOf(ogy.L(canonicalName, '.', '_')).concat("_Impl");
        try {
            if (str.length() == 0) {
                str2 = concat;
            } else {
                str2 = str + '.' + concat;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            ogo.c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            return cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + concat + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot access the constructor ".concat(String.valueOf(cls.getCanonicalName())), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Failed to create an instance of ".concat(String.valueOf(cls.getCanonicalName())), e3);
        }
    }

    public static Object m(agp agpVar, boolean z, oei oeiVar) {
        oek oekVar;
        oeo plus;
        if (agpVar.t()) {
            aha ahaVar = (aha) oeiVar.e().get(aha.c);
            if (ahaVar == null || (oekVar = ahaVar.a) == null || (plus = agpVar.l().plus(oekVar)) == null) {
                if (z) {
                    oeo oeoVar = agpVar.c;
                    if (oeoVar == null) {
                        ogo.h("transactionContext");
                        return null;
                    }
                    return oeoVar;
                }
                return agpVar.l();
            }
            return plus;
        }
        return ((oqt) agpVar.m()).a;
    }

    public static Object n(agp agpVar, boolean z, boolean z2, oft oftVar) {
        agpVar.n();
        agpVar.o();
        return ogl.t(new aiq(agpVar, z, z2, oftVar, (oei) null, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1 A[PHI: r0 
      PHI: (r0v9 java.lang.Object) = (r0v8 java.lang.Object), (r0v12 java.lang.Object), (r0v1 java.lang.Object) binds: [B:25:0x0078, B:32:0x00ae, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object o(agp agpVar, boolean z, boolean z2, oft oftVar, oei oeiVar) {
        air airVar;
        int i;
        oft oftVar2;
        boolean z3;
        boolean z4;
        Object obj;
        if (oeiVar instanceof air) {
            airVar = (air) oeiVar;
            int i2 = airVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                airVar.f = i2 - Integer.MIN_VALUE;
                air airVar2 = airVar;
                Object obj2 = airVar2.e;
                Object obj3 = oeq.a;
                i = airVar2.f;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            boolean z5 = airVar2.d;
                            boolean z6 = airVar2.c;
                            Object obj4 = airVar2.b;
                            obj = airVar2.a;
                            obr.k(obj2);
                            z3 = z5;
                            z4 = z6;
                            oftVar2 = obj4;
                            aiq aiqVar = new aiq((oei) null, (agp) obj, z4, z3, oftVar2, 0);
                            airVar2.a = null;
                            airVar2.b = null;
                            airVar2.f = 3;
                            obj2 = ogo.u((oeo) obj2, aiqVar, airVar2);
                            if (obj2 != obj3) {
                                return obj3;
                            }
                            return obj2;
                        }
                    }
                    obr.k(obj2);
                    return obj2;
                }
                obr.k(obj2);
                if (agpVar.t() && agpVar.v() && agpVar.u()) {
                    ofx aitVar = new ait(z2, z, agpVar, null, oftVar, 0);
                    airVar2.f = 1;
                    obj2 = agpVar.x(aitVar, airVar2);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                } else {
                    airVar2.a = agpVar;
                    airVar2.b = oftVar;
                    airVar2.c = z;
                    airVar2.d = z2;
                    airVar2.f = 2;
                    Object m = m(agpVar, z2, airVar2);
                    if (m == obj3) {
                        return obj3;
                    }
                    oftVar2 = oftVar;
                    z3 = z2;
                    z4 = z;
                    obj2 = m;
                    obj = agpVar;
                    aiq aiqVar2 = new aiq((oei) null, (agp) obj, z4, z3, oftVar2, 0);
                    airVar2.a = null;
                    airVar2.b = null;
                    airVar2.f = 3;
                    obj2 = ogo.u((oeo) obj2, aiqVar2, airVar2);
                    if (obj2 != obj3) {
                    }
                }
            }
        }
        airVar = new air(oeiVar);
        air airVar22 = airVar;
        Object obj22 = airVar22.e;
        Object obj32 = oeq.a;
        i = airVar22.f;
        if (i == 0) {
        }
    }

    public static Cursor p(agp agpVar, ajt ajtVar, boolean z) {
        int i;
        ogo.e(ajtVar, "sqLiteQuery");
        ogo.e(ajtVar, "query");
        agpVar.n();
        agpVar.o();
        Cursor a = agpVar.e().b().a(ajtVar);
        if (z && (a instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) a;
            int count = abstractWindowedCursor.getCount();
            if (abstractWindowedCursor.hasWindow()) {
                i = abstractWindowedCursor.getWindow().getNumRows();
            } else {
                i = count;
            }
            if (i < count) {
                ogo.e(a, "c");
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(a.getColumnNames(), a.getCount());
                    while (a.moveToNext()) {
                        Object[] objArr = new Object[a.getColumnCount()];
                        int columnCount = a.getColumnCount();
                        for (int i2 = 0; i2 < columnCount; i2++) {
                            int type = a.getType(i2);
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 2) {
                                        if (type != 3) {
                                            if (type == 4) {
                                                objArr[i2] = a.getBlob(i2);
                                            } else {
                                                throw new IllegalStateException();
                                            }
                                        } else {
                                            objArr[i2] = a.getString(i2);
                                        }
                                    } else {
                                        objArr[i2] = Double.valueOf(a.getDouble(i2));
                                    }
                                } else {
                                    objArr[i2] = Long.valueOf(a.getLong(i2));
                                }
                            } else {
                                objArr[i2] = null;
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    ogl.B(a, null);
                    return matrixCursor;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ogl.B(a, th);
                        throw th2;
                    }
                }
            }
            return a;
        }
        return a;
    }

    public static void q(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalStateException(str);
    }

    public static void r(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void s(Object obj) {
        obj.getClass();
    }

    public static void t(Object obj) {
        obj.getClass();
    }

    public static void u(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static Object v(ExecutorService executorService, Callable callable, int i) {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw e;
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }

    public static vh[] w(List list) {
        return (vh[]) list.get(0);
    }

    public static /* synthetic */ List x(Object[] objArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Objects.requireNonNull(objArr[0]));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static void y(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    public static Bundle z(ocb... ocbVarArr) {
        Bundle bundle = new Bundle(ocbVarArr.length);
        for (ocb ocbVar : ocbVarArr) {
            String str = (String) ocbVar.a;
            Object obj = ocbVar.b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                ogo.b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str, (Serializable) obj);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else if (obj instanceof SizeF) {
                bundle.putSizeF(str, (SizeF) obj);
            } else {
                throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
            }
        }
        return bundle;
    }

    public View a(MenuItem menuItem) {
        throw null;
    }

    public void b(SubMenu subMenu) {
        throw null;
    }

    public boolean c() {
        throw null;
    }

    public boolean d() {
        throw null;
    }

    public boolean e() {
        throw null;
    }

    public boolean f() {
        throw null;
    }

    public void g(pac pacVar) {
        throw null;
    }
}
