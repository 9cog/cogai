.class public final Ldax;
.super Lkp;
.source "PG"

# interfaces
.implements Ldbn;
.implements Ldbo;


# static fields
.field public static final d:Llph;


# instance fields
.field public final e:Landroid/content/Context;

.field public final f:Lcnt;

.field public final g:Ldbv;

.field public h:Ljava/util/Locale;

.field public i:Llgq;

.field public j:Ldbp;

.field private k:Llgq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldax;->d:Llph;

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

.method public constructor <init>(Landroid/content/Context;Ldbv;Lcnt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkp;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldax;->e:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p3, p0, Ldax;->f:Lcnt;

    .line 7
    .line 8
    iput-object p2, p0, Ldax;->g:Ldbv;

    .line 9
    .line 10
    sget p1, Llgq;->d:I

    .line 11
    .line 12
    sget-object p1, Llmc;->a:Llgq;

    .line 13
    .line 14
    iput-object p1, p0, Ldax;->k:Llgq;

    .line 15
    .line 16
    return-void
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
.end method


# virtual methods
.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldax;->k:Llgq;

    .line 2
    .line 3
    invoke-virtual {p0}, Llgq;->size()I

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

.method public final bridge synthetic e(Landroid/view/ViewGroup;I)Llk;
    .locals 3

    .line 1
    iget-object p2, p0, Ldax;->e:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v0, Ldbp;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const v1, 0x7f0d0185

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {p2, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p1, p0, p0}, Ldbp;-><init>(Landroid/view/View;Ldbn;Ldbo;)V

    .line 18
    .line 19
    .line 20
    return-object v0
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

.method public final f(Ldbp;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Llk;->b()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    sget-object p0, Ldax;->d:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string p1, "holderVoice"

    .line 17
    .line 18
    const/16 v0, 0x9b

    .line 19
    .line 20
    const-string v1, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter"

    .line 21
    .line 22
    const-string v2, "TtsVoicesListAdapter.java"

    .line 23
    .line 24
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string p1, "TypingVoicesListAdapter::holderVoice(). Position is undefined - the adapter layout was not calculated yet"

    .line 31
    .line 32
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    return-object p0

    .line 37
    :cond_0
    iget-object p0, p0, Ldax;->k:Llgq;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Llgq;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    return-object p0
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

.method public final bridge synthetic h(Llk;I)V
    .locals 2

    .line 1
    check-cast p1, Ldbp;

    .line 2
    .line 3
    iget-object v0, p0, Ldax;->i:Llgq;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Llgq;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p1, Ldbp;->s:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Ldbp;->u:Landroid/widget/ImageView;

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, Ldbp;->v:Landroid/view/View;

    .line 23
    .line 24
    const/16 v1, 0x8

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ldbp;->C()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Ldax;->k:Llgq;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Llgq;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Ljava/lang/String;

    .line 39
    .line 40
    iget-object v0, p0, Ldax;->g:Ldbv;

    .line 41
    .line 42
    iget-object v0, v0, Ldbv;->f:Ldgn;

    .line 43
    .line 44
    iget-object v1, p0, Ldax;->h:Ljava/util/Locale;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Ldgn;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_0

    .line 55
    .line 56
    iput-object p1, p0, Ldax;->j:Ldbp;

    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    invoke-virtual {p1, p0}, Ldbp;->D(Z)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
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

.method public final v()V
    .locals 7

    .line 1
    iget-object v0, p0, Ldax;->g:Ldbv;

    .line 2
    .line 3
    iget-object v0, v0, Ldbv;->m:Ljava/util/Locale;

    .line 4
    .line 5
    sget-object v1, Ldax;->d:Llph;

    .line 6
    .line 7
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Llpe;

    .line 12
    .line 13
    const/16 v3, 0x7b

    .line 14
    .line 15
    const-string v4, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter"

    .line 16
    .line 17
    const-string v5, "update"

    .line 18
    .line 19
    const-string v6, "TtsVoicesListAdapter.java"

    .line 20
    .line 21
    invoke-interface {v2, v4, v5, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Llpe;

    .line 26
    .line 27
    const-string v3, "TypingVoicesListAdapter::update(). Locale: %s"

    .line 28
    .line 29
    invoke-interface {v2, v3, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Llpe;

    .line 39
    .line 40
    const/16 v0, 0x7e

    .line 41
    .line 42
    invoke-interface {p0, v4, v5, v0, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Llpe;

    .line 47
    .line 48
    const-string v0, "TypingVoicesListAdapter::update(). User selected language is not available!"

    .line 49
    .line 50
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object v2, p0, Ldax;->g:Ldbv;

    .line 55
    .line 56
    iget-object v2, v2, Ldbv;->d:Labl;

    .line 57
    .line 58
    invoke-virtual {v2}, Labk;->a()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Llgy;

    .line 63
    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {v2, v0}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Llgq;

    .line 78
    .line 79
    iput-object v1, p0, Ldax;->k:Llgq;

    .line 80
    .line 81
    iput-object v0, p0, Ldax;->h:Ljava/util/Locale;

    .line 82
    .line 83
    iget-object v0, p0, Ldax;->e:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const v1, 0x7f030009

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v0}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Ldax;->i:Llgq;

    .line 101
    .line 102
    invoke-virtual {p0}, Lkp;->o()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    :goto_0
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Llpe;

    .line 111
    .line 112
    const/16 v0, 0x86

    .line 113
    .line 114
    invoke-interface {p0, v4, v5, v0, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Llpe;

    .line 119
    .line 120
    const-string v0, "TypingVoicesListAdapter::update(). Language voices map is not available!"

    .line 121
    .line 122
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-void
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
