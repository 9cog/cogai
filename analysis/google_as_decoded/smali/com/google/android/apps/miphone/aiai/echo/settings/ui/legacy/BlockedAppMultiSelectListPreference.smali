.class public final Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;
.super Landroidx/preference/DialogPreference;
.source "PG"


# instance fields
.field private final C:Landroid/content/pm/LauncherApps;

.field public f:Ljava/util/Set;

.field public final g:Ljava/util/List;

.field private final h:Landroid/os/UserManager;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "context"

    .line 6
    .line 7
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "attributeSet"

    .line 11
    .line 12
    move-object/from16 v3, p2

    .line 13
    .line 14
    invoke-static {v3, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct/range {p0 .. p2}, Landroidx/preference/DialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 18
    .line 19
    .line 20
    const-string v2, "user"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "null cannot be cast to non-null type android.os.UserManager"

    .line 27
    .line 28
    invoke-static {v2, v3}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast v2, Landroid/os/UserManager;

    .line 32
    .line 33
    iput-object v2, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->h:Landroid/os/UserManager;

    .line 34
    .line 35
    const-string v3, "launcherapps"

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "null cannot be cast to non-null type android.content.pm.LauncherApps"

    .line 42
    .line 43
    invoke-static {v3, v4}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast v3, Landroid/content/pm/LauncherApps;

    .line 47
    .line 48
    iput-object v3, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->C:Landroid/content/pm/LauncherApps;

    .line 49
    .line 50
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const v4, 0x7f130187

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v0, v3}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    sget-object v3, Lode;->a:Lode;

    .line 65
    .line 66
    iput-object v3, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 67
    .line 68
    invoke-virtual {v2}, Landroid/os/UserManager;->getUserProfiles()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "getUserProfiles(...)"

    .line 73
    .line 74
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v3, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, Landroid/os/UserHandle;

    .line 97
    .line 98
    iget-object v5, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->C:Landroid/content/pm/LauncherApps;

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    invoke-virtual {v5, v6, v4}, Landroid/content/pm/LauncherApps;->getActivityList(Ljava/lang/String;Landroid/os/UserHandle;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    const-string v6, "getActivityList(...)"

    .line 106
    .line 107
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    new-instance v6, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-static {v5}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-eqz v7, :cond_1

    .line 128
    .line 129
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v7, Landroid/content/pm/LauncherActivityInfo;

    .line 134
    .line 135
    invoke-virtual {v7}, Landroid/content/pm/LauncherActivityInfo;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    new-instance v15, Lfip;

    .line 140
    .line 141
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-virtual {v9, v8}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    const-string v9, "getApplicationLabel(...)"

    .line 150
    .line 151
    invoke-static {v10, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    iget-object v11, v8, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 155
    .line 156
    const-string v9, "packageName"

    .line 157
    .line 158
    invoke-static {v11, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object v8, v8, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;

    .line 162
    .line 163
    if-nez v8, :cond_0

    .line 164
    .line 165
    const-string v8, ""

    .line 166
    .line 167
    :cond_0
    move-object v12, v8

    .line 168
    invoke-virtual {v4}, Landroid/os/UserHandle;->getIdentifier()I

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    const/4 v8, 0x0

    .line 173
    invoke-virtual {v7, v8}, Landroid/content/pm/LauncherActivityInfo;->getBadgedIcon(I)Landroid/graphics/drawable/Drawable;

    .line 174
    .line 175
    .line 176
    move-result-object v14

    .line 177
    const/4 v7, 0x0

    .line 178
    move-object v9, v15

    .line 179
    move-object v8, v15

    .line 180
    move v15, v7

    .line 181
    invoke-direct/range {v9 .. v15}, Lfip;-><init>(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/drawable/Drawable;Z)V

    .line 182
    .line 183
    .line 184
    iget-object v7, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 185
    .line 186
    invoke-interface {v7, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    iput-boolean v7, v8, Lfip;->f:Z

    .line 191
    .line 192
    invoke-interface {v6, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_1
    invoke-static {v3, v6}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 197
    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_2
    invoke-static {v3}, Lobr;->ak(Ljava/lang/Iterable;)Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-static {v1}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->g:Ljava/util/List;

    .line 209
    .line 210
    return-void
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
.method public final c()I
    .locals 0

    .line 1
    const p0, 0x7f0d002d

    .line 2
    .line 3
    .line 4
    return p0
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

.method protected final h(Landroid/os/Parcelable;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroidx/preference/DialogPreference;->h(Landroid/os/Parcelable;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p0}, Landroidx/preference/Preference;->ab()Lwr;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, v0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 13
    .line 14
    sget-object v3, Lode;->a:Lode;

    .line 15
    .line 16
    invoke-virtual {v1, v2, v3}, Lwr;->e(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    :cond_0
    sget-object v1, Lode;->a:Lode;

    .line 23
    .line 24
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_5

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-string v4, "/#"

    .line 49
    .line 50
    filled-new-array {v4}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v3, v4}, Logy;->O(Ljava/lang/CharSequence;[Ljava/lang/String;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const/4 v5, 0x3

    .line 63
    const/4 v6, 0x0

    .line 64
    if-eq v4, v5, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/4 v4, 0x2

    .line 68
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v4}, Logy;->l(Ljava/lang/String;)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-eqz v4, :cond_4

    .line 79
    .line 80
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    new-instance v4, Lewi;

    .line 85
    .line 86
    sget-object v8, Levx;->b:Levx;

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    move-object v9, v5

    .line 94
    check-cast v9, Ljava/lang/String;

    .line 95
    .line 96
    const/4 v5, 0x1

    .line 97
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    move-object v10, v3

    .line 102
    check-cast v10, Ljava/lang/String;

    .line 103
    .line 104
    const/4 v13, 0x0

    .line 105
    const/16 v14, 0x30

    .line 106
    .line 107
    const/4 v12, 0x0

    .line 108
    move-object v7, v4

    .line 109
    invoke-direct/range {v7 .. v14}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;FI)V

    .line 110
    .line 111
    .line 112
    iget-object v3, v4, Lewi;->b:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v5, v4, Lewi;->c:Ljava/lang/String;

    .line 115
    .line 116
    iget v4, v4, Lewi;->d:I

    .line 117
    .line 118
    new-instance v6, Lfip;

    .line 119
    .line 120
    const/16 v20, 0x0

    .line 121
    .line 122
    const/16 v21, 0x1

    .line 123
    .line 124
    const-string v16, ""

    .line 125
    .line 126
    move-object v15, v6

    .line 127
    move-object/from16 v17, v3

    .line 128
    .line 129
    move-object/from16 v18, v5

    .line 130
    .line 131
    move/from16 v19, v4

    .line 132
    .line 133
    invoke-direct/range {v15 .. v21}, Lfip;-><init>(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/drawable/Drawable;Z)V

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_1
    if-eqz v6, :cond_2

    .line 137
    .line 138
    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_5
    invoke-static {v2}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iput-object v1, v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 147
    .line 148
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->j()V

    .line 149
    .line 150
    .line 151
    return-void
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

.method public final j()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/high16 v3, 0x7f110000

    .line 28
    .line 29
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->n(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->g:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lfip;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->f:Ljava/util/Set;

    .line 55
    .line 56
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iput-boolean v2, v1, Lfip;->f:Z

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;->g:Ljava/util/List;

    .line 64
    .line 65
    const/4 v0, 0x3

    .line 66
    new-array v0, v0, [Loft;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    sget-object v2, Lfiu;->b:Lfiu;

    .line 70
    .line 71
    aput-object v2, v0, v1

    .line 72
    .line 73
    const/4 v1, 0x1

    .line 74
    sget-object v2, Lfiu;->a:Lfiu;

    .line 75
    .line 76
    aput-object v2, v0, v1

    .line 77
    .line 78
    const/4 v1, 0x2

    .line 79
    sget-object v2, Lfiu;->c:Lfiu;

    .line 80
    .line 81
    aput-object v2, v0, v1

    .line 82
    .line 83
    new-instance v1, Lodz;

    .line 84
    .line 85
    invoke-direct {v1, v0}, Lodz;-><init>([Loft;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p0, v1}, Lobr;->W(Ljava/util/List;Ljava/util/Comparator;)V

    .line 89
    .line 90
    .line 91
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
.end method
