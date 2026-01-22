.class public Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;
.super Lguc;
.source "PG"

# interfaces
.implements Lgtt;


# static fields
.field public static final p:Llph;


# instance fields
.field public A:Ljava/lang/String;

.field public B:Ljava/lang/String;

.field public q:Lacg;

.field public r:Lj$/util/Optional;

.field public s:Lgrr;

.field public t:Lj$/util/Optional;

.field public u:Leqg;

.field public v:I

.field public w:Lgut;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmg;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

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

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lguc;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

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
.end method

.method private final A()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
    .line 18
.end method

.method private final B()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x5

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final C()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 2
    .line 3
    const/4 v0, 0x7

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private static final D(Lgsf;)Z
    .locals 1

    .line 1
    iget p0, p0, Lgsf;->b:I

    .line 2
    .line 3
    invoke-static {p0}, Lgvo;->d(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-ne p0, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x1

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
.end method

.method private final w()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->finishAndRemoveTask()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->finishAfterTransition()V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final x()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->setResult(I)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->A()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 12
    .line 13
    invoke-virtual {p0}, Lgut;->b()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
    .line 17
    .line 18
.end method

.method private final y()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final z()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final b()V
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

.method public final c(Lgsf;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    invoke-static {v2}, Lhgz;->T(Z)V

    .line 9
    .line 10
    .line 11
    iget v2, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    const/4 v4, 0x7

    .line 15
    const v5, 0x7f13025a

    .line 16
    .line 17
    .line 18
    const v6, 0x7f13024b

    .line 19
    .line 20
    .line 21
    if-eq v2, v1, :cond_6

    .line 22
    .line 23
    if-eqz v2, :cond_6

    .line 24
    .line 25
    const/4 v7, 0x6

    .line 26
    if-eq v2, v7, :cond_6

    .line 27
    .line 28
    if-ne v2, v4, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->A()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_f

    .line 36
    .line 37
    if-eq v2, v3, :cond_4

    .line 38
    .line 39
    const/4 v1, 0x4

    .line 40
    if-ne v2, v1, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->D(Lgsf;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    invoke-static {p1}, Lgsn;->ax(Lgsf;)Lgsn;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v3, Lgtu;

    .line 54
    .line 55
    invoke-direct {v3, p0, v1}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v6, v3}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Lgtu;

    .line 62
    .line 63
    invoke-direct {v1, p0, v0}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v5, v1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, p0}, Lgsn;->aB(Lah;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_5

    .line 73
    .line 74
    :cond_3
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t(Lgsf;)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :cond_4
    :goto_1
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->D(Lgsf;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_5

    .line 84
    .line 85
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 86
    .line 87
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 91
    .line 92
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-interface {v1}, Lcji;->U()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    invoke-static {p1, v1}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v2, Lgtu;

    .line 105
    .line 106
    invoke-direct {v2, p0, v7}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v6, v2}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 110
    .line 111
    .line 112
    new-instance v2, Lgtu;

    .line 113
    .line 114
    invoke-direct {v2, p0, v0}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v5, v2}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, p0}, Lgsn;->aB(Lah;)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_5

    .line 124
    .line 125
    :cond_5
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t(Lgsf;)V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_5

    .line 129
    .line 130
    :cond_6
    :goto_2
    if-eq v2, v1, :cond_e

    .line 131
    .line 132
    if-ne v2, v4, :cond_7

    .line 133
    .line 134
    goto/16 :goto_4

    .line 135
    .line 136
    :cond_7
    iget-boolean v2, p1, Lgsf;->e:Z

    .line 137
    .line 138
    if-nez v2, :cond_a

    .line 139
    .line 140
    iget v0, p1, Lgsf;->b:I

    .line 141
    .line 142
    invoke-static {v0}, Lgvo;->d(I)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    const/16 v2, 0xa

    .line 147
    .line 148
    if-eqz v1, :cond_8

    .line 149
    .line 150
    invoke-static {p1}, Lgsn;->ax(Lgsf;)Lgsn;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    new-instance v1, Lgtu;

    .line 155
    .line 156
    const/16 v3, 0xb

    .line 157
    .line 158
    invoke-direct {v1, p0, v3}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 159
    .line 160
    .line 161
    const v3, 0x7f13024c

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v3, v1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 165
    .line 166
    .line 167
    new-instance v1, Lgtu;

    .line 168
    .line 169
    invoke-direct {v1, p0, v2}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v5, v1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_5

    .line 179
    .line 180
    :cond_8
    invoke-static {v0}, Lgvo;->e(I)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_9

    .line 185
    .line 186
    invoke-static {p1}, Lgsn;->ax(Lgsf;)Lgsn;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    new-instance v1, Lgtu;

    .line 191
    .line 192
    invoke-direct {v1, p0, v3}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 193
    .line 194
    .line 195
    const v3, 0x7f130258

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v3, v1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 199
    .line 200
    .line 201
    new-instance v1, Lgtu;

    .line 202
    .line 203
    invoke-direct {v1, p0, v2}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v5, v1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_5

    .line 213
    .line 214
    :cond_9
    invoke-static {p1}, Lgsn;->ax(Lgsf;)Lgsn;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-instance v1, Lgtu;

    .line 219
    .line 220
    const/16 v3, 0x9

    .line 221
    .line 222
    invoke-direct {v1, p0, v3}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v6, v1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 226
    .line 227
    .line 228
    new-instance v1, Lgtu;

    .line 229
    .line 230
    invoke-direct {v1, p0, v2}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v5, v1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_a
    iget v2, p1, Lgsf;->b:I

    .line 241
    .line 242
    if-eq v2, v3, :cond_f

    .line 243
    .line 244
    invoke-static {v2}, Lgvo;->f(I)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_b

    .line 249
    .line 250
    const v0, 0x7f13024d

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :cond_b
    iget v2, p1, Lgsf;->b:I

    .line 255
    .line 256
    invoke-static {v2}, Lgvo;->e(I)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_c

    .line 261
    .line 262
    const v0, 0x7f13025b

    .line 263
    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_c
    const v1, 0x7f130257

    .line 267
    .line 268
    .line 269
    move v8, v1

    .line 270
    move v1, v0

    .line 271
    move v0, v8

    .line 272
    :goto_3
    invoke-static {p1}, Lgsn;->ax(Lgsf;)Lgsn;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    new-instance v3, Lgtu;

    .line 277
    .line 278
    invoke-direct {v3, p0, v4}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2, v0, v3}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 282
    .line 283
    .line 284
    if-eqz v1, :cond_d

    .line 285
    .line 286
    new-instance v0, Lgtu;

    .line 287
    .line 288
    const/16 v1, 0x8

    .line 289
    .line 290
    invoke-direct {v0, p0, v1}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2, v6, v0}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 294
    .line 295
    .line 296
    :cond_d
    invoke-virtual {v2, p0}, Lgsn;->aB(Lah;)V

    .line 297
    .line 298
    .line 299
    goto :goto_5

    .line 300
    :cond_e
    :goto_4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 301
    .line 302
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 303
    .line 304
    .line 305
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->t:Lj$/util/Optional;

    .line 306
    .line 307
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-interface {v0}, Lcji;->U()Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    invoke-static {p1, v0}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    new-instance v1, Lgtu;

    .line 320
    .line 321
    const/4 v2, 0x3

    .line 322
    invoke-direct {v1, p0, v2}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v6, v1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 326
    .line 327
    .line 328
    new-instance v1, Lgtu;

    .line 329
    .line 330
    invoke-direct {v1, p0, v4}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 331
    .line 332
    .line 333
    const v2, 0x7f13024a

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v2, v1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 340
    .line 341
    .line 342
    :cond_f
    :goto_5
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->s:Lgrr;

    .line 343
    .line 344
    iget-object p1, p1, Lgsf;->a:Ljava/lang/String;

    .line 345
    .line 346
    sget-object v0, Lgrp;->k:Lgrp;

    .line 347
    .line 348
    sget-object v1, Lgro;->a:Lgro;

    .line 349
    .line 350
    invoke-interface {p0, p1, v0, v1}, Lgrr;->b(Ljava/lang/String;Lgrp;Lgro;)V

    .line 351
    .line 352
    .line 353
    return-void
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

