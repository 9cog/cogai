.class public final Lhdt;
.super Lekv;
.source "PG"


# static fields
.field private static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfly;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhdt;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lekv;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V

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
.method protected final synthetic a(Landroid/content/SharedPreferences;Landroid/content/res/Resources;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Lhds;->a()Lhdr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f05003d

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const v2, 0x7f130386

    .line 10
    .line 11
    .line 12
    invoke-static {p1, p2, v2, v0, v1}, Ldoz;->n(Landroid/content/SharedPreferences;Landroid/content/res/Resources;IIZ)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0, v0}, Lhdr;->f(Z)V

    .line 17
    .line 18
    .line 19
    const v0, 0x7f130385

    .line 20
    .line 21
    .line 22
    const v1, 0x7f050041

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-static {p1, p2, v0, v1, v2}, Ldoz;->n(Landroid/content/SharedPreferences;Landroid/content/res/Resources;IIZ)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0, v0}, Lhdr;->e(Z)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f130362

    .line 34
    .line 35
    .line 36
    const v1, 0x7f05003f

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p2, v0, v1, v2}, Ldoz;->n(Landroid/content/SharedPreferences;Landroid/content/res/Resources;IIZ)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {p0, v0}, Lhdr;->d(Z)V

    .line 44
    .line 45
    .line 46
    const v0, 0x7f13037f

    .line 47
    .line 48
    .line 49
    const v1, 0x7f050040

    .line 50
    .line 51
    .line 52
    invoke-static {p1, p2, v0, v1, v2}, Ldoz;->n(Landroid/content/SharedPreferences;Landroid/content/res/Resources;IIZ)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p0, v0}, Lhdr;->c(Z)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f130353

    .line 60
    .line 61
    .line 62
    const v1, 0x7f05003e

    .line 63
    .line 64
    .line 65
    invoke-static {p1, p2, v0, v1, v2}, Ldoz;->n(Landroid/content/SharedPreferences;Landroid/content/res/Resources;IIZ)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-virtual {p0, p1}, Lhdr;->b(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lhdr;->a()Lhds;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget-object p1, Lhdt;->a:Llph;

    .line 77
    .line 78
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const/16 v0, 0x3e

    .line 83
    .line 84
    const-string v1, "com/google/android/apps/miphone/aiai/visualcortex/settings/VisualCortexSettingsReader"

    .line 85
    .line 86
    const-string v2, "fromSharedPreferences"

    .line 87
    .line 88
    const-string v3, "VisualCortexSettingsReader.java"

    .line 89
    .line 90
    invoke-interface {p2, v1, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Llpe;

    .line 95
    .line 96
    iget-boolean v0, p0, Lhds;->a:Z

    .line 97
    .line 98
    const-string v4, "Prefs: visual cortex: %s"

    .line 99
    .line 100
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p2, v4, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/16 p2, 0x3f

    .line 112
    .line 113
    invoke-interface {p1, v1, v2, p2, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Llpe;

    .line 118
    .line 119
    iget-boolean p2, p0, Lhds;->b:Z

    .line 120
    .line 121
    iget-boolean v0, p0, Lhds;->c:Z

    .line 122
    .line 123
    const-string v1, "Prefs: track view hierarchy: %s; fake contents %s"

    .line 124
    .line 125
    invoke-interface {p1, v1, p2, v0}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 126
    .line 127
    .line 128
    return-object p0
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

.method protected final bridge synthetic b(Landroid/content/res/Resources;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {}, Lhds;->a()Lhdr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Lhdr;->f(Z)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lhdr;->e(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lhdr;->d(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lhdr;->a()Lhds;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
