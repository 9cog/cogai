.class public Lcom/android/settingslib/widget/BannerMessagePreference;
.super Landroidx/preference/Preference;
.source "PG"


# instance fields
.field private a:Lbiq;

.field private b:Ljava/lang/String;

.field private final c:Lkob;

.field private final d:Lkob;

.field private final e:Lndp;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    new-instance v0, Lkob;

    invoke-direct {v0}, Lkob;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    new-instance v0, Lkob;

    invoke-direct {v0}, Lkob;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    new-instance v0, Lndp;

    invoke-direct {v0}, Lndp;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 2
    sget-object v0, Lbiq;->a:Lbiq;

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/android/settingslib/widget/BannerMessagePreference;->o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Lkob;

    invoke-direct {v0}, Lkob;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    new-instance v0, Lkob;

    invoke-direct {v0}, Lkob;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    new-instance v0, Lndp;

    invoke-direct {v0}, Lndp;-><init>()V

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 5
    sget-object v0, Lbiq;->a:Lbiq;

    iput-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/BannerMessagePreference;->o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Lkob;

    invoke-direct {p3}, Lkob;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    new-instance p3, Lkob;

    invoke-direct {p3}, Lkob;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    new-instance p3, Lndp;

    invoke-direct {p3}, Lndp;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 8
    sget-object p3, Lbiq;->a:Lbiq;

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/BannerMessagePreference;->o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    new-instance p3, Lkob;

    invoke-direct {p3}, Lkob;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    new-instance p3, Lkob;

    invoke-direct {p3}, Lkob;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    new-instance p3, Lndp;

    invoke-direct {p3}, Lndp;-><init>()V

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 11
    sget-object p3, Lbiq;->a:Lbiq;

    iput-object p3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/android/settingslib/widget/BannerMessagePreference;->o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private final o(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->Z()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d00bd

    .line 5
    .line 6
    .line 7
    iput v0, p0, Landroidx/preference/Preference;->x:I

    .line 8
    .line 9
    if-eqz p2, :cond_2

    .line 10
    .line 11
    sget-object v0, Lbim;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {}, Lbiq;->values()[Lbiq;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    array-length v2, v1

    .line 27
    :goto_0
    if-ge p2, v2, :cond_1

    .line 28
    .line 29
    aget-object v3, v1, p2

    .line 30
    .line 31
    iget v4, v3, Lbiq;->e:I

    .line 32
    .line 33
    if-ne v4, v0, :cond_0

    .line 34
    .line 35
    iput-object v3, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iput-object p2, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->b:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    return-void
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
.end method


# virtual methods
.method public final a(Lafc;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->a(Lafc;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0088

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/TextView;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/preference/Preference;->p:Ljava/lang/CharSequence;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    move v1, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v1, v3

    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    const v0, 0x7f0a0087

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const v0, 0x7f0a0085

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/Button;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 55
    .line 56
    iput-object v0, v1, Lkob;->c:Ljava/lang/Object;

    .line 57
    .line 58
    const v0, 0x7f0a0084

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/Button;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    .line 68
    .line 69
    iput-object v0, v1, Lkob;->c:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v0, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    iget-object v5, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 82
    .line 83
    iget v5, v5, Lbiq;->g:I

    .line 84
    .line 85
    invoke-virtual {v4, v5, v1}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    const v5, 0x7f0a0083

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v5}, Lafc;->C(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Landroid/widget/ImageView;

    .line 97
    .line 98
    if-eqz v5, :cond_2

    .line 99
    .line 100
    invoke-virtual {p0}, Landroidx/preference/Preference;->q()Landroid/graphics/drawable/Drawable;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    if-nez v6, :cond_1

    .line 105
    .line 106
    iget-object v6, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 107
    .line 108
    const v7, 0x7f08012f

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6, v7}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    :cond_1
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 116
    .line 117
    .line 118
    iget-object v6, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 119
    .line 120
    sget-object v7, Lbiq;->d:Lbiq;

    .line 121
    .line 122
    if-eq v6, v7, :cond_2

    .line 123
    .line 124
    new-instance v6, Landroid/graphics/PorterDuffColorFilter;

    .line 125
    .line 126
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 127
    .line 128
    invoke-direct {v6, v4, v7}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget-object v5, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->a:Lbiq;

    .line 139
    .line 140
    iget v5, v5, Lbiq;->f:I

    .line 141
    .line 142
    invoke-virtual {v0, v5, v1}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    iput-boolean v3, p1, Lafc;->u:Z

    .line 147
    .line 148
    iput-boolean v3, p1, Lafc;->v:Z

    .line 149
    .line 150
    iget-object v1, p1, Lafc;->a:Landroid/view/View;

    .line 151
    .line 152
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 160
    .line 161
    iput v4, v0, Lkob;->a:I

    .line 162
    .line 163
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    .line 164
    .line 165
    iput v4, v0, Lkob;->a:I

    .line 166
    .line 167
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 168
    .line 169
    const v1, 0x7f0a0082

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v1}, Lafc;->C(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Landroid/widget/ImageButton;

    .line 177
    .line 178
    iput-object v1, v0, Lndp;->a:Ljava/lang/Object;

    .line 179
    .line 180
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->e:Lndp;

    .line 181
    .line 182
    iget-object v1, v0, Lndp;->a:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v1, Landroid/widget/ImageButton;

    .line 185
    .line 186
    const/4 v4, 0x0

    .line 187
    invoke-virtual {v1, v4}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, v0, Lndp;->a:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v0, Landroid/widget/ImageButton;

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Landroid/widget/ImageButton;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    const v0, 0x7f0a0086

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    check-cast p1, Landroid/widget/TextView;

    .line 205
    .line 206
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->b:Ljava/lang/String;

    .line 207
    .line 208
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->b:Ljava/lang/String;

    .line 212
    .line 213
    if-nez v0, :cond_3

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :cond_3
    move v2, v3

    .line 217
    :goto_1
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 221
    .line 222
    invoke-virtual {p1}, Lkob;->b()V

    .line 223
    .line 224
    .line 225
    iget-object p0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->d:Lkob;

    .line 226
    .line 227
    invoke-virtual {p0}, Lkob;->b()V

    .line 228
    .line 229
    .line 230
    return-void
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
.end method

.method public final j(Landroid/view/View$OnClickListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 2
    .line 3
    iget-object v1, v0, Lkob;->d:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq p1, v1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lkob;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/preference/Preference;->e()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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

.method public final l(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 8
    .line 9
    iget-object v0, v0, Lkob;->b:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/android/settingslib/widget/BannerMessagePreference;->c:Lkob;

    .line 18
    .line 19
    iput-object p1, v0, Lkob;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/preference/Preference;->e()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
.end method
