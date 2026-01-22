.class public final Lkkt;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field private final A:Landroid/graphics/RectF;

.field private B:I

.field private C:I

.field private D:F

.field private E:F

.field private F:F

.field private G:F

.field private H:F

.field private I:F

.field private J:F

.field private K:F

.field private L:Landroid/graphics/Typeface;

.field private M:Ljava/lang/CharSequence;

.field private N:Z

.field private O:Z

.field private P:F

.field private Q:F

.field private R:F

.field private S:F

.field private T:F

.field private U:I

.field private V:I

.field private W:Z

.field private final X:Landroid/text/TextPaint;

.field private final Y:Landroid/text/TextPaint;

.field private Z:Landroid/animation/TimeInterpolator;

.field public final a:Landroid/view/View;

.field private aa:Landroid/animation/TimeInterpolator;

.field private ab:F

.field private ac:F

.field private ad:F

.field private ae:Landroid/content/res/ColorStateList;

.field private af:F

.field private ag:F

.field private ah:F

.field private ai:Landroid/content/res/ColorStateList;

.field private aj:F

.field private ak:F

.field private al:F

.field private am:Landroid/text/StaticLayout;

.field private an:F

.field private ao:F

.field private ap:F

.field private aq:Ljava/lang/CharSequence;

.field public b:F

.field public c:Z

.field public d:F

.field public e:I

.field public f:Landroid/content/res/ColorStateList;

.field public g:Landroid/content/res/ColorStateList;

.field public h:I

.field public i:Landroid/graphics/Typeface;

.field public j:Landroid/graphics/Typeface;

.field public k:Landroid/graphics/Typeface;

.field public l:Landroid/graphics/Typeface;

.field public m:Landroid/graphics/Typeface;

.field public n:Landroid/graphics/Typeface;

.field public o:Landroid/text/TextUtils$TruncateAt;

.field public p:Ljava/lang/CharSequence;

