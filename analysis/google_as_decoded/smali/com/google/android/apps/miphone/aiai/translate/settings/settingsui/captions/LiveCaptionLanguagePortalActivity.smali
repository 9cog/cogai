.class public final Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;
.super Lgue;
.source "PG"

# interfaces
.implements Lgtt;
.implements Lgsm;


# static fields
.field public static final q:Llph;


# instance fields
.field public r:Lacg;

.field public s:Lj$/util/Optional;

.field public t:Lj$/util/Optional;

.field public u:Lgut;

.field public v:Lin;

.field public w:Lggp;

.field private x:Landroid/widget/LinearLayout;

.field private y:Log;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmg;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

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
    invoke-direct {p0}, Lgue;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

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


# virtual methods
.method public final a(Lgsf;I)V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onSetLanguageTranslationPreference"

    .line 8
    .line 9
    const/16 v2, 0x184

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 12
    .line 13
    const-string v4, "LiveCaptionLanguagePortalActivity.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onSetLanguageTranslationPreference %s, Preference: [%d]"

    .line 22
    .line 23
    iget-object v2, p1, Lgsf;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v1, v2, p2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 29
    .line 30
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p1, Lgsf;->a:Ljava/lang/String;

    .line 34
    .line 35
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
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->g(I)V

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

.method public final c(Lgsf;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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

.method public final g(I)V
    .locals 2

    .line 1
    const-class v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 2
    .line 3
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    invoke-direct {v1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "picker_launch_action"

    .line 9
    .line 10
    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->y:Log;

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Log;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->t:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->t:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Lcji;->U()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    invoke-super {p0, p1}, Lgue;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0021

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lacj;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->r:Lacg;

    .line 17
    .line 18
    invoke-direct {p1, p0, v0}, Lacj;-><init>(Lack;Lacg;)V

    .line 19
    .line 20
    .line 21
    const-class v0, Lgut;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lgut;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 30
    .line 31
    :cond_0
    sget-object p1, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 32
    .line 33
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Llpe;

    .line 38
    .line 39
    const-string v0, "observeDataFromViewModel"

    .line 40
    .line 41
    const/16 v1, 0xb8

    .line 42
    .line 43
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 44
    .line 45
    const-string v3, "LiveCaptionLanguagePortalActivity.java"

    .line 46
    .line 47
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Llpe;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 54
    .line 55
    const-string v1, "viewModel: %s"

    .line 56
    .line 57
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 61
    .line 62
    iget-object p1, p1, Lgut;->c:Labl;

    .line 63
    .line 64
    new-instance v0, Lguj;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    invoke-direct {v0, p0, v1}, Lguj;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 74
    .line 75
    iget-object p1, p1, Lgut;->j:Labl;

    .line 76
    .line 77
    new-instance v0, Lguj;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-direct {v0, p0, v2}, Lguj;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 87
    .line 88
    iget-object p1, p1, Lgut;->g:Labl;

    .line 89
    .line 90
    new-instance v0, Lguj;

    .line 91
    .line 92
    const/4 v3, 0x2

    .line 93
    invoke-direct {v0, p0, v3}, Lguj;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 100
    .line 101
    iget-object p1, p1, Lgut;->l:Labl;

    .line 102
    .line 103
    new-instance v0, Lguj;

    .line 104
    .line 105
    const/4 v4, 0x3

    .line 106
    invoke-direct {v0, p0, v4}, Lguj;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 113
    .line 114
    iget-object p1, p1, Lgut;->d:Labl;

    .line 115
    .line 116
    new-instance v0, Lguj;

    .line 117
    .line 118
    const/4 v5, 0x4

    .line 119
    invoke-direct {v0, p0, v5}, Lguj;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 123
    .line 124
    .line 125
    const p1, 0x102000a

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Landroid/support/v7/widget/RecyclerView;

    .line 133
    .line 134
    new-instance v0, Lil;

    .line 135
    .line 136
    invoke-direct {v0}, Lil;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Lil;->b()V

    .line 140
    .line 141
    .line 142
    iput v1, v0, Lil;->a:I

    .line 143
    .line 144
    invoke-virtual {v0}, Lil;->a()Lim;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    new-instance v6, Lin;

    .line 149
    .line 150
    new-array v4, v4, [Lkp;

    .line 151
    .line 152
    new-instance v7, Lgtf;

    .line 153
    .line 154
    const/4 v8, 0x7

    .line 155
    invoke-direct {v7, p0, p0, v8, v2}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 156
    .line 157
    .line 158
    aput-object v7, v4, v2

    .line 159
    .line 160
    new-instance v7, Lgup;

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    invoke-direct {v7, p0, v8}, Lgup;-><init>(Lgtt;Z)V

    .line 167
    .line 168
    .line 169
    aput-object v7, v4, v1

    .line 170
    .line 171
    new-instance v7, Lgtf;

    .line 172
    .line 173
    invoke-direct {v7, p0, p0, v1, v3}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 174
    .line 175
    .line 176
    aput-object v7, v4, v3

    .line 177
    .line 178
    invoke-direct {v6, v0, v4}, Lin;-><init>(Lim;[Lkp;)V

    .line 179
    .line 180
    .line 181
    iput-object v6, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->v:Lin;

    .line 182
    .line 183
    new-instance v0, Landroid/support/v7/widget/LinearLayoutManager;

    .line 184
    .line 185
    invoke-direct {v0}, Landroid/support/v7/widget/LinearLayoutManager;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v0}, Landroid/support/v7/widget/RecyclerView;->V(Lkw;)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->v:Lin;

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Landroid/support/v7/widget/RecyclerView;->U(Lkp;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-eqz p1, :cond_1

    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    const v0, 0x7f130286

    .line 207
    .line 208
    .line 209
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p0, p1}, Lbin;->setTitle(Ljava/lang/CharSequence;)V

    .line 214
    .line 215
    .line 216
    const p1, 0x7f0a0261

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_2

    .line 224
    .line 225
    const/16 v0, 0x8

    .line 226
    .line 227
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_1
    const p1, 0x7f0a0263

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->requireViewById(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Landroid/widget/LinearLayout;

    .line 239
    .line 240
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->x:Landroid/widget/LinearLayout;

    .line 241
    .line 242
    new-instance v0, Lguk;

    .line 243
    .line 244
    invoke-direct {v0, p0}, Lguk;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 248
    .line 249
    .line 250
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->t:Lj$/util/Optional;

    .line 251
    .line 252
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-interface {p1}, Lcji;->ah()Z

    .line 257
    .line 258
    .line 259
    move-result p1

    .line 260
    if-eqz p1, :cond_4

    .line 261
    .line 262
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->w:Lggp;

    .line 263
    .line 264
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    const-string v3, "suggest_detected_preference_settings_fragment"

    .line 269
    .line 270
    invoke-virtual {v0, v3}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    check-cast v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 275
    .line 276
    const/4 v4, 0x6

    .line 277
    if-eqz v0, :cond_3

    .line 278
    .line 279
    new-instance v2, Lgur;

    .line 280
    .line 281
    invoke-direct {v2, p1, v1}, Lgur;-><init>(Lggp;I)V

    .line 282
    .line 283
    .line 284
    invoke-static {v0, v4, v2, v5}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aG(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;ILoft;I)V

    .line 285
    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_3
    sget v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ah:I

    .line 289
    .line 290
    new-instance v0, Lgur;

    .line 291
    .line 292
    invoke-direct {v0, p1, v2}, Lgur;-><init>(Lggp;I)V

    .line 293
    .line 294
    .line 295
    const p1, 0x7f16001f

    .line 296
    .line 297
    .line 298
    invoke-static {p1, v4, v0}, Ldoz;->l(IILoft;)Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    :goto_1
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    new-instance v1, Ld;

    .line 307
    .line 308
    invoke-direct {v1, p1}, Ld;-><init>(Lbd;)V

    .line 309
    .line 310
    .line 311
    const p1, 0x7f0a0316

    .line 312
    .line 313
    .line 314
    invoke-virtual {v1, p1, v0, v3}, Lbp;->s(ILac;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v1}, Lbp;->i()V

    .line 318
    .line 319
    .line 320
    :cond_4
    new-instance p1, Lor;

    .line 321
    .line 322
    invoke-direct {p1}, Lor;-><init>()V

    .line 323
    .line 324
    .line 325
    new-instance v0, Lgui;

    .line 326
    .line 327
    invoke-direct {v0, p0}, Lgui;-><init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0, p1, v0}, Lni;->j(Lop;Lof;)Log;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->y:Log;

    .line 335
    .line 336
    return-void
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

.method protected final onStart()V
    .locals 1

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lgue;->onStart()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 10
    .line 11
    invoke-virtual {v0}, Lgut;->k()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 15
    .line 16
    invoke-virtual {p0}, Lgut;->e()V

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
    .locals 1

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lgue;->onStop()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 10
    .line 11
    invoke-virtual {p0}, Lgut;->m()V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final r(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "downloadLanguage"

    .line 10
    .line 11
    const/16 v2, 0x146

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 14
    .line 15
    const-string v4, "LiveCaptionLanguagePortalActivity.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "downloadLanguage() %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->s:Lj$/util/Optional;

    .line 33
    .line 34
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lgvm;->b(Landroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lgut;->d(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void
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
