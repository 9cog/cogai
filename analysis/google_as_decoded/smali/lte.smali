.class final enum Llte;
.super Ljava/lang/Enum;
.source "PG"

# interfaces
.implements Lltf;


# static fields
.field public static final enum a:Llte;

.field private static final synthetic b:[Llte;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Llte;

    .line 2
    .line 3
    invoke-direct {v0}, Llte;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llte;->a:Llte;

    .line 7
    .line 8
    filled-new-array {v0}, [Llte;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Llte;->b:[Llte;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "INSTANCE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public static values()[Llte;
    .locals 1

    .line 1
    sget-object v0, Llte;->b:[Llte;

    .line 2
    .line 3
    invoke-virtual {v0}, [Llte;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Llte;

    .line 8
    .line 9
    return-object v0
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
.method public final synthetic a([BI)J
    .locals 19

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x7

    .line 8
    .line 9
    aget-byte v0, p1, v0

    .line 10
    .line 11
    add-int/lit8 v1, p2, 0x6

    .line 12
    .line 13
    aget-byte v1, p1, v1

    .line 14
    .line 15
    add-int/lit8 v2, p2, 0x5

    .line 16
    .line 17
    aget-byte v2, p1, v2

    .line 18
    .line 19
    add-int/lit8 v3, p2, 0x4

    .line 20
    .line 21
    aget-byte v3, p1, v3

    .line 22
    .line 23
    add-int/lit8 v4, p2, 0x3

    .line 24
    .line 25
    aget-byte v4, p1, v4

    .line 26
    .line 27
    add-int/lit8 v5, p2, 0x2

    .line 28
    .line 29
    aget-byte v5, p1, v5

    .line 30
    .line 31
    add-int/lit8 v6, p2, 0x1

    .line 32
    .line 33
    aget-byte v6, p1, v6

    .line 34
    .line 35
    aget-byte v7, p1, p2

    .line 36
    .line 37
    int-to-long v8, v0

    .line 38
    int-to-long v0, v1

    .line 39
    int-to-long v10, v2

    .line 40
    int-to-long v2, v3

    .line 41
    int-to-long v12, v4

    .line 42
    int-to-long v4, v5

    .line 43
    int-to-long v14, v6

    .line 44
    int-to-long v6, v7

    .line 45
    const-wide/16 v16, 0xff

    .line 46
    .line 47
    and-long v8, v8, v16

    .line 48
    .line 49
    and-long v0, v0, v16

    .line 50
    .line 51
    and-long v10, v10, v16

    .line 52
    .line 53
    and-long v2, v2, v16

    .line 54
    .line 55
    and-long v12, v12, v16

    .line 56
    .line 57
    and-long v4, v4, v16

    .line 58
    .line 59
    and-long v14, v14, v16

    .line 60
    .line 61
    const/16 v18, 0x38

    .line 62
    .line 63
    shl-long v8, v8, v18

    .line 64
    .line 65
    const/16 v18, 0x30

    .line 66
    .line 67
    shl-long v0, v0, v18

    .line 68
    .line 69
    or-long/2addr v0, v8

    .line 70
    const/16 v8, 0x28

    .line 71
    .line 72
    shl-long v8, v10, v8

    .line 73
    .line 74
    or-long/2addr v0, v8

    .line 75
    const/16 v8, 0x20

    .line 76
    .line 77
    shl-long/2addr v2, v8

    .line 78
    or-long/2addr v0, v2

    .line 79
    const/16 v2, 0x18

    .line 80
    .line 81
    shl-long v2, v12, v2

    .line 82
    .line 83
    or-long/2addr v0, v2

    .line 84
    const/16 v2, 0x10

    .line 85
    .line 86
    shl-long v2, v4, v2

    .line 87
    .line 88
    or-long/2addr v0, v2

    .line 89
    const/16 v2, 0x8

    .line 90
    .line 91
    shl-long v2, v14, v2

    .line 92
    .line 93
    or-long/2addr v0, v2

    .line 94
    and-long v2, v6, v16

    .line 95
    .line 96
    or-long/2addr v0, v2

    .line 97
    return-wide v0

    .line 98
    :cond_0
    const/4 v0, 0x0

    .line 99
    throw v0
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
