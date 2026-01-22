.class public final synthetic Ldad;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laec;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldad;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldad;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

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
.method public final a(Landroidx/preference/Preference;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget v0, p0, Ldad;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Ldad;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ah:Landroidx/preference/SwitchPreference;

    .line 14
    .line 15
    check-cast p2, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->c:Ldaf;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    invoke-interface {v0, p2}, Ldaf;->w(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 36
    .line 37
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_1
    check-cast p2, Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    iget-object p0, p0, Ldad;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ag:Landroidx/preference/SwitchPreference;

    .line 58
    .line 59
    invoke-virtual {v0, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 60
    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->am:Lcpc;

    .line 65
    .line 66
    invoke-interface {p2}, Lcpc;->o()V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 70
    .line 71
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    return v1

    .line 81
    :cond_3
    iget-object p0, p0, Ldad;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 82
    .line 83
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ae:Landroidx/preference/SwitchPreference;

    .line 84
    .line 85
    check-cast p2, Ljava/lang/Boolean;

    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    invoke-virtual {v0, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 95
    .line 96
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    return v1

    .line 106
    :cond_4
    iget-object p0, p0, Ldad;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 107
    .line 108
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->af:Landroidx/preference/SwitchPreference;

    .line 109
    .line 110
    check-cast p2, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    invoke-virtual {v0, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 117
    .line 118
    .line 119
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 120
    .line 121
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    return v1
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
