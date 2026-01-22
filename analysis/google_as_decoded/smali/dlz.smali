.class final Ldlz;
.super Ldit;
.source "PG"

# interfaces
.implements Ldjy;
.implements Lclw;


# static fields
.field public static final synthetic B:I

.field private static final C:Llph;


# instance fields
.field private final D:Ldhx;

.field private final E:Lcji;

.field private final F:Lcpc;

.field private final G:Lj$/util/Optional;

.field private final I:Lj$/util/Optional;

.field private J:I

.field private K:I

.field private L:I

.field private M:Landroid/text/SpannableString;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldlz;->C:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lcji;Ldkd;Ldkr;Ldhx;Lftc;Lnzn;Ldmb;Ldki;Ldin;Lmar;Lcnt;Lcpc;Lj$/util/Optional;Lj$/util/Optional;)V
    .locals 15

    .line 1
    move-object v14, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    move-object v0, p0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    move-object/from16 v3, p2

    .line 7
    .line 8
    move-object/from16 v4, p3

    .line 9
    .line 10
    move-object/from16 v5, p4

    .line 11
    .line 12
    move-object/from16 v6, p6

    .line 13
    .line 14
    move-object/from16 v7, p7

    .line 15
    .line 16
    move-object/from16 v8, p8

    .line 17
    .line 18
    move-object/from16 v9, p9

    .line 19
    .line 20
    move-object/from16 v10, p10

    .line 21
    .line 22
    move-object/from16 v11, p11

    .line 23
    .line 24
    move-object/from16 v12, p12

    .line 25
    .line 26
    move-object/from16 v13, p13

    .line 27
    .line 28
    invoke-direct/range {v0 .. v13}, Ldit;-><init>(ILandroid/content/Context;Lcji;Ldkd;Ldkr;Lftc;Lnzn;Ldiv;Ldki;Ldin;Lmar;Lcnt;Lcpc;)V

    .line 29
    .line 30
    .line 31
    const/high16 v0, -0x80000000

    .line 32
    .line 33
    iput v0, v14, Ldlz;->J:I

    .line 34
    .line 35
    move-object/from16 v0, p5

    .line 36
    .line 37
    iput-object v0, v14, Ldlz;->D:Ldhx;

    .line 38
    .line 39
    move-object/from16 v0, p2

    .line 40
    .line 41
    iput-object v0, v14, Ldlz;->E:Lcji;

    .line 42
    .line 43
    move-object/from16 v0, p13

    .line 44
    .line 45
    iput-object v0, v14, Ldlz;->F:Lcpc;

    .line 46
    .line 47
    move-object/from16 v0, p14

    .line 48
    .line 49
    iput-object v0, v14, Ldlz;->G:Lj$/util/Optional;

    .line 50
    .line 51
    move-object/from16 v0, p15

    .line 52
    .line 53
    iput-object v0, v14, Ldlz;->I:Lj$/util/Optional;

    .line 54
    .line 55
    sget-object v0, Ldlz;->C:Llph;

    .line 56
    .line 57
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Llpe;

    .line 62
    .line 63
    const-string v1, "<init>"

    .line 64
    .line 65
    const/16 v2, 0x6b

    .line 66
    .line 67
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/MediaCaptionOverlayLifecycleOwner"

    .line 68
    .line 69
    const-string v4, "MediaCaptionOverlayLifecycleOwner.java"

    .line 70
    .line 71
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llpe;

    .line 76
    .line 77
    const-string v1, "MediaCaptionOverlayLifecycleOwner()"

    .line 78
    .line 79
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-void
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

