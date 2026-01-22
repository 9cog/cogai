package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
/* loaded from: classes.dex */
class t {

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Animation f4498a;

        /* renamed from: b  reason: collision with root package name */
        public final Animator f4499b;

        a(Animator animator) {
            this.f4498a = null;
            this.f4499b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        a(Animation animation) {
            this.f4498a = animation;
            this.f4499b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* loaded from: classes.dex */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final ViewGroup f4500e;

        /* renamed from: f  reason: collision with root package name */
        private final View f4501f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4502g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f4503h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f4504i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f4504i = true;
            this.f4500e = viewGroup;
            this.f4501f = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f4504i = true;
            if (this.f4502g) {
                return !this.f4503h;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f4502g = true;
                androidx.core.view.o0.a(this.f4500e, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f4504i = true;
            if (this.f4502g) {
                return !this.f4503h;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f4502g = true;
                androidx.core.view.o0.a(this.f4500e, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4502g || !this.f4504i) {
                this.f4500e.endViewTransition(this.f4501f);
                this.f4503h = true;
                return;
            }
            this.f4504i = false;
            this.f4500e.post(this);
        }
    }

    private static int a(Fragment fragment, boolean z9, boolean z10) {
        return z10 ? z9 ? fragment.f0() : fragment.g0() : z9 ? fragment.R() : fragment.U();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ResourceType"})
    public static a b(Context context, Fragment fragment, boolean z9, boolean z10) {
        int b02 = fragment.b0();
        int a10 = a(fragment, z9, z10);
        boolean z11 = false;
        fragment.R1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.L;
        if (viewGroup != null) {
            int i10 = l1.b.f11543c;
            if (viewGroup.getTag(i10) != null) {
                fragment.L.setTag(i10, null);
            }
        }
        ViewGroup viewGroup2 = fragment.L;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation M0 = fragment.M0(b02, z9, a10);
            if (M0 != null) {
                return new a(M0);
            }
            Animator N0 = fragment.N0(b02, z9, a10);
            if (N0 != null) {
                return new a(N0);
            }
            if (a10 == 0 && b02 != 0) {
                a10 = d(context, b02, z9);
            }
            if (a10 != 0) {
                boolean equals = "anim".equals(context.getResources().getResourceTypeName(a10));
                if (equals) {
                    try {
                        Animation loadAnimation = AnimationUtils.loadAnimation(context, a10);
                        if (loadAnimation != null) {
                            return new a(loadAnimation);
                        }
                        z11 = true;
                    } catch (Resources.NotFoundException e10) {
                        throw e10;
                    } catch (RuntimeException unused) {
                    }
                }
                if (!z11) {
                    try {
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, a10);
                        if (loadAnimator != null) {
                            return new a(loadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (equals) {
                            throw e11;
                        }
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a10);
                        if (loadAnimation2 != null) {
                            return new a(loadAnimation2);
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    private static int c(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i10});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i10, boolean z9) {
        int i11;
        if (i10 == 4097) {
            return z9 ? l1.a.f11539e : l1.a.f11540f;
        } else if (i10 == 8194) {
            return z9 ? l1.a.f11535a : l1.a.f11536b;
        } else {
            if (i10 == 8197) {
                i11 = z9 ? 16842938 : 16842939;
            } else if (i10 == 4099) {
                return z9 ? l1.a.f11537c : l1.a.f11538d;
            } else if (i10 != 4100) {
                return -1;
            } else {
                i11 = z9 ? 16842936 : 16842937;
            }
            return c(context, i11);
        }
    }
}
