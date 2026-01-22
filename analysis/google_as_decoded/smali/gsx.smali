.class public final Lgsx;
.super Lgty;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public ae:Ljava/lang/String;

.field public af:Ljava/lang/String;

.field public ag:Z

.field private ah:Lgut;

.field public b:I

.field public c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

.field public d:Lin;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmg;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgsx;->a:Llph;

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
    invoke-direct {p0}, Lgty;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    iput v0, p0, Lgsx;->b:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lgsx;->ag:Z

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


# virtual methods
.method public final H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    iget-object v0, p0, Lac;->l:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "picker_launch_action"

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iput v1, p0, Lgsx;->b:I

    .line 11
    .line 12
    const-string v1, "selected_language_name"

    .line 13
    .line 14
    const-string v2, ""

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Lgsx;->ae:Ljava/lang/String;

    .line 21
    .line 22
    const-string v1, "preselected_for_download_language_name"

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lgsx;->af:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    const-string v1, "did_preselect_language_name"

    .line 34
    .line 35
    invoke-virtual {p3, v1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    iput-boolean p3, p0, Lgsx;->ag:Z

    .line 40
    .line 41
    :cond_0
    const p0, 0x7f0d002a

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p0, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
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

.method public final W(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 6
    .line 7
    iput-object p2, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 10
    .line 11
    iput-object p2, p0, Lgsx;->ah:Lgut;

    .line 12
    .line 13
    sget-object p2, Lgsx;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p2}, Llns;->f()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Llpe;

    .line 20
    .line 21
    const-string v0, "observeDataFromViewModel"

    .line 22
    .line 23
    const/16 v1, 0x60

    .line 24
    .line 25
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment"

    .line 26
    .line 27
    const-string v3, "AutoTranslateCaptionsPickerFragment.java"

    .line 28
    .line 29
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Llpe;

    .line 34
    .line 35
    const-string v0, "viewModel: %s"

    .line 36
    .line 37
    iget-object v1, p0, Lgsx;->ah:Lgut;

    .line 38
    .line 39
    invoke-interface {p2, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lgsx;->ah:Lgut;

    .line 43
    .line 44
    iget-object p2, p2, Lgut;->g:Labl;

    .line 45
    .line 46
    new-instance v0, Lgss;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-direct {v0, p0, v1}, Lgss;-><init>(Lgsx;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Lgsx;->ah:Lgut;

    .line 56
    .line 57
    iget-object p2, p2, Lgut;->j:Labl;

    .line 58
    .line 59
    new-instance v0, Lgss;

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-direct {v0, p0, v2}, Lgss;-><init>(Lgsx;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 66
    .line 67
    .line 68
    iget p2, p0, Lgsx;->b:I

    .line 69
    .line 70
    const v0, 0x102000a

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroid/support/v7/widget/RecyclerView;

    .line 78
    .line 79
    const/4 v0, 0x5

    .line 80
    if-ne p2, v0, :cond_0

    .line 81
    .line 82
    const/16 p2, 0x9

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    const/16 p2, 0x8

    .line 86
    .line 87
    :goto_0
    new-instance v0, Lgts;

    .line 88
    .line 89
    iget-object v3, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 90
    .line 91
    iget-object v4, p0, Lgsx;->ae:Ljava/lang/String;

    .line 92
    .line 93
    invoke-direct {v0, v3, v3, p2, v4}, Lgts;-><init>(Landroid/content/Context;Lgtt;ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    new-instance v3, Lgts;

    .line 97
    .line 98
    iget-object v4, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 99
    .line 100
    iget-object v5, p0, Lgsx;->ae:Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {v3, v4, v4, p2, v5}, Lgts;-><init>(Landroid/content/Context;Lgtt;ILjava/lang/String;)V

    .line 103
    .line 104
    .line 105
    new-instance p2, Lil;

    .line 106
    .line 107
    invoke-direct {p2}, Lil;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2}, Lil;->b()V

    .line 111
    .line 112
    .line 113
    iput v1, p2, Lil;->a:I

    .line 114
    .line 115
    invoke-virtual {p2}, Lil;->a()Lim;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    new-instance v4, Lin;

    .line 120
    .line 121
    const/4 v5, 0x4

    .line 122
    new-array v6, v5, [Lkp;

    .line 123
    .line 124
    new-instance v7, Lgtf;

    .line 125
    .line 126
    iget-object v8, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 127
    .line 128
    const/4 v9, 0x6

    .line 129
    invoke-direct {v7, v8, v8, v9, v2}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 130
    .line 131
    .line 132
    aput-object v7, v6, v2

    .line 133
    .line 134
    aput-object v0, v6, v1

    .line 135
    .line 136
    new-instance v0, Lgtf;

    .line 137
    .line 138
    iget-object v1, p0, Lgsx;->c:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 139
    .line 140
    const/4 v2, 0x2

    .line 141
    invoke-direct {v0, v1, v1, v5, v2}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 142
    .line 143
    .line 144
    aput-object v0, v6, v2

    .line 145
    .line 146
    const/4 v0, 0x3

    .line 147
    aput-object v3, v6, v0

    .line 148
    .line 149
    invoke-direct {v4, p2, v6}, Lin;-><init>(Lim;[Lkp;)V

    .line 150
    .line 151
    .line 152
    iput-object v4, p0, Lgsx;->d:Lin;

    .line 153
    .line 154
    new-instance p2, Landroid/support/v7/widget/LinearLayoutManager;

    .line 155
    .line 156
    invoke-direct {p2}, Landroid/support/v7/widget/LinearLayoutManager;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, p2}, Landroid/support/v7/widget/RecyclerView;->V(Lkw;)V

    .line 160
    .line 161
    .line 162
    iget-object p2, p0, Lgsx;->d:Lin;

    .line 163
    .line 164
    invoke-virtual {p1, p2}, Landroid/support/v7/widget/RecyclerView;->U(Lkp;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Lgsx;->a()V

    .line 168
    .line 169
    .line 170
    return-void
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

.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Lgsx;->b:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    iget-object p0, p0, Lgsx;->ah:Lgut;

    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lgut;->i()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lgut;->j()V

    .line 13
    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public final j(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "did_preselect_language_name"

    .line 2
    .line 3
    iget-boolean p0, p0, Lgsx;->ag:Z

    .line 4
    .line 5
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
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
.end method
