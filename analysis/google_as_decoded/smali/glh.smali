.class public final Lglh;
.super Lgld;
.source "PG"


# static fields
.field private static final af:Llph;


# instance fields
.field public ae:Licq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "NDLangDialogFrag"

    .line 2
    .line 3
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lglh;->af:Llph;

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
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgld;-><init>()V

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
.end method

.method private static aD(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;->f:Lgly;

    .line 2
    .line 3
    invoke-virtual {p0}, Lgly;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x1

    .line 13
    return p0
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


# virtual methods
.method public final aP(Lct;)V
    .locals 11

    .line 1
    sget-object v0, Lglh;->af:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onPrepareDialogBuilder"

    .line 10
    .line 11
    const/16 v2, 0x2a

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment"

    .line 14
    .line 15
    const-string v4, "NonDownloadedLanguageDialogFragment.java"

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
    const-string v1, "#onPrepareDialogBuilder"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;

    .line 33
    .line 34
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;->f:Lgly;

    .line 35
    .line 36
    invoke-virtual {p0}, Lac;->u()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v0}, Lglh;->aD(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const v3, 0x7f130071

    .line 45
    .line 46
    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    iget-object v0, v1, Lgly;->b:Lgkk;

    .line 50
    .line 51
    iget-object v0, v0, Lgkk;->e:Ljava/lang/String;

    .line 52
    .line 53
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const v4, 0x7f130318

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v4, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    iget-object v0, v1, Lgly;->b:Lgkk;

    .line 65
    .line 66
    iget-object v1, v0, Lgkk;->e:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v2, v0}, Lgkb;->k(Landroid/content/Context;Lgkk;)Lj$/util/Optional;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const v1, 0x7f130317

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    const v0, 0x7f130396

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    move-object v5, p1

    .line 95
    move-object v6, p0

    .line 96
    invoke-static/range {v5 .. v10}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_0
    iget-object v0, v1, Lgly;->b:Lgkk;

    .line 101
    .line 102
    iget-object v0, v0, Lgkk;->e:Ljava/lang/String;

    .line 103
    .line 104
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const v4, 0x7f130032

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v4, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    iget-object v0, v1, Lgly;->b:Lgkk;

    .line 116
    .line 117
    invoke-static {v2, v0}, Lgkb;->k(Landroid/content/Context;Lgkk;)Lj$/util/Optional;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const v1, 0x7f130030

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    const v0, 0x7f130031

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v10

    .line 143
    move-object v5, p1

    .line 144
    move-object v6, p0

    .line 145
    invoke-static/range {v5 .. v10}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-void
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

.method public final ax(Z)V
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

.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 5

    .line 1
    sget-object p1, Lglh;->af:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x53

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment"

    .line 12
    .line 13
    const-string v3, "onClick"

    .line 14
    .line 15
    const-string v4, "NonDownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "#onClick"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, -0x1

    .line 29
    if-eq p2, v0, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;

    .line 37
    .line 38
    invoke-static {p2}, Lglh;->aD(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Llpe;

    .line 49
    .line 50
    const/16 v0, 0x5c

    .line 51
    .line 52
    invoke-interface {p1, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Llpe;

    .line 57
    .line 58
    const-string v0, "#onClick starting LP uninstall"

    .line 59
    .line 60
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lglh;->ae:Licq;

    .line 64
    .line 65
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p1, p0}, Licq;->m(Lni;)Lglx;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    iget-object p1, p2, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;->f:Lgly;

    .line 74
    .line 75
    iget-object p1, p1, Lgly;->b:Lgkk;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Lglx;->d(Lgkk;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Llpe;

    .line 86
    .line 87
    const/16 v0, 0x62

    .line 88
    .line 89
    invoke-interface {p1, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Llpe;

    .line 94
    .line 95
    const-string v0, "#onClick starting LP download"

    .line 96
    .line 97
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lglh;->ae:Licq;

    .line 101
    .line 102
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p1, v0}, Licq;->m(Lni;)Lglx;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v0, p2, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;->f:Lgly;

    .line 111
    .line 112
    iget-object v0, v0, Lgly;->b:Lgkk;

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Lglx;->b(Lgkk;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Lac;->u()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {p0}, Lgkb;->j(Landroid/content/Context;)Lako;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p2, p0}, Landroidx/preference/Preference;->H(Landroid/graphics/drawable/Drawable;)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p2, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;->f:Lgly;

    .line 129
    .line 130
    const/4 p1, 0x1

    .line 131
    iput-boolean p1, p0, Lgly;->a:Z

    .line 132
    .line 133
    return-void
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
