.class public final Lgtc;
.super Lgtz;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field private ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

.field private af:Ljava/lang/String;

.field private ag:Ljava/lang/String;

.field private ah:Ljava/lang/String;

.field public b:Lin;

.field private c:I

.field private d:Lgut;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmg;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgtc;->a:Llph;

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
    invoke-direct {p0}, Lgtz;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput v0, p0, Lgtc;->c:I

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
.method public final H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    iget-object p3, p0, Lac;->l:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v0, "picker_launch_action"

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {p3, v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lgtc;->c:I

    .line 11
    .line 12
    const-string v0, "selected_language_name"

    .line 13
    .line 14
    const-string v1, ""

    .line 15
    .line 16
    invoke-virtual {p3, v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lgtc;->af:Ljava/lang/String;

    .line 21
    .line 22
    const-string v0, "source_language_name"

    .line 23
    .line 24
    invoke-virtual {p3, v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lgtc;->ag:Ljava/lang/String;

    .line 29
    .line 30
    const-string v0, "target_language_name"

    .line 31
    .line 32
    invoke-virtual {p3, v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    iput-object p3, p0, Lgtc;->ah:Ljava/lang/String;

    .line 37
    .line 38
    const p0, 0x7f0d002a

    .line 39
    .line 40
    .line 41
    const/4 p3, 0x0

    .line 42
    invoke-virtual {p1, p0, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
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

.method public final W(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 11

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
    iput-object p2, p0, Lgtc;->ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;->w:Lgut;

    .line 10
    .line 11
    iput-object p2, p0, Lgtc;->d:Lgut;

    .line 12
    .line 13
    sget-object p2, Lgtc;->a:Llph;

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
    const/16 v1, 0x52

    .line 24
    .line 25
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateChatPickerFragment"

    .line 26
    .line 27
    const-string v3, "AutoTranslateChatPickerFragment.java"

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
    iget-object v1, p0, Lgtc;->d:Lgut;

    .line 38
    .line 39
    invoke-interface {p2, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lgtc;->d:Lgut;

    .line 43
    .line 44
    iget-object p2, p2, Lgut;->g:Labl;

    .line 45
    .line 46
    new-instance v0, Lgsy;

    .line 47
    .line 48
    invoke-direct {v0}, Lgsy;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lgtc;->d:Lgut;

    .line 55
    .line 56
    iget-object p2, p2, Lgut;->i:Labl;

    .line 57
    .line 58
    new-instance v0, Lgsz;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lgsz;-><init>(Lgtc;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 64
    .line 65
    .line 66
    iget p2, p0, Lgtc;->c:I

    .line 67
    .line 68
    const v0, 0x102000a

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->requireViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Landroid/support/v7/widget/RecyclerView;

    .line 76
    .line 77
    const/4 v0, 0x4

    .line 78
    const/4 v1, 0x3

    .line 79
    if-ne p2, v1, :cond_0

    .line 80
    .line 81
    move p2, v0

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    move p2, v1

    .line 84
    :goto_0
    new-instance v2, Lgts;

    .line 85
    .line 86
    iget-object v3, p0, Lgtc;->ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 87
    .line 88
    iget-object v4, p0, Lgtc;->af:Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {v2, v3, v3, p2, v4}, Lgts;-><init>(Landroid/content/Context;Lgtt;ILjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    if-ne p2, v1, :cond_1

    .line 94
    .line 95
    iget-object v3, p0, Lgtc;->ah:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Lgts;->v(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    iget-object v3, p0, Lgtc;->ag:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v2, v3}, Lgts;->v(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    new-instance v3, Lgts;

    .line 107
    .line 108
    iget-object v4, p0, Lgtc;->ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 109
    .line 110
    iget-object v5, p0, Lgtc;->af:Ljava/lang/String;

    .line 111
    .line 112
    invoke-direct {v3, v4, v4, p2, v5}, Lgts;-><init>(Landroid/content/Context;Lgtt;ILjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance p2, Lil;

    .line 116
    .line 117
    invoke-direct {p2}, Lil;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2}, Lil;->b()V

    .line 121
    .line 122
    .line 123
    const/4 v4, 0x1

    .line 124
    iput v4, p2, Lil;->a:I

    .line 125
    .line 126
    invoke-virtual {p2}, Lil;->a()Lim;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    new-instance v5, Lin;

    .line 131
    .line 132
    new-array v6, v0, [Lkp;

    .line 133
    .line 134
    new-instance v7, Lgtf;

    .line 135
    .line 136
    iget-object v8, p0, Lgtc;->ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 137
    .line 138
    const/4 v9, 0x5

    .line 139
    const/4 v10, 0x0

    .line 140
    invoke-direct {v7, v8, v8, v9, v10}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 141
    .line 142
    .line 143
    aput-object v7, v6, v10

    .line 144
    .line 145
    aput-object v2, v6, v4

    .line 146
    .line 147
    new-instance v2, Lgtf;

    .line 148
    .line 149
    iget-object v4, p0, Lgtc;->ae:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity;

    .line 150
    .line 151
    const/4 v7, 0x2

    .line 152
    invoke-direct {v2, v4, v4, v0, v7}, Lgtf;-><init>(Landroid/content/Context;Lgtt;II)V

    .line 153
    .line 154
    .line 155
    aput-object v2, v6, v7

    .line 156
    .line 157
    aput-object v3, v6, v1

    .line 158
    .line 159
    invoke-direct {v5, p2, v6}, Lin;-><init>(Lim;[Lkp;)V

    .line 160
    .line 161
    .line 162
    iput-object v5, p0, Lgtc;->b:Lin;

    .line 163
    .line 164
    new-instance p2, Landroid/support/v7/widget/LinearLayoutManager;

    .line 165
    .line 166
    invoke-direct {p2}, Landroid/support/v7/widget/LinearLayoutManager;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, p2}, Landroid/support/v7/widget/RecyclerView;->V(Lkw;)V

    .line 170
    .line 171
    .line 172
    iget-object p0, p0, Lgtc;->b:Lin;

    .line 173
    .line 174
    invoke-virtual {p1, p0}, Landroid/support/v7/widget/RecyclerView;->U(Lkp;)V

    .line 175
    .line 176
    .line 177
    return-void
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
