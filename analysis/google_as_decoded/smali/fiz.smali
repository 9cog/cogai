.class public final Lfiz;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lfiz;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lfiz;->a:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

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
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lfiz;->b:I

    .line 2
    .line 3
    const-string v1, "it"

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v2, :cond_2

    .line 9
    .line 10
    check-cast p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 11
    .line 12
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lfiz;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f13018f

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroidx/preference/SwitchPreference;

    .line 35
    .line 36
    iget-object v1, p0, Lfiz;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const v3, 0x7f13018c

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p1, v1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/BlockedAppMultiSelectListPreference;

    .line 56
    .line 57
    iget-object v1, p0, Lfiz;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v3, 0x7f130192

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p1, v1}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroidx/preference/PreferenceCategory;

    .line 77
    .line 78
    iget-object p0, p0, Lfiz;->a:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->s()V

    .line 83
    .line 84
    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Landroidx/preference/Preference;->M(Z)V

    .line 88
    .line 89
    .line 90
    :cond_0
    if-eqz p1, :cond_1

    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    invoke-virtual {p1, p0}, Landroidx/preference/Preference;->M(Z)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Locn;->a:Locn;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_1
    const/4 p0, 0x0

    .line 100
    return-object p0

    .line 101
    :cond_2
    check-cast p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 102
    .line 103
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, Lfiz;->a:Ljava/lang/Object;

    .line 107
    .line 108
    invoke-interface {p0, p1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    sget-object p0, Locn;->a:Locn;

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_3
    check-cast p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 115
    .line 116
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget-object p0, p0, Lfiz;->a:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-interface {p0, p1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    sget-object p0, Locn;->a:Locn;

    .line 125
    .line 126
    return-object p0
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
.end method
