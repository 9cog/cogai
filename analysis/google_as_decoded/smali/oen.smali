.class public final Loen;
.super Logp;
.source "PG"

# interfaces
.implements Lofx;


# static fields
.field public static final a:Loen;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Loen;

    .line 2
    .line 3
    invoke-direct {v0}, Loen;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Loen;->a:Loen;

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
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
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


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Loeo;

    .line 2
    .line 3
    check-cast p2, Loel;

    .line 4
    .line 5
    const-string p0, "acc"

    .line 6
    .line 7
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "element"

    .line 11
    .line 12
    invoke-static {p2, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2}, Loel;->getKey()Loem;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p1, p0}, Loeo;->minusKey(Loem;)Loeo;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Loep;->a:Loep;

    .line 24
    .line 25
    if-eq p0, p1, :cond_2

    .line 26
    .line 27
    sget-object p1, Loek;->b:Loej;

    .line 28
    .line 29
    invoke-interface {p0, p1}, Loeo;->get(Loem;)Loel;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Loek;

    .line 34
    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    new-instance p1, Loeh;

    .line 38
    .line 39
    invoke-direct {p1, p0, p2}, Loeh;-><init>(Loeo;Loel;)V

    .line 40
    .line 41
    .line 42
    move-object p2, p1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    sget-object v0, Loek;->b:Loej;

    .line 45
    .line 46
    invoke-interface {p0, v0}, Loeo;->minusKey(Loem;)Loeo;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object v0, Loep;->a:Loep;

    .line 51
    .line 52
    if-ne p0, v0, :cond_1

    .line 53
    .line 54
    new-instance p0, Loeh;

    .line 55
    .line 56
    invoke-direct {p0, p2, p1}, Loeh;-><init>(Loeo;Loel;)V

    .line 57
    .line 58
    .line 59
    move-object p2, p0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance v0, Loeh;

    .line 62
    .line 63
    new-instance v1, Loeh;

    .line 64
    .line 65
    invoke-direct {v1, p0, p2}, Loeh;-><init>(Loeo;Loel;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {v0, v1, p1}, Loeh;-><init>(Loeo;Loel;)V

    .line 69
    .line 70
    .line 71
    move-object p2, v0

    .line 72
    :cond_2
    :goto_0
    return-object p2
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
