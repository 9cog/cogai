.class public final Lozd;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:[B

.field public b:I

.field public c:I

.field public d:Z

.field public final e:Z

.field public f:Lozd;

.field public g:Lozd;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2000

    new-array v0, v0, [B

    iput-object v0, p0, Lozd;->a:[B

    const/4 v0, 0x1

    iput-boolean v0, p0, Lozd;->e:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lozd;->d:Z

    return-void
.end method

.method public constructor <init>([BIIZ)V
    .locals 1

    .line 2
    const-string v0, "data"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lozd;->a:[B

    iput p2, p0, Lozd;->b:I

    iput p3, p0, Lozd;->c:I

    iput-boolean p4, p0, Lozd;->d:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Lozd;->e:Z

    return-void
.end method


# virtual methods
.method public final a()Lozd;
    .locals 4

    .line 1
    iget-object v0, p0, Lozd;->f:Lozd;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne v0, p0, :cond_0

    .line 5
    .line 6
    move-object v0, v1

    .line 7
    :cond_0
    iget-object v2, p0, Lozd;->g:Lozd;

    .line 8
    .line 9
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lozd;->f:Lozd;

    .line 13
    .line 14
    iput-object v3, v2, Lozd;->f:Lozd;

    .line 15
    .line 16
    iget-object v2, p0, Lozd;->f:Lozd;

    .line 17
    .line 18
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lozd;->g:Lozd;

    .line 22
    .line 23
    iput-object v3, v2, Lozd;->g:Lozd;

    .line 24
    .line 25
    iput-object v1, p0, Lozd;->f:Lozd;

    .line 26
    .line 27
    iput-object v1, p0, Lozd;->g:Lozd;

    .line 28
    .line 29
    return-object v0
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

.method public final b()Lozd;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lozd;->d:Z

    .line 3
    .line 4
    new-instance v1, Lozd;

    .line 5
    .line 6
    iget-object v2, p0, Lozd;->a:[B

    .line 7
    .line 8
    iget v3, p0, Lozd;->b:I

    .line 9
    .line 10
    iget p0, p0, Lozd;->c:I

    .line 11
    .line 12
    invoke-direct {v1, v2, v3, p0, v0}, Lozd;-><init>([BIIZ)V

    .line 13
    .line 14
    .line 15
    return-object v1
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Lozd;I)V
    .locals 5

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p1, Lozd;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    iget v0, p1, Lozd;->c:I

    .line 11
    .line 12
    add-int v1, v0, p2

    .line 13
    .line 14
    const/16 v2, 0x2000

    .line 15
    .line 16
    if-le v1, v2, :cond_2

    .line 17
    .line 18
    iget-boolean v3, p1, Lozd;->d:Z

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget v3, p1, Lozd;->b:I

    .line 23
    .line 24
    sub-int/2addr v1, v3

    .line 25
    if-gt v1, v2, :cond_0

    .line 26
    .line 27
    iget-object v1, p1, Lozd;->a:[B

    .line 28
    .line 29
    invoke-static {v1, v1, v3, v0}, Lobr;->bb([B[BII)V

    .line 30
    .line 31
    .line 32
    iget v0, p1, Lozd;->c:I

    .line 33
    .line 34
    iget v1, p1, Lozd;->b:I

    .line 35
    .line 36
    sub-int/2addr v0, v1

    .line 37
    iput v0, p1, Lozd;->c:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    iput v1, p1, Lozd;->b:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    :goto_0
    iget-object v1, p0, Lozd;->a:[B

    .line 56
    .line 57
    iget-object v2, p1, Lozd;->a:[B

    .line 58
    .line 59
    iget v3, p0, Lozd;->b:I

    .line 60
    .line 61
    add-int v4, v3, p2

    .line 62
    .line 63
    invoke-static {v1, v2, v0, v3, v4}, Lobr;->aY([B[BIII)V

    .line 64
    .line 65
    .line 66
    iget v0, p1, Lozd;->c:I

    .line 67
    .line 68
    add-int/2addr v0, p2

    .line 69
    iput v0, p1, Lozd;->c:I

    .line 70
    .line 71
    iget p1, p0, Lozd;->b:I

    .line 72
    .line 73
    add-int/2addr p1, p2

    .line 74
    iput p1, p0, Lozd;->b:I

    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string p1, "only owner can write"

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0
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

.method public final d(Lozd;)V
    .locals 1

    .line 1
    const-string v0, "segment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p0, p1, Lozd;->g:Lozd;

    .line 7
    .line 8
    iget-object v0, p0, Lozd;->f:Lozd;

    .line 9
    .line 10
    iput-object v0, p1, Lozd;->f:Lozd;

    .line 11
    .line 12
    iget-object v0, p0, Lozd;->f:Lozd;

    .line 13
    .line 14
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lozd;->g:Lozd;

    .line 18
    .line 19
    iput-object p1, p0, Lozd;->f:Lozd;

    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
