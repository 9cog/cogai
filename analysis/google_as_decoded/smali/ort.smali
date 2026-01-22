.class final Lort;
.super Logp;
.source "PG"

# interfaces
.implements Lofx;


# static fields
.field public static final a:Lort;

.field public static final b:Lort;

.field public static final c:Lort;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lort;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lort;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lort;->c:Lort;

    .line 8
    .line 9
    new-instance v0, Lort;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lort;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lort;->b:Lort;

    .line 16
    .line 17
    new-instance v0, Lort;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Lort;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lort;->a:Lort;

    .line 24
    .line 25
    return-void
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
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lort;->d:I

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, Lort;->d:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_6

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq p0, v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Lorz;

    .line 10
    .line 11
    check-cast p2, Loel;

    .line 12
    .line 13
    instance-of p0, p2, Lomg;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    check-cast p2, Lomg;

    .line 18
    .line 19
    iget-object p0, p1, Lorz;->a:Loeo;

    .line 20
    .line 21
    invoke-interface {p2, p0}, Lomg;->bG(Loeo;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object v0, p1, Lorz;->b:[Ljava/lang/Object;

    .line 26
    .line 27
    iget v1, p1, Lorz;->d:I

    .line 28
    .line 29
    aput-object p0, v0, v1

    .line 30
    .line 31
    iget-object p0, p1, Lorz;->c:[Lomg;

    .line 32
    .line 33
    add-int/lit8 v0, v1, 0x1

    .line 34
    .line 35
    iput v0, p1, Lorz;->d:I

    .line 36
    .line 37
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    .line 38
    .line 39
    invoke-static {p2, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    aput-object p2, p0, v1

    .line 43
    .line 44
    :cond_0
    return-object p1

    .line 45
    :cond_1
    check-cast p2, Loel;

    .line 46
    .line 47
    instance-of p0, p2, Lomg;

    .line 48
    .line 49
    if-eqz p0, :cond_5

    .line 50
    .line 51
    instance-of p0, p1, Ljava/lang/Integer;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Ljava/lang/Integer;

    .line 57
    .line 58
    :cond_2
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    move p0, v1

    .line 66
    :goto_0
    if-nez p0, :cond_4

    .line 67
    .line 68
    move-object p1, p2

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    add-int/2addr p0, v1

    .line 71
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_5
    :goto_1
    return-object p1

    .line 76
    :cond_6
    check-cast p1, Lomg;

    .line 77
    .line 78
    check-cast p2, Loel;

    .line 79
    .line 80
    if-nez p1, :cond_7

    .line 81
    .line 82
    instance-of p0, p2, Lomg;

    .line 83
    .line 84
    if-eqz p0, :cond_8

    .line 85
    .line 86
    move-object v0, p2

    .line 87
    check-cast v0, Lomg;

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_7
    move-object v0, p1

    .line 91
    :cond_8
    :goto_2
    return-object v0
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
