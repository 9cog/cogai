.class public final synthetic Lczs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laec;


# instance fields
.field public final synthetic a:Lczy;

.field public final synthetic b:Landroidx/preference/Preference;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/preference/Preference;Lczy;I)V
    .locals 0

    .line 1
    iput p3, p0, Lczs;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lczs;->b:Landroidx/preference/Preference;

    .line 7
    .line 8
    iput-object p2, p0, Lczs;->a:Lczy;

    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final a(Landroidx/preference/Preference;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    iget v0, p0, Lczs;->c:I

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlin.Boolean"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    if-eq v0, v2, :cond_2

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    if-eq v0, v3, :cond_0

    .line 12
    .line 13
    const-string v0, "null cannot be cast to non-null type kotlin.String"

    .line 14
    .line 15
    invoke-static {p2, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p2, Ljava/lang/String;

    .line 19
    .line 20
    iget-object v0, p0, Lczs;->b:Landroidx/preference/Preference;

    .line 21
    .line 22
    check-cast v0, Landroidx/preference/ListPreference;

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Landroidx/preference/ListPreference;->o(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p0, p0, Lczs;->a:Lczy;

    .line 34
    .line 35
    iget-object p0, p0, Lczy;->c:Lcnt;

    .line 36
    .line 37
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    return v2

    .line 41
    :cond_0
    invoke-static {p2, v1}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast p2, Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iget-object v0, p0, Lczs;->b:Landroidx/preference/Preference;

    .line 51
    .line 52
    move-object v1, v0

    .line 53
    check-cast v1, Landroidx/preference/TwoStatePreference;

    .line 54
    .line 55
    invoke-virtual {v1, p1}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lczs;->a:Lczy;

    .line 59
    .line 60
    iget-object p1, p0, Lczy;->l:Ldaf;

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-interface {p1, p2}, Ldaf;->w(Z)V

    .line 69
    .line 70
    .line 71
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 p1, 0x0

    .line 77
    :goto_0
    iget-object p0, p0, Lczy;->c:Lcnt;

    .line 78
    .line 79
    iget-object p2, v0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v0}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-interface {p0, p2, v0}, Lcnt;->w(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p1, p0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0

    .line 97
    :cond_2
    invoke-static {p2, v1}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    check-cast p2, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    iget-object v0, p0, Lczs;->b:Landroidx/preference/Preference;

    .line 107
    .line 108
    check-cast v0, Landroidx/preference/TwoStatePreference;

    .line 109
    .line 110
    invoke-virtual {v0, p2}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 111
    .line 112
    .line 113
    iget-object p2, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    iget-object p0, p0, Lczs;->a:Lczy;

    .line 120
    .line 121
    iget-object p0, p0, Lczy;->c:Lcnt;

    .line 122
    .line 123
    invoke-interface {p0, p2, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 124
    .line 125
    .line 126
    return v2

    .line 127
    :cond_3
    invoke-static {p2, v1}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    check-cast p2, Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iget-object p2, p0, Lczs;->b:Landroidx/preference/Preference;

    .line 137
    .line 138
    move-object v0, p2

    .line 139
    check-cast v0, Landroidx/preference/TwoStatePreference;

    .line 140
    .line 141
    invoke-virtual {v0, p1}, Landroidx/preference/TwoStatePreference;->j(Z)V

    .line 142
    .line 143
    .line 144
    iget-object p0, p0, Lczs;->a:Lczy;

    .line 145
    .line 146
    iget-object p0, p0, Lczy;->c:Lcnt;

    .line 147
    .line 148
    iget-object p1, p2, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {p2}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    invoke-interface {p0, p1, p2}, Lcnt;->w(Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    return v2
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
