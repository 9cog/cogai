.class public final Lbee;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbfi;


# static fields
.field public static final a:Lbee;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbee;

    .line 2
    .line 3
    invoke-direct {v0}, Lbee;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbee;->a:Lbee;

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

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final bridge synthetic a(Lbfl;F)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-virtual {p1}, Lbfl;->p()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p2, 0x1

    .line 6
    if-ne p0, p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p2, 0x0

    .line 10
    :goto_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lbfl;->g()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p1}, Lbfl;->a()D

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p1}, Lbfl;->a()D

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {p1}, Lbfl;->a()D

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    invoke-virtual {p1}, Lbfl;->p()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    const/4 v6, 0x7

    .line 32
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 33
    .line 34
    if-ne p0, v6, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Lbfl;->a()D

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-wide v9, v7

    .line 42
    :goto_1
    if-eqz p2, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lbfl;->i()V

    .line 45
    .line 46
    .line 47
    :cond_3
    cmpg-double p0, v0, v7

    .line 48
    .line 49
    if-gtz p0, :cond_4

    .line 50
    .line 51
    cmpg-double p0, v2, v7

    .line 52
    .line 53
    if-gtz p0, :cond_4

    .line 54
    .line 55
    cmpg-double p0, v4, v7

    .line 56
    .line 57
    if-gtz p0, :cond_4

    .line 58
    .line 59
    const-wide p0, 0x406fe00000000000L    # 255.0

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    mul-double/2addr v0, p0

    .line 65
    mul-double/2addr v2, p0

    .line 66
    mul-double/2addr v4, p0

    .line 67
    cmpg-double p2, v9, v7

    .line 68
    .line 69
    if-gtz p2, :cond_4

    .line 70
    .line 71
    mul-double/2addr v9, p0

    .line 72
    :cond_4
    double-to-int p0, v9

    .line 73
    double-to-int p1, v0

    .line 74
    double-to-int p2, v2

    .line 75
    double-to-int v0, v4

    .line 76
    invoke-static {p0, p1, p2, v0}, Landroid/graphics/Color;->argb(IIII)I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0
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
