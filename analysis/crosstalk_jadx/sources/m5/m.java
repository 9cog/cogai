package m5;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import k5.r;
import n5.o;
/* loaded from: classes.dex */
public final class m {

    /* loaded from: classes.dex */
    private static final class b extends Writer {

        /* renamed from: e  reason: collision with root package name */
        private final Appendable f11769e;

        /* renamed from: f  reason: collision with root package name */
        private final a f11770f = new a();

        /* loaded from: classes.dex */
        private static class a implements CharSequence {

            /* renamed from: e  reason: collision with root package name */
            private char[] f11771e;

            /* renamed from: f  reason: collision with root package name */
            private String f11772f;

            private a() {
            }

            void a(char[] cArr) {
                this.f11771e = cArr;
                this.f11772f = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f11771e[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f11771e.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f11771e, i10, i11 - i10);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f11772f == null) {
                    this.f11772f = new String(this.f11771e);
                }
                return this.f11772f;
            }
        }

        b(Appendable appendable) {
            this.f11769e = appendable;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            this.f11769e.append(charSequence);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) {
            this.f11769e.append(charSequence, i10, i11);
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i10) {
            this.f11769e.append((char) i10);
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) {
            Objects.requireNonNull(str);
            this.f11769e.append(str, i10, i11 + i10);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            this.f11770f.a(cArr);
            this.f11769e.append(this.f11770f, i10, i11 + i10);
        }
    }

    public static k5.j a(s5.a aVar) {
        boolean z9;
        try {
            try {
                aVar.Q();
                z9 = false;
            } catch (EOFException e10) {
                e = e10;
                z9 = true;
            }
            try {
                return o.V.b(aVar);
            } catch (EOFException e11) {
                e = e11;
                if (z9) {
                    return k5.l.f11210e;
                }
                throw new r(e);
            }
        } catch (s5.d e12) {
            throw new r(e12);
        } catch (IOException e13) {
            throw new k5.k(e13);
        } catch (NumberFormatException e14) {
            throw new r(e14);
        }
    }

    public static void b(k5.j jVar, s5.c cVar) {
        o.V.d(cVar, jVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }
}
