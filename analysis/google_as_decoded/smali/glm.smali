.class public final Lglm;
.super Lglg;
.source "PG"


# instance fields
.field public ae:Loan;

.field public final c:Llph;

.field public d:Lmar;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lglg;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lfmb;->a:Llph;

    .line 5
    .line 6
    iput-object v0, p0, Lglm;->c:Llph;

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
.end method


# virtual methods
.method public final H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lac;->C()Lah;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lglj;

    .line 10
    .line 11
    invoke-direct {v1}, Lglj;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 15
    .line 16
    .line 17
    invoke-super {p0, p1, p2, p3}, Lglg;->H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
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

.method public final aF()Lglx;
    .locals 4

    .line 1
    new-instance v0, Lacj;

    .line 2
    .line 3
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lglu;

    .line 8
    .line 9
    iget-object v3, p0, Lglm;->ae:Loan;

    .line 10
    .line 11
    iget-object p0, p0, Lglm;->d:Lmar;

    .line 12
    .line 13
    invoke-direct {v2, v3, p0}, Lglu;-><init>(Loan;Lmar;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Lacj;-><init>(Lack;Lacg;)V

    .line 17
    .line 18
    .line 19
    const-class p0, Lglx;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lglx;

    .line 26
    .line 27
    return-object p0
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

.method public final ax(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lglm;->c:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onCreatePreferences"

    .line 10
    .line 11
    const/16 v1, 0x5d

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment"

    .line 14
    .line 15
    const-string v3, "SettingsFragment.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string v0, "onCreatePreferences SettingsFragment"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const p1, 0x7f16000d

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, Laen;->aA(ILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Laen;->e()Landroidx/preference/PreferenceScreen;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 p2, 0x2

    .line 39
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->ad(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Laen;->e()Landroidx/preference/PreferenceScreen;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const p2, 0x7f130022

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p2}, Lac;->N(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    if-eqz p2, :cond_0

    .line 58
    .line 59
    new-instance v0, Lglk;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lglk;-><init>(Lglm;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p2, Landroidx/preference/Preference;->n:Laed;

    .line 65
    .line 66
    :cond_0
    const p2, 0x7f13017c

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p2}, Lac;->N(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    check-cast p2, Landroidx/preference/PreferenceCategory;

    .line 78
    .line 79
    invoke-static {p2}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    check-cast p2, Landroidx/preference/PreferenceGroup;

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    iput-boolean v0, p2, Landroidx/preference/PreferenceGroup;->c:Z

    .line 91
    .line 92
    const p2, 0x7f13004e

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p2}, Lac;->N(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    check-cast p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference;

    .line 107
    .line 108
    sget-object p2, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference;->D:Llgq;

    .line 109
    .line 110
    new-array v0, v0, [Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p2, v0}, Llgh;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, [Ljava/lang/CharSequence;

    .line 117
    .line 118
    iput-object p2, p1, Landroidx/preference/ListPreference;->g:[Ljava/lang/CharSequence;

    .line 119
    .line 120
    new-instance p2, Lgll;

    .line 121
    .line 122
    invoke-direct {p2, p0}, Lgll;-><init>(Lglm;)V

    .line 123
    .line 124
    .line 125
    iput-object p2, p1, Landroidx/preference/Preference;->m:Laec;

    .line 126
    .line 127
    return-void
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

.method public final ay(Landroidx/preference/Preference;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lglm;->c:Llph;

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
    const/16 v1, 0x83

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment"

    .line 12
    .line 13
    const-string v3, "onDisplayPreferenceDialog"

    .line 14
    .line 15
    const-string v4, "SettingsFragment.java"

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
    const-string v1, "#onDisplayPreferenceDialog: %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object p0, p0, Lglm;->c:Llph;

    .line 41
    .line 42
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Llpe;

    .line 47
    .line 48
    const/16 v0, 0x86

    .line 49
    .line 50
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 57
    .line 58
    const-string v0, "Did not find preference fragment with tag %s"

    .line 59
    .line 60
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    instance-of v0, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference;

    .line 65
    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    iget-object v0, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 69
    .line 70
    new-instance v1, Lgky;

    .line 71
    .line 72
    invoke-direct {v1}, Lgky;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v2, Landroid/os/Bundle;

    .line 76
    .line 77
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v3, "key"

    .line 81
    .line 82
    invoke-virtual {v2, v3, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Lgky;->aa(Landroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p0}, Lac;->ap(Lac;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v1, p0, p1}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_1
    instance-of v0, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 102
    .line 103
    if-eqz v0, :cond_2

    .line 104
    .line 105
    iget-object v0, p0, Lglm;->c:Llph;

    .line 106
    .line 107
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Llpe;

    .line 112
    .line 113
    const/16 v1, 0x8f

    .line 114
    .line 115
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Llpe;

    .line 120
    .line 121
    const-string v1, "onDisplayPreferenceDialog DownloadedLanguageDialogPreference"

    .line 122
    .line 123
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v0}, Lgkz;->aB(Ljava/lang/String;)Lgkz;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0, p0}, Lac;->ap(Lac;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v0, p0, p1}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    return-void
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

.method public final g(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lglg;->g(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lglm;->aF()Lglx;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p1, Lglx;->c:Lj$/util/Optional;

    .line 9
    .line 10
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Lglt;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Lglt;-><init>(Lglx;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p1, Lglx;->c:Lj$/util/Optional;

    .line 26
    .line 27
    :cond_0
    iget-object p1, p1, Lglx;->c:Lj$/util/Optional;

    .line 28
    .line 29
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Lgli;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct {v0, p0, v1}, Lgli;-><init>(Lglm;I)V

    .line 37
    .line 38
    .line 39
    check-cast p1, Labk;

    .line 40
    .line 41
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lglm;->aF()Lglx;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lglx;->a()Labk;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v0, Lgli;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {v0, p0, v1}, Lgli;-><init>(Lglm;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 59
    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