.method private final e()Landroid/widget/ScrollView;
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p0}, Ldlz;->q()I

    .line 4
    .line 5
    .line 6
    const p0, 0x7f0a00ba

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/widget/ScrollView;

    .line 14
    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method private final h()V
    .locals 15

    .line 1
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 2
    .line 3
    iget-object v0, v0, Ldkd;->f:Labl;

    .line 4
    .line 5
    iget-object v1, p0, Ldit;->f:Ldkr;

    .line 6
    .line 7
    invoke-interface {v1}, Ldkr;->a()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ldkb;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    sget-object p0, Ldlz;->C:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string v0, "updateCaptionsTextView"

    .line 28
    .line 29
    const/16 v1, 0xe8

    .line 30
    .line 31
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/MediaCaptionOverlayLifecycleOwner"

    .line 32
    .line 33
    const-string v3, "MediaCaptionOverlayLifecycleOwner.java"

    .line 34
    .line 35
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    const-string v0, "updateCaptionsTextView(): Unexpected null captions"

    .line 42
    .line 43
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object v2, p0, Ldit;->o:Landroid/widget/TextView;

    .line 48
    .line 49
    new-instance v3, Landroid/text/SpannableStringBuilder;

    .line 50
    .line 51
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object v4, p0, Ldit;->g:Ldki;

    .line 55
    .line 56
    invoke-interface {v4}, Ldki;->x()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    const-string v5, "\n"

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    iget-object v4, p0, Ldlz;->M:Landroid/text/SpannableString;

    .line 66
    .line 67
    if-nez v4, :cond_1

    .line 68
    .line 69
    iget-object v4, p0, Ldlz;->H:Landroid/content/Context;

    .line 70
    .line 71
    new-instance v7, Landroid/text/SpannableString;

    .line 72
    .line 73
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const v8, 0x7f1300a1

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-direct {v7, v4}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0, v7}, Ldlz;->l(Landroid/text/SpannableString;)V

    .line 96
    .line 97
    .line 98
    new-instance v4, Landroid/text/style/AlignmentSpan$Standard;

    .line 99
    .line 100
    sget-object v8, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 101
    .line 102
    invoke-direct {v4, v8}, Landroid/text/style/AlignmentSpan$Standard;-><init>(Landroid/text/Layout$Alignment;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Landroid/text/SpannableString;->length()I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    const/16 v9, 0x21

    .line 110
    .line 111
    invoke-virtual {v7, v4, v6, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 112
    .line 113
    .line 114
    iput-object v7, p0, Ldlz;->M:Landroid/text/SpannableString;

    .line 115
    .line 116
    :cond_1
    iget-object v4, p0, Ldlz;->M:Landroid/text/SpannableString;

    .line 117
    .line 118
    invoke-virtual {v3, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 119
    .line 120
    .line 121
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    const/4 v8, -0x1

    .line 130
    add-int/2addr v7, v8

    .line 131
    :goto_0
    if-ltz v7, :cond_4

    .line 132
    .line 133
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    check-cast v9, Lchu;

    .line 138
    .line 139
    invoke-virtual {v9}, Lchu;->j()Lchq;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    sget-object v10, Lchq;->g:Lchq;

    .line 144
    .line 145
    if-eq v9, v10, :cond_3

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    add-int/lit8 v7, v7, -0x1

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_4
    move v7, v8

    .line 152
    :goto_1
    const/4 v9, 0x1

    .line 153
    if-ne v7, v8, :cond_5

    .line 154
    .line 155
    goto/16 :goto_7

    .line 156
    .line 157
    :cond_5
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    move v10, v6

    .line 162
    :goto_2
    if-ge v10, v4, :cond_d

    .line 163
    .line 164
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v11

    .line 168
    check-cast v11, Lchu;

    .line 169
    .line 170
    iget-object v12, p0, Ldlz;->E:Lcji;

    .line 171
    .line 172
    invoke-interface {v12}, Lcji;->O()Z

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    invoke-static {v11, v12}, Ldlz;->m(Lchu;Z)Z

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    if-eqz v12, :cond_8

    .line 181
    .line 182
    iget-object v12, p0, Ldlz;->F:Lcpc;

    .line 183
    .line 184
    invoke-interface {v12}, Lcpc;->I()Z

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    if-eqz v12, :cond_6

    .line 189
    .line 190
    iget-object v12, p0, Ldlz;->F:Lcpc;

    .line 191
    .line 192
    invoke-interface {v12}, Lcpc;->H()Z

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    if-eqz v12, :cond_6

    .line 197
    .line 198
    move v12, v9

    .line 199
    goto :goto_3

    .line 200
    :cond_6
    move v12, v6

    .line 201
    :goto_3
    iget-object v13, p0, Ldlz;->F:Lcpc;

    .line 202
    .line 203
    invoke-interface {v13}, Lcpc;->J()Z

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    if-eqz v13, :cond_7

    .line 208
    .line 209
    iget-object v13, p0, Ldlz;->F:Lcpc;

    .line 210
    .line 211
    invoke-interface {v13}, Lcpc;->H()Z

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    if-eqz v13, :cond_7

    .line 216
    .line 217
    move v13, v9

    .line 218
    goto :goto_4

    .line 219
    :cond_7
    move v13, v6

    .line 220
    :goto_4
    iget-object v14, p0, Ldlz;->D:Ldhx;

    .line 221
    .line 222
    invoke-interface {v14, v11, v12, v13}, Ldhx;->a(Lchu;ZZ)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    move-result v13

    .line 230
    if-nez v13, :cond_9

    .line 231
    .line 232
    new-instance v13, Ldlx;

    .line 233
    .line 234
    invoke-direct {v13, v11, v3}, Ldlx;-><init>(Lchu;Landroid/text/SpannableStringBuilder;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v8, v13}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, v12}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v11}, Lchu;->j()Lchq;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    invoke-static {v8}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    goto :goto_5

    .line 252
    :cond_8
    iget-object v12, p0, Ldlz;->D:Ldhx;

    .line 253
    .line 254
    invoke-interface {v12, v11}, Ldhx;->b(Lchu;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    invoke-virtual {v3, v12}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 259
    .line 260
    .line 261
    :cond_9
    :goto_5
    invoke-virtual {v11}, Lchu;->j()Lchq;

    .line 262
    .line 263
    .line 264
    move-result-object v12

    .line 265
    sget-object v13, Lchq;->g:Lchq;

    .line 266
    .line 267
    if-ne v12, v13, :cond_b

    .line 268
    .line 269
    iget-object v11, p0, Ldlz;->A:Lnzn;

    .line 270
    .line 271
    invoke-virtual {v11, v0}, Lnzn;->Q(Ldkb;)Z

    .line 272
    .line 273
    .line 274
    move-result v11

    .line 275
    if-nez v11, :cond_a

    .line 276
    .line 277
    invoke-virtual {v3, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 278
    .line 279
    .line 280
    goto :goto_6

    .line 281
    :cond_a
    iget-object v11, p0, Ldlz;->A:Lnzn;

    .line 282
    .line 283
    invoke-virtual {v11, v0}, Lnzn;->Q(Ldkb;)Z

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    if-eqz v11, :cond_c

    .line 288
    .line 289
    add-int/lit8 v11, v4, -0x1

    .line 290
    .line 291
    if-ge v10, v11, :cond_c

    .line 292
    .line 293
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->clear()V

    .line 294
    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_b
    add-int/lit8 v12, v4, -0x1

    .line 298
    .line 299
    if-ge v10, v12, :cond_c

    .line 300
    .line 301
    if-ge v10, v7, :cond_c

    .line 302
    .line 303
    iget-object v12, p0, Ldlz;->E:Lcji;

    .line 304
    .line 305
    invoke-interface {v12}, Lcji;->O()Z

    .line 306
    .line 307
    .line 308
    move-result v12

    .line 309
    invoke-static {v11, v12}, Ldlz;->m(Lchu;Z)Z

    .line 310
    .line 311
    .line 312
    move-result v11

    .line 313
    if-nez v11, :cond_c

    .line 314
    .line 315
    invoke-virtual {v3, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 316
    .line 317
    .line 318
    :cond_c
    :goto_6
    add-int/lit8 v10, v10, 0x1

    .line 319
    .line 320
    goto/16 :goto_2

    .line 321
    .line 322
    :cond_d
    :goto_7
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    iget-object v0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 326
    .line 327
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    iget v1, p0, Ldlz;->K:I

    .line 332
    .line 333
    if-eq v1, v0, :cond_e

    .line 334
    .line 335
    iput v0, p0, Ldlz;->K:I

    .line 336
    .line 337
    invoke-direct {p0}, Ldlz;->e()Landroid/widget/ScrollView;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-virtual {v0}, Landroid/widget/ScrollView;->getVisibility()I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-nez v0, :cond_e

    .line 346
    .line 347
    iget v0, p0, Ldlz;->L:I

    .line 348
    .line 349
    const/4 v1, 0x2

    .line 350
    if-ge v0, v1, :cond_e

    .line 351
    .line 352
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 353
    .line 354
    invoke-virtual {p0, v6}, Ldit;->z(Z)Ldkb;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v0, v1}, Ldkd;->d(Ldkb;)V

    .line 359
    .line 360
    .line 361
    iget v0, p0, Ldlz;->L:I

    .line 362
    .line 363
    add-int/2addr v0, v9

    .line 364
    iput v0, p0, Ldlz;->L:I

    .line 365
    .line 366
    :cond_e
    invoke-virtual {p0}, Ldlz;->G()V

    .line 367
    .line 368
    .line 369
    return-void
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

.method private final l(Landroid/text/SpannableString;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    .line 2
    .line 3
    iget p0, p0, Ldlz;->J:I

    .line 4
    .line 5
    invoke-static {p0}, Lws;->n(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-direct {v0, p0}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/16 v1, 0x21

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, v0, v2, p0, v1}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method

.method private static m(Lchu;Z)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    invoke-virtual {p0}, Lchu;->j()Lchq;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget-object v1, Lchq;->a:Lchq;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq p1, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lchu;->j()Lchq;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v1, Lchq;->b:Lchq;

    .line 18
    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lchu;->j()Lchq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lchq;->c:Lchq;

    .line 26
    .line 27
    if-eq p0, p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return v2

    .line 31
    :cond_1
    move v0, v2

    .line 32
    :cond_2
    :goto_0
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
.end method


# virtual methods
.method protected final A()Lj$/util/Optional;
    .locals 1

    .line 1
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 2
    .line 3
    const v0, 0x7f0a00b2

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/widget/ImageButton;

    .line 11
    .line 12
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
    .line 17
    .line 18
.end method

.method protected final B()Lj$/util/Optional;
    .locals 2

    .line 1
    iget-object v0, p0, Ldlz;->H:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    const v1, 0x7f130180

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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

.method protected final C()Lj$/util/Optional;
    .locals 1

    .line 1
    new-instance v0, Ldlw;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ldlw;-><init>(Ldlz;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ldlz;->I:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final D()Lj$/util/Optional;
    .locals 2

    .line 1
    iget-object v0, p0, Ldlz;->H:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    const v1, 0x7f130287

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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

.method protected final G()V
    .locals 2

    .line 1
    iget v0, p0, Ldit;->u:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    invoke-direct {p0}, Ldlz;->e()Landroid/widget/ScrollView;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/widget/ScrollView;->getVisibility()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 18
    .line 19
    iget-object v0, v0, Ldkd;->h:Labl;

    .line 20
    .line 21
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-direct {p0}, Ldlz;->e()Landroid/widget/ScrollView;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const/16 v0, 0x82

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/widget/ScrollView;->fullScroll(I)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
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

.method public final L()V
    .locals 1

    .line 1
    invoke-super {p0}, Ldit;->L()V

    .line 2
    .line 3
    .line 4
    const v0, 0x1010036

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lws;->n(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Ldlz;->J:I

    .line 12
    .line 13
    new-instance v0, Ldly;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Ldly;-><init>(Ldlz;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Ldlz;->G:Lj$/util/Optional;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 21
    .line 22
    .line 23
    return-void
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

.method protected final N(Ldkb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ldlz;->h()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ldit;->N(Ldkb;)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public final Q(Ldkp;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ldit;->Q(Ldkp;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Ldlz;->e()Landroid/widget/ScrollView;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0, p1}, Landroid/widget/ScrollView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method protected final V()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {p0}, Ldki;->u()Z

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

.method protected final X()V
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-interface {v0}, Ldki;->f()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    invoke-static {p0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method protected final Y()V
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {p0}, Ldki;->F()V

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
.end method

.method public final Z(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setBackgroundColor(I)V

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

.method public final synthetic a()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final synthetic aY(Llgy;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final aa(I)V
    .locals 1

    .line 1
    iput p1, p0, Ldlz;->J:I

    .line 2
    .line 3
    iget-object v0, p0, Ldlz;->M:Landroid/text/SpannableString;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, v0}, Ldlz;->l(Landroid/text/SpannableString;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final ab(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public final ac(Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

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

.method public final ad(Lchu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ldlz;->h()V

    .line 2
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final ae(Lchu;)V
    .locals 1

    .line 1
    iget-object p1, p0, Ldit;->f:Ldkr;

    .line 2
    .line 3
    const/16 v0, 0x32

    .line 4
    .line 5
    invoke-interface {p1, v0}, Ldkr;->d(I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Ldlz;->h()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final aj()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final synthetic c(Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(Ljava/util/Locale;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Ldlz;->L:I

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ldlz;->L:I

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

.method public final g()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ldlz;->L:I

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

.method public final synthetic i()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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

.method public final j(Ljava/util/Locale;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Ldlz;->L:I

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final k(Lj$/util/Optional;Ldzi;)V
    .locals 0

    .line 1
    sget-object p1, Ldzi;->b:Ldzi;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Ldlz;->L:I

    .line 7
    .line 8
    :cond_0
    return-void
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

.method protected final q()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    invoke-interface {p0}, Ldki;->D()V

    .line 4
    .line 5
    .line 6
    const p0, 0x7f0a00ba

    .line 7
    .line 8
    .line 9
    return p0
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

.method protected final s()I
    .locals 5

    .line 1
    invoke-virtual {p0}, Ldmc;->am()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 8
    .line 9
    iget-object v0, v0, Ldkd;->n:Labl;

    .line 10
    .line 11
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Ldit;->e:Ldkd;

    .line 19
    .line 20
    iget-object v0, v0, Ldkd;->m:Labl;

    .line 21
    .line 22
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Integer;

    .line 27
    .line 28
    :goto_0
    if-nez v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Ldit;->z:Ljzm;

    .line 31
    .line 32
    invoke-virtual {p0}, Ldmc;->am()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-object v2, p0, Ldit;->g:Ldki;

    .line 37
    .line 38
    iget-object p0, p0, Ldlz;->H:Landroid/content/Context;

    .line 39
    .line 40
    invoke-interface {v2, p0}, Ldki;->d(Landroid/content/Context;)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-interface {v2, p0}, Ldki;->c(Landroid/content/Context;)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-virtual {v0}, Ljzm;->i()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    iget-object v4, v0, Ljzm;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lnzn;

    .line 55
    .line 56
    invoke-virtual {v4}, Lnzn;->O()Ldkb;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v0, v4}, Ljzm;->l(Ldkb;)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    add-int/2addr v3, v4

    .line 65
    add-int/2addr v3, p0

    .line 66
    sub-int/2addr v2, v3

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const/16 p0, 0x10

    .line 70
    .line 71
    invoke-virtual {v0, p0}, Ljzm;->e(I)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    sub-int/2addr v2, p0

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    div-int/lit8 v2, v2, 0x2

    .line 78
    .line 79
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    return p0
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
.end method

.method protected final u()I
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    return p0
    .line 4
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

.method protected final v()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-interface {v0}, Ldki;->C()V

    .line 6
    .line 7
    .line 8
    const v0, 0x7f0a00ab

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/view/ViewGroup;

    .line 16
    .line 17
    return-object p0
    .line 18
.end method

.method protected final w()Landroid/view/ViewGroup;
    .locals 2

    .line 1
    iget-object v0, p0, Ldlz;->H:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Ldit;->g:Ldki;

    .line 8
    .line 9
    invoke-interface {p0}, Ldki;->e()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Landroid/view/ViewGroup;

    .line 19
    .line 20
    return-object p0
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

.method protected final x()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Ldit;->g:Ldki;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-interface {v0}, Ldki;->E()V

    .line 6
    .line 7
    .line 8
    const v0, 0x7f0a00bc

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/widget/TextView;

    .line 16
    .line 17
    return-object p0
    .line 18
.end method

.method protected final y()Ldjy;
    .locals 0

    .line 1
    return-object p0
    .line 2
    .line 3
    .line 4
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
