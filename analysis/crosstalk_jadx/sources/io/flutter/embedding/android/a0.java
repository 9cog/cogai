package io.flutter.embedding.android;

import android.view.KeyEvent;
import f7.c;
import io.flutter.embedding.android.b0;
import io.flutter.embedding.android.c0;
import io.flutter.embedding.android.w;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class a0 implements b0.d {

    /* renamed from: a  reason: collision with root package name */
    private final f7.c f9805a;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<Long, Long> f9806b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<Long, c0.e> f9807c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final b0.b f9808d = new b0.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9809a;

        static {
            int[] iArr = new int[w.b.values().length];
            f9809a = iArr;
            try {
                iArr[w.b.kDown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9809a[w.b.kUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9809a[w.b.kRepeat.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a0(f7.c cVar) {
        c0.e[] a10;
        this.f9805a = cVar;
        for (c0.e eVar : c0.a()) {
            this.f9807c.put(Long.valueOf(eVar.f9844c), eVar);
        }
    }

    private static w.b e(KeyEvent keyEvent) {
        boolean z9 = keyEvent.getRepeatCount() > 0;
        int action = keyEvent.getAction();
        if (action == 0) {
            return z9 ? w.b.kRepeat : w.b.kDown;
        } else if (action == 1) {
            return w.b.kUp;
        } else {
            throw new AssertionError("Unexpected event type");
        }
    }

    private Long f(KeyEvent keyEvent) {
        Long l10 = c0.f9836b.get(Long.valueOf(keyEvent.getKeyCode()));
        return l10 != null ? l10 : Long.valueOf(j(keyEvent.getKeyCode(), 73014444032L));
    }

    private Long g(KeyEvent keyEvent) {
        int scanCode;
        long scanCode2 = keyEvent.getScanCode();
        if (scanCode2 == 0) {
            scanCode = keyEvent.getKeyCode();
        } else {
            Long l10 = c0.f9835a.get(Long.valueOf(scanCode2));
            if (l10 != null) {
                return l10;
            }
            scanCode = keyEvent.getScanCode();
        }
        return Long.valueOf(j(scanCode, 73014444032L));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144 A[LOOP:2: B:69:0x013e->B:71:0x0144, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean i(KeyEvent keyEvent, b0.d.a aVar) {
        c0.d[] dVarArr;
        boolean z9;
        w.b bVar;
        String str;
        Iterator<Runnable> it;
        c0.e eVar;
        char charValue;
        if (keyEvent.getScanCode() == 0 && keyEvent.getKeyCode() == 0) {
            return false;
        }
        Long g10 = g(keyEvent);
        Long f10 = f(keyEvent);
        ArrayList<Runnable> arrayList = new ArrayList<>();
        for (c0.d dVar : c0.f9837c) {
            o(dVar, (keyEvent.getMetaState() & dVar.f9840a) != 0, f10.longValue(), g10.longValue(), keyEvent, arrayList);
        }
        for (c0.e eVar2 : this.f9807c.values()) {
            p(eVar2, (keyEvent.getMetaState() & eVar2.f9842a) != 0, f10.longValue(), keyEvent);
        }
        int action = keyEvent.getAction();
        if (action == 0) {
            z9 = true;
        } else if (action != 1) {
            return false;
        } else {
            z9 = false;
        }
        Long l10 = this.f9806b.get(g10);
        if (z9) {
            if (l10 != null) {
                if (keyEvent.getRepeatCount() > 0) {
                    bVar = w.b.kRepeat;
                    charValue = this.f9808d.a(keyEvent.getUnicodeChar()).charValue();
                    if (charValue != 0) {
                        str = "" + charValue;
                        if (bVar != w.b.kRepeat) {
                            r(g10, z9 ? f10 : null);
                        }
                        if (bVar == w.b.kDown && (eVar = this.f9807c.get(f10)) != null) {
                            eVar.f9845d = !eVar.f9845d;
                        }
                        w wVar = new w();
                        int source = keyEvent.getSource();
                        wVar.f9951f = source == 513 ? source != 1025 ? source != 16777232 ? source != 33554433 ? w.a.kKeyboard : w.a.kHdmi : w.a.kJoystick : w.a.kGamepad : w.a.kDirectionalPad;
                        wVar.f9946a = keyEvent.getEventTime();
                        wVar.f9947b = bVar;
                        wVar.f9949d = f10.longValue();
                        wVar.f9948c = g10.longValue();
                        wVar.f9952g = str;
                        wVar.f9950e = false;
                        wVar.f9951f = w.a.kKeyboard;
                        n(wVar, aVar);
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().run();
                        }
                        return true;
                    }
                } else {
                    q(false, l10, g10, keyEvent.getEventTime());
                }
            }
            bVar = w.b.kDown;
            charValue = this.f9808d.a(keyEvent.getUnicodeChar()).charValue();
            if (charValue != 0) {
            }
        } else if (l10 == null) {
            return false;
        } else {
            bVar = w.b.kUp;
        }
        str = null;
        if (bVar != w.b.kRepeat) {
        }
        if (bVar == w.b.kDown) {
            eVar.f9845d = !eVar.f9845d;
        }
        w wVar2 = new w();
        int source2 = keyEvent.getSource();
        wVar2.f9951f = source2 == 513 ? source2 != 1025 ? source2 != 16777232 ? source2 != 33554433 ? w.a.kKeyboard : w.a.kHdmi : w.a.kJoystick : w.a.kGamepad : w.a.kDirectionalPad;
        wVar2.f9946a = keyEvent.getEventTime();
        wVar2.f9947b = bVar;
        wVar2.f9949d = f10.longValue();
        wVar2.f9948c = g10.longValue();
        wVar2.f9952g = str;
        wVar2.f9950e = false;
        wVar2.f9951f = w.a.kKeyboard;
        n(wVar2, aVar);
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        return true;
    }

    private static long j(long j10, long j11) {
        return (j10 & 4294967295L) | j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(b0.d.a aVar, ByteBuffer byteBuffer) {
        Boolean bool = Boolean.FALSE;
        if (byteBuffer != null) {
            byteBuffer.rewind();
            if (byteBuffer.capacity() != 0) {
                bool = Boolean.valueOf(byteBuffer.get() != 0);
            }
        } else {
            r6.b.g("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
        }
        aVar.a(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(c0.c cVar, long j10, KeyEvent keyEvent) {
        q(false, Long.valueOf(cVar.f9839b), Long.valueOf(j10), keyEvent.getEventTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(c0.c cVar, KeyEvent keyEvent) {
        q(false, Long.valueOf(cVar.f9839b), Long.valueOf(cVar.f9838a), keyEvent.getEventTime());
    }

    private void n(w wVar, final b0.d.a aVar) {
        this.f9805a.d("flutter/keydata", wVar.a(), aVar == null ? null : new c.b() { // from class: io.flutter.embedding.android.x
            @Override // f7.c.b
            public final void a(ByteBuffer byteBuffer) {
                a0.k(b0.d.a.this, byteBuffer);
            }
        });
    }

    private void q(boolean z9, Long l10, Long l11, long j10) {
        w wVar = new w();
        wVar.f9946a = j10;
        wVar.f9947b = z9 ? w.b.kDown : w.b.kUp;
        wVar.f9949d = l10.longValue();
        wVar.f9948c = l11.longValue();
        wVar.f9952g = null;
        wVar.f9950e = true;
        wVar.f9951f = w.a.kKeyboard;
        if (l11.longValue() != 0 && l10.longValue() != 0) {
            if (!z9) {
                l10 = null;
            }
            r(l11, l10);
        }
        n(wVar, null);
    }

    @Override // io.flutter.embedding.android.b0.d
    public void a(KeyEvent keyEvent, b0.d.a aVar) {
        if (i(keyEvent, aVar)) {
            return;
        }
        q(true, 0L, 0L, 0L);
        aVar.a(true);
    }

    public Map<Long, Long> h() {
        return Collections.unmodifiableMap(this.f9806b);
    }

    void o(c0.d dVar, boolean z9, long j10, final long j11, final KeyEvent keyEvent, ArrayList<Runnable> arrayList) {
        c0.c[] cVarArr = dVar.f9841b;
        boolean[] zArr = new boolean[cVarArr.length];
        Boolean[] boolArr = new Boolean[cVarArr.length];
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            c0.c[] cVarArr2 = dVar.f9841b;
            boolean z11 = true;
            if (i10 >= cVarArr2.length) {
                break;
            }
            final c0.c cVar = cVarArr2[i10];
            boolean containsKey = this.f9806b.containsKey(Long.valueOf(cVar.f9838a));
            zArr[i10] = containsKey;
            if (cVar.f9839b == j10) {
                int i11 = a.f9809a[e(keyEvent).ordinal()];
                if (i11 == 1) {
                    boolArr[i10] = Boolean.FALSE;
                    if (!z9) {
                        arrayList.add(new Runnable() { // from class: io.flutter.embedding.android.y
                            @Override // java.lang.Runnable
                            public final void run() {
                                a0.this.l(cVar, j11, keyEvent);
                            }
                        });
                    }
                } else if (i11 == 2) {
                    boolArr[i10] = Boolean.valueOf(zArr[i10]);
                } else if (i11 == 3) {
                    if (!z9) {
                        arrayList.add(new Runnable() { // from class: io.flutter.embedding.android.z
                            @Override // java.lang.Runnable
                            public final void run() {
                                a0.this.m(cVar, keyEvent);
                            }
                        });
                    }
                    boolArr[i10] = Boolean.valueOf(zArr[i10]);
                }
                z10 = true;
            } else {
                if (!z10 && !containsKey) {
                    z11 = false;
                }
                z10 = z11;
            }
            i10++;
        }
        if (z9) {
            for (int i12 = 0; i12 < dVar.f9841b.length; i12++) {
                if (boolArr[i12] == null) {
                    if (z10) {
                        boolArr[i12] = Boolean.valueOf(zArr[i12]);
                    } else {
                        boolArr[i12] = Boolean.TRUE;
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                boolArr[0] = Boolean.TRUE;
            }
        } else {
            for (int i13 = 0; i13 < dVar.f9841b.length; i13++) {
                if (boolArr[i13] == null) {
                    boolArr[i13] = Boolean.FALSE;
                }
            }
        }
        for (int i14 = 0; i14 < dVar.f9841b.length; i14++) {
            if (zArr[i14] != boolArr[i14].booleanValue()) {
                c0.c cVar2 = dVar.f9841b[i14];
                q(boolArr[i14].booleanValue(), Long.valueOf(cVar2.f9839b), Long.valueOf(cVar2.f9838a), keyEvent.getEventTime());
            }
        }
    }

    void p(c0.e eVar, boolean z9, long j10, KeyEvent keyEvent) {
        if (eVar.f9844c == j10 || eVar.f9845d == z9) {
            return;
        }
        boolean z10 = !this.f9806b.containsKey(Long.valueOf(eVar.f9843b));
        if (z10) {
            eVar.f9845d = !eVar.f9845d;
        }
        q(z10, Long.valueOf(eVar.f9844c), Long.valueOf(eVar.f9843b), keyEvent.getEventTime());
        if (!z10) {
            eVar.f9845d = !eVar.f9845d;
        }
        q(!z10, Long.valueOf(eVar.f9844c), Long.valueOf(eVar.f9843b), keyEvent.getEventTime());
    }

    void r(Long l10, Long l11) {
        if (l11 != null) {
            if (this.f9806b.put(l10, l11) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (this.f9806b.remove(l10) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
