.class public final synthetic Lgli;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Labm;


# instance fields
.field public final synthetic a:Lglm;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lglm;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgli;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgli;->a:Lglm;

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


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, Lgli;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Ljnl;

    .line 6
    .line 7
    iget-object p0, p0, Lgli;->a:Lglm;

    .line 8
    .line 9
    invoke-virtual {p0}, Lglm;->e()Landroidx/preference/PreferenceScreen;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f13004e

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lglm;->N(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, Lglm;->c:Llph;

    .line 29
    .line 30
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Llpe;

    .line 35
    .line 36
    const-string p1, "onCreate"

    .line 37
    .line 38
    const/16 v0, 0x37

    .line 39
    .line 40
    const-string v1, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment"

    .line 41
    .line 42
    const-string v2, "SettingsFragment.java"

    .line 43
    .line 44
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Llpe;

    .line 49
    .line 50
    const-string p1, "No auto_update_key preference found in #onCreate(). Settings page may not function correctly."

    .line 51
    .line 52
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference;->C:Llph;

    .line 57
    .line 58
    invoke-virtual {p0}, Llns;->b()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const-string v1, "setValueAndSummary"

    .line 65
    .line 66
    const/16 v2, 0x29

    .line 67
    .line 68
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference"

    .line 69
    .line 70
    const-string v4, "AutoUpdateDialogPreference.java"

    .line 71
    .line 72
    invoke-interface {p0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Llpe;

    .line 77
    .line 78
    iget v1, p1, Ljnl;->e:I

    .line 79
    .line 80
    const-string v2, "#setValueAndSummary: %d"

    .line 81
    .line 82
    invoke-interface {p0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    iget p0, p1, Ljnl;->e:I

    .line 86
    .line 87
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {v0, p0}, Landroidx/preference/ListPreference;->o(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Landroidx/preference/ListPreference;->l()Ljava/lang/CharSequence;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {v0, p0}, Landroidx/preference/Preference;->n(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x1

    .line 102
    invoke-virtual {v0, p0}, Landroidx/preference/Preference;->F(Z)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_1
    check-cast p1, Licq;

    .line 107
    .line 108
    iget-object p0, p0, Lgli;->a:Lglm;

    .line 109
    .line 110
    invoke-virtual {p0}, Lglm;->e()Landroidx/preference/PreferenceScreen;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const v1, 0x7f13017c

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1}, Lglm;->N(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroidx/preference/PreferenceCategory;

    .line 126
    .line 127
    iget-object p1, p1, Licq;->b:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-virtual {p0}, Lac;->u()Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p1, Llgq;

    .line 134
    .line 135
    const-string v1, "settings-downloaded-"

    .line 136
    .line 137
    invoke-static {p1, p0, v1}, Lgkx;->aD(Llgq;Landroid/content/Context;Ljava/lang/String;)Llgq;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-static {v0, p0}, Lgma;->b(Landroidx/preference/PreferenceCategory;Llgq;)V

    .line 142
    .line 143
    .line 144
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
