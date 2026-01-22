.class final Lczx;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

.field final synthetic b:Lczy;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;Lczy;I)V
    .locals 0

    .line 1
    iput p3, p0, Lczx;->c:I

    iput-object p1, p0, Lczx;->a:Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    iput-object p2, p0, Lczx;->b:Lczy;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lczy;Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;I)V
    .locals 0

    .line 2
    iput p3, p0, Lczx;->c:I

    iput-object p1, p0, Lczx;->b:Lczy;

    iput-object p2, p0, Lczx;->a:Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lczx;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-static {p1}, Logo;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lczx;->a:Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 15
    .line 16
    iget-object p0, p0, Lczx;->b:Lczy;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Lczy;->c(ZLcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Locn;->a:Locn;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    check-cast p1, Ljava/lang/Boolean;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v1, 0x1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lczx;->a:Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 38
    .line 39
    invoke-virtual {p1}, Lac;->u()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Ldor;->v(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move p1, v0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move p1, v1

    .line 53
    :goto_1
    iget-object v2, p0, Lczx;->b:Lczy;

    .line 54
    .line 55
    xor-int/lit8 v3, p1, 0x1

    .line 56
    .line 57
    iget-object v4, v2, Lczy;->j:Landroidx/preference/SwitchPreference;

    .line 58
    .line 59
    if-eqz v4, :cond_7

    .line 60
    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    iget-object p1, v2, Lczy;->d:Lcic;

    .line 64
    .line 65
    invoke-interface {p1}, Lcic;->e()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    iget-object p1, v2, Lczy;->d:Lcic;

    .line 72
    .line 73
    invoke-interface {p1}, Lcic;->c()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    move v0, v1

    .line 80
    :cond_4
    invoke-virtual {v4, v0}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 81
    .line 82
    .line 83
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v4, p1}, Landroidx/preference/Preference;->P(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v3}, Landroidx/preference/Preference;->F(Z)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lczx;->b:Lczy;

    .line 94
    .line 95
    iget-object p0, p0, Lczy;->p:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Landroidx/preference/Preference;

    .line 112
    .line 113
    invoke-virtual {p1, v3}, Landroidx/preference/Preference;->F(Z)V

    .line 114
    .line 115
    .line 116
    instance-of v0, p1, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 117
    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    check-cast p1, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 121
    .line 122
    invoke-virtual {p1, v3}, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;->ac(Z)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    :goto_3
    sget-object p0, Locn;->a:Locn;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 130
    .line 131
    const-string p1, "Required value was null."

    .line 132
    .line 133
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0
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
