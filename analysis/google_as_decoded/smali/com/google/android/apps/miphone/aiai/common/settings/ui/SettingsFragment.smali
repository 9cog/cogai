.class public final Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;
.super Laen;
.source "PG"

# interfaces
.implements Labb;


# static fields
.field public static final synthetic ah:I

.field private static final ai:Llph;

.field static final synthetic c:[Lohs;


# instance fields
.field public ae:Loft;

.field public af:Loft;

.field public ag:Loft;

.field private aj:Ljava/lang/String;

.field private ak:Z

.field private final al:Lokh;

.field private final am:Lefs;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lohs;

    .line 3
    .line 4
    new-instance v1, Logs;

    .line 5
    .line 6
    const-string v2, "settingsService"

    .line 7
    .line 8
    const-string v3, "getSettingsService()Lkotlinx/coroutines/Deferred;"

    .line 9
    .line 10
    const-class v4, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 11
    .line 12
    invoke-direct {v1, v4, v2, v3}, Logs;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget v2, Logx;->a:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->c:[Lohs;

    .line 21
    .line 22
    sget-object v0, Lfly;->a:Llph;

    .line 23
    .line 24
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ai:Llph;

    .line 25
    .line 26
    return-void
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

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Laen;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lefh;->a:Loms;

    .line 5
    .line 6
    sget-object v0, Lefh;->a:Loms;

    .line 7
    .line 8
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->al:Lokh;

    .line 13
    .line 14
    sget-object v0, Lend;->a:Lend;

    .line 15
    .line 16
    iget-object v1, p0, Lac;->ac:Laaz;

    .line 17
    .line 18
    const-string v2, "<get-lifecycle>(...)"

    .line 19
    .line 20
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "lifecycle"

    .line 24
    .line 25
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lefs;

    .line 29
    .line 30
    new-instance v3, Lefn;

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    invoke-direct {v3, p0, v4}, Lefn;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    new-instance v5, Lefo;

    .line 37
    .line 38
    const-class v6, Lcom/google/android/apps/miphone/aiai/common/settings/service/SettingsService;

    .line 39
    .line 40
    invoke-direct {v5, v6, v4}, Lefo;-><init>(Ljava/lang/Class;I)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v2, v3, v1, v0, v5}, Lefs;-><init>(Lofi;Laaz;Loft;Loft;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->am:Lefs;

    .line 47
    .line 48
    return-void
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

.method public static synthetic aG(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;ILoft;I)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aF(ILoft;)V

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


# virtual methods
.method public final T()V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ai:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "SettingsFragment::onDestroy"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->al:Lokh;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "onDestroy()"

    .line 18
    .line 19
    invoke-static {v2, v1}, Lokl;->g(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Logy;->V(Lokh;Ljava/util/concurrent/CancellationException;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0}, Laen;->T()V

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final V()V
    .locals 1

    .line 1
    invoke-super {p0}, Laen;->V()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aD()Lokn;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lokn;->bS()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Laen;->e()Landroidx/preference/PreferenceScreen;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/preference/PreferenceGroup;->ac()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aE()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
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

.method public final aD()Lokn;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->c:[Lohs;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->am:Lefs;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lefs;->g(Lohs;)Lokn;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final aE()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aD()Lokn;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lokn;->bS()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Lwl;->q(ZLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->d:I

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Laen;->aA(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->af:Loft;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0, p0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aj:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroidx/preference/PreferenceScreen;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Laen;->az(Landroidx/preference/PreferenceScreen;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ag:Loft;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {v0, p0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    :cond_2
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
.end method

.method public final aF(ILoft;)V
    .locals 2

    .line 1
    new-instance v0, Lenc;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Lenc;-><init>(II)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ae:Loft;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->af:Loft;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ag:Loft;

    .line 13
    .line 14
    return-void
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

.method protected final aw()V
    .locals 6

    .line 1
    iget-object v0, p0, Lac;->l:Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    const-string v1, ":settings:fragment_args_key"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_5

    .line 14
    :cond_0
    iget-boolean v1, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ak:Z

    .line 15
    .line 16
    if-nez v1, :cond_8

    .line 17
    .line 18
    iget-object v1, p0, Lac;->l:Landroid/os/Bundle;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const-string v3, ":settings:should_toggle_switch_preference"

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v1, v2

    .line 31
    :goto_0
    iget-object v3, p0, Laen;->b:Landroid/support/v7/widget/RecyclerView;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    iget-object v3, v3, Landroid/support/v7/widget/RecyclerView;->m:Lkp;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object v3, v4

    .line 40
    :goto_1
    instance-of v5, v3, Laeu;

    .line 41
    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    move-object v4, v3

    .line 45
    check-cast v4, Laeu;

    .line 46
    .line 47
    :cond_3
    if-nez v4, :cond_4

    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_4
    iget-object v3, v4, Laeu;->d:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    :goto_2
    if-ge v2, v3, :cond_6

    .line 57
    .line 58
    iget-object v5, v4, Laeu;->d:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Landroidx/preference/Preference;

    .line 65
    .line 66
    iget-object v5, v5, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v0, v5}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_5

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_6
    const/4 v2, -0x1

    .line 79
    :goto_3
    if-ltz v2, :cond_7

    .line 80
    .line 81
    sget-wide v3, Lemy;->a:J

    .line 82
    .line 83
    iget-object v3, p0, Laen;->b:Landroid/support/v7/widget/RecyclerView;

    .line 84
    .line 85
    new-instance v4, Lena;

    .line 86
    .line 87
    invoke-direct {v4, v1, p0, v0}, Lena;-><init>(ZLcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    if-eqz v3, :cond_7

    .line 91
    .line 92
    new-instance v0, Lemw;

    .line 93
    .line 94
    invoke-direct {v0, v3, v2, v4}, Lemw;-><init>(Landroid/support/v7/widget/RecyclerView;ILofi;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v0}, Lwe;->b(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 98
    .line 99
    .line 100
    :cond_7
    :goto_4
    const/4 v0, 0x1

    .line 101
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ak:Z

    .line 102
    .line 103
    :cond_8
    :goto_5
    return-void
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
.end method

.method public final ax(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aj:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string p2, "preferencesXmlRes"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->d:I

    .line 12
    .line 13
    :cond_0
    return-void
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

.method public final ay(Landroidx/preference/Preference;)V
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lac;->aj()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;

    .line 12
    .line 13
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 14
    .line 15
    const-string v0, "getKey(...)"

    .line 16
    .line 17
    invoke-static {p1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "key"

    .line 21
    .line 22
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lfiy;

    .line 26
    .line 27
    invoke-direct {v1}, Lfiy;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v2, Landroid/os/Bundle;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-direct {v2, v3}, Landroid/os/Bundle;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v0, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lac;->aa(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0}, Lac;->ap(Lac;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lac;->F()Lbd;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p1, "android.support.v7.preference.PreferenceFragment.DIALOG"

    .line 50
    .line 51
    invoke-virtual {v1, p0, p1}, Lw;->p(Lbd;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-super {p0, p1}, Laen;->ay(Landroidx/preference/Preference;)V

    .line 56
    .line 57
    .line 58
    return-void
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

.method public final f(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Laen;->f(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ai:Llph;

    .line 5
    .line 6
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Llpe;

    .line 11
    .line 12
    const-string v0, "SettingsFragment::onAttach"

    .line 13
    .line 14
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lac;->C()Lah;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p1, Lch;->f:Laaz;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Laaz;->a(Labb;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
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
.end method

.method public final j(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Laen;->j(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "preferencesXmlRes"

    .line 5
    .line 6
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->d:I

    .line 7
    .line 8
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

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

.method public final onCreated()V
    .locals 5
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        a = .enum Laax;->ON_CREATE:Laax;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lac;->C()Lah;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lch;->f:Laaz;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Laaz;->d(Labb;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ai:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Llpe;

    .line 21
    .line 22
    const-string v1, "SettingsFragment::onCreated"

    .line 23
    .line 24
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ae:Loft;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    sget-object v1, Lenk;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aD()Lokn;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lenk;

    .line 38
    .line 39
    invoke-direct {v2, v1, v0}, Lenk;-><init>(Lokn;Loft;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->al:Lokh;

    .line 43
    .line 44
    new-instance v1, Lenb;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v1, p0, v2, v4, v3}, Lenb;-><init>(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;Lenk;Loei;I)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x3

    .line 52
    invoke-static {v0, v4, v4, v1, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v0, "No key-to-repository mapping found, you may need to call rehydrate."

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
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
.end method
