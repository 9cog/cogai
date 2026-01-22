.class public final synthetic Leen;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Leeo;


# direct methods
.method public synthetic constructor <init>(Leeo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leen;->a:Leeo;

    .line 5
    .line 6
    return-void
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
.end method


# virtual methods
.method public final m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Leep;

    .line 2
    .line 3
    check-cast p2, Leep;

    .line 4
    .line 5
    invoke-static {p1, p2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object p0, p0, Leen;->a:Leeo;

    .line 12
    .line 13
    sget-object v0, Lflj;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Config was changed. prev = %s, current = %s"

    .line 20
    .line 21
    invoke-interface {v0, v1, p2, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p1, Leep;->a:Z

    .line 25
    .line 26
    iget-boolean v1, p2, Leep;->a:Z

    .line 27
    .line 28
    if-eq v0, v1, :cond_0

    .line 29
    .line 30
    sget-object v2, Lflj;->a:Llph;

    .line 31
    .line 32
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "Enable field was changed. prev = %s, current = %s"

    .line 37
    .line 38
    invoke-interface {v2, v3, v1, v0}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Leeo;->a:Leej;

    .line 42
    .line 43
    iget-boolean v1, p1, Leep;->a:Z

    .line 44
    .line 45
    iget-object v0, v0, Leej;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 48
    .line 49
    .line 50
    :cond_0
    iget v0, p1, Leep;->b:I

    .line 51
    .line 52
    iget v1, p2, Leep;->b:I

    .line 53
    .line 54
    if-eq v0, v1, :cond_1

    .line 55
    .line 56
    sget-object v2, Lflj;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const-string v3, "Limit field was changed. prev = %d, current = %d"

    .line 63
    .line 64
    invoke-interface {v2, v3, v1, v0}, Llpe;->x(Ljava/lang/String;II)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Leeo;->a:Leej;

    .line 68
    .line 69
    iget v1, p1, Leep;->b:I

    .line 70
    .line 71
    iget-object v2, v0, Leej;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Leej;->c()V

    .line 77
    .line 78
    .line 79
    :cond_1
    iget v0, p1, Leep;->c:I

    .line 80
    .line 81
    iget p2, p2, Leep;->c:I

    .line 82
    .line 83
    if-eq v0, p2, :cond_2

    .line 84
    .line 85
    sget-object v1, Lflj;->a:Llph;

    .line 86
    .line 87
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v2, "ExceptionEntriesLimit field was changed. prev = %d, current = %d"

    .line 92
    .line 93
    invoke-interface {v1, v2, p2, v0}, Llpe;->x(Ljava/lang/String;II)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Leeo;->a:Leej;

    .line 97
    .line 98
    iget p1, p1, Leep;->c:I

    .line 99
    .line 100
    iget-object p0, p0, Leej;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 103
    .line 104
    .line 105
    :cond_2
    return-void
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
