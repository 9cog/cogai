.class public Lcom/android/settingslib/widget/IllustrationPreference;
.super Landroidx/preference/Preference;
.source "PG"


# instance fields
.field public a:I

.field private final b:I

.field private c:Z

.field private d:Z

.field private e:Ljava/lang/CharSequence;

.field private final f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

.field private final g:Lakr;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    const/4 v0, -0x1

    iput v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 2
    new-instance v0, Lbiu;

    invoke-direct {v0}, Lbiu;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

    new-instance v0, Lbiv;

    invoke-direct {v0}, Lbiv;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->g:Lakr;

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/android/settingslib/widget/IllustrationPreference;->l(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, -0x1

    iput v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 5
    new-instance v0, Lbiu;

    invoke-direct {v0}, Lbiu;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

    new-instance v0, Lbiv;

    invoke-direct {v0}, Lbiv;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->g:Lakr;

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/IllustrationPreference;->l(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, -0x1

    iput p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 8
    new-instance p3, Lbiu;

    invoke-direct {p3}, Lbiu;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

    new-instance p3, Lbiv;

    invoke-direct {p3}, Lbiv;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->g:Lakr;

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/IllustrationPreference;->l(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p3, -0x1

    iput p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 11
    new-instance p3, Lbiu;

    invoke-direct {p3}, Lbiu;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

    new-instance p3, Lbiv;

    invoke-direct {p3}, Lbiv;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->g:Lakr;

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/IllustrationPreference;->l(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private final l(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const v0, 0x7f0d0065

    .line 2
    .line 3
    .line 4
    iput v0, p0, Landroidx/preference/Preference;->x:I

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    sget-object v0, Lbag;->a:[I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v2, 0xc

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iput v2, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 29
    .line 30
    sget-object v0, Lbjg;->a:[I

    .line 31
    .line 32
    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iput-boolean p2, p0, Lcom/android/settingslib/widget/IllustrationPreference;->d:Z

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final a(Lafc;)V
    .locals 9

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->a(Lafc;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0190

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/FrameLayout;

    .line 12
    .line 13
    const v1, 0x7f0a0080

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Lafc;->C(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/widget/ImageView;

    .line 21
    .line 22
    const v2, 0x7f0a01fc

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lafc;->C(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    const v3, 0x7f0a01e8

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v3}, Lafc;->C(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/airbnb/lottie/LottieAnimationView;

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->e:Ljava/lang/CharSequence;

    .line 44
    .line 45
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_0

    .line 50
    .line 51
    iget-object v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->e:Ljava/lang/CharSequence;

    .line 52
    .line 53
    invoke-virtual {p1, v4}, Lcom/airbnb/lottie/LottieAnimationView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v3}, Lcom/airbnb/lottie/LottieAnimationView;->setImportantForAccessibility(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {v4, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object v4, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 79
    .line 80
    iget-object v5, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    if-lt v4, v5, :cond_1

    .line 97
    .line 98
    move v4, v5

    .line 99
    :cond_1
    iput v4, v6, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 100
    .line 101
    invoke-virtual {v0, v6}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    .line 103
    .line 104
    iget-boolean v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->c:Z

    .line 105
    .line 106
    iput-boolean v4, p1, Lcom/airbnb/lottie/LottieAnimationView;->e:Z

    .line 107
    .line 108
    iget v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 109
    .line 110
    const/16 v5, 0x8

    .line 111
    .line 112
    const/4 v6, -0x1

    .line 113
    if-lez v4, :cond_d

    .line 114
    .line 115
    :try_start_0
    invoke-virtual {p1}, Lcom/airbnb/lottie/LottieAnimationView;->getResources()Landroid/content/res/Resources;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    iget v7, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 120
    .line 121
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 122
    .line 123
    .line 124
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    :try_start_1
    invoke-virtual {v4}, Ljava/io/InputStream;->read()I

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-ne v7, v6, :cond_2

    .line 130
    .line 131
    invoke-virtual {p1, v5}, Lcom/airbnb/lottie/LottieAnimationView;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->setVisibility(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 135
    .line 136
    .line 137
    if-eqz v4, :cond_d

    .line 138
    .line 139
    :try_start_2
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_5

    .line 143
    .line 144
    :cond_2
    if-eqz v4, :cond_4

    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_0
    move-exception v7

    .line 151
    if-eqz v4, :cond_3

    .line 152
    .line 153
    :try_start_3
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :catchall_1
    move-exception v4

    .line 158
    :try_start_4
    invoke-virtual {v7, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    :cond_3
    :goto_0
    throw v7
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 162
    :catch_0
    move-exception v4

    .line 163
    const-string v7, "IllustrationPreference"

    .line 164
    .line 165
    const-string v8, "Unable to open Lottie raw resource"

    .line 166
    .line 167
    invoke-static {v7, v8, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 168
    .line 169
    .line 170
    :cond_4
    :goto_1
    const/4 v4, 0x0

    .line 171
    invoke-virtual {p1, v4}, Lcom/airbnb/lottie/LottieAnimationView;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, Lcom/airbnb/lottie/LottieAnimationView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    instance-of v7, v0, Landroid/graphics/drawable/Animatable;

    .line 182
    .line 183
    if-nez v7, :cond_5

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_5
    instance-of v7, v0, Landroid/graphics/drawable/Animatable2;

    .line 187
    .line 188
    if-eqz v7, :cond_6

    .line 189
    .line 190
    move-object v7, v0

    .line 191
    check-cast v7, Landroid/graphics/drawable/Animatable2;

    .line 192
    .line 193
    invoke-interface {v7}, Landroid/graphics/drawable/Animatable2;->clearAnimationCallbacks()V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_6
    instance-of v7, v0, Laks;

    .line 198
    .line 199
    if-eqz v7, :cond_7

    .line 200
    .line 201
    move-object v7, v0

    .line 202
    check-cast v7, Laks;

    .line 203
    .line 204
    invoke-interface {v7}, Laks;->a()V

    .line 205
    .line 206
    .line 207
    :cond_7
    :goto_2
    check-cast v0, Landroid/graphics/drawable/Animatable;

    .line 208
    .line 209
    invoke-interface {v0}, Landroid/graphics/drawable/Animatable;->stop()V

    .line 210
    .line 211
    .line 212
    :goto_3
    iget-object v0, p1, Lcom/airbnb/lottie/LottieAnimationView;->f:Ljava/util/Set;

    .line 213
    .line 214
    sget-object v7, Lazi;->f:Lazi;

    .line 215
    .line 216
    invoke-interface {v0, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    iget-object v0, p1, Lcom/airbnb/lottie/LottieAnimationView;->d:Lazw;

    .line 220
    .line 221
    iget-object v7, v0, Lazw;->e:Ljava/util/ArrayList;

    .line 222
    .line 223
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 224
    .line 225
    .line 226
    iget-object v7, v0, Lazw;->b:Lbfr;

    .line 227
    .line 228
    invoke-virtual {v7}, Lbfr;->cancel()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Lazw;->isVisible()Z

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    if-nez v7, :cond_8

    .line 236
    .line 237
    iput v3, v0, Lazw;->n:I

    .line 238
    .line 239
    :cond_8
    iget v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 240
    .line 241
    invoke-virtual {p1, v0}, Lhg;->setImageResource(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/airbnb/lottie/LottieAnimationView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-eqz v0, :cond_c

    .line 249
    .line 250
    instance-of v3, v0, Landroid/graphics/drawable/Animatable;

    .line 251
    .line 252
    if-eqz v3, :cond_d

    .line 253
    .line 254
    instance-of v3, v0, Landroid/graphics/drawable/Animatable2;

    .line 255
    .line 256
    if-eqz v3, :cond_9

    .line 257
    .line 258
    move-object v3, v0

    .line 259
    check-cast v3, Landroid/graphics/drawable/Animatable2;

    .line 260
    .line 261
    iget-object v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->f:Landroid/graphics/drawable/Animatable2$AnimationCallback;

    .line 262
    .line 263
    invoke-interface {v3, v4}, Landroid/graphics/drawable/Animatable2;->registerAnimationCallback(Landroid/graphics/drawable/Animatable2$AnimationCallback;)V

    .line 264
    .line 265
    .line 266
    goto :goto_4

    .line 267
    :cond_9
    instance-of v3, v0, Laks;

    .line 268
    .line 269
    if-eqz v3, :cond_a

    .line 270
    .line 271
    move-object v3, v0

    .line 272
    check-cast v3, Laks;

    .line 273
    .line 274
    iget-object v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->g:Lakr;

    .line 275
    .line 276
    invoke-interface {v3, v4}, Laks;->b(Lakr;)V

    .line 277
    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_a
    instance-of v3, v0, Landroid/graphics/drawable/AnimationDrawable;

    .line 281
    .line 282
    if-eqz v3, :cond_b

    .line 283
    .line 284
    move-object v3, v0

    .line 285
    check-cast v3, Landroid/graphics/drawable/AnimationDrawable;

    .line 286
    .line 287
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/AnimationDrawable;->setOneShot(Z)V

    .line 288
    .line 289
    .line 290
    :cond_b
    :goto_4
    check-cast v0, Landroid/graphics/drawable/Animatable;

    .line 291
    .line 292
    invoke-interface {v0}, Landroid/graphics/drawable/Animatable;->start()V

    .line 293
    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_c
    iget v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 297
    .line 298
    new-instance v3, Lbit;

    .line 299
    .line 300
    invoke-direct {v3, v0}, Lbit;-><init>(I)V

    .line 301
    .line 302
    .line 303
    iput-object v3, p1, Lcom/airbnb/lottie/LottieAnimationView;->b:Lazx;

    .line 304
    .line 305
    invoke-virtual {p1, v0}, Lcom/airbnb/lottie/LottieAnimationView;->b(I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p1, v6}, Lcom/airbnb/lottie/LottieAnimationView;->f(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p1}, Lcom/airbnb/lottie/LottieAnimationView;->a()V

    .line 312
    .line 313
    .line 314
    :cond_d
    :goto_5
    iget v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    .line 315
    .line 316
    if-eq v0, v6, :cond_e

    .line 317
    .line 318
    invoke-virtual {v1}, Landroid/widget/ImageView;->getResources()Landroid/content/res/Resources;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    const v3, 0x7f070612

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    const v4, 0x7f070610

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    iget v4, p0, Lcom/android/settingslib/widget/IllustrationPreference;->b:I

    .line 337
    .line 338
    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    .line 339
    .line 340
    .line 341
    move-result v4

    .line 342
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setMaxHeight(I)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p1, v4}, Landroid/widget/ImageView;->setMaxHeight(I)V

    .line 346
    .line 347
    .line 348
    int-to-float v1, v3

    .line 349
    int-to-float v0, v0

    .line 350
    int-to-float v3, v4

    .line 351
    div-float/2addr v1, v0

    .line 352
    mul-float/2addr v3, v1

    .line 353
    float-to-int v0, v3

    .line 354
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setMaxWidth(I)V

    .line 355
    .line 356
    .line 357
    :cond_e
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 361
    .line 362
    .line 363
    iget-boolean v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->d:Z

    .line 364
    .line 365
    if-eqz v0, :cond_f

    .line 366
    .line 367
    iget-object p0, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 368
    .line 369
    invoke-static {p0, p1}, Lbix;->a(Landroid/content/Context;Lcom/airbnb/lottie/LottieAnimationView;)V

    .line 370
    .line 371
    .line 372
    :cond_f
    return-void
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final j(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->e:Ljava/lang/CharSequence;

    .line 8
    .line 9
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iput-object p1, p0, Lcom/android/settingslib/widget/IllustrationPreference;->e:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/preference/Preference;->e()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
