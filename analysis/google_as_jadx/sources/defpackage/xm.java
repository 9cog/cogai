package defpackage;

import android.view.WindowInsets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: xm  reason: default package */
/* loaded from: classes.dex */
public class xm {
    public xm() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i) {
        int statusBars;
        int i2 = 0;
        for (int i3 = 1; i3 <= 256; i3 += i3) {
            if ((i & i3) != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 4) {
                            if (i3 != 8) {
                                if (i3 != 16) {
                                    if (i3 != 32) {
                                        if (i3 != 64) {
                                            if (i3 == 128) {
                                                statusBars = WindowInsets.Type.displayCutout();
                                            }
                                        } else {
                                            statusBars = WindowInsets.Type.tappableElement();
                                        }
                                    } else {
                                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                                    }
                                } else {
                                    statusBars = WindowInsets.Type.systemGestures();
                                }
                            } else {
                                statusBars = WindowInsets.Type.ime();
                            }
                        } else {
                            statusBars = WindowInsets.Type.captionBar();
                        }
                    } else {
                        statusBars = WindowInsets.Type.navigationBars();
                    }
                } else {
                    statusBars = WindowInsets.Type.statusBars();
                }
                i2 |= statusBars;
            }
        }
        return i2;
    }

    public static Object b(agp agpVar, oeo oeoVar, ofx ofxVar, oei oeiVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
        cancellableContinuationImpl.q();
        try {
            Executor executor = agpVar.e;
            if (executor == null) {
                ogo.h("internalTransactionExecutor");
                executor = null;
            }
            executor.execute(new agr(oeoVar, cancellableContinuationImpl, agpVar, ofxVar));
        } catch (RejectedExecutionException e) {
            cancellableContinuationImpl.A(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object a = cancellableContinuationImpl.a();
        if (a == oeq.a) {
            ogl.F(oeiVar);
        }
        return a;
    }

    public static apa d(Map map) {
        apa apaVar = new apa(map);
        yf.h(apaVar);
        return apaVar;
    }

    public static void e(Map map, Map map2) {
        Object[] objArr;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            ogo.e(str, "key");
            if (value == null) {
                value = null;
            } else {
                int i = ogx.a;
                ogj ogjVar = new ogj(value.getClass());
                if (!ogo.i(ogjVar, new ogj(Boolean.TYPE)) && !ogo.i(ogjVar, new ogj(Byte.TYPE)) && !ogo.i(ogjVar, new ogj(Integer.TYPE)) && !ogo.i(ogjVar, new ogj(Long.TYPE)) && !ogo.i(ogjVar, new ogj(Float.TYPE)) && !ogo.i(ogjVar, new ogj(Double.TYPE)) && !ogo.i(ogjVar, new ogj(String.class)) && !ogo.i(ogjVar, new ogj(Boolean[].class)) && !ogo.i(ogjVar, new ogj(Byte[].class)) && !ogo.i(ogjVar, new ogj(Integer[].class)) && !ogo.i(ogjVar, new ogj(Long[].class)) && !ogo.i(ogjVar, new ogj(Float[].class)) && !ogo.i(ogjVar, new ogj(Double[].class)) && !ogo.i(ogjVar, new ogj(String[].class))) {
                    int i2 = 0;
                    if (ogo.i(ogjVar, new ogj(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        int length = zArr.length;
                        String str2 = apb.a;
                        objArr = new Boolean[length];
                        while (i2 < length) {
                            objArr[i2] = Boolean.valueOf(zArr[i2]);
                            i2++;
                        }
                    } else if (ogo.i(ogjVar, new ogj(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        int length2 = bArr.length;
                        String str3 = apb.a;
                        objArr = new Byte[length2];
                        while (i2 < length2) {
                            objArr[i2] = Byte.valueOf(bArr[i2]);
                            i2++;
                        }
                    } else if (ogo.i(ogjVar, new ogj(int[].class))) {
                        int[] iArr = (int[]) value;
                        int length3 = iArr.length;
                        String str4 = apb.a;
                        objArr = new Integer[length3];
                        while (i2 < length3) {
                            objArr[i2] = Integer.valueOf(iArr[i2]);
                            i2++;
                        }
                    } else if (ogo.i(ogjVar, new ogj(long[].class))) {
                        long[] jArr = (long[]) value;
                        int length4 = jArr.length;
                        String str5 = apb.a;
                        objArr = new Long[length4];
                        while (i2 < length4) {
                            objArr[i2] = Long.valueOf(jArr[i2]);
                            i2++;
                        }
                    } else if (ogo.i(ogjVar, new ogj(float[].class))) {
                        float[] fArr = (float[]) value;
                        int length5 = fArr.length;
                        String str6 = apb.a;
                        objArr = new Float[length5];
                        while (i2 < length5) {
                            objArr[i2] = Float.valueOf(fArr[i2]);
                            i2++;
                        }
                    } else if (ogo.i(ogjVar, new ogj(double[].class))) {
                        double[] dArr = (double[]) value;
                        int length6 = dArr.length;
                        String str7 = apb.a;
                        objArr = new Double[length6];
                        while (i2 < length6) {
                            objArr[i2] = Double.valueOf(dArr[i2]);
                            i2++;
                        }
                    } else {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + ogjVar);
                    }
                    value = objArr;
                }
            }
            map2.put(str, value);
        }
    }

    public static void f(String str, String str2, Map map) {
        map.put(str, str2);
    }

    public static aow g(boolean z, axv axvVar, apu apuVar, boolean z2, Set set) {
        return new aow(axvVar, apuVar, true, z, z2, false, -1L, -1L, obr.ax(set));
    }

    public static Executor h(boolean z) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new aou(z));
        ogo.d(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    public void c(ajm ajmVar) {
        throw null;
    }

    public xm(char[] cArr) {
    }
}
