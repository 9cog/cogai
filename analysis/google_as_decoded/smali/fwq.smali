.class public final Lfwq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljad;


# static fields
.field public static final a:Llph;

.field public static final b:Ljava/lang/String;


# instance fields
.field public final c:Ldqc;

.field public final d:Ldqd;

.field private final e:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflt;->a:Llph;

    .line 2
    .line 3
    const-string v1, "people(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfwq;->a:Llph;

    .line 9
    .line 10
    const-string v0, "fwq"

    .line 11
    .line 12
    sput-object v0, Lfwq;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Liys;Ljay;)V
    .locals 4

    .line 1
    const-string v0, "chronicle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "policy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const-class v0, Ldqc;

    .line 15
    .line 16
    const-class v1, Ldqd;

    .line 17
    .line 18
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lfwq;->e:Ljava/util/Set;

    .line 27
    .line 28
    sget-object v0, Lfwq;->a:Llph;

    .line 29
    .line 30
    const-string v1, "SenderIdentityReader"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lfye;->c(Llph;Ljava/lang/String;)Loft;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, Liyx;

    .line 37
    .line 38
    const-class v3, Ldqc;

    .line 39
    .line 40
    invoke-direct {v2, v3, p0, p2}, Liyx;-><init>(Ljava/lang/Class;Ljad;Ljay;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v2, v1}, Liys;->b(Liyx;Loft;)Liyt;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ldqc;

    .line 48
    .line 49
    iput-object v1, p0, Lfwq;->c:Ldqc;

    .line 50
    .line 51
    const-string v1, "SenderIdentityWriter"

    .line 52
    .line 53
    invoke-static {v0, v1}, Lfye;->c(Llph;Ljava/lang/String;)Loft;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, Liyx;

    .line 58
    .line 59
    const-class v2, Ldqd;

    .line 60
    .line 61
    invoke-direct {v1, v2, p0, p2}, Liyx;-><init>(Ljava/lang/Class;Ljad;Ljay;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, v1, v0}, Liys;->b(Liyx;Loft;)Liyt;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ldqd;

    .line 69
    .line 70
    iput-object p1, p0, Lfwq;->d:Ldqd;

    .line 71
    .line 72
    return-void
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
.end method


# virtual methods
.method public final synthetic c()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-static {p0}, Lhjl;->x(Ljad;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final d()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lfwq;->e:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
    .line 4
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
