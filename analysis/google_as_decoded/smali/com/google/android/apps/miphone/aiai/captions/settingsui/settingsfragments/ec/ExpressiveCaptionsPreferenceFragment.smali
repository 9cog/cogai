.class public Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;
.super Ldao;
.source "PG"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# static fields
.field private static final ah:Llph;


# instance fields
.field public ae:Landroidx/preference/SwitchPreference;

.field public af:Lcpc;

.field public ag:Lcnt;

.field private ai:Lcom/android/settingslib/widget/IllustrationPreference;

.field public c:Lcom/android/settingslib/widget/MainSwitchPreference;

.field public d:Landroidx/preference/SwitchPreference;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ah:Llph;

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
    invoke-direct {p0}, Ldao;-><init>()V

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

.method private final aG()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 2
    .line 3
    iget-boolean v0, v0, Landroidx/preference/TwoStatePreference;->a:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 8
    .line 9
    iget-boolean v0, v0, Landroidx/preference/TwoStatePreference;->a:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->c:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aH()V

    .line 20
    .line 21
    .line 22
    return-void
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

.method private final aH()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 2
    .line 3
    iget-boolean v0, v0, Landroidx/preference/TwoStatePreference;->a:Z

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 6
    .line 7
    iget-boolean v1, v1, Landroidx/preference/TwoStatePreference;->a:Z

    .line 8
    .line 9
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->c:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 10
    .line 11
    iget-boolean v2, v2, Landroidx/preference/TwoStatePreference;->a:Z

    .line 12
    .line 13
    const v3, 0x7f120008

    .line 14
    .line 15
    .line 16
    if-eqz v2, :cond_4

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x1

    .line 24
    :cond_1
    if-eqz v0, :cond_2

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    const v3, 0x7f12000a

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    if-eqz v0, :cond_3

    .line 33
    .line 34
    const v3, 0x7f12000b

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const v3, 0x7f120009

    .line 39
    .line 40
    .line 41
    :cond_4
    :goto_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ai:Lcom/android/settingslib/widget/IllustrationPreference;

    .line 42
    .line 43
    iget v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 44
    .line 45
    if-eq v3, v0, :cond_5

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    iput v0, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 49
    .line 50
    iput v3, p0, Lcom/android/settingslib/widget/IllustrationPreference;->a:I

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/preference/Preference;->e()V

    .line 53
    .line 54
    .line 55
    :cond_5
    return-void
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private final aI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 2
    .line 3
    invoke-interface {v0}, Lcpc;->H()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->c:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 15
    .line 16
    iget-boolean v2, v1, Landroidx/preference/TwoStatePreference;->a:Z

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 21
    .line 22
    iget-boolean v2, v2, Landroidx/preference/TwoStatePreference;->a:Z

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v1, v2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aD(Z)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aH()V

    .line 39
    .line 40
    .line 41
    return-void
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


# virtual methods
.method public final T()V
    .locals 1

    .line 1
    invoke-super {p0}, Ldao;->T()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcpc;->x(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 7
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

.method public final aD(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->M(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->M(Z)V

    .line 9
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final ax(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Laen;->a:Laez;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 4
    .line 5
    invoke-interface {p2}, Lcpc;->j()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Laez;->f(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f16001a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Laen;->o(I)V

    .line 16
    .line 17
    .line 18
    const p1, 0x7f1300bd

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lac;->N(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->c:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 32
    .line 33
    new-instance p2, Ldam;

    .line 34
    .line 35
    invoke-direct {p2, p0}, Ldam;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lcom/android/settingslib/widget/MainSwitchPreference;->ae(Lbjc;)V

    .line 39
    .line 40
    .line 41
    const p1, 0x7f13021c

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lac;->N(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0, p1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/android/settingslib/widget/IllustrationPreference;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ai:Lcom/android/settingslib/widget/IllustrationPreference;

    .line 55
    .line 56
    const p2, 0x7f130218

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lcom/android/settingslib/widget/IllustrationPreference;->j(I)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ai:Lcom/android/settingslib/widget/IllustrationPreference;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroidx/preference/Preference;->Z()V

    .line 65
    .line 66
    .line 67
    const p1, 0x7f1300f1

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lac;->N(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p0, p1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroidx/preference/SwitchPreference;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 81
    .line 82
    new-instance p2, Ldan;

    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    invoke-direct {p2, p0, v0}, Ldan;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;I)V

    .line 86
    .line 87
    .line 88
    iput-object p2, p1, Landroidx/preference/Preference;->m:Laec;

    .line 89
    .line 90
    const p1, 0x7f1300c3

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lac;->N(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p0, p1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Landroidx/preference/SwitchPreference;

    .line 102
    .line 103
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 104
    .line 105
    new-instance p2, Ldan;

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    invoke-direct {p2, p0, v0}, Ldan;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;I)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p1, Landroidx/preference/Preference;->m:Laec;

    .line 112
    .line 113
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 114
    .line 115
    invoke-interface {p1, p0}, Lcpc;->n(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aI()V

    .line 119
    .line 120
    .line 121
    return-void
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

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ah:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onSharedPreferenceChanged"

    .line 10
    .line 11
    const/16 v1, 0x58

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment"

    .line 14
    .line 15
    const-string v3, "ExpressiveCaptionsPreferenceFragment.java"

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
    const-string v0, "onSharedPreferenceChanged(), key: %s"

    .line 24
    .line 25
    invoke-interface {p1, v0, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->c:Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 29
    .line 30
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aI()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 43
    .line 44
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->d:Landroidx/preference/SwitchPreference;

    .line 53
    .line 54
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 55
    .line 56
    invoke-interface {p2}, Lcpc;->J()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    invoke-virtual {p1, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aG()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 68
    .line 69
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 78
    .line 79
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->af:Lcpc;

    .line 80
    .line 81
    invoke-interface {p2}, Lcpc;->I()Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-virtual {p1, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 86
    .line 87
    .line 88
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment;->aG()V

    .line 89
    .line 90
    .line 91
    :cond_2
    return-void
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
