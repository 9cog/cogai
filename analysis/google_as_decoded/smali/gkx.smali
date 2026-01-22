.class public final Lgkx;
.super Lgla;
.source "PG"


# static fields
.field private static final ae:Llph;

.field public static final synthetic d:I


# instance fields
.field private ag:Lj$/util/Optional;

.field private ah:Lj$/util/Optional;

.field public c:Licq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgkx;->ae:Llph;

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
    .locals 0

    .line 1
    invoke-direct {p0}, Lgla;-><init>()V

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

.method static aD(Llgq;Landroid/content/Context;Ljava/lang/String;)Llgq;
    .locals 1

    .line 1
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lgku;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, Lgku;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget p1, Llgq;->d:I

    .line 15
    .line 16
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Llgq;

    .line 23
    .line 24
    return-object p0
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
    new-instance v1, Lgkt;

    .line 10
    .line 11
    invoke-direct {v1}, Lgkt;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 15
    .line 16
    .line 17
    invoke-super {p0, p1, p2, p3}, Lgla;->H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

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

.method public final ax(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object p1, Lgkx;->ae:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->b()Lloq;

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
    const/16 v1, 0x72

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment"

    .line 14
    .line 15
    const-string v3, "AddLanguagesFragment.java"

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
    const-string v0, "#onCreatePreferences AddLanguagesFragment"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/high16 p1, 0x7f160000

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2}, Laen;->aA(ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Laen;->e()Landroidx/preference/PreferenceScreen;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const p2, 0x7f130423

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Lac;->N(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroidx/preference/PreferenceCategory;

    .line 49
    .line 50
    invoke-static {p2}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, Lgkx;->ah:Lj$/util/Optional;

    .line 55
    .line 56
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Landroidx/preference/PreferenceGroup;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput-boolean v0, p2, Landroidx/preference/PreferenceGroup;->c:Z

    .line 64
    .line 65
    const p2, 0x7f130052

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p2}, Lac;->N(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroidx/preference/PreferenceCategory;

    .line 77
    .line 78
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lgkx;->ag:Lj$/util/Optional;

    .line 83
    .line 84
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Landroidx/preference/PreferenceGroup;

    .line 89
    .line 90
    iput-boolean v0, p0, Landroidx/preference/PreferenceGroup;->c:Z

    .line 91
    .line 92
    return-void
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

.method public final ay(Landroidx/preference/Preference;)V
    .locals 6

    .line 1
    sget-object v0, Lgkx;->ae:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x87

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment"

    .line 12
    .line 13
    const-string v4, "onDisplayPreferenceDialog"

    .line 14
    .line 15
    const-string v5, "AddLanguagesFragment.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "#onDisplayPreferenceDialog"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Llpe;

    .line 45
    .line 46
    const/16 v0, 0x8a

    .line 47
    .line 48
    invoke-interface {p0, v3, v4, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, "onDisplayPreferenceDialog did not find fragment with tag %s"

    .line 57
    .line 58
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    instance-of v1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Llpe;

    .line 71
    .line 72
    const/16 v1, 0x90

    .line 73
    .line 74
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Llpe;

    .line 79
    .line 80
    const-string v1, "onDisplayPreferenceDialog DownloadedLanguageDialogPreference"

    .line 81
    .line 82
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v0}, Lgkz;->aB(Ljava/lang/String;)Lgkz;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0, p0}, Lac;->ap(Lac;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v0, p0, p1}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_1
    instance-of v1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogPreference;

    .line 105
    .line 106
    if-eqz v1, :cond_2

    .line 107
    .line 108
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Llpe;

    .line 113
    .line 114
    const/16 v1, 0x95

    .line 115
    .line 116
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Llpe;

    .line 121
    .line 122
    const-string v1, "onDisplayPreferenceDialog NondownloadedLanguageDialogPreference"

    .line 123
    .line 124
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 128
    .line 129
    new-instance v1, Lglh;

    .line 130
    .line 131
    invoke-direct {v1}, Lglh;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance v2, Landroid/os/Bundle;

    .line 135
    .line 136
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v3, "key"

    .line 140
    .line 141
    invoke-virtual {v2, v3, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v2}, Lglh;->aa(Landroid/os/Bundle;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, p0}, Lac;->ap(Lac;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v1, p0, p1}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_2
    return-void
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
    .locals 5

    .line 1
    sget-object v0, Lgkx;->ae:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onCreate"

    .line 10
    .line 11
    const/16 v2, 0x28

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment"

    .line 14
    .line 15
    const-string v4, "AddLanguagesFragment.java"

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
    const-string v1, "#onCreate AddLanguagesFragment"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-super {p0, p1}, Lgla;->g(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lgkx;->c:Licq;

    .line 32
    .line 33
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1, v0}, Licq;->m(Lni;)Lglx;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lglx;->a()Labk;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Lgkw;

    .line 46
    .line 47
    invoke-direct {v0, p0}, Lgkw;-><init>(Lgkx;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 51
    .line 52
    .line 53
    return-void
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