.method public final d()V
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

.method public final f()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->u()V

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
.end method

.method public final synthetic g()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->C()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0}, Lguc;->onStart()V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 16
    .line 17
    invoke-virtual {p0}, Lgut;->k()V

    .line 18
    .line 19
    .line 20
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

.method public final synthetic h()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->C()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-super {p0}, Lguc;->onStop()V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 29
    .line 30
    invoke-virtual {p0}, Lgut;->m()V

    .line 31
    .line 32
    .line 33
    return-void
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

.method public final onBackPressed()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0}, Lguc;->onBackPressed()V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lguc;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->u:Leqg;

    .line 5
    .line 6
    const-string v1, "AutoTranslateSettingLanguageActivity"

    .line 7
    .line 8
    const-string v2, "onCreate"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lgtw;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Lgtw;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const v1, 0x102002c

    .line 12
    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->p:Llph;

    .line 17
    .line 18
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "onOptionsItemSelected"

    .line 25
    .line 26
    const/16 v2, 0xfc

    .line 27
    .line 28
    const-string v3, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity"

    .line 29
    .line 30
    const-string v4, "AutoTranslateSettingLanguageActivity.java"

    .line 31
    .line 32
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Llpe;

    .line 37
    .line 38
    const-string v1, "Home button click"

    .line 39
    .line 40
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x()V

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-super {p0, p1}, Lguc;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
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