.field public q:[I

.field public r:I

.field public s:F

.field public t:I

.field public u:Lknb;

.field public v:Lknb;

.field public w:Lwp;

.field private x:F

.field private final y:Landroid/graphics/Rect;

.field private final z:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    iput v0, p0, Lkkt;->B:I

    .line 7
    .line 8
    iput v0, p0, Lkkt;->C:I

    .line 9
    .line 10
    const/high16 v0, 0x41700000    # 15.0f

    .line 11
    .line 12
    iput v0, p0, Lkkt;->D:F

    .line 13
    .line 14
    iput v0, p0, Lkkt;->E:F

    .line 15
    .line 16
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 17
    .line 18
    iput-object v0, p0, Lkkt;->o:Landroid/text/TextUtils$TruncateAt;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lkkt;->O:Z

    .line 22
    .line 23
    iput v0, p0, Lkkt;->r:I

    .line 24
    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    iput v1, p0, Lkkt;->s:F

    .line 28
    .line 29
    iput v0, p0, Lkkt;->t:I

    .line 30
    .line 31
    iput-object p1, p0, Lkkt;->a:Landroid/view/View;

    .line 32
    .line 33
    new-instance v0, Landroid/text/TextPaint;

    .line 34
    .line 35
    const/16 v1, 0x81

    .line 36
    .line 37
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 41
    .line 42
    new-instance v1, Landroid/text/TextPaint;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 48
    .line 49
    new-instance v0, Landroid/graphics/Rect;

    .line 50
    .line 51
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 55
    .line 56
    new-instance v0, Landroid/graphics/Rect;

    .line 57
    .line 58
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 62
    .line 63
    new-instance v0, Landroid/graphics/RectF;

    .line 64
    .line 65
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 69
    .line 70
    invoke-direct {p0}, Lkkt;->v()F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lkkt;->d:F

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p0, p1}, Lkkt;->e(Landroid/content/res/Configuration;)V

    .line 89
    .line 90
    .line 91
    return-void
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method private final A(FZ)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lkkt;->p:Ljava/lang/CharSequence;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_a

    .line 10
    .line 11
    :cond_0
    iget-object v2, v1, Lkkt;->z:Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    iget-object v3, v1, Lkkt;->y:Landroid/graphics/Rect;

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    int-to-float v3, v3

    .line 25
    const/high16 v4, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-static {v0, v4}, Lkkt;->C(FF)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/4 v6, 0x0

    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    iget v3, v1, Lkkt;->E:F

    .line 35
    .line 36
    iget v5, v1, Lkkt;->aj:F

    .line 37
    .line 38
    iput v4, v1, Lkkt;->P:F

    .line 39
    .line 40
    iget-object v7, v1, Lkkt;->i:Landroid/graphics/Typeface;

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    iget v5, v1, Lkkt;->D:F

    .line 44
    .line 45
    iget v7, v1, Lkkt;->ak:F

    .line 46
    .line 47
    iget-object v8, v1, Lkkt;->l:Landroid/graphics/Typeface;

    .line 48
    .line 49
    invoke-static {v0, v6}, Lkkt;->C(FF)Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    iput v4, v1, Lkkt;->P:F

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget v9, v1, Lkkt;->D:F

    .line 59
    .line 60
    iget v10, v1, Lkkt;->E:F

    .line 61
    .line 62
    iget-object v11, v1, Lkkt;->aa:Landroid/animation/TimeInterpolator;

    .line 63
    .line 64
    invoke-static {v9, v10, v0, v11}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    iget v10, v1, Lkkt;->D:F

    .line 69
    .line 70
    div-float/2addr v9, v10

    .line 71
    iput v9, v1, Lkkt;->P:F

    .line 72
    .line 73
    :goto_0
    iget v9, v1, Lkkt;->E:F

    .line 74
    .line 75
    iget v10, v1, Lkkt;->D:F

    .line 76
    .line 77
    div-float/2addr v9, v10

    .line 78
    mul-float v10, v3, v9

    .line 79
    .line 80
    if-nez p2, :cond_4

    .line 81
    .line 82
    iget-boolean v11, v1, Lkkt;->c:Z

    .line 83
    .line 84
    if-eqz v11, :cond_3

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    cmpl-float v10, v10, v2

    .line 88
    .line 89
    if-lez v10, :cond_4

    .line 90
    .line 91
    div-float/2addr v2, v9

    .line 92
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    :goto_1
    move v2, v3

    .line 98
    :goto_2
    move v3, v5

    .line 99
    move v5, v7

    .line 100
    move-object v7, v8

    .line 101
    :goto_3
    const/high16 v8, 0x3f000000    # 0.5f

    .line 102
    .line 103
    cmpg-float v0, v0, v8

    .line 104
    .line 105
    const/4 v8, 0x1

    .line 106
    if-gez v0, :cond_5

    .line 107
    .line 108
    iget v0, v1, Lkkt;->r:I

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_5
    move v0, v8

    .line 112
    :goto_4
    cmpl-float v9, v2, v6

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    if-lez v9, :cond_a

    .line 116
    .line 117
    iget v9, v1, Lkkt;->Q:F

    .line 118
    .line 119
    iget v11, v1, Lkkt;->al:F

    .line 120
    .line 121
    iget-object v12, v1, Lkkt;->L:Landroid/graphics/Typeface;

    .line 122
    .line 123
    iget-object v13, v1, Lkkt;->am:Landroid/text/StaticLayout;

    .line 124
    .line 125
    if-eqz v13, :cond_6

    .line 126
    .line 127
    invoke-virtual {v13}, Landroid/text/StaticLayout;->getWidth()I

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    int-to-float v13, v13

    .line 132
    cmpl-float v13, v2, v13

    .line 133
    .line 134
    if-eqz v13, :cond_6

    .line 135
    .line 136
    move v13, v8

    .line 137
    goto :goto_5

    .line 138
    :cond_6
    move v13, v10

    .line 139
    :goto_5
    iget v14, v1, Lkkt;->V:I

    .line 140
    .line 141
    cmpl-float v9, v9, v3

    .line 142
    .line 143
    if-nez v9, :cond_8

    .line 144
    .line 145
    cmpl-float v9, v11, v5

    .line 146
    .line 147
    if-nez v9, :cond_8

    .line 148
    .line 149
    if-nez v13, :cond_8

    .line 150
    .line 151
    if-ne v12, v7, :cond_8

    .line 152
    .line 153
    if-ne v14, v0, :cond_8

    .line 154
    .line 155
    iget-boolean v9, v1, Lkkt;->W:Z

    .line 156
    .line 157
    if-eqz v9, :cond_7

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_7
    move v9, v10

    .line 161
    goto :goto_7

    .line 162
    :cond_8
    :goto_6
    move v9, v8

    .line 163
    :goto_7
    iput v3, v1, Lkkt;->Q:F

    .line 164
    .line 165
    iput v5, v1, Lkkt;->al:F

    .line 166
    .line 167
    iput-object v7, v1, Lkkt;->L:Landroid/graphics/Typeface;

    .line 168
    .line 169
    iput-boolean v10, v1, Lkkt;->W:Z

    .line 170
    .line 171
    iput v0, v1, Lkkt;->V:I

    .line 172
    .line 173
    iget-object v3, v1, Lkkt;->X:Landroid/text/TextPaint;

    .line 174
    .line 175
    iget v5, v1, Lkkt;->P:F

    .line 176
    .line 177
    cmpl-float v5, v5, v4

    .line 178
    .line 179
    if-eqz v5, :cond_9

    .line 180
    .line 181
    move v5, v8

    .line 182
    goto :goto_8

    .line 183
    :cond_9
    move v5, v10

    .line 184
    :goto_8
    invoke-virtual {v3, v5}, Landroid/text/TextPaint;->setLinearText(Z)V

    .line 185
    .line 186
    .line 187
    goto :goto_9

    .line 188
    :cond_a
    move v9, v10

    .line 189
    :goto_9
    iget-object v3, v1, Lkkt;->M:Ljava/lang/CharSequence;

    .line 190
    .line 191
    if-eqz v3, :cond_c

    .line 192
    .line 193
    if-eqz v9, :cond_b

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_b
    :goto_a
    return-void

    .line 197
    :cond_c
    :goto_b
    iget-object v3, v1, Lkkt;->X:Landroid/text/TextPaint;

    .line 198
    .line 199
    iget v5, v1, Lkkt;->Q:F

    .line 200
    .line 201
    invoke-virtual {v3, v5}, Landroid/text/TextPaint;->setTextSize(F)V

    .line 202
    .line 203
    .line 204
    iget-object v3, v1, Lkkt;->X:Landroid/text/TextPaint;

    .line 205
    .line 206
    iget-object v5, v1, Lkkt;->L:Landroid/graphics/Typeface;

    .line 207
    .line 208
    invoke-virtual {v3, v5}, Landroid/text/TextPaint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 209
    .line 210
    .line 211
    iget-object v3, v1, Lkkt;->X:Landroid/text/TextPaint;

    .line 212
    .line 213
    iget v5, v1, Lkkt;->al:F

    .line 214
    .line 215
    invoke-virtual {v3, v5}, Landroid/text/TextPaint;->setLetterSpacing(F)V

    .line 216
    .line 217
    .line 218
    iget-object v3, v1, Lkkt;->p:Ljava/lang/CharSequence;

    .line 219
    .line 220
    iget-object v5, v1, Lkkt;->a:Landroid/view/View;

    .line 221
    .line 222
    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    if-ne v5, v8, :cond_d

    .line 227
    .line 228
    move v5, v8

    .line 229
    goto :goto_c

    .line 230
    :cond_d
    move v5, v10

    .line 231
    :goto_c
    iget-boolean v7, v1, Lkkt;->O:Z

    .line 232
    .line 233
    if-eqz v7, :cond_15

    .line 234
    .line 235
    if-eqz v5, :cond_e

    .line 236
    .line 237
    sget-object v5, Lvo;->b:Ldoe;

    .line 238
    .line 239
    goto :goto_d

    .line 240
    :cond_e
    sget-object v5, Lvo;->a:Ldoe;

    .line 241
    .line 242
    :goto_d
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    if-eqz v3, :cond_14

    .line 247
    .line 248
    if-ltz v7, :cond_14

    .line 249
    .line 250
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    sub-int/2addr v9, v7

    .line 255
    if-ltz v9, :cond_14

    .line 256
    .line 257
    const/4 v9, 0x2

    .line 258
    move v12, v9

    .line 259
    move v11, v10

    .line 260
    :goto_e
    if-ge v11, v7, :cond_11

    .line 261
    .line 262
    if-ne v12, v9, :cond_11

    .line 263
    .line 264
    invoke-interface {v3, v11}, Ljava/lang/CharSequence;->charAt(I)C

    .line 265
    .line 266
    .line 267
    move-result v12

    .line 268
    invoke-static {v12}, Ljava/lang/Character;->getDirectionality(C)B

    .line 269
    .line 270
    .line 271
    move-result v12

    .line 272
    if-eqz v12, :cond_10

    .line 273
    .line 274
    if-eq v12, v8, :cond_f

    .line 275
    .line 276
    if-eq v12, v9, :cond_f

    .line 277
    .line 278
    packed-switch v12, :pswitch_data_0

    .line 279
    .line 280
    .line 281
    move v12, v9

    .line 282
    goto :goto_f

    .line 283
    :cond_f
    :pswitch_0
    move v12, v10

    .line 284
    goto :goto_f

    .line 285
    :cond_10
    :pswitch_1
    move v12, v8

    .line 286
    :goto_f
    add-int/lit8 v11, v11, 0x1

    .line 287
    .line 288
    goto :goto_e

    .line 289
    :cond_11
    if-eqz v12, :cond_13

    .line 290
    .line 291
    if-eq v12, v8, :cond_12

    .line 292
    .line 293
    iget-boolean v5, v5, Ldoe;->a:Z

    .line 294
    .line 295
    goto :goto_10

    .line 296
    :cond_12
    move v5, v10

    .line 297
    goto :goto_10

    .line 298
    :cond_13
    move v5, v8

    .line 299
    goto :goto_10

    .line 300
    :cond_14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 301
    .line 302
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 303
    .line 304
    .line 305
    throw v0

    .line 306
    :cond_15
    :goto_10
    iput-boolean v5, v1, Lkkt;->N:Z

    .line 307
    .line 308
    invoke-direct/range {p0 .. p0}, Lkkt;->E()Z

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    if-eq v8, v3, :cond_16

    .line 313
    .line 314
    move v0, v8

    .line 315
    :cond_16
    iget-object v3, v1, Lkkt;->X:Landroid/text/TextPaint;

    .line 316
    .line 317
    iget-object v7, v1, Lkkt;->p:Ljava/lang/CharSequence;

    .line 318
    .line 319
    if-ne v0, v8, :cond_17

    .line 320
    .line 321
    :try_start_0
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 322
    .line 323
    move-object v9, v0

    .line 324
    move v0, v8

    .line 325
    goto :goto_12

    .line 326
    :cond_17
    iget v9, v1, Lkkt;->B:I

    .line 327
    .line 328
    invoke-static {v9, v5}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    and-int/lit8 v9, v9, 0x7

    .line 333
    .line 334
    if-eq v9, v8, :cond_1b

    .line 335
    .line 336
    const/4 v11, 0x5

    .line 337
    if-eq v9, v11, :cond_1a

    .line 338
    .line 339
    iget-boolean v9, v1, Lkkt;->N:Z

    .line 340
    .line 341
    if-eqz v9, :cond_19

    .line 342
    .line 343
    :cond_18
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 344
    .line 345
    goto :goto_12

    .line 346
    :cond_19
    :goto_11
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 347
    .line 348
    goto :goto_12

    .line 349
    :cond_1a
    iget-boolean v9, v1, Lkkt;->N:Z

    .line 350
    .line 351
    if-eqz v9, :cond_18

    .line 352
    .line 353
    goto :goto_11

    .line 354
    :cond_1b
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 355
    .line 356
    :goto_12
    float-to-int v2, v2

    .line 357
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 358
    .line 359
    .line 360
    move-result v11

    .line 361
    iget-object v12, v1, Lkkt;->o:Landroid/text/TextUtils$TruncateAt;

    .line 362
    .line 363
    iget v13, v1, Lkkt;->s:F

    .line 364
    .line 365
    iget v14, v1, Lkkt;->t:I

    .line 366
    .line 367
    iget-object v15, v1, Lkkt;->w:Lwp;

    .line 368
    .line 369
    if-nez v7, :cond_1c

    .line 370
    .line 371
    const-string v7, ""

    .line 372
    .line 373
    :cond_1c
    invoke-static {v10, v2}, Ljava/lang/Math;->max(II)I

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-ne v0, v8, :cond_1d

    .line 378
    .line 379
    int-to-float v0, v2

    .line 380
    invoke-static {v7, v3, v0, v12}, Landroid/text/TextUtils;->ellipsize(Ljava/lang/CharSequence;Landroid/text/TextPaint;FLandroid/text/TextUtils$TruncateAt;)Ljava/lang/CharSequence;

    .line 381
    .line 382
    .line 383
    move-result-object v7

    .line 384
    move v0, v8

    .line 385
    :cond_1d
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 386
    .line 387
    .line 388
    move-result v6

    .line 389
    invoke-static {v6, v11}, Ljava/lang/Math;->min(II)I

    .line 390
    .line 391
    .line 392
    move-result v6

    .line 393
    if-eqz v5, :cond_1e

    .line 394
    .line 395
    if-ne v0, v8, :cond_1e

    .line 396
    .line 397
    sget-object v9, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 398
    .line 399
    :cond_1e
    invoke-static {v7, v10, v6, v3, v2}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-virtual {v2, v9}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v2, v10}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    .line 407
    .line 408
    .line 409
    if-eqz v5, :cond_1f

    .line 410
    .line 411
    sget-object v3, Landroid/text/TextDirectionHeuristics;->RTL:Landroid/text/TextDirectionHeuristic;

    .line 412
    .line 413
    goto :goto_13

    .line 414
    :cond_1f
    sget-object v3, Landroid/text/TextDirectionHeuristics;->LTR:Landroid/text/TextDirectionHeuristic;

    .line 415
    .line 416
    :goto_13
    invoke-virtual {v2, v3}, Landroid/text/StaticLayout$Builder;->setTextDirection(Landroid/text/TextDirectionHeuristic;)Landroid/text/StaticLayout$Builder;

    .line 417
    .line 418
    .line 419
    if-eqz v12, :cond_20

    .line 420
    .line 421
    invoke-virtual {v2, v12}, Landroid/text/StaticLayout$Builder;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)Landroid/text/StaticLayout$Builder;

    .line 422
    .line 423
    .line 424
    :cond_20
    invoke-virtual {v2, v0}, Landroid/text/StaticLayout$Builder;->setMaxLines(I)Landroid/text/StaticLayout$Builder;

    .line 425
    .line 426
    .line 427
    cmpl-float v3, v13, v4

    .line 428
    .line 429
    if-eqz v3, :cond_21

    .line 430
    .line 431
    const/4 v3, 0x0

    .line 432
    invoke-virtual {v2, v3, v13}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    .line 433
    .line 434
    .line 435
    :cond_21
    if-le v0, v8, :cond_22

    .line 436
    .line 437
    invoke-virtual {v2, v14}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    .line 438
    .line 439
    .line 440
    :cond_22
    if-eqz v15, :cond_23

    .line 441
    .line 442
    new-instance v0, Landroid/graphics/text/LineBreakConfig$Builder;

    .line 443
    .line 444
    invoke-direct {v0}, Landroid/graphics/text/LineBreakConfig$Builder;-><init>()V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v0, v8}, Landroid/graphics/text/LineBreakConfig$Builder;->setLineBreakWordStyle(I)Landroid/graphics/text/LineBreakConfig$Builder;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    invoke-virtual {v0}, Landroid/graphics/text/LineBreakConfig$Builder;->build()Landroid/graphics/text/LineBreakConfig;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    invoke-virtual {v2, v0}, Landroid/text/StaticLayout$Builder;->setLineBreakConfig(Landroid/graphics/text/LineBreakConfig;)Landroid/text/StaticLayout$Builder;

    .line 456
    .line 457
    .line 458
    :cond_23
    invoke-virtual {v2}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    .line 459
    .line 460
    .line 461
    move-result-object v0
    :try_end_0
    .catch Lkkz; {:try_start_0 .. :try_end_0} :catch_0

    .line 462
    goto :goto_14

    .line 463
    :catch_0
    move-exception v0

    .line 464
    invoke-virtual {v0}, Lkkz;->getCause()Ljava/lang/Throwable;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    const-string v3, "CollapsingTextHelper"

    .line 473
    .line 474
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 475
    .line 476
    .line 477
    const/4 v0, 0x0

    .line 478
    :goto_14
    invoke-static {v0}, Lwl;->s(Ljava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    iput-object v0, v1, Lkkt;->am:Landroid/text/StaticLayout;

    .line 482
    .line 483
    invoke-virtual {v0}, Landroid/text/StaticLayout;->getText()Ljava/lang/CharSequence;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    iput-object v0, v1, Lkkt;->M:Ljava/lang/CharSequence;

    .line 488
    .line 489
    return-void

    .line 490
    nop

    .line 491
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method private final B(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lkkt;->A(FZ)V

    .line 3
    .line 4
    .line 5
    iget-object p0, p0, Lkkt;->a:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private static C(FF)Z
    .locals 0

    .line 1
    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    const p1, 0x3727c5ac    # 1.0E-5f

    .line 7
    .line 8
    .line 9
    cmpg-float p0, p0, p1

    .line 10
    .line 11
    if-gez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method private static D(Landroid/graphics/Rect;IIII)Z
    .locals 1

    .line 1
    iget v0, p0, Landroid/graphics/Rect;->left:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget p1, p0, Landroid/graphics/Rect;->top:I

    .line 6
    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    iget p1, p0, Landroid/graphics/Rect;->right:I

    .line 10
    .line 11
    if-ne p1, p3, :cond_0

    .line 12
    .line 13
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    .line 14
    .line 15
    if-ne p0, p4, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
.end method

.method private final E()Z
    .locals 3

    .line 1
    iget v0, p0, Lkkt;->r:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-gt v0, v2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-boolean v0, p0, Lkkt;->N:Z

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-boolean p0, p0, Lkkt;->c:Z

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    return v2

    .line 18
    :cond_2
    move v1, v2

    .line 19
    :goto_0
    return v1
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private static final F(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0, p1, v0, v1}, Landroid/text/TextPaint;->measureText(Ljava/lang/CharSequence;II)F

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method private final v()F
    .locals 2

    .line 1
    iget p0, p0, Lkkt;->x:F

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    sub-float/2addr v0, p0

    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    mul-float/2addr v0, v1

    .line 9
    add-float/2addr p0, v0

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private static w(FFFLandroid/animation/TimeInterpolator;)F
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-interface {p3, p2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    :cond_0
    sget-object p3, Lkhf;->a:Landroid/animation/TimeInterpolator;

    .line 8
    .line 9
    sub-float/2addr p1, p0

    .line 10
    mul-float/2addr p2, p1

    .line 11
    add-float/2addr p0, p2

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method private static x(IIF)I
    .locals 7

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-float v2, v2

    .line 16
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    int-to-float v3, v3

    .line 21
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    int-to-float v4, v4

    .line 26
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    int-to-float v5, v5

    .line 31
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    int-to-float p0, p0

    .line 36
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    int-to-float p1, p1

    .line 41
    const/high16 v6, 0x3f800000    # 1.0f

    .line 42
    .line 43
    sub-float/2addr v6, p2

    .line 44
    mul-float/2addr v0, v6

    .line 45
    mul-float/2addr v1, p2

    .line 46
    add-float/2addr v0, v1

    .line 47
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    mul-float/2addr v2, v6

    .line 52
    mul-float/2addr v3, p2

    .line 53
    add-float/2addr v2, v3

    .line 54
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    mul-float/2addr v4, v6

    .line 59
    mul-float/2addr v5, p2

    .line 60
    add-float/2addr v4, v5

    .line 61
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    mul-float/2addr p0, v6

    .line 66
    mul-float/2addr p1, p2

    .line 67
    add-float/2addr p0, p1

    .line 68
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-static {v0, v1, v2, p0}, Landroid/graphics/Color;->argb(IIII)I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    return p0
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method private final y(Landroid/content/res/ColorStateList;)I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object p0, p0, Lkkt;->q:[I

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, p0, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private final z()V
    .locals 8

    .line 1
    iget v0, p0, Lkkt;->b:F

    .line 2
    .line 3
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 8
    .line 9
    iget v2, p0, Lkkt;->d:F

    .line 10
    .line 11
    cmpg-float v2, v0, v2

    .line 12
    .line 13
    if-gez v2, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 19
    .line 20
    :goto_0
    invoke-virtual {v1, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget-object v2, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 27
    .line 28
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 29
    .line 30
    int-to-float v2, v2

    .line 31
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 32
    .line 33
    iget v3, v3, Landroid/graphics/Rect;->left:I

    .line 34
    .line 35
    int-to-float v3, v3

    .line 36
    iget-object v4, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 37
    .line 38
    invoke-static {v2, v3, v0, v4}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iput v2, v1, Landroid/graphics/RectF;->left:F

    .line 43
    .line 44
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 45
    .line 46
    iget v2, p0, Lkkt;->F:F

    .line 47
    .line 48
    iget v3, p0, Lkkt;->G:F

    .line 49
    .line 50
    iget-object v4, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 51
    .line 52
    invoke-static {v2, v3, v0, v4}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    iput v2, v1, Landroid/graphics/RectF;->top:F

    .line 57
    .line 58
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 59
    .line 60
    iget-object v2, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 61
    .line 62
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 63
    .line 64
    int-to-float v2, v2

    .line 65
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 66
    .line 67
    iget v3, v3, Landroid/graphics/Rect;->right:I

    .line 68
    .line 69
    int-to-float v3, v3

    .line 70
    iget-object v4, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 71
    .line 72
    invoke-static {v2, v3, v0, v4}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iput v2, v1, Landroid/graphics/RectF;->right:F

    .line 77
    .line 78
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 79
    .line 80
    iget-object v2, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 81
    .line 82
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 83
    .line 84
    int-to-float v2, v2

    .line 85
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 86
    .line 87
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 88
    .line 89
    int-to-float v3, v3

    .line 90
    iget-object v4, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 91
    .line 92
    invoke-static {v2, v3, v0, v4}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    iput v2, v1, Landroid/graphics/RectF;->bottom:F

    .line 97
    .line 98
    :goto_1
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 99
    .line 100
    const/4 v2, 0x0

    .line 101
    const/high16 v3, 0x3f800000    # 1.0f

    .line 102
    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    iget v1, p0, Lkkt;->d:F

    .line 106
    .line 107
    cmpg-float v1, v0, v1

    .line 108
    .line 109
    if-gez v1, :cond_2

    .line 110
    .line 111
    iget v1, p0, Lkkt;->H:F

    .line 112
    .line 113
    iput v1, p0, Lkkt;->J:F

    .line 114
    .line 115
    iget v1, p0, Lkkt;->F:F

    .line 116
    .line 117
    iput v1, p0, Lkkt;->K:F

    .line 118
    .line 119
    invoke-direct {p0, v2}, Lkkt;->B(F)V

    .line 120
    .line 121
    .line 122
    move v1, v2

    .line 123
    goto :goto_2

    .line 124
    :cond_2
    iget v1, p0, Lkkt;->I:F

    .line 125
    .line 126
    iput v1, p0, Lkkt;->J:F

    .line 127
    .line 128
    iget v1, p0, Lkkt;->G:F

    .line 129
    .line 130
    const/4 v4, 0x0

    .line 131
    iget v5, p0, Lkkt;->e:I

    .line 132
    .line 133
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    int-to-float v4, v4

    .line 138
    sub-float/2addr v1, v4

    .line 139
    iput v1, p0, Lkkt;->K:F

    .line 140
    .line 141
    invoke-direct {p0, v3}, Lkkt;->B(F)V

    .line 142
    .line 143
    .line 144
    move v1, v3

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    iget v1, p0, Lkkt;->H:F

    .line 147
    .line 148
    iget v4, p0, Lkkt;->I:F

    .line 149
    .line 150
    iget-object v5, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 151
    .line 152
    invoke-static {v1, v4, v0, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    iput v1, p0, Lkkt;->J:F

    .line 157
    .line 158
    iget v1, p0, Lkkt;->F:F

    .line 159
    .line 160
    iget v4, p0, Lkkt;->G:F

    .line 161
    .line 162
    iget-object v5, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 163
    .line 164
    invoke-static {v1, v4, v0, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    iput v1, p0, Lkkt;->K:F

    .line 169
    .line 170
    invoke-direct {p0, v0}, Lkkt;->B(F)V

    .line 171
    .line 172
    .line 173
    move v1, v0

    .line 174
    :goto_2
    sub-float v4, v3, v0

    .line 175
    .line 176
    sget-object v5, Lkhf;->b:Landroid/animation/TimeInterpolator;

    .line 177
    .line 178
    invoke-static {v2, v3, v4, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    sub-float v4, v3, v4

    .line 183
    .line 184
    iput v4, p0, Lkkt;->ao:F

    .line 185
    .line 186
    iget-object v4, p0, Lkkt;->a:Landroid/view/View;

    .line 187
    .line 188
    invoke-virtual {v4}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 189
    .line 190
    .line 191
    sget-object v4, Lkhf;->b:Landroid/animation/TimeInterpolator;

    .line 192
    .line 193
    invoke-static {v3, v2, v0, v4}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    iput v4, p0, Lkkt;->ap:F

    .line 198
    .line 199
    iget-object v4, p0, Lkkt;->a:Landroid/view/View;

    .line 200
    .line 201
    invoke-virtual {v4}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 202
    .line 203
    .line 204
    iget-object v4, p0, Lkkt;->g:Landroid/content/res/ColorStateList;

    .line 205
    .line 206
    iget-object v5, p0, Lkkt;->f:Landroid/content/res/ColorStateList;

    .line 207
    .line 208
    if-eq v4, v5, :cond_4

    .line 209
    .line 210
    iget-object v4, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 211
    .line 212
    invoke-direct {p0, v5}, Lkkt;->y(Landroid/content/res/ColorStateList;)I

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    invoke-virtual {p0}, Lkkt;->c()I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    invoke-static {v5, v6, v1}, Lkkt;->x(IIF)I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    invoke-virtual {v4, v1}, Landroid/text/TextPaint;->setColor(I)V

    .line 225
    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_4
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 229
    .line 230
    invoke-virtual {p0}, Lkkt;->c()I

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    invoke-virtual {v1, v4}, Landroid/text/TextPaint;->setColor(I)V

    .line 235
    .line 236
    .line 237
    :goto_3
    iget v1, p0, Lkkt;->aj:F

    .line 238
    .line 239
    iget v4, p0, Lkkt;->ak:F

    .line 240
    .line 241
    cmpl-float v5, v1, v4

    .line 242
    .line 243
    if-eqz v5, :cond_5

    .line 244
    .line 245
    iget-object v5, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 246
    .line 247
    sget-object v6, Lkhf;->b:Landroid/animation/TimeInterpolator;

    .line 248
    .line 249
    invoke-static {v4, v1, v0, v6}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    invoke-virtual {v5, v1}, Landroid/text/TextPaint;->setLetterSpacing(F)V

    .line 254
    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_5
    iget-object v4, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 258
    .line 259
    invoke-virtual {v4, v1}, Landroid/text/TextPaint;->setLetterSpacing(F)V

    .line 260
    .line 261
    .line 262
    :goto_4
    iget v1, p0, Lkkt;->af:F

    .line 263
    .line 264
    iget v4, p0, Lkkt;->ab:F

    .line 265
    .line 266
    const/4 v5, 0x0

    .line 267
    invoke-static {v1, v4, v0, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    iput v1, p0, Lkkt;->R:F

    .line 272
    .line 273
    iget v1, p0, Lkkt;->ag:F

    .line 274
    .line 275
    iget v4, p0, Lkkt;->ac:F

    .line 276
    .line 277
    invoke-static {v1, v4, v0, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    iput v1, p0, Lkkt;->S:F

    .line 282
    .line 283
    iget v1, p0, Lkkt;->ah:F

    .line 284
    .line 285
    iget v4, p0, Lkkt;->ad:F

    .line 286
    .line 287
    invoke-static {v1, v4, v0, v5}, Lkkt;->w(FFFLandroid/animation/TimeInterpolator;)F

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    iput v1, p0, Lkkt;->T:F

    .line 292
    .line 293
    iget-object v1, p0, Lkkt;->ai:Landroid/content/res/ColorStateList;

    .line 294
    .line 295
    invoke-direct {p0, v1}, Lkkt;->y(Landroid/content/res/ColorStateList;)I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    iget-object v4, p0, Lkkt;->ae:Landroid/content/res/ColorStateList;

    .line 300
    .line 301
    invoke-direct {p0, v4}, Lkkt;->y(Landroid/content/res/ColorStateList;)I

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    invoke-static {v1, v4, v0}, Lkkt;->x(IIF)I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    iput v1, p0, Lkkt;->U:I

    .line 310
    .line 311
    iget-object v4, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 312
    .line 313
    iget v5, p0, Lkkt;->R:F

    .line 314
    .line 315
    iget v6, p0, Lkkt;->S:F

    .line 316
    .line 317
    iget v7, p0, Lkkt;->T:F

    .line 318
    .line 319
    invoke-virtual {v4, v5, v6, v7, v1}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 320
    .line 321
    .line 322
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 323
    .line 324
    if-eqz v1, :cond_7

    .line 325
    .line 326
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 327
    .line 328
    invoke-virtual {v1}, Landroid/text/TextPaint;->getAlpha()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    iget v4, p0, Lkkt;->d:F

    .line 333
    .line 334
    cmpg-float v5, v0, v4

    .line 335
    .line 336
    if-gtz v5, :cond_6

    .line 337
    .line 338
    iget v5, p0, Lkkt;->x:F

    .line 339
    .line 340
    invoke-static {v3, v2, v5, v4, v0}, Lkhf;->a(FFFFF)F

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    goto :goto_5

    .line 345
    :cond_6
    invoke-static {v2, v3, v4, v3, v0}, Lkhf;->a(FFFFF)F

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    :goto_5
    int-to-float v1, v1

    .line 350
    iget-object v2, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 351
    .line 352
    mul-float/2addr v0, v1

    .line 353
    float-to-int v0, v0

    .line 354
    invoke-virtual {v2, v0}, Landroid/text/TextPaint;->setAlpha(I)V

    .line 355
    .line 356
    .line 357
    iget-object v0, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 358
    .line 359
    iget v1, p0, Lkkt;->R:F

    .line 360
    .line 361
    iget v2, p0, Lkkt;->S:F

    .line 362
    .line 363
    iget v3, p0, Lkkt;->T:F

    .line 364
    .line 365
    iget v4, p0, Lkkt;->U:I

    .line 366
    .line 367
    invoke-virtual {v0}, Landroid/text/TextPaint;->getAlpha()I

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    invoke-static {v4, v5}, Lkjt;->f(II)I

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 376
    .line 377
    .line 378
    :cond_7
    iget-object p0, p0, Lkkt;->a:Landroid/view/View;

    .line 379
    .line 380
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 381
    .line 382
    .line 383
    return-void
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
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method


# virtual methods
.method public final a()F
    .locals 2

    .line 1
    iget-object v0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 2
    .line 3
    iget v1, p0, Lkkt;->E:F

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setTextSize(F)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lkkt;->i:Landroid/graphics/Typeface;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    .line 12
    .line 13
    iget v1, p0, Lkkt;->aj:F

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setLetterSpacing(F)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/text/TextPaint;->ascent()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    neg-float v0, v0

    .line 25
    iget-object p0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/text/TextPaint;->descent()F

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    add-float/2addr v0, p0

    .line 32
    return v0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final b()F
    .locals 2

    .line 1
    iget-object v0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 2
    .line 3
    iget v1, p0, Lkkt;->D:F

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setTextSize(F)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lkkt;->l:Landroid/graphics/Typeface;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    .line 12
    .line 13
    iget v1, p0, Lkkt;->ak:F

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/text/TextPaint;->setLetterSpacing(F)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/text/TextPaint;->ascent()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    neg-float v0, v0

    .line 25
    iget-object p0, p0, Lkkt;->Y:Landroid/text/TextPaint;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/text/TextPaint;->descent()F

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    add-float/2addr v0, p0

    .line 32
    return v0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->g:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lkkt;->y(Landroid/content/res/ColorStateList;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    move-result v8

    .line 5
    iget-object v1, p0, Lkkt;->M:Ljava/lang/CharSequence;

    .line 6
    .line 7
    if-eqz v1, :cond_7

    .line 8
    .line 9
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    cmpl-float v1, v1, v2

    .line 17
    .line 18
    if-lez v1, :cond_7

    .line 19
    .line 20
    iget-object v1, p0, Lkkt;->A:Landroid/graphics/RectF;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    cmpl-float v1, v1, v2

    .line 27
    .line 28
    if-lez v1, :cond_7

    .line 29
    .line 30
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 31
    .line 32
    iget v2, p0, Lkkt;->Q:F

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroid/text/TextPaint;->setTextSize(F)V

    .line 35
    .line 36
    .line 37
    iget v1, p0, Lkkt;->J:F

    .line 38
    .line 39
    iget v2, p0, Lkkt;->K:F

    .line 40
    .line 41
    iget v3, p0, Lkkt;->P:F

    .line 42
    .line 43
    const/high16 v4, 0x3f800000    # 1.0f

    .line 44
    .line 45
    cmpl-float v4, v3, v4

    .line 46
    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    iget-boolean v4, p0, Lkkt;->c:Z

    .line 50
    .line 51
    if-nez v4, :cond_0

    .line 52
    .line 53
    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-direct {p0}, Lkkt;->E()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_5

    .line 61
    .line 62
    iget-boolean v3, p0, Lkkt;->c:Z

    .line 63
    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    iget v3, p0, Lkkt;->b:F

    .line 67
    .line 68
    iget v4, p0, Lkkt;->d:F

    .line 69
    .line 70
    cmpl-float v3, v3, v4

    .line 71
    .line 72
    if-lez v3, :cond_5

    .line 73
    .line 74
    :cond_1
    iget v1, p0, Lkkt;->J:F

    .line 75
    .line 76
    iget-object v3, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 77
    .line 78
    const/4 v9, 0x0

    .line 79
    invoke-virtual {v3, v9}, Landroid/text/StaticLayout;->getLineStart(I)I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    int-to-float v3, v3

    .line 84
    sub-float/2addr v1, v3

    .line 85
    iget-object v3, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 86
    .line 87
    invoke-virtual {v3}, Landroid/text/TextPaint;->getAlpha()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 92
    .line 93
    .line 94
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 95
    .line 96
    if-nez v1, :cond_2

    .line 97
    .line 98
    int-to-float v1, v10

    .line 99
    iget-object v2, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 100
    .line 101
    iget v3, p0, Lkkt;->ap:F

    .line 102
    .line 103
    mul-float/2addr v3, v1

    .line 104
    float-to-int v1, v3

    .line 105
    invoke-virtual {v2, v1}, Landroid/text/TextPaint;->setAlpha(I)V

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 109
    .line 110
    iget v2, p0, Lkkt;->R:F

    .line 111
    .line 112
    iget v3, p0, Lkkt;->S:F

    .line 113
    .line 114
    iget v4, p0, Lkkt;->T:F

    .line 115
    .line 116
    iget v5, p0, Lkkt;->U:I

    .line 117
    .line 118
    invoke-virtual {v1}, Landroid/text/TextPaint;->getAlpha()I

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    invoke-static {v5, v6}, Lkjt;->f(II)I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 130
    .line 131
    invoke-virtual {v1, p1}, Landroid/text/StaticLayout;->draw(Landroid/graphics/Canvas;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 135
    .line 136
    if-nez v1, :cond_3

    .line 137
    .line 138
    int-to-float v1, v10

    .line 139
    iget-object v2, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 140
    .line 141
    iget v3, p0, Lkkt;->ao:F

    .line 142
    .line 143
    mul-float/2addr v3, v1

    .line 144
    float-to-int v1, v3

    .line 145
    invoke-virtual {v2, v1}, Landroid/text/TextPaint;->setAlpha(I)V

    .line 146
    .line 147
    .line 148
    :cond_3
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 149
    .line 150
    iget v2, p0, Lkkt;->R:F

    .line 151
    .line 152
    iget v3, p0, Lkkt;->S:F

    .line 153
    .line 154
    iget v4, p0, Lkkt;->T:F

    .line 155
    .line 156
    iget v5, p0, Lkkt;->U:I

    .line 157
    .line 158
    invoke-virtual {v1}, Landroid/text/TextPaint;->getAlpha()I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    invoke-static {v5, v6}, Lkjt;->f(II)I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 167
    .line 168
    .line 169
    iget-object v1, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 170
    .line 171
    invoke-virtual {v1, v9}, Landroid/text/StaticLayout;->getLineBaseline(I)I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    iget-object v2, p0, Lkkt;->aq:Ljava/lang/CharSequence;

    .line 176
    .line 177
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    int-to-float v11, v1

    .line 182
    const/4 v5, 0x0

    .line 183
    iget-object v7, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 184
    .line 185
    const/4 v3, 0x0

    .line 186
    move-object v1, p1

    .line 187
    move v6, v11

    .line 188
    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V

    .line 189
    .line 190
    .line 191
    iget-object v1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 192
    .line 193
    iget v2, p0, Lkkt;->R:F

    .line 194
    .line 195
    iget v3, p0, Lkkt;->S:F

    .line 196
    .line 197
    iget v4, p0, Lkkt;->T:F

    .line 198
    .line 199
    iget v5, p0, Lkkt;->U:I

    .line 200
    .line 201
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 202
    .line 203
    .line 204
    iget-boolean v1, p0, Lkkt;->c:Z

    .line 205
    .line 206
    if-nez v1, :cond_6

    .line 207
    .line 208
    iget-object v1, p0, Lkkt;->aq:Ljava/lang/CharSequence;

    .line 209
    .line 210
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    const-string v2, "\u2026"

    .line 219
    .line 220
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_4

    .line 225
    .line 226
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    add-int/lit8 v2, v2, -0x1

    .line 231
    .line 232
    invoke-virtual {v1, v9, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    :cond_4
    iget-object v2, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 237
    .line 238
    invoke-virtual {v2, v10}, Landroid/text/TextPaint;->setAlpha(I)V

    .line 239
    .line 240
    .line 241
    iget-object v2, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 242
    .line 243
    invoke-virtual {v2, v9}, Landroid/text/StaticLayout;->getLineEnd(I)I

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    const/4 v4, 0x0

    .line 256
    iget-object v6, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 257
    .line 258
    const/4 v2, 0x0

    .line 259
    move-object v0, p1

    .line 260
    move v5, v11

    .line 261
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    .line 262
    .line 263
    .line 264
    goto :goto_0

    .line 265
    :cond_5
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 269
    .line 270
    invoke-virtual {v0, p1}, Landroid/text/StaticLayout;->draw(Landroid/graphics/Canvas;)V

    .line 271
    .line 272
    .line 273
    :cond_6
    :goto_0
    invoke-virtual {p1, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 274
    .line 275
    .line 276
    :cond_7
    return-void
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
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

.method public final e(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->k:Landroid/graphics/Typeface;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lknj;->i(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lkkt;->j:Landroid/graphics/Typeface;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lkkt;->n:Landroid/graphics/Typeface;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {p1, v0}, Lknj;->i(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lkkt;->m:Landroid/graphics/Typeface;

    .line 20
    .line 21
    :cond_1
    iget-object p1, p0, Lkkt;->j:Landroid/graphics/Typeface;

    .line 22
    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lkkt;->k:Landroid/graphics/Typeface;

    .line 26
    .line 27
    :cond_2
    iput-object p1, p0, Lkkt;->i:Landroid/graphics/Typeface;

    .line 28
    .line 29
    iget-object p1, p0, Lkkt;->m:Landroid/graphics/Typeface;

    .line 30
    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lkkt;->n:Landroid/graphics/Typeface;

    .line 34
    .line 35
    :cond_3
    iput-object p1, p0, Lkkt;->l:Landroid/graphics/Typeface;

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    invoke-virtual {p0, p1}, Lkkt;->g(Z)V

    .line 39
    .line 40
    .line 41
    return-void
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lkkt;->g(Z)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final g(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lkkt;->a:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lkkt;->a:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-gtz v0, :cond_1

    .line 17
    .line 18
    :cond_0
    if-eqz p1, :cond_10

    .line 19
    .line 20
    move p1, v1

    .line 21
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 22
    .line 23
    invoke-direct {p0, v0, p1}, Lkkt;->A(FZ)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lkkt;->M:Ljava/lang/CharSequence;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v3, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 35
    .line 36
    invoke-virtual {v2}, Landroid/text/StaticLayout;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    int-to-float v2, v2

    .line 41
    iget-object v4, p0, Lkkt;->o:Landroid/text/TextUtils$TruncateAt;

    .line 42
    .line 43
    invoke-static {v0, v3, v2, v4}, Landroid/text/TextUtils;->ellipsize(Ljava/lang/CharSequence;Landroid/text/TextPaint;FLandroid/text/TextUtils$TruncateAt;)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lkkt;->aq:Ljava/lang/CharSequence;

    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, Lkkt;->aq:Ljava/lang/CharSequence;

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-object v3, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 55
    .line 56
    invoke-static {v3, v0}, Lkkt;->F(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput v0, p0, Lkkt;->an:F

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    iput v2, p0, Lkkt;->an:F

    .line 64
    .line 65
    :goto_0
    iget v0, p0, Lkkt;->C:I

    .line 66
    .line 67
    iget-boolean v3, p0, Lkkt;->N:Z

    .line 68
    .line 69
    invoke-static {v0, v3}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    and-int/lit8 v3, v0, 0x70

    .line 74
    .line 75
    const/16 v4, 0x50

    .line 76
    .line 77
    const/16 v5, 0x30

    .line 78
    .line 79
    const/high16 v6, 0x40000000    # 2.0f

    .line 80
    .line 81
    if-eq v3, v5, :cond_5

    .line 82
    .line 83
    if-eq v3, v4, :cond_4

    .line 84
    .line 85
    iget-object v3, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 86
    .line 87
    invoke-virtual {v3}, Landroid/text/TextPaint;->descent()F

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    invoke-virtual {v3}, Landroid/text/TextPaint;->ascent()F

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    sub-float/2addr v7, v3

    .line 96
    div-float/2addr v7, v6

    .line 97
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 98
    .line 99
    invoke-virtual {v3}, Landroid/graphics/Rect;->centerY()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    int-to-float v3, v3

    .line 104
    sub-float/2addr v3, v7

    .line 105
    iput v3, p0, Lkkt;->G:F

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 109
    .line 110
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 111
    .line 112
    int-to-float v3, v3

    .line 113
    iget-object v7, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 114
    .line 115
    invoke-virtual {v7}, Landroid/text/TextPaint;->ascent()F

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    add-float/2addr v3, v7

    .line 120
    iput v3, p0, Lkkt;->G:F

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    iget-object v3, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 124
    .line 125
    iget v3, v3, Landroid/graphics/Rect;->top:I

    .line 126
    .line 127
    int-to-float v3, v3

    .line 128
    iput v3, p0, Lkkt;->G:F

    .line 129
    .line 130
    :goto_1
    const v3, 0x800007

    .line 131
    .line 132
    .line 133
    and-int/2addr v0, v3

    .line 134
    const/4 v7, 0x5

    .line 135
    if-eq v0, v1, :cond_7

    .line 136
    .line 137
    if-eq v0, v7, :cond_6

    .line 138
    .line 139
    iget-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 140
    .line 141
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 142
    .line 143
    int-to-float v0, v0

    .line 144
    iput v0, p0, Lkkt;->I:F

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_6
    iget-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 148
    .line 149
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 150
    .line 151
    int-to-float v0, v0

    .line 152
    iget v8, p0, Lkkt;->an:F

    .line 153
    .line 154
    sub-float/2addr v0, v8

    .line 155
    iput v0, p0, Lkkt;->I:F

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_7
    iget-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    int-to-float v0, v0

    .line 165
    iget v8, p0, Lkkt;->an:F

    .line 166
    .line 167
    div-float/2addr v8, v6

    .line 168
    sub-float/2addr v0, v8

    .line 169
    iput v0, p0, Lkkt;->I:F

    .line 170
    .line 171
    :goto_2
    invoke-direct {p0, v2, p1}, Lkkt;->A(FZ)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 175
    .line 176
    if-eqz p1, :cond_8

    .line 177
    .line 178
    invoke-virtual {p1}, Landroid/text/StaticLayout;->getHeight()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    int-to-float p1, p1

    .line 183
    goto :goto_3

    .line 184
    :cond_8
    move p1, v2

    .line 185
    :goto_3
    iget-object v0, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 186
    .line 187
    if-eqz v0, :cond_9

    .line 188
    .line 189
    iget v8, p0, Lkkt;->r:I

    .line 190
    .line 191
    if-le v8, v1, :cond_9

    .line 192
    .line 193
    invoke-virtual {v0}, Landroid/text/StaticLayout;->getWidth()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    int-to-float v2, v0

    .line 198
    goto :goto_4

    .line 199
    :cond_9
    iget-object v0, p0, Lkkt;->M:Ljava/lang/CharSequence;

    .line 200
    .line 201
    if-eqz v0, :cond_a

    .line 202
    .line 203
    iget-object v2, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 204
    .line 205
    invoke-static {v2, v0}, Lkkt;->F(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    :cond_a
    :goto_4
    iget-object v0, p0, Lkkt;->am:Landroid/text/StaticLayout;

    .line 210
    .line 211
    if-eqz v0, :cond_b

    .line 212
    .line 213
    invoke-virtual {v0}, Landroid/text/StaticLayout;->getLineCount()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    goto :goto_5

    .line 218
    :cond_b
    const/4 v0, 0x0

    .line 219
    :goto_5
    iput v0, p0, Lkkt;->h:I

    .line 220
    .line 221
    iget v0, p0, Lkkt;->B:I

    .line 222
    .line 223
    iget-boolean v8, p0, Lkkt;->N:Z

    .line 224
    .line 225
    invoke-static {v0, v8}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    and-int/lit8 v8, v0, 0x70

    .line 230
    .line 231
    if-eq v8, v5, :cond_d

    .line 232
    .line 233
    if-eq v8, v4, :cond_c

    .line 234
    .line 235
    div-float/2addr p1, v6

    .line 236
    iget-object v4, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 237
    .line 238
    invoke-virtual {v4}, Landroid/graphics/Rect;->centerY()I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    int-to-float v4, v4

    .line 243
    sub-float/2addr v4, p1

    .line 244
    iput v4, p0, Lkkt;->F:F

    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_c
    iget-object v4, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 248
    .line 249
    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    .line 250
    .line 251
    int-to-float v4, v4

    .line 252
    sub-float/2addr v4, p1

    .line 253
    iget-object p1, p0, Lkkt;->X:Landroid/text/TextPaint;

    .line 254
    .line 255
    invoke-virtual {p1}, Landroid/text/TextPaint;->descent()F

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    add-float/2addr v4, p1

    .line 260
    iput v4, p0, Lkkt;->F:F

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_d
    iget-object p1, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 264
    .line 265
    iget p1, p1, Landroid/graphics/Rect;->top:I

    .line 266
    .line 267
    int-to-float p1, p1

    .line 268
    iput p1, p0, Lkkt;->F:F

    .line 269
    .line 270
    :goto_6
    and-int p1, v0, v3

    .line 271
    .line 272
    if-eq p1, v1, :cond_f

    .line 273
    .line 274
    if-eq p1, v7, :cond_e

    .line 275
    .line 276
    iget-object p1, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 277
    .line 278
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 279
    .line 280
    int-to-float p1, p1

    .line 281
    iput p1, p0, Lkkt;->H:F

    .line 282
    .line 283
    goto :goto_7

    .line 284
    :cond_e
    iget-object p1, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 285
    .line 286
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 287
    .line 288
    int-to-float p1, p1

    .line 289
    sub-float/2addr p1, v2

    .line 290
    iput p1, p0, Lkkt;->H:F

    .line 291
    .line 292
    goto :goto_7

    .line 293
    :cond_f
    iget-object p1, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 294
    .line 295
    invoke-virtual {p1}, Landroid/graphics/Rect;->centerX()I

    .line 296
    .line 297
    .line 298
    move-result p1

    .line 299
    int-to-float p1, p1

    .line 300
    div-float/2addr v2, v6

    .line 301
    sub-float/2addr p1, v2

    .line 302
    iput p1, p0, Lkkt;->H:F

    .line 303
    .line 304
    :goto_7
    iget p1, p0, Lkkt;->b:F

    .line 305
    .line 306
    invoke-direct {p0, p1}, Lkkt;->B(F)V

    .line 307
    .line 308
    .line 309
    invoke-direct {p0}, Lkkt;->z()V

    .line 310
    .line 311
    .line 312
    :cond_10
    return-void
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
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

.method public final h(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lkkt;->D(Landroid/graphics/Rect;IIII)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lkkt;->z:Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lkkt;->W:Z

    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final i(I)V
    .locals 3

    .line 1
    new-instance v0, Lkna;

    .line 2
    .line 3
    iget-object v1, p0, Lkkt;->a:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lkna;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lkna;->i:Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lkkt;->g:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    :cond_0
    iget p1, v0, Lkna;->j:F

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    cmpl-float v1, p1, v1

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iput p1, p0, Lkkt;->E:F

    .line 26
    .line 27
    :cond_1
    iget-object p1, v0, Lkna;->a:Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iput-object p1, p0, Lkkt;->ae:Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    :cond_2
    iget p1, v0, Lkna;->e:F

    .line 34
    .line 35
    iput p1, p0, Lkkt;->ac:F

    .line 36
    .line 37
    iget p1, v0, Lkna;->f:F

    .line 38
    .line 39
    iput p1, p0, Lkkt;->ad:F

    .line 40
    .line 41
    iget p1, v0, Lkna;->g:F

    .line 42
    .line 43
    iput p1, p0, Lkkt;->ab:F

    .line 44
    .line 45
    iget p1, v0, Lkna;->h:F

    .line 46
    .line 47
    iput p1, p0, Lkkt;->aj:F

    .line 48
    .line 49
    iget-object p1, p0, Lkkt;->v:Lknb;

    .line 50
    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Lknb;->a()V

    .line 54
    .line 55
    .line 56
    :cond_3
    new-instance p1, Lknb;

    .line 57
    .line 58
    new-instance v1, Lkks;

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    invoke-direct {v1, p0, v2}, Lkks;-><init>(Lkkt;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lkna;->a()Landroid/graphics/Typeface;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {p1, v1, v2}, Lknb;-><init>(Lkmx;Landroid/graphics/Typeface;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lkkt;->v:Lknb;

    .line 72
    .line 73
    iget-object p1, p0, Lkkt;->a:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object v1, p0, Lkkt;->v:Lknb;

    .line 80
    .line 81
    invoke-virtual {v0, p1, v1}, Lkna;->b(Landroid/content/Context;Lknb;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lkkt;->f()V

    .line 85
    .line 86
    .line 87
    return-void
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final j(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->g:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lkkt;->g:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    invoke-virtual {p0}, Lkkt;->f()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final k(I)V
    .locals 1

    .line 1
    iget v0, p0, Lkkt;->C:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lkkt;->C:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lkkt;->f()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final l(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lkkt;->D(Landroid/graphics/Rect;IIII)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lkkt;->y:Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lkkt;->W:Z

    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final m(I)V
    .locals 3

    .line 1
    new-instance v0, Lkna;

    .line 2
    .line 3
    iget-object v1, p0, Lkkt;->a:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lkna;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lkna;->i:Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lkkt;->f:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    :cond_0
    iget p1, v0, Lkna;->j:F

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    cmpl-float v1, p1, v1

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iput p1, p0, Lkkt;->D:F

    .line 26
    .line 27
    :cond_1
    iget-object p1, v0, Lkna;->a:Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iput-object p1, p0, Lkkt;->ai:Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    :cond_2
    iget p1, v0, Lkna;->e:F

    .line 34
    .line 35
    iput p1, p0, Lkkt;->ag:F

    .line 36
    .line 37
    iget p1, v0, Lkna;->f:F

    .line 38
    .line 39
    iput p1, p0, Lkkt;->ah:F

    .line 40
    .line 41
    iget p1, v0, Lkna;->g:F

    .line 42
    .line 43
    iput p1, p0, Lkkt;->af:F

    .line 44
    .line 45
    iget p1, v0, Lkna;->h:F

    .line 46
    .line 47
    iput p1, p0, Lkkt;->ak:F

    .line 48
    .line 49
    iget-object p1, p0, Lkkt;->u:Lknb;

    .line 50
    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Lknb;->a()V

    .line 54
    .line 55
    .line 56
    :cond_3
    new-instance p1, Lknb;

    .line 57
    .line 58
    new-instance v1, Lkks;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-direct {v1, p0, v2}, Lkks;-><init>(Lkkt;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lkna;->a()Landroid/graphics/Typeface;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {p1, v1, v2}, Lknb;-><init>(Lkmx;Landroid/graphics/Typeface;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lkkt;->u:Lknb;

    .line 72
    .line 73
    iget-object p1, p0, Lkkt;->a:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object v1, p0, Lkkt;->u:Lknb;

    .line 80
    .line 81
    invoke-virtual {v0, p1, v1}, Lkna;->b(Landroid/content/Context;Lknb;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lkkt;->f()V

    .line 85
    .line 86
    .line 87
    return-void
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final n(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkkt;->f:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lkkt;->f:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    invoke-virtual {p0}, Lkkt;->f()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final o(I)V
    .locals 1

    .line 1
    iget v0, p0, Lkkt;->B:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lkkt;->B:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lkkt;->f()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final p(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    invoke-static {p1, v0, v1}, Lta;->C(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lkkt;->b:F

    .line 9
    .line 10
    cmpl-float v0, p1, v0

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput p1, p0, Lkkt;->b:F

    .line 15
    .line 16
    invoke-direct {p0}, Lkkt;->z()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final q(F)V
    .locals 0

    .line 1
    iput p1, p0, Lkkt;->x:F

    .line 2
    .line 3
    invoke-direct {p0}, Lkkt;->v()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lkkt;->d:F

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final r(Landroid/animation/TimeInterpolator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkkt;->Z:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkkt;->f()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final s(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lkkt;->p:Ljava/lang/CharSequence;

    .line 4
    .line 5
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    iput-object p1, p0, Lkkt;->p:Ljava/lang/CharSequence;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lkkt;->M:Ljava/lang/CharSequence;

    .line 17
    .line 18
    invoke-virtual {p0}, Lkkt;->f()V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final t(Landroid/animation/TimeInterpolator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkkt;->aa:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkkt;->f()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final u()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lkkt;->O:Z

    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
