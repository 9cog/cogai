package s;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final c f15222a;

    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfiguration f15223a;

        /* renamed from: b  reason: collision with root package name */
        private final List<f> f15224b;

        a(int i10, List<f> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, p.h(list), executor, stateCallback));
        }

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f15223a = sessionConfiguration;
            this.f15224b = Collections.unmodifiableList(p.i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // s.p.c
        public e a() {
            return e.b(this.f15223a.getInputConfiguration());
        }

        @Override // s.p.c
        public Executor b() {
            return this.f15223a.getExecutor();
        }

        @Override // s.p.c
        public CameraCaptureSession.StateCallback c() {
            return this.f15223a.getStateCallback();
        }

        @Override // s.p.c
        public Object d() {
            return this.f15223a;
        }

        @Override // s.p.c
        public void e(e eVar) {
            this.f15223a.setInputConfiguration((InputConfiguration) eVar.a());
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f15223a, ((a) obj).f15223a);
            }
            return false;
        }

        @Override // s.p.c
        public int f() {
            return this.f15223a.getSessionType();
        }

        @Override // s.p.c
        public List<f> g() {
            return this.f15224b;
        }

        @Override // s.p.c
        public void h(CaptureRequest captureRequest) {
            this.f15223a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f15223a.hashCode();
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final List<f> f15225a;

        /* renamed from: b  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f15226b;

        /* renamed from: c  reason: collision with root package name */
        private final Executor f15227c;

        /* renamed from: d  reason: collision with root package name */
        private final int f15228d;

        /* renamed from: e  reason: collision with root package name */
        private e f15229e = null;

        /* renamed from: f  reason: collision with root package name */
        private CaptureRequest f15230f = null;

        b(int i10, List<f> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f15228d = i10;
            this.f15225a = Collections.unmodifiableList(new ArrayList(list));
            this.f15226b = stateCallback;
            this.f15227c = executor;
        }

        @Override // s.p.c
        public e a() {
            return this.f15229e;
        }

        @Override // s.p.c
        public Executor b() {
            return this.f15227c;
        }

        @Override // s.p.c
        public CameraCaptureSession.StateCallback c() {
            return this.f15226b;
        }

        @Override // s.p.c
        public Object d() {
            return null;
        }

        @Override // s.p.c
        public void e(e eVar) {
            if (this.f15228d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f15229e = eVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f15229e, bVar.f15229e) && this.f15228d == bVar.f15228d && this.f15225a.size() == bVar.f15225a.size()) {
                    for (int i10 = 0; i10 < this.f15225a.size(); i10++) {
                        if (!this.f15225a.get(i10).equals(bVar.f15225a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // s.p.c
        public int f() {
            return this.f15228d;
        }

        @Override // s.p.c
        public List<f> g() {
            return this.f15225a;
        }

        @Override // s.p.c
        public void h(CaptureRequest captureRequest) {
            this.f15230f = captureRequest;
        }

        public int hashCode() {
            int hashCode = this.f15225a.hashCode() ^ 31;
            int i10 = (hashCode << 5) - hashCode;
            e eVar = this.f15229e;
            int hashCode2 = (eVar == null ? 0 : eVar.hashCode()) ^ i10;
            return this.f15228d ^ ((hashCode2 << 5) - hashCode2);
        }
    }

    /* loaded from: classes.dex */
    private interface c {
        e a();

        Executor b();

        CameraCaptureSession.StateCallback c();

        Object d();

        void e(e eVar);

        int f();

        List<f> g();

        void h(CaptureRequest captureRequest);
    }

    public p(int i10, List<f> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        this.f15222a = Build.VERSION.SDK_INT < 28 ? new b(i10, list, executor, stateCallback) : new a(i10, list, executor, stateCallback);
    }

    public static List<OutputConfiguration> h(List<f> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (f fVar : list) {
            arrayList.add((OutputConfiguration) fVar.h());
        }
        return arrayList;
    }

    static List<f> i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (OutputConfiguration outputConfiguration : list) {
            arrayList.add(f.i(outputConfiguration));
        }
        return arrayList;
    }

    public Executor a() {
        return this.f15222a.b();
    }

    public e b() {
        return this.f15222a.a();
    }

    public List<f> c() {
        return this.f15222a.g();
    }

    public int d() {
        return this.f15222a.f();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.f15222a.c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f15222a.equals(((p) obj).f15222a);
        }
        return false;
    }

    public void f(e eVar) {
        this.f15222a.e(eVar);
    }

    public void g(CaptureRequest captureRequest) {
        this.f15222a.h(captureRequest);
    }

    public int hashCode() {
        return this.f15222a.hashCode();
    }

    public Object j() {
        return this.f15222a.d();
    }
}
