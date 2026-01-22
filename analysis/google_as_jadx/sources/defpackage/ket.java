package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.material.card.MaterialCardView;
import java.text.NumberFormat;
/* compiled from: PG */
/* renamed from: ket  reason: default package */
/* loaded from: classes.dex */
public final class ket extends LinearLayout {
    public static final /* synthetic */ int b = 0;
    private static final lgq c = lgq.q(Integer.valueOf((int) R.drawable.very_dissatisfied), Integer.valueOf((int) R.drawable.dissatisfied), Integer.valueOf((int) R.drawable.neutral), Integer.valueOf((int) R.drawable.satisfied), Integer.valueOf((int) R.drawable.very_satisfied));
    public kes a;
    private mwv d;

    public ket(Context context) {
        super(context);
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.survey_question_rating_container, (ViewGroup) this, true);
    }

    public static void b(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            viewGroup.getChildAt(i).setOnClickListener(null);
            viewGroup.getChildAt(i).setClickable(false);
        }
    }

    public static void c(ViewGroup viewGroup, int i, Drawable drawable, Drawable drawable2) {
        Drawable drawable3;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            ImageView imageView = (ImageView) viewGroup.getChildAt(i2).findViewById(R.id.survey_rating_image_icon);
            if (i2 >= i) {
                drawable3 = drawable;
            } else {
                drawable3 = drawable2;
            }
            imageView.setImageDrawable(drawable3);
        }
    }

    public static boolean e(MotionEvent motionEvent, View view) {
        if (motionEvent.getX() >= 0.0f && motionEvent.getX() < view.getWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() < view.getHeight()) {
            return true;
        }
        return false;
    }

    private final Drawable f(int i, int i2) {
        return kgj.k(getContext().getDrawable(i), getContext(), i2);
    }

    private static void g(TextView textView, String str) {
        textView.setText(str);
        textView.setContentDescription(str);
    }

    private final void h(View view, int i, int i2, int i3) {
        String string;
        NumberFormat numberFormat = NumberFormat.getInstance(getContext().getResources().getConfiguration().getLocales().get(0));
        String format = numberFormat.format(i);
        String format2 = numberFormat.format(i2);
        String string2 = getContext().getString(R.string.survey_num_rating, format, format2);
        if (i3 == 4) {
            string2 = getResources().getQuantityString(R.plurals.survey_star_rating, i, Integer.valueOf(i), Integer.valueOf(i2));
            i3 = 4;
        }
        if (i == 1) {
            string2 = string2 + " " + this.d.e;
        } else if (i == i2) {
            string2 = string2 + " " + this.d.f;
        }
        if (i3 == 3) {
            Context context = getContext();
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                string = "";
                            } else {
                                string = getContext().getString(R.string.survey_very_satisfied);
                            }
                        } else {
                            string = getContext().getString(R.string.survey_somewhat_satisfied);
                        }
                    } else {
                        string = getContext().getString(R.string.survey_neutral);
                    }
                } else {
                    string = getContext().getString(R.string.survey_somewhat_dissatisfied);
                }
            } else {
                string = getContext().getString(R.string.survey_very_dissatisfied);
            }
            string2 = context.getString(R.string.survey_smiley_rating, format, format2, string);
        }
        view.setContentDescription(string2);
    }

    public final int a(int i) {
        return getContext().getColor(i);
    }

    public final void d(mwv mwvVar) {
        this.d = mwvVar;
        int i = mwvVar.c;
        if (i >= 2 && i <= 7) {
            int J = mic.J(mwvVar.b);
            if (J == 0 || J != 6) {
                g((TextView) findViewById(R.id.survey_rating_low_value_text), mwvVar.e);
                g((TextView) findViewById(R.id.survey_rating_high_value_text), mwvVar.f);
            }
            int i2 = mwvVar.b;
            int J2 = mic.J(i2);
            int i3 = R.id.survey_rating_image_icon;
            int i4 = R.id.survey_rating_image_layout;
            int i5 = R.layout.survey_question_rating_image_item;
            int i6 = -2;
            if (J2 != 0 && J2 == 3) {
                final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.survey_rating_images_container);
                LayoutInflater from = LayoutInflater.from(getContext());
                int i7 = ((lmc) c).c;
                final int i8 = 0;
                while (i8 < i7) {
                    View inflate = from.inflate(i5, viewGroup, false);
                    if (i8 == 0) {
                        inflate.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        i8 = 0;
                    }
                    final FrameLayout frameLayout = (FrameLayout) inflate.findViewById(i4);
                    final ImageView imageView = (ImageView) frameLayout.findViewById(i3);
                    imageView.setImageDrawable(kgj.k(getContext().getDrawable(((Integer) c.get(i8)).intValue()), getContext(), a(R.color.survey_grey_icon_color)));
                    i8++;
                    imageView.setTag(Integer.valueOf(i8));
                    h(imageView, i8, i7, 3);
                    frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: keo
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            FrameLayout frameLayout2 = frameLayout;
                            ket ketVar = ket.this;
                            ImageView imageView2 = imageView;
                            int action = motionEvent.getAction();
                            if (action != 0) {
                                if (action != 1) {
                                    if (action != 2) {
                                        return false;
                                    }
                                    if (ket.e(motionEvent, view)) {
                                        return true;
                                    }
                                    frameLayout2.setPressed(false);
                                    kgj.o(imageView2, ketVar.getContext(), ketVar.a(R.color.survey_grey_icon_color));
                                    return true;
                                } else if (!frameLayout2.isPressed()) {
                                    return true;
                                } else {
                                    frameLayout2.performClick();
                                    return true;
                                }
                            } else if (!ket.e(motionEvent, view)) {
                                return true;
                            } else {
                                frameLayout2.setPressed(true);
                                kgj.o(imageView2, ketVar.getContext(), ketVar.a(R.color.survey_accent_color));
                                return true;
                            }
                        }
                    });
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kep
                        public final /* synthetic */ ket a;

                        {
                            this.a = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i9 = r4;
                            if (i9 != 0) {
                                if (i9 != 1) {
                                    ket.b(viewGroup);
                                    Handler handler = new Handler();
                                    final int i10 = i8;
                                    final ket ketVar = this.a;
                                    handler.postDelayed(new Runnable() { // from class: keq
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i11 = r3;
                                            if (i11 != 0) {
                                                if (i11 != 1) {
                                                    ket ketVar2 = ketVar;
                                                    kes kesVar = ketVar2.a;
                                                    if (kesVar != null) {
                                                        kesVar.a(i10);
                                                        ketVar2.a = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                ket ketVar3 = ketVar;
                                                kes kesVar2 = ketVar3.a;
                                                if (kesVar2 != null) {
                                                    kesVar2.a(i10);
                                                    ketVar3.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar4 = ketVar;
                                            kes kesVar3 = ketVar4.a;
                                            if (kesVar3 != null) {
                                                kesVar3.a(i10);
                                                ketVar4.a = null;
                                            }
                                        }
                                    }, 250L);
                                    return;
                                }
                                ket.b(viewGroup);
                                Handler handler2 = new Handler();
                                final int i11 = i8;
                                final ket ketVar2 = this.a;
                                handler2.postDelayed(new Runnable() { // from class: keq
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i112 = r3;
                                        if (i112 != 0) {
                                            if (i112 != 1) {
                                                ket ketVar22 = ketVar2;
                                                kes kesVar = ketVar22.a;
                                                if (kesVar != null) {
                                                    kesVar.a(i11);
                                                    ketVar22.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar3 = ketVar2;
                                            kes kesVar2 = ketVar3.a;
                                            if (kesVar2 != null) {
                                                kesVar2.a(i11);
                                                ketVar3.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar4 = ketVar2;
                                        kes kesVar3 = ketVar4.a;
                                        if (kesVar3 != null) {
                                            kesVar3.a(i11);
                                            ketVar4.a = null;
                                        }
                                    }
                                }, 250L);
                                return;
                            }
                            ket.b(viewGroup);
                            Handler handler3 = new Handler();
                            final int i12 = i8;
                            final ket ketVar3 = this.a;
                            handler3.postDelayed(new Runnable() { // from class: keq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i112 = r3;
                                    if (i112 != 0) {
                                        if (i112 != 1) {
                                            ket ketVar22 = ketVar3;
                                            kes kesVar = ketVar22.a;
                                            if (kesVar != null) {
                                                kesVar.a(i12);
                                                ketVar22.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar32 = ketVar3;
                                        kes kesVar2 = ketVar32.a;
                                        if (kesVar2 != null) {
                                            kesVar2.a(i12);
                                            ketVar32.a = null;
                                            return;
                                        }
                                        return;
                                    }
                                    ket ketVar4 = ketVar3;
                                    kes kesVar3 = ketVar4.a;
                                    if (kesVar3 != null) {
                                        kesVar3.a(i12);
                                        ketVar4.a = null;
                                    }
                                }
                            }, 250L);
                        }
                    });
                    viewGroup.addView(inflate);
                    i3 = R.id.survey_rating_image_icon;
                    i4 = R.id.survey_rating_image_layout;
                    i5 = R.layout.survey_question_rating_image_item;
                }
                return;
            }
            int J3 = mic.J(i2);
            if (J3 != 0 && J3 == 5) {
                final ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.survey_rating_images_container);
                LayoutInflater from2 = LayoutInflater.from(getContext());
                int i9 = this.d.c;
                final int i10 = 0;
                while (i10 < i9) {
                    View inflate2 = from2.inflate(R.layout.survey_question_rating_number_item, viewGroup2, false);
                    if (i10 == 0) {
                        inflate2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        i10 = 0;
                    }
                    final FrameLayout frameLayout2 = (FrameLayout) inflate2.findViewById(R.id.survey_rating_number_layout);
                    int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.survey_rating_number_large_button_horizontal_padding);
                    viewGroup2.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                    final MaterialCardView materialCardView = (MaterialCardView) frameLayout2.findViewById(R.id.survey_rating_number_card);
                    int dimension = (int) getResources().getDimension(R.dimen.survey_rating_number_large_side_length);
                    ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
                    layoutParams.width = dimension;
                    layoutParams.height = dimension;
                    materialCardView.setLayoutParams(layoutParams);
                    final TextView textView = (TextView) materialCardView.findViewById(R.id.survey_rating_number_text);
                    i10++;
                    textView.setTag(Integer.valueOf(i10));
                    textView.setText(String.valueOf(i10));
                    h(textView, i10, i9, 5);
                    frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: kel
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            FrameLayout frameLayout3 = frameLayout2;
                            ket ketVar = ket.this;
                            MaterialCardView materialCardView2 = materialCardView;
                            TextView textView2 = textView;
                            int action = motionEvent.getAction();
                            if (action != 0) {
                                if (action != 1) {
                                    if (action != 2) {
                                        return false;
                                    }
                                    if (ket.e(motionEvent, view)) {
                                        return true;
                                    }
                                    frameLayout3.setPressed(false);
                                    materialCardView2.d(ketVar.a(R.color.google_transparent));
                                    textView2.setTextColor(ketVar.a(R.color.survey_primary_text_color));
                                    return true;
                                } else if (!frameLayout3.isPressed()) {
                                    return true;
                                } else {
                                    frameLayout3.performClick();
                                    return true;
                                }
                            } else if (!ket.e(motionEvent, view)) {
                                return true;
                            } else {
                                frameLayout3.setPressed(true);
                                materialCardView2.d(ketVar.a(R.color.survey_accent_color));
                                textView2.setTextColor(ketVar.a(R.color.survey_surface_color_elevation_2));
                                return true;
                            }
                        }
                    });
                    frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: kep
                        public final /* synthetic */ ket a;

                        {
                            this.a = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i92 = r4;
                            if (i92 != 0) {
                                if (i92 != 1) {
                                    ket.b(viewGroup2);
                                    Handler handler = new Handler();
                                    final int i102 = i10;
                                    final ket ketVar = this.a;
                                    handler.postDelayed(new Runnable() { // from class: keq
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i112 = r3;
                                            if (i112 != 0) {
                                                if (i112 != 1) {
                                                    ket ketVar22 = ketVar;
                                                    kes kesVar = ketVar22.a;
                                                    if (kesVar != null) {
                                                        kesVar.a(i102);
                                                        ketVar22.a = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                ket ketVar32 = ketVar;
                                                kes kesVar2 = ketVar32.a;
                                                if (kesVar2 != null) {
                                                    kesVar2.a(i102);
                                                    ketVar32.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar4 = ketVar;
                                            kes kesVar3 = ketVar4.a;
                                            if (kesVar3 != null) {
                                                kesVar3.a(i102);
                                                ketVar4.a = null;
                                            }
                                        }
                                    }, 250L);
                                    return;
                                }
                                ket.b(viewGroup2);
                                Handler handler2 = new Handler();
                                final int i11 = i10;
                                final ket ketVar2 = this.a;
                                handler2.postDelayed(new Runnable() { // from class: keq
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i112 = r3;
                                        if (i112 != 0) {
                                            if (i112 != 1) {
                                                ket ketVar22 = ketVar2;
                                                kes kesVar = ketVar22.a;
                                                if (kesVar != null) {
                                                    kesVar.a(i11);
                                                    ketVar22.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar32 = ketVar2;
                                            kes kesVar2 = ketVar32.a;
                                            if (kesVar2 != null) {
                                                kesVar2.a(i11);
                                                ketVar32.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar4 = ketVar2;
                                        kes kesVar3 = ketVar4.a;
                                        if (kesVar3 != null) {
                                            kesVar3.a(i11);
                                            ketVar4.a = null;
                                        }
                                    }
                                }, 250L);
                                return;
                            }
                            ket.b(viewGroup2);
                            Handler handler3 = new Handler();
                            final int i12 = i10;
                            final ket ketVar3 = this.a;
                            handler3.postDelayed(new Runnable() { // from class: keq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i112 = r3;
                                    if (i112 != 0) {
                                        if (i112 != 1) {
                                            ket ketVar22 = ketVar3;
                                            kes kesVar = ketVar22.a;
                                            if (kesVar != null) {
                                                kesVar.a(i12);
                                                ketVar22.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar32 = ketVar3;
                                        kes kesVar2 = ketVar32.a;
                                        if (kesVar2 != null) {
                                            kesVar2.a(i12);
                                            ketVar32.a = null;
                                            return;
                                        }
                                        return;
                                    }
                                    ket ketVar4 = ketVar3;
                                    kes kesVar3 = ketVar4.a;
                                    if (kesVar3 != null) {
                                        kesVar3.a(i12);
                                        ketVar4.a = null;
                                    }
                                }
                            }, 250L);
                        }
                    });
                    viewGroup2.addView(inflate2);
                }
                return;
            }
            int J4 = mic.J(i2);
            if (J4 != 0 && J4 == 4) {
                int a = a(R.color.survey_accent_color);
                final Drawable f = f(R.drawable.quantum_ic_star_border_grey600_36, a(R.color.survey_grey_icon_color));
                final Drawable f2 = f(R.drawable.quantum_ic_star_grey600_36, a);
                final ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id.survey_rating_images_container);
                LayoutInflater from3 = LayoutInflater.from(getContext());
                int i11 = this.d.c;
                final int i12 = 0;
                while (i12 < i11) {
                    View inflate3 = from3.inflate(R.layout.survey_question_rating_image_item, viewGroup3, false);
                    if (i12 == 0) {
                        inflate3.setLayoutParams(new LinearLayout.LayoutParams(i6, i6));
                        i12 = 0;
                    }
                    final FrameLayout frameLayout3 = (FrameLayout) inflate3.findViewById(R.id.survey_rating_image_layout);
                    int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.survey_rating_image_large_button_horizontal_padding);
                    viewGroup3.setPadding(dimensionPixelOffset2, 0, dimensionPixelOffset2, 0);
                    ImageView imageView2 = (ImageView) frameLayout3.findViewById(R.id.survey_rating_image_icon);
                    imageView2.setImageDrawable(f);
                    i12++;
                    imageView2.setTag(Integer.valueOf(i12));
                    h(imageView2, i12, i11, 4);
                    frameLayout3.setOnTouchListener(new View.OnTouchListener() { // from class: ker
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            int i13 = ket.b;
                            ViewGroup viewGroup4 = viewGroup3;
                            FrameLayout frameLayout4 = frameLayout3;
                            int i14 = i12;
                            Drawable drawable = f;
                            int action = motionEvent.getAction();
                            Drawable drawable2 = f2;
                            if (action != 0) {
                                if (action != 1) {
                                    if (action != 2) {
                                        return false;
                                    }
                                    if (ket.e(motionEvent, view)) {
                                        return true;
                                    }
                                    frameLayout4.setPressed(false);
                                    ket.c(viewGroup4, 0, drawable, drawable2);
                                    return true;
                                } else if (!frameLayout4.isPressed()) {
                                    return true;
                                } else {
                                    frameLayout4.performClick();
                                    ket.c(viewGroup4, i14, drawable, drawable2);
                                    return true;
                                }
                            } else if (!ket.e(motionEvent, view)) {
                                return true;
                            } else {
                                frameLayout4.setPressed(true);
                                ket.c(viewGroup4, i14, drawable, drawable2);
                                return true;
                            }
                        }
                    });
                    frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: kep
                        public final /* synthetic */ ket a;

                        {
                            this.a = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i92 = r4;
                            if (i92 != 0) {
                                if (i92 != 1) {
                                    ket.b(viewGroup3);
                                    Handler handler = new Handler();
                                    final int i102 = i12;
                                    final ket ketVar = this.a;
                                    handler.postDelayed(new Runnable() { // from class: keq
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i112 = r3;
                                            if (i112 != 0) {
                                                if (i112 != 1) {
                                                    ket ketVar22 = ketVar;
                                                    kes kesVar = ketVar22.a;
                                                    if (kesVar != null) {
                                                        kesVar.a(i102);
                                                        ketVar22.a = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                ket ketVar32 = ketVar;
                                                kes kesVar2 = ketVar32.a;
                                                if (kesVar2 != null) {
                                                    kesVar2.a(i102);
                                                    ketVar32.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar4 = ketVar;
                                            kes kesVar3 = ketVar4.a;
                                            if (kesVar3 != null) {
                                                kesVar3.a(i102);
                                                ketVar4.a = null;
                                            }
                                        }
                                    }, 250L);
                                    return;
                                }
                                ket.b(viewGroup3);
                                Handler handler2 = new Handler();
                                final int i112 = i12;
                                final ket ketVar2 = this.a;
                                handler2.postDelayed(new Runnable() { // from class: keq
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i1122 = r3;
                                        if (i1122 != 0) {
                                            if (i1122 != 1) {
                                                ket ketVar22 = ketVar2;
                                                kes kesVar = ketVar22.a;
                                                if (kesVar != null) {
                                                    kesVar.a(i112);
                                                    ketVar22.a = null;
                                                    return;
                                                }
                                                return;
                                            }
                                            ket ketVar32 = ketVar2;
                                            kes kesVar2 = ketVar32.a;
                                            if (kesVar2 != null) {
                                                kesVar2.a(i112);
                                                ketVar32.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar4 = ketVar2;
                                        kes kesVar3 = ketVar4.a;
                                        if (kesVar3 != null) {
                                            kesVar3.a(i112);
                                            ketVar4.a = null;
                                        }
                                    }
                                }, 250L);
                                return;
                            }
                            ket.b(viewGroup3);
                            Handler handler3 = new Handler();
                            final int i122 = i12;
                            final ket ketVar3 = this.a;
                            handler3.postDelayed(new Runnable() { // from class: keq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i1122 = r3;
                                    if (i1122 != 0) {
                                        if (i1122 != 1) {
                                            ket ketVar22 = ketVar3;
                                            kes kesVar = ketVar22.a;
                                            if (kesVar != null) {
                                                kesVar.a(i122);
                                                ketVar22.a = null;
                                                return;
                                            }
                                            return;
                                        }
                                        ket ketVar32 = ketVar3;
                                        kes kesVar2 = ketVar32.a;
                                        if (kesVar2 != null) {
                                            kesVar2.a(i122);
                                            ketVar32.a = null;
                                            return;
                                        }
                                        return;
                                    }
                                    ket ketVar4 = ketVar3;
                                    kes kesVar3 = ketVar4.a;
                                    if (kesVar3 != null) {
                                        kesVar3.a(i122);
                                        ketVar4.a = null;
                                    }
                                }
                            }, 250L);
                        }
                    });
                    viewGroup3.addView(inflate3);
                    i6 = -2;
                }
                return;
            }
            int J5 = mic.J(i2);
            if (J5 != 0 && J5 == 6) {
                int a2 = a(R.color.survey_grey_icon_color);
                Drawable f3 = f(R.drawable.quantum_ic_thumb_up_grey600_36, a2);
                Drawable f4 = f(R.drawable.quantum_ic_thumb_down_grey600_36, a2);
                final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.survey_rating_images_container);
                linearLayout.setGravity(17);
                View inflate4 = LayoutInflater.from(getContext()).inflate(R.layout.survey_question_rating_thumb_item, (ViewGroup) linearLayout, false);
                ImageView imageView3 = (ImageView) inflate4.findViewById(R.id.survey_rating_thumb_up_icon);
                imageView3.setImageDrawable(f3);
                imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: kem
                    public final /* synthetic */ ket a;

                    {
                        this.a = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (r3 != 0) {
                            ket.b(linearLayout);
                            Handler handler = new Handler();
                            final ket ketVar = this.a;
                            handler.postDelayed(new Runnable() { // from class: ken
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i13 = r2;
                                    ket ketVar2 = ketVar;
                                    if (i13 != 0) {
                                        kes kesVar = ketVar2.a;
                                        if (kesVar != null) {
                                            kesVar.a(1);
                                            ketVar2.a = null;
                                            return;
                                        }
                                        return;
                                    }
                                    kes kesVar2 = ketVar2.a;
                                    if (kesVar2 != null) {
                                        kesVar2.a(2);
                                        ketVar2.a = null;
                                    }
                                }
                            }, 250L);
                            return;
                        }
                        ket.b(linearLayout);
                        Handler handler2 = new Handler();
                        final ket ketVar2 = this.a;
                        handler2.postDelayed(new Runnable() { // from class: ken
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i13 = r2;
                                ket ketVar22 = ketVar2;
                                if (i13 != 0) {
                                    kes kesVar = ketVar22.a;
                                    if (kesVar != null) {
                                        kesVar.a(1);
                                        ketVar22.a = null;
                                        return;
                                    }
                                    return;
                                }
                                kes kesVar2 = ketVar22.a;
                                if (kesVar2 != null) {
                                    kesVar2.a(2);
                                    ketVar22.a = null;
                                }
                            }
                        }, 250L);
                    }
                });
                ImageView imageView4 = (ImageView) inflate4.findViewById(R.id.survey_rating_thumb_down_icon);
                imageView4.setImageDrawable(f4);
                imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: kem
                    public final /* synthetic */ ket a;

                    {
                        this.a = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (r3 != 0) {
                            ket.b(linearLayout);
                            Handler handler = new Handler();
                            final ket ketVar = this.a;
                            handler.postDelayed(new Runnable() { // from class: ken
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i13 = r2;
                                    ket ketVar22 = ketVar;
                                    if (i13 != 0) {
                                        kes kesVar = ketVar22.a;
                                        if (kesVar != null) {
                                            kesVar.a(1);
                                            ketVar22.a = null;
                                            return;
                                        }
                                        return;
                                    }
                                    kes kesVar2 = ketVar22.a;
                                    if (kesVar2 != null) {
                                        kesVar2.a(2);
                                        ketVar22.a = null;
                                    }
                                }
                            }, 250L);
                            return;
                        }
                        ket.b(linearLayout);
                        Handler handler2 = new Handler();
                        final ket ketVar2 = this.a;
                        handler2.postDelayed(new Runnable() { // from class: ken
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i13 = r2;
                                ket ketVar22 = ketVar2;
                                if (i13 != 0) {
                                    kes kesVar = ketVar22.a;
                                    if (kesVar != null) {
                                        kesVar.a(1);
                                        ketVar22.a = null;
                                        return;
                                    }
                                    return;
                                }
                                kes kesVar2 = ketVar22.a;
                                if (kesVar2 != null) {
                                    kesVar2.a(2);
                                    ketVar22.a = null;
                                }
                            }
                        }, 250L);
                    }
                });
                linearLayout.addView(inflate4);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Number of ratings must be between 2 and 7.");
    }
}