.method protected final onStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->u:Leqg;

    .line 2
    .line 3
    const-string v1, "AutoTranslateSettingLanguageActivity"

    .line 4
    .line 5
    const-string v2, "onStart"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lgtv;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v1, p0, v2}, Lgtv;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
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

.method protected final onStop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->u:Leqg;

    .line 2
    .line 3
    const-string v1, "AutoTranslateSettingLanguageActivity"

    .line 4
    .line 5
    const-string v2, "onStop"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lgtv;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2}, Lgtv;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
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

.method public final r(Ljava/lang/String;IJI)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "picker_result_action"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    const-string p2, "selected_language_name"

    .line 12
    .line 13
    invoke-virtual {v0, p2, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "selected_language_pack_size"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p3, p4}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    .line 19
    .line 20
    .line 21
    const-string p1, "selected_language_use_area"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Landroid/content/Intent;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 p2, -0x1

    .line 36
    invoke-virtual {p0, p2, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->setResult(ILandroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w()V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final s(Lgsf;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->v:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 11
    .line 12
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lgut;->n(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    iget-object v0, p1, Lgsf;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->s:Lgrr;

    .line 21
    .line 22
    sget-object v2, Lgrq;->a:Lgrq;

    .line 23
    .line 24
    invoke-interface {v1, v2, v0}, Lgrr;->a(Lgrq;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_1
    iget-object v4, p1, Lgsf;->a:Ljava/lang/String;

    .line 28
    .line 29
    iget-wide v6, p1, Lgsf;->c:J

    .line 30
    .line 31
    iget v8, p1, Lgsf;->g:I

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    move-object v3, p0

    .line 35
    invoke-virtual/range {v3 .. v8}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->r(Ljava/lang/String;IJI)V

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final t(Lgsf;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->y()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->D(Lgsf;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lgvm;->a(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lgsf;->a()Lgse;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lgse;->a()Lgsf;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance v0, Lgsn;

    .line 39
    .line 40
    invoke-direct {v0}, Lgsn;-><init>()V

    .line 41
    .line 42
    .line 43
    const v1, 0x7f0d0057

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-static {v1, p1, v2, v2, v2}, Lgsn;->aD(ILgsf;ZZZ)Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Lac;->aa(Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Lgtu;

    .line 55
    .line 56
    const/4 v1, 0x5

    .line 57
    invoke-direct {p1, p0, v1}, Lgtu;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;I)V

    .line 58
    .line 59
    .line 60
    const v1, 0x7f130257

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1, p1}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->getApplicationContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->r:Lj$/util/Optional;

    .line 75
    .line 76
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 77
    .line 78
    .line 79
    invoke-static {v0}, Lgvm;->b(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->s(Lgsf;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->s(Lgsf;)V

    .line 87
    .line 88
    .line 89
    return-void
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

.method public final u()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->x()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->finish()V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
