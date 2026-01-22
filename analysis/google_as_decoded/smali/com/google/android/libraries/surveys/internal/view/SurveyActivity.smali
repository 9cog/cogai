.class public Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;
.super Lcx;
.source "PG"

# interfaces
.implements Lkfm;


# instance fields
.field public p:Lkfl;

.field private final q:Lnq;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcx;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lkfg;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lkfg;-><init>(Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->q:Lnq;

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
.end method


# virtual methods
.method public final aA()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lkfl;->i(Z)V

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
.end method

.method public final aw(ZLac;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    iget-boolean v0, p0, Lkfl;->j:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lkfv;->g(Lac;)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    iget-object v0, p0, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 12
    .line 13
    iget v0, v0, Lalw;->c:I

    .line 14
    .line 15
    if-ne p2, v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lkfl;->h(Z)V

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

.method public final ax(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lkfl;->h(Z)V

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

.method public final ay()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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

.method public final az()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkfl;->l()Z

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

.method public final b()Landroid/app/Activity;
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

.method public final e()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkfl;->d()V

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

.method public final o()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    const v0, 0x7f0a031f

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lkfl;->a(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/widget/ImageButton;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/widget/ImageButton;->setVisibility(I)V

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

.method protected final onCreate(Landroid/os/Bundle;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-super/range {p0 .. p1}, Lcx;->onCreate(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lkfl;

    .line 9
    .line 10
    invoke-virtual/range {p0 .. p0}, Lah;->bj()Lbd;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-direct {v2, v0, v3, v0}, Lkfl;-><init>(Landroid/app/Activity;Lbd;Lkfm;)V

    .line 15
    .line 16
    .line 17
    iput-object v2, v0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 18
    .line 19
    sget-object v3, Lkcr;->b:Landroid/content/Context;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    iget-object v1, v2, Lkfl;->u:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_12

    .line 29
    .line 30
    :cond_0
    iget-object v3, v2, Lkfl;->u:Landroid/app/Activity;

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v4, "IsDismissing"

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    iget-object v1, v2, Lkfl;->u:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_12

    .line 51
    .line 52
    :cond_1
    iget-object v4, v2, Lkfl;->u:Landroid/app/Activity;

    .line 53
    .line 54
    const-string v6, ""

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    const-string v4, "TriggerId"

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/4 v6, 0x0

    .line 66
    iput-object v6, v2, Lkfl;->c:Lmxc;

    .line 67
    .line 68
    iput-object v6, v2, Lkfl;->b:Lmwn;

    .line 69
    .line 70
    sget-object v7, Lkcr;->c:Lkgj;

    .line 71
    .line 72
    sget-object v7, Lkcr;->b:Landroid/content/Context;

    .line 73
    .line 74
    invoke-static {}, Lkcr;->b()V

    .line 75
    .line 76
    .line 77
    const-string v7, "SurveyPayload"

    .line 78
    .line 79
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    if-eqz v7, :cond_2

    .line 84
    .line 85
    sget-object v8, Lmwn;->a:Lmwn;

    .line 86
    .line 87
    invoke-static {v8, v7}, Lkcu;->c(Lmpk;[B)Lmpk;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, Lmwn;

    .line 92
    .line 93
    iput-object v7, v2, Lkfl;->b:Lmwn;

    .line 94
    .line 95
    :cond_2
    const-string v7, "SurveySession"

    .line 96
    .line 97
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    if-eqz v7, :cond_3

    .line 102
    .line 103
    sget-object v8, Lmxc;->a:Lmxc;

    .line 104
    .line 105
    invoke-static {v8, v7}, Lkcu;->c(Lmpk;[B)Lmpk;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    check-cast v7, Lmxc;

    .line 110
    .line 111
    iput-object v7, v2, Lkfl;->c:Lmxc;

    .line 112
    .line 113
    :cond_3
    const-string v7, "IsSubmitting"

    .line 114
    .line 115
    const-string v8, "Answer"

    .line 116
    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    invoke-virtual {v1, v8}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    check-cast v8, Lkbo;

    .line 124
    .line 125
    iput-object v8, v2, Lkfl;->e:Lkbo;

    .line 126
    .line 127
    invoke-virtual {v1, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    iput-boolean v7, v2, Lkfl;->j:Z

    .line 132
    .line 133
    const-string v7, "SingleSelectOrdinalAnswerMappings"

    .line 134
    .line 135
    invoke-virtual {v1, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    iput-object v7, v2, Lkfl;->f:Landroid/os/Bundle;

    .line 140
    .line 141
    iget-object v7, v2, Lkfl;->f:Landroid/os/Bundle;

    .line 142
    .line 143
    if-nez v7, :cond_5

    .line 144
    .line 145
    new-instance v7, Landroid/os/Bundle;

    .line 146
    .line 147
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 148
    .line 149
    .line 150
    iput-object v7, v2, Lkfl;->f:Landroid/os/Bundle;

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_4
    invoke-virtual {v3, v8}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    check-cast v8, Lkbo;

    .line 158
    .line 159
    iput-object v8, v2, Lkfl;->e:Lkbo;

    .line 160
    .line 161
    invoke-virtual {v3, v7, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    iput-boolean v7, v2, Lkfl;->j:Z

    .line 166
    .line 167
    :cond_5
    :goto_0
    const-string v7, "IgnoreFirstQuestion"

    .line 168
    .line 169
    invoke-virtual {v3, v7, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    iput-boolean v7, v2, Lkfl;->s:Z

    .line 174
    .line 175
    const-string v7, "keepNextButtonForLastQuestion"

    .line 176
    .line 177
    invoke-virtual {v3, v7, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    iput-boolean v7, v2, Lkfl;->m:Z

    .line 182
    .line 183
    const-string v7, "isCarDisplayFullyReachable"

    .line 184
    .line 185
    const/4 v8, 0x1

    .line 186
    invoke-virtual {v3, v7, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    iput-boolean v7, v2, Lkfl;->n:Z

    .line 191
    .line 192
    const-string v7, "isCarDisplayRightOfUser"

    .line 193
    .line 194
    invoke-virtual {v3, v7, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    iput-boolean v7, v2, Lkfl;->o:Z

    .line 199
    .line 200
    const-string v7, "LogoResId"

    .line 201
    .line 202
    invoke-virtual {v3, v7}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    if-eqz v9, :cond_6

    .line 207
    .line 208
    invoke-virtual {v3, v7, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    goto :goto_1

    .line 217
    :cond_6
    move-object v7, v6

    .line 218
    :goto_1
    iput-object v7, v2, Lkfl;->r:Ljava/lang/Integer;

    .line 219
    .line 220
    if-eqz v4, :cond_2c

    .line 221
    .line 222
    iget-object v7, v2, Lkfl;->b:Lmwn;

    .line 223
    .line 224
    if-eqz v7, :cond_2c

    .line 225
    .line 226
    iget-object v7, v7, Lmwn;->g:Lmoo;

    .line 227
    .line 228
    invoke-interface {v7}, Lmoo;->size()I

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-eqz v7, :cond_2c

    .line 233
    .line 234
    iget-object v7, v2, Lkfl;->e:Lkbo;

    .line 235
    .line 236
    if-eqz v7, :cond_2c

    .line 237
    .line 238
    iget-object v7, v2, Lkfl;->c:Lmxc;

    .line 239
    .line 240
    if-nez v7, :cond_7

    .line 241
    .line 242
    goto/16 :goto_11

    .line 243
    .line 244
    :cond_7
    iget-object v7, v2, Lkfl;->b:Lmwn;

    .line 245
    .line 246
    iget-object v7, v7, Lmwn;->c:Lmwj;

    .line 247
    .line 248
    if-nez v7, :cond_8

    .line 249
    .line 250
    sget-object v7, Lmwj;->a:Lmwj;

    .line 251
    .line 252
    :cond_8
    iget-boolean v7, v7, Lmwj;->b:Z

    .line 253
    .line 254
    if-nez v7, :cond_a

    .line 255
    .line 256
    iget-boolean v7, v2, Lkfl;->s:Z

    .line 257
    .line 258
    if-eqz v7, :cond_9

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_9
    move v7, v5

    .line 262
    goto :goto_3

    .line 263
    :cond_a
    :goto_2
    move v7, v8

    .line 264
    :goto_3
    invoke-static {}, Lkcr;->a()Z

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    if-eqz v9, :cond_c

    .line 269
    .line 270
    invoke-virtual {v2}, Lkfl;->b()Lkbm;

    .line 271
    .line 272
    .line 273
    move-result-object v9

    .line 274
    if-eqz v9, :cond_f

    .line 275
    .line 276
    if-nez v1, :cond_b

    .line 277
    .line 278
    if-nez v7, :cond_d

    .line 279
    .line 280
    move v7, v5

    .line 281
    :cond_b
    sget-object v10, Lhfc;->e:Lpac;

    .line 282
    .line 283
    invoke-virtual {v10, v9}, Lpac;->k(Lkbm;)V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_c
    if-nez v1, :cond_e

    .line 288
    .line 289
    if-nez v7, :cond_d

    .line 290
    .line 291
    move v7, v5

    .line 292
    goto :goto_4

    .line 293
    :cond_d
    move v7, v8

    .line 294
    goto :goto_5

    .line 295
    :cond_e
    :goto_4
    sget-object v9, Lhfc;->e:Lpac;

    .line 296
    .line 297
    invoke-virtual {v9}, Lpac;->j()V

    .line 298
    .line 299
    .line 300
    :cond_f
    :goto_5
    sget-wide v9, Lkcu;->a:J

    .line 301
    .line 302
    new-instance v9, Lnzn;

    .line 303
    .line 304
    iget-object v10, v2, Lkfl;->u:Landroid/app/Activity;

    .line 305
    .line 306
    iget-object v11, v2, Lkfl;->c:Lmxc;

    .line 307
    .line 308
    invoke-direct {v9, v10, v4, v11, v6}, Lnzn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[C)V

    .line 309
    .line 310
    .line 311
    iput-object v9, v2, Lkfl;->x:Lnzn;

    .line 312
    .line 313
    const v4, 0x7f0d0162

    .line 314
    .line 315
    .line 316
    invoke-virtual {v10, v4}, Landroid/app/Activity;->setContentView(I)V

    .line 317
    .line 318
    .line 319
    const v4, 0x7f0a0326

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, v4}, Lkfl;->a(I)Landroid/view/View;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    check-cast v4, Landroid/widget/ScrollView;

    .line 327
    .line 328
    iput-object v4, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 329
    .line 330
    const v4, 0x7f0a0320

    .line 331
    .line 332
    .line 333
    invoke-virtual {v2, v4}, Lkfl;->a(I)Landroid/view/View;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    check-cast v4, Landroid/widget/LinearLayout;

    .line 338
    .line 339
    iput-object v4, v2, Lkfl;->i:Landroid/widget/LinearLayout;

    .line 340
    .line 341
    const v4, 0x7f0a0330

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v4}, Lkfl;->a(I)Landroid/view/View;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    check-cast v4, Lcom/google/android/material/card/MaterialCardView;

    .line 349
    .line 350
    iput-object v4, v2, Lkfl;->h:Lcom/google/android/material/card/MaterialCardView;

    .line 351
    .line 352
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 353
    .line 354
    const/16 v9, 0x23

    .line 355
    .line 356
    if-lt v4, v9, :cond_13

    .line 357
    .line 358
    const v4, 0x7f0a015c

    .line 359
    .line 360
    .line 361
    invoke-virtual {v2, v4}, Lkfl;->a(I)Landroid/view/View;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    check-cast v4, Landroid/widget/FrameLayout;

    .line 366
    .line 367
    new-array v9, v8, [Lkcx;

    .line 368
    .line 369
    sget-object v10, Lkcx;->d:Lkcx;

    .line 370
    .line 371
    aput-object v10, v9, v5

    .line 372
    .line 373
    const-string v10, "view"

    .line 374
    .line 375
    invoke-static {v4, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    sget-object v11, Lkcx;->a:Lkcx;

    .line 379
    .line 380
    invoke-static {v9, v11}, Lobr;->aX([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v11

    .line 384
    sget-object v12, Lkcx;->c:Lkcx;

    .line 385
    .line 386
    invoke-static {v9, v12}, Lobr;->aX([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    sget-object v13, Lkcx;->b:Lkcx;

    .line 391
    .line 392
    invoke-static {v9, v13}, Lobr;->aX([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v13

    .line 396
    sget-object v14, Lkcx;->d:Lkcx;

    .line 397
    .line 398
    invoke-static {v9, v14}, Lobr;->aX([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v14

    .line 402
    invoke-static {v4, v10}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v4, v5}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 406
    .line 407
    .line 408
    instance-of v9, v4, Landroid/view/ViewGroup;

    .line 409
    .line 410
    if-eq v8, v9, :cond_10

    .line 411
    .line 412
    move-object v9, v6

    .line 413
    goto :goto_6

    .line 414
    :cond_10
    move-object v9, v4

    .line 415
    :goto_6
    if-eqz v9, :cond_11

    .line 416
    .line 417
    invoke-virtual {v9, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 418
    .line 419
    .line 420
    :cond_11
    invoke-virtual {v4}, Landroid/view/View;->getPaddingLeft()I

    .line 421
    .line 422
    .line 423
    move-result v9

    .line 424
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 425
    .line 426
    .line 427
    move-result v10

    .line 428
    invoke-virtual {v4}, Landroid/view/View;->getPaddingRight()I

    .line 429
    .line 430
    .line 431
    move-result v15

    .line 432
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 433
    .line 434
    .line 435
    move-result v6

    .line 436
    invoke-static {v9, v10, v15, v6}, Lum;->b(IIII)Lum;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    new-instance v15, Lkcw;

    .line 441
    .line 442
    move-object v9, v15

    .line 443
    move v10, v11

    .line 444
    move v11, v12

    .line 445
    move v12, v13

    .line 446
    move v13, v14

    .line 447
    move-object v14, v6

    .line 448
    move-object v6, v15

    .line 449
    move-object v15, v4

    .line 450
    invoke-direct/range {v9 .. v15}, Lkcw;-><init>(ZZZZLum;Landroid/view/View;)V

    .line 451
    .line 452
    .line 453
    sget v9, Lwt;->a:I

    .line 454
    .line 455
    invoke-static {v4, v6}, Lwn;->i(Landroid/view/View;Lwd;)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 459
    .line 460
    .line 461
    move-result v6

    .line 462
    if-eqz v6, :cond_12

    .line 463
    .line 464
    invoke-virtual {v4}, Landroid/view/View;->requestApplyInsets()V

    .line 465
    .line 466
    .line 467
    goto :goto_7

    .line 468
    :cond_12
    new-instance v6, Lkcy;

    .line 469
    .line 470
    invoke-direct {v6}, Lkcy;-><init>()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v4, v6}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 474
    .line 475
    .line 476
    :cond_13
    :goto_7
    iget-object v4, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 477
    .line 478
    invoke-virtual {v4}, Landroid/widget/ScrollView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    check-cast v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 483
    .line 484
    iget-object v6, v2, Lkfl;->h:Lcom/google/android/material/card/MaterialCardView;

    .line 485
    .line 486
    invoke-virtual {v6}, Lcom/google/android/material/card/MaterialCardView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 487
    .line 488
    .line 489
    move-result-object v6

    .line 490
    check-cast v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 491
    .line 492
    iget-object v9, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 493
    .line 494
    invoke-virtual {v9}, Landroid/widget/ScrollView;->getContext()Landroid/content/Context;

    .line 495
    .line 496
    .line 497
    move-result-object v9

    .line 498
    invoke-static {v9}, Lkcl;->d(Landroid/content/Context;)Z

    .line 499
    .line 500
    .line 501
    move-result v9

    .line 502
    if-eqz v9, :cond_16

    .line 503
    .line 504
    iget-boolean v9, v2, Lkfl;->n:Z

    .line 505
    .line 506
    if-nez v9, :cond_15

    .line 507
    .line 508
    iget-object v9, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 509
    .line 510
    invoke-virtual {v9}, Landroid/widget/ScrollView;->getContext()Landroid/content/Context;

    .line 511
    .line 512
    .line 513
    move-result-object v9

    .line 514
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 515
    .line 516
    .line 517
    move-result-object v9

    .line 518
    const v10, 0x7f07072e

    .line 519
    .line 520
    .line 521
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 522
    .line 523
    .line 524
    move-result v9

    .line 525
    iput v9, v4, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 526
    .line 527
    iget-boolean v9, v2, Lkfl;->o:Z

    .line 528
    .line 529
    if-eq v8, v9, :cond_14

    .line 530
    .line 531
    const/16 v9, 0x55

    .line 532
    .line 533
    goto :goto_8

    .line 534
    :cond_14
    const/16 v9, 0x53

    .line 535
    .line 536
    :goto_8
    iput v9, v4, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 537
    .line 538
    :cond_15
    const/4 v9, -0x2

    .line 539
    iput v9, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 540
    .line 541
    goto :goto_9

    .line 542
    :cond_16
    iget-object v9, v2, Lkfl;->h:Lcom/google/android/material/card/MaterialCardView;

    .line 543
    .line 544
    invoke-virtual {v9}, Lcom/google/android/material/card/MaterialCardView;->getContext()Landroid/content/Context;

    .line 545
    .line 546
    .line 547
    move-result-object v9

    .line 548
    invoke-static {v9}, Lkcl;->a(Landroid/content/Context;)I

    .line 549
    .line 550
    .line 551
    move-result v9

    .line 552
    iput v9, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 553
    .line 554
    :goto_9
    iget-object v9, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 555
    .line 556
    invoke-virtual {v9, v4}, Landroid/widget/ScrollView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 557
    .line 558
    .line 559
    iget-object v4, v2, Lkfl;->h:Lcom/google/android/material/card/MaterialCardView;

    .line 560
    .line 561
    invoke-virtual {v4, v6}, Lcom/google/android/material/card/MaterialCardView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 562
    .line 563
    .line 564
    iget-object v4, v2, Lkfl;->g:Landroid/widget/ScrollView;

    .line 565
    .line 566
    invoke-virtual {v4, v5}, Landroid/widget/ScrollView;->setFocusable(Z)V

    .line 567
    .line 568
    .line 569
    iget-object v4, v2, Lkfl;->e:Lkbo;

    .line 570
    .line 571
    iget-object v4, v4, Lkbo;->b:Ljava/lang/String;

    .line 572
    .line 573
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 574
    .line 575
    .line 576
    move-result v4

    .line 577
    if-eqz v4, :cond_17

    .line 578
    .line 579
    const/4 v4, 0x0

    .line 580
    goto :goto_a

    .line 581
    :cond_17
    iget-object v4, v2, Lkfl;->e:Lkbo;

    .line 582
    .line 583
    iget-object v4, v4, Lkbo;->b:Ljava/lang/String;

    .line 584
    .line 585
    :goto_a
    const v6, 0x7f0a031f

    .line 586
    .line 587
    .line 588
    invoke-virtual {v2, v6}, Lkfl;->a(I)Landroid/view/View;

    .line 589
    .line 590
    .line 591
    move-result-object v9

    .line 592
    check-cast v9, Landroid/widget/ImageButton;

    .line 593
    .line 594
    iget-object v10, v2, Lkfl;->u:Landroid/app/Activity;

    .line 595
    .line 596
    invoke-static {v10}, Lkgj;->p(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 597
    .line 598
    .line 599
    move-result-object v10

    .line 600
    invoke-virtual {v9, v10}, Landroid/widget/ImageButton;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 601
    .line 602
    .line 603
    new-instance v10, Lkfk;

    .line 604
    .line 605
    invoke-direct {v10, v2, v4, v8}, Lkfk;-><init>(Lkfl;Ljava/lang/String;I)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v9, v10}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 609
    .line 610
    .line 611
    const-string v9, "StartingQuestionIndex"

    .line 612
    .line 613
    invoke-virtual {v3, v9, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 614
    .line 615
    .line 616
    move-result v9

    .line 617
    iput v9, v2, Lkfl;->l:I

    .line 618
    .line 619
    invoke-virtual {v2}, Lkfl;->l()Z

    .line 620
    .line 621
    .line 622
    move-result v15

    .line 623
    iget-object v9, v2, Lkfl;->u:Landroid/app/Activity;

    .line 624
    .line 625
    invoke-virtual {v9}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 626
    .line 627
    .line 628
    move-result-object v9

    .line 629
    const v10, 0x7f0d0163

    .line 630
    .line 631
    .line 632
    iget-object v11, v2, Lkfl;->i:Landroid/widget/LinearLayout;

    .line 633
    .line 634
    invoke-virtual {v9, v10, v11}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 635
    .line 636
    .line 637
    sget-object v9, Lkcr;->c:Lkgj;

    .line 638
    .line 639
    sget-object v9, Lkcr;->b:Landroid/content/Context;

    .line 640
    .line 641
    invoke-static {}, Lkcr;->b()V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v2, v15}, Lkfl;->i(Z)V

    .line 645
    .line 646
    .line 647
    const/4 v14, 0x2

    .line 648
    if-eqz v7, :cond_18

    .line 649
    .line 650
    invoke-virtual {v2}, Lkfl;->n()V

    .line 651
    .line 652
    .line 653
    move v8, v14

    .line 654
    move/from16 v16, v15

    .line 655
    .line 656
    goto/16 :goto_10

    .line 657
    .line 658
    :cond_18
    new-instance v7, Lkfj;

    .line 659
    .line 660
    invoke-direct {v7, v2, v4}, Lkfj;-><init>(Lkfl;Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    iget-object v9, v2, Lkfl;->b:Lmwn;

    .line 664
    .line 665
    iget-object v9, v9, Lmwn;->i:Lmwk;

    .line 666
    .line 667
    if-nez v9, :cond_19

    .line 668
    .line 669
    sget-object v9, Lmwk;->a:Lmwk;

    .line 670
    .line 671
    :cond_19
    iget v9, v9, Lmwk;->b:I

    .line 672
    .line 673
    and-int/2addr v8, v9

    .line 674
    if-eqz v8, :cond_1c

    .line 675
    .line 676
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 677
    .line 678
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 679
    .line 680
    if-nez v8, :cond_1a

    .line 681
    .line 682
    sget-object v8, Lmwk;->a:Lmwk;

    .line 683
    .line 684
    :cond_1a
    iget-object v8, v8, Lmwk;->c:Ljava/lang/String;

    .line 685
    .line 686
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 687
    .line 688
    .line 689
    move-result v8

    .line 690
    if-lez v8, :cond_1c

    .line 691
    .line 692
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 693
    .line 694
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 695
    .line 696
    if-nez v8, :cond_1b

    .line 697
    .line 698
    sget-object v8, Lmwk;->a:Lmwk;

    .line 699
    .line 700
    :cond_1b
    iget-object v8, v8, Lmwk;->c:Ljava/lang/String;

    .line 701
    .line 702
    move-object v12, v8

    .line 703
    goto :goto_b

    .line 704
    :cond_1c
    const/4 v12, 0x0

    .line 705
    :goto_b
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 706
    .line 707
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 708
    .line 709
    if-nez v8, :cond_1d

    .line 710
    .line 711
    sget-object v9, Lmwk;->a:Lmwk;

    .line 712
    .line 713
    goto :goto_c

    .line 714
    :cond_1d
    move-object v9, v8

    .line 715
    :goto_c
    iget v9, v9, Lmwk;->b:I

    .line 716
    .line 717
    and-int/2addr v9, v14

    .line 718
    if-eqz v9, :cond_20

    .line 719
    .line 720
    if-nez v8, :cond_1e

    .line 721
    .line 722
    sget-object v8, Lmwk;->a:Lmwk;

    .line 723
    .line 724
    :cond_1e
    iget-object v8, v8, Lmwk;->d:Ljava/lang/String;

    .line 725
    .line 726
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    if-lez v8, :cond_20

    .line 731
    .line 732
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 733
    .line 734
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 735
    .line 736
    if-nez v8, :cond_1f

    .line 737
    .line 738
    sget-object v8, Lmwk;->a:Lmwk;

    .line 739
    .line 740
    :cond_1f
    iget-object v8, v8, Lmwk;->d:Ljava/lang/String;

    .line 741
    .line 742
    move-object v13, v8

    .line 743
    goto :goto_d

    .line 744
    :cond_20
    const/4 v13, 0x0

    .line 745
    :goto_d
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 746
    .line 747
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 748
    .line 749
    if-nez v8, :cond_21

    .line 750
    .line 751
    sget-object v9, Lmwk;->a:Lmwk;

    .line 752
    .line 753
    goto :goto_e

    .line 754
    :cond_21
    move-object v9, v8

    .line 755
    :goto_e
    iget v9, v9, Lmwk;->b:I

    .line 756
    .line 757
    and-int/lit8 v9, v9, 0x4

    .line 758
    .line 759
    if-eqz v9, :cond_24

    .line 760
    .line 761
    if-nez v8, :cond_22

    .line 762
    .line 763
    sget-object v8, Lmwk;->a:Lmwk;

    .line 764
    .line 765
    :cond_22
    iget-object v8, v8, Lmwk;->e:Ljava/lang/String;

    .line 766
    .line 767
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 768
    .line 769
    .line 770
    move-result v8

    .line 771
    if-lez v8, :cond_24

    .line 772
    .line 773
    iget-object v8, v2, Lkfl;->b:Lmwn;

    .line 774
    .line 775
    iget-object v8, v8, Lmwn;->i:Lmwk;

    .line 776
    .line 777
    if-nez v8, :cond_23

    .line 778
    .line 779
    sget-object v8, Lmwk;->a:Lmwk;

    .line 780
    .line 781
    :cond_23
    iget-object v8, v8, Lmwk;->e:Ljava/lang/String;

    .line 782
    .line 783
    move-object/from16 v16, v8

    .line 784
    .line 785
    goto :goto_f

    .line 786
    :cond_24
    const/16 v16, 0x0

    .line 787
    .line 788
    :goto_f
    iget-object v9, v2, Lkfl;->u:Landroid/app/Activity;

    .line 789
    .line 790
    const v8, 0x7f0a0323

    .line 791
    .line 792
    .line 793
    invoke-virtual {v2, v8}, Lkfl;->a(I)Landroid/view/View;

    .line 794
    .line 795
    .line 796
    move-result-object v8

    .line 797
    move-object v10, v8

    .line 798
    check-cast v10, Landroid/widget/TextView;

    .line 799
    .line 800
    move-object v11, v4

    .line 801
    move v8, v14

    .line 802
    move-object/from16 v14, v16

    .line 803
    .line 804
    move/from16 v16, v15

    .line 805
    .line 806
    move-object v15, v7

    .line 807
    invoke-static/range {v9 .. v15}, Lkgj;->m(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkcp;)V

    .line 808
    .line 809
    .line 810
    :goto_10
    const-string v7, "SurveyCompletionStyle"

    .line 811
    .line 812
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 813
    .line 814
    .line 815
    move-result-object v7

    .line 816
    check-cast v7, Lkbd;

    .line 817
    .line 818
    iput-object v7, v2, Lkfl;->t:Lkbd;

    .line 819
    .line 820
    iget-object v7, v2, Lkfl;->t:Lkbd;

    .line 821
    .line 822
    new-instance v9, Lkfv;

    .line 823
    .line 824
    iget-object v10, v2, Lkfl;->w:Lbd;

    .line 825
    .line 826
    iget-object v11, v2, Lkfl;->b:Lmwn;

    .line 827
    .line 828
    iget-object v12, v2, Lkfl;->r:Ljava/lang/Integer;

    .line 829
    .line 830
    iget-boolean v13, v2, Lkfl;->s:Z

    .line 831
    .line 832
    iget-object v14, v2, Lkfl;->e:Lkbo;

    .line 833
    .line 834
    invoke-static {v13, v11, v14}, Lkgj;->d(ZLmwn;Lkbo;)Z

    .line 835
    .line 836
    .line 837
    move-result v22

    .line 838
    iget v14, v2, Lkfl;->l:I

    .line 839
    .line 840
    move-object/from16 v17, v9

    .line 841
    .line 842
    move-object/from16 v18, v10

    .line 843
    .line 844
    move-object/from16 v19, v11

    .line 845
    .line 846
    move-object/from16 v20, v12

    .line 847
    .line 848
    move/from16 v21, v13

    .line 849
    .line 850
    move-object/from16 v23, v7

    .line 851
    .line 852
    move/from16 v24, v14

    .line 853
    .line 854
    invoke-direct/range {v17 .. v24}, Lkfv;-><init>(Lbd;Lmwn;Ljava/lang/Integer;ZZLkbd;I)V

    .line 855
    .line 856
    .line 857
    const v7, 0x7f0a0351

    .line 858
    .line 859
    .line 860
    invoke-virtual {v2, v7}, Lkfl;->a(I)Landroid/view/View;

    .line 861
    .line 862
    .line 863
    move-result-object v7

    .line 864
    check-cast v7, Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 865
    .line 866
    iput-object v7, v2, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 867
    .line 868
    iget-object v7, v2, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 869
    .line 870
    iget-object v10, v2, Lkfl;->v:Lkfm;

    .line 871
    .line 872
    iput-object v10, v7, Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;->g:Lkfm;

    .line 873
    .line 874
    invoke-virtual {v7, v9}, Lalw;->g(Lalk;)V

    .line 875
    .line 876
    .line 877
    iget-object v7, v2, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 878
    .line 879
    invoke-virtual {v7, v8}, Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;->setImportantForAccessibility(I)V

    .line 880
    .line 881
    .line 882
    if-eqz v1, :cond_25

    .line 883
    .line 884
    iget-object v7, v2, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 885
    .line 886
    const-string v9, "CurrentQuestionIndexForViewPager"

    .line 887
    .line 888
    invoke-virtual {v1, v9}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 889
    .line 890
    .line 891
    move-result v1

    .line 892
    invoke-virtual {v7, v1}, Lalw;->h(I)V

    .line 893
    .line 894
    .line 895
    :cond_25
    if-eqz v16, :cond_26

    .line 896
    .line 897
    invoke-virtual {v2}, Lkfl;->j()V

    .line 898
    .line 899
    .line 900
    :cond_26
    iget-object v1, v2, Lkfl;->i:Landroid/widget/LinearLayout;

    .line 901
    .line 902
    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 903
    .line 904
    .line 905
    iget-object v1, v2, Lkfl;->i:Landroid/widget/LinearLayout;

    .line 906
    .line 907
    invoke-virtual {v1}, Landroid/widget/LinearLayout;->forceLayout()V

    .line 908
    .line 909
    .line 910
    iget-boolean v1, v2, Lkfl;->s:Z

    .line 911
    .line 912
    if-eqz v1, :cond_27

    .line 913
    .line 914
    invoke-virtual {v2}, Lkfl;->g()V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v2}, Lkfl;->k()V

    .line 918
    .line 919
    .line 920
    const/4 v1, 0x5

    .line 921
    invoke-virtual {v2, v1}, Lkfl;->m(I)V

    .line 922
    .line 923
    .line 924
    :cond_27
    const v1, 0x7f0a032a

    .line 925
    .line 926
    .line 927
    if-eqz v16, :cond_28

    .line 928
    .line 929
    invoke-virtual {v2, v1}, Lkfl;->a(I)Landroid/view/View;

    .line 930
    .line 931
    .line 932
    move-result-object v7

    .line 933
    check-cast v7, Lcom/google/android/material/button/MaterialButton;

    .line 934
    .line 935
    new-instance v9, Lkfk;

    .line 936
    .line 937
    invoke-direct {v9, v2, v4, v5}, Lkfk;-><init>(Lkfl;Ljava/lang/String;I)V

    .line 938
    .line 939
    .line 940
    invoke-virtual {v7, v9}, Lcom/google/android/material/button/MaterialButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 941
    .line 942
    .line 943
    :cond_28
    iget-object v4, v2, Lkfl;->u:Landroid/app/Activity;

    .line 944
    .line 945
    invoke-virtual {v4}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 946
    .line 947
    .line 948
    move-result-object v4

    .line 949
    invoke-virtual {v4, v8}, Landroid/view/Window;->addFlags(I)V

    .line 950
    .line 951
    .line 952
    const/16 v7, 0x20

    .line 953
    .line 954
    invoke-virtual {v4, v7}, Landroid/view/Window;->clearFlags(I)V

    .line 955
    .line 956
    .line 957
    const/high16 v7, 0x40000

    .line 958
    .line 959
    invoke-virtual {v4, v7}, Landroid/view/Window;->addFlags(I)V

    .line 960
    .line 961
    .line 962
    const v7, 0x3ecccccd    # 0.4f

    .line 963
    .line 964
    .line 965
    invoke-virtual {v4, v7}, Landroid/view/Window;->setDimAmount(F)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v2, v6}, Lkfl;->a(I)Landroid/view/View;

    .line 969
    .line 970
    .line 971
    move-result-object v4

    .line 972
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 973
    .line 974
    .line 975
    iget-object v4, v2, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 976
    .line 977
    if-eqz v4, :cond_2a

    .line 978
    .line 979
    invoke-virtual {v4}, Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;->x()Z

    .line 980
    .line 981
    .line 982
    move-result v4

    .line 983
    if-eqz v4, :cond_2a

    .line 984
    .line 985
    iget-object v4, v2, Lkfl;->b:Lmwn;

    .line 986
    .line 987
    iget-object v4, v4, Lmwn;->c:Lmwj;

    .line 988
    .line 989
    if-nez v4, :cond_29

    .line 990
    .line 991
    sget-object v4, Lmwj;->a:Lmwj;

    .line 992
    .line 993
    :cond_29
    iget-boolean v4, v4, Lmwj;->b:Z

    .line 994
    .line 995
    if-nez v4, :cond_2a

    .line 996
    .line 997
    invoke-virtual {v2, v8}, Lkfl;->m(I)V

    .line 998
    .line 999
    .line 1000
    :cond_2a
    const-string v4, "IsPausing"

    .line 1001
    .line 1002
    invoke-virtual {v3, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v6

    .line 1006
    if-eqz v6, :cond_2d

    .line 1007
    .line 1008
    invoke-virtual {v2, v1}, Lkfl;->a(I)Landroid/view/View;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v1

    .line 1012
    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 1013
    .line 1014
    if-eqz v1, :cond_2b

    .line 1015
    .line 1016
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->isEnabled()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v1

    .line 1020
    iput-boolean v1, v2, Lkfl;->k:Z

    .line 1021
    .line 1022
    :cond_2b
    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1023
    .line 1024
    .line 1025
    move-result v1

    .line 1026
    invoke-virtual {v2, v1}, Lkfl;->f(Z)V

    .line 1027
    .line 1028
    .line 1029
    goto :goto_12

    .line 1030
    :cond_2c
    :goto_11
    const-string v1, "SurveyActivityImpl"

    .line 1031
    .line 1032
    const-string v3, "Required EXTRAS not found in the intent, bailing out."

    .line 1033
    .line 1034
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1035
    .line 1036
    .line 1037
    iget-object v1, v2, Lkfl;->u:Landroid/app/Activity;

    .line 1038
    .line 1039
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 1040
    .line 1041
    .line 1042
    :cond_2d
    :goto_12
    invoke-virtual/range {p0 .. p0}, Lni;->i()Lnx;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v1

    .line 1046
    iget-object v2, v0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->q:Lnq;

    .line 1047
    .line 1048
    invoke-virtual {v1, v0, v2}, Lnx;->a(Labc;Lnq;)V

    .line 1049
    .line 1050
    .line 1051
    return-void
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
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method protected final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcx;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 5
    .line 6
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {}, Lkcr;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lkfl;->b()Lkbm;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lkfl;->u:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object v1, Lhfc;->e:Lpac;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lpac;->i(Lkbm;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v0, p0, Lkfl;->u:Landroid/app/Activity;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    sget-object v0, Lhfc;->e:Lpac;

    .line 46
    .line 47
    invoke-virtual {v0}, Lpac;->h()V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    iget-object v0, p0, Lkfl;->p:Landroid/os/Handler;

    .line 51
    .line 52
    iget-object p0, p0, Lkfl;->q:Ljava/lang/Runnable;

    .line 53
    .line 54
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method

.method protected final onNewIntent(Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcx;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 5
    .line 6
    const-string v0, "IsDismissing"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lkfl;->u:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 18
    .line 19
    .line 20
    :cond_0
    const-string v0, "IsPausing"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lkfl;->f(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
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
.end method

.method protected final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcx;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 5
    .line 6
    sget-object v0, Lkcr;->c:Lkgj;

    .line 7
    .line 8
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {}, Lkcr;->b()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lkfl;->d:Lcom/google/android/libraries/surveys/internal/view/SurveyViewPager;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, v0, Lalw;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    const-string v1, "CurrentQuestionIndexForViewPager"

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    iget-boolean v0, p0, Lkfl;->j:Z

    .line 27
    .line 28
    const-string v1, "IsSubmitting"

    .line 29
    .line 30
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lkfl;->e:Lkbo;

    .line 34
    .line 35
    const-string v1, "Answer"

    .line 36
    .line 37
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lkfl;->f:Landroid/os/Bundle;

    .line 41
    .line 42
    const-string v0, "SingleSelectOrdinalAnswerMappings"

    .line 43
    .line 44
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    return-void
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    sget-object v0, Lkcr;->c:Lkgj;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, v0, Lkfl;->h:Lcom/google/android/material/card/MaterialCardView;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lcom/google/android/material/card/MaterialCardView;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    float-to-int v2, v2

    .line 26
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    float-to-int v3, v3

    .line 31
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Rect;->contains(II)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    iget-boolean v1, v0, Lkfl;->j:Z

    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    sget-wide p0, Lkcu;->a:J

    .line 42
    .line 43
    iget-object p0, v0, Lkfl;->u:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_0
    sget-object v1, Lkcr;->c:Lkgj;

    .line 51
    .line 52
    iget-object v0, v0, Lkfl;->u:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-super {p0, p1}, Lcx;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    return p0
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

.method public final p()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/libraries/surveys/internal/view/SurveyActivity;->p:Lkfl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkfl;->e()V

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
