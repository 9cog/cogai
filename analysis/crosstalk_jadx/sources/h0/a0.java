package h0;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: n  reason: collision with root package name */
    private static final String f9387n;

    /* renamed from: o  reason: collision with root package name */
    private static final String f9388o;

    /* renamed from: p  reason: collision with root package name */
    private static final String f9389p;

    /* renamed from: q  reason: collision with root package name */
    private static final String f9390q;

    /* renamed from: r  reason: collision with root package name */
    private static final float[] f9391r;

    /* renamed from: s  reason: collision with root package name */
    private static final FloatBuffer f9392s;

    /* renamed from: t  reason: collision with root package name */
    private static final float[] f9393t;

    /* renamed from: u  reason: collision with root package name */
    private static final FloatBuffer f9394u;

    /* renamed from: v  reason: collision with root package name */
    private static final a f9395v;

    /* renamed from: c  reason: collision with root package name */
    private Thread f9398c;

    /* renamed from: f  reason: collision with root package name */
    private EGLConfig f9401f;

    /* renamed from: h  reason: collision with root package name */
    private Surface f9403h;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f9396a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    final Map<Surface, a> f9397b = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private EGLDisplay f9399d = EGL14.EGL_NO_DISPLAY;

    /* renamed from: e  reason: collision with root package name */
    private EGLContext f9400e = EGL14.EGL_NO_CONTEXT;

    /* renamed from: g  reason: collision with root package name */
    private EGLSurface f9402g = EGL14.EGL_NO_SURFACE;

    /* renamed from: i  reason: collision with root package name */
    private int f9404i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f9405j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f9406k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f9407l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f9408m = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class a {
        static a d(EGLSurface eGLSurface, int i10, int i11) {
            return new b(eGLSurface, i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract EGLSurface a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int c();
    }

    static {
        Locale locale = Locale.US;
        f9387n = String.format(locale, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f9388o = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f9389p = String.format(locale, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nvoid main() {\n    gl_FragColor = texture2D(%s, %s);\n}\n", "vTextureCoord", "sTexture", "sTexture", "vTextureCoord");
        f9390q = String.format(locale, "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorTransform = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorTransform * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  outColor = vec4(yuvToRgb(srcYuv), 1.0);\n}", "sTexture", "vTextureCoord", "sTexture", "vTextureCoord");
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f9391r = fArr;
        f9392s = h(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f9393t = fArr2;
        f9394u = h(fArr2);
        f9395v = a.d(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    private void A(EGLSurface eGLSurface) {
        w0.h.k(this.f9399d);
        w0.h.k(this.f9400e);
        if (!EGL14.eglMakeCurrent(this.f9399d, eGLSurface, eGLSurface, this.f9400e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    private static int B(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }

    private void E() {
        int i10 = this.f9405j;
        if (i10 != -1) {
            GLES20.glDeleteProgram(i10);
            this.f9405j = -1;
        }
        if (!Objects.equals(this.f9399d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f9399d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (a aVar : this.f9397b.values()) {
                if (!Objects.equals(aVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f9399d, aVar.a())) {
                    a("eglDestroySurface");
                }
            }
            this.f9397b.clear();
            if (!Objects.equals(this.f9402g, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f9399d, this.f9402g);
                this.f9402g = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f9400e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f9399d, this.f9400e);
                this.f9400e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f9399d);
            this.f9399d = EGL14.EGL_NO_DISPLAY;
        }
        this.f9401f = null;
        this.f9405j = -1;
        this.f9406k = -1;
        this.f9407l = -1;
        this.f9408m = -1;
        this.f9404i = -1;
        this.f9403h = null;
        this.f9398c = null;
    }

    private void F(Surface surface, boolean z9) {
        if (this.f9403h == surface) {
            this.f9403h = null;
            A(this.f9402g);
        }
        a remove = z9 ? this.f9397b.remove(surface) : this.f9397b.put(surface, f9395v);
        if (remove == null || remove == f9395v) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f9399d, remove.a());
        } catch (RuntimeException e10) {
            x.r0.l("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    private void I(ByteBuffer byteBuffer, Size size, float[] fArr) {
        w0.h.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        w0.h.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int r9 = r();
        GLES20.glActiveTexture(33985);
        c("glActiveTexture");
        GLES20.glBindTexture(3553, r9);
        c("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        c("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int q10 = q();
        GLES20.glBindFramebuffer(36160, q10);
        c("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r9, 0);
        c("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        c("glActiveTexture");
        GLES20.glBindTexture(36197, this.f9404i);
        c("glBindTexture");
        this.f9403h = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        GLES20.glUniformMatrix4fv(this.f9406k, 1, false, fArr, 0);
        c("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        c("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        c("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        p(r9);
        o(q10);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f9404i);
    }

    private void K() {
        GLES20.glUseProgram(this.f9405j);
        c("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f9404i);
        GLES20.glEnableVertexAttribArray(this.f9407l);
        c("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f9407l, 2, 5126, false, 0, (Buffer) f9392s);
        c("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.f9408m);
        c("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f9408m, 2, 5126, false, 0, (Buffer) f9394u);
        c("glVertexAttribPointer");
    }

    private static void a(String str) {
        try {
            b(str);
        } catch (IllegalStateException e10) {
            x.r0.d("OpenGlRenderer", e10.toString(), e10);
        }
    }

    private static void b(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    private static void c(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
    }

    private void d() {
        w0.h.n(this.f9398c == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    private void e(boolean z9) {
        w0.h.n(z9 == this.f9396a.get(), z9 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    private static void f(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalStateException("Unable to locate '" + str + "' in program");
    }

    private void g(x.z zVar) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f9399d = eglGetDisplay;
        if (Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f9399d, iArr, 0, iArr, 1)) {
            this.f9399d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        int i10 = zVar.d() ? 10 : 8;
        int[] iArr2 = {12324, i10, 12323, i10, 12322, i10, 12321, zVar.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, zVar.d() ? 64 : 4, 12610, !zVar.d(), 12339, 5, 12344};
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f9399d, iArr2, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        int[] iArr3 = new int[3];
        iArr3[0] = 12440;
        iArr3[1] = zVar.d() ? 3 : 2;
        iArr3[2] = 12344;
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.f9399d, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr3, 0);
        b("eglCreateContext");
        this.f9401f = eGLConfig;
        this.f9400e = eglCreateContext;
        int[] iArr4 = new int[1];
        EGL14.eglQueryContext(this.f9399d, eglCreateContext, 12440, iArr4, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr4[0]);
    }

    public static FloatBuffer h(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    private a i(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f9399d;
            EGLConfig eGLConfig = this.f9401f;
            Objects.requireNonNull(eGLConfig);
            EGLConfig eGLConfig2 = eGLConfig;
            EGLSurface n10 = n(eGLDisplay, eGLConfig, surface);
            Size u9 = u(n10);
            return a.d(n10, u9.getWidth(), u9.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            x.r0.l("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    private static EGLSurface j(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        b("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            return eglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    private void k(x.z zVar, e0 e0Var) {
        int i10;
        int i11;
        int i12;
        try {
            i12 = z(35633, zVar.d() ? f9388o : f9387n);
            try {
                int x9 = x(zVar, e0Var);
                try {
                    int glCreateProgram = GLES20.glCreateProgram();
                    try {
                        c("glCreateProgram");
                        GLES20.glAttachShader(glCreateProgram, i12);
                        c("glAttachShader");
                        GLES20.glAttachShader(glCreateProgram, x9);
                        c("glAttachShader");
                        GLES20.glLinkProgram(glCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 1) {
                            this.f9405j = glCreateProgram;
                            return;
                        }
                        throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(glCreateProgram));
                    } catch (IllegalArgumentException | IllegalStateException e10) {
                        i10 = x9;
                        e = e10;
                        i11 = glCreateProgram;
                        if (i12 != -1) {
                            GLES20.glDeleteShader(i12);
                        }
                        if (i10 != -1) {
                            GLES20.glDeleteShader(i10);
                        }
                        if (i11 != -1) {
                            GLES20.glDeleteProgram(i11);
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException | IllegalStateException e11) {
                    i11 = -1;
                    i10 = x9;
                    e = e11;
                }
            } catch (IllegalArgumentException | IllegalStateException e12) {
                e = e12;
                i10 = -1;
                i11 = -1;
            }
        } catch (IllegalArgumentException | IllegalStateException e13) {
            e = e13;
            i10 = -1;
            i11 = -1;
            i12 = -1;
        }
    }

    private void l() {
        EGLDisplay eGLDisplay = this.f9399d;
        EGLConfig eGLConfig = this.f9401f;
        Objects.requireNonNull(eGLConfig);
        this.f9402g = j(eGLDisplay, eGLConfig, 1, 1);
    }

    private void m() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        c("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        c("glBindTexture " + i10);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        c("glTexParameter");
        this.f9404i = i10;
    }

    private static EGLSurface n(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        b("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    private static void o(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        c("glDeleteFramebuffers");
    }

    private static void p(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        c("glDeleteTextures");
    }

    private static int q() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        c("glGenFramebuffers");
        return iArr[0];
    }

    private static int r() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        c("glGenTextures");
        return iArr[0];
    }

    private String s(x.z zVar) {
        e(false);
        try {
            g(zVar);
            l();
            A(this.f9402g);
            String glGetString = GLES20.glGetString(7939);
            return glGetString != null ? glGetString : "";
        } catch (IllegalStateException e10) {
            x.r0.l("OpenGlRenderer", "Failed to get GL extensions: " + e10.getMessage(), e10);
            return "";
        } finally {
            E();
        }
    }

    private a t(Surface surface) {
        w0.h.n(this.f9397b.containsKey(surface), "The surface is not registered.");
        a aVar = this.f9397b.get(surface);
        Objects.requireNonNull(aVar);
        return aVar;
    }

    private Size u(EGLSurface eGLSurface) {
        return new Size(B(this.f9399d, eGLSurface, 12375), B(this.f9399d, eGLSurface, 12374));
    }

    private int x(x.z zVar, e0 e0Var) {
        if (e0Var == e0.f9429a) {
            return z(35632, zVar.d() ? f9390q : f9389p);
        }
        try {
            String a10 = e0Var.a("sTexture", "vTextureCoord");
            if (a10 != null && a10.contains("vTextureCoord") && a10.contains("sTexture")) {
                return z(35632, a10);
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException("Unable to compile fragment shader", th);
        }
    }

    private void y() {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f9405j, "aPosition");
        this.f9407l = glGetAttribLocation;
        f(glGetAttribLocation, "aPosition");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.f9405j, "aTextureCoord");
        this.f9408m = glGetAttribLocation2;
        f(glGetAttribLocation2, "aTextureCoord");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.f9405j, "uTexMatrix");
        this.f9406k = glGetUniformLocation;
        f(glGetUniformLocation, "uTexMatrix");
    }

    private static int z(int i10, String str) {
        int glCreateShader = GLES20.glCreateShader(i10);
        c("glCreateShader type=" + i10);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        x.r0.k("OpenGlRenderer", "Could not compile shader: " + str);
        GLES20.glDeleteShader(glCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + GLES20.glGetShaderInfoLog(glCreateShader));
    }

    public void C(Surface surface) {
        e(true);
        d();
        if (this.f9397b.containsKey(surface)) {
            return;
        }
        this.f9397b.put(surface, f9395v);
    }

    public void D() {
        if (this.f9396a.getAndSet(false)) {
            d();
            E();
        }
    }

    public void G(long j10, float[] fArr, Surface surface) {
        e(true);
        d();
        a t9 = t(surface);
        if (t9 == f9395v) {
            t9 = i(surface);
            if (t9 == null) {
                return;
            }
            this.f9397b.put(surface, t9);
        }
        if (surface != this.f9403h) {
            A(t9.a());
            this.f9403h = surface;
            GLES20.glViewport(0, 0, t9.c(), t9.b());
            GLES20.glScissor(0, 0, t9.c(), t9.b());
        }
        GLES20.glUniformMatrix4fv(this.f9406k, 1, false, fArr, 0);
        c("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        c("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f9399d, t9.a(), j10);
        if (EGL14.eglSwapBuffers(this.f9399d, t9.a())) {
            return;
        }
        x.r0.k("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        F(surface, false);
    }

    public Bitmap H(Size size, float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        I(allocateDirect, size, fArr);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.i(createBitmap, allocateDirect, size.getWidth() * 4);
        return createBitmap;
    }

    public void J(Surface surface) {
        e(true);
        d();
        F(surface, true);
    }

    public int v() {
        e(true);
        d();
        return this.f9404i;
    }

    public void w(x.z zVar, e0 e0Var) {
        e(false);
        try {
            if (zVar.d() && !s(zVar).contains("GL_EXT_YUV_target")) {
                Log.w("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                zVar = x.z.f16056d;
            }
            g(zVar);
            l();
            A(this.f9402g);
            k(zVar, e0Var);
            y();
            m();
            K();
            this.f9398c = Thread.currentThread();
            this.f9396a.set(true);
        } catch (IllegalArgumentException | IllegalStateException e10) {
            E();
            throw e10;
        }
    }
}
