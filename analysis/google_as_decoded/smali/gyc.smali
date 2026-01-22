.class public final synthetic Lgyc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgyc;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4

    .line 1
    iget p0, p0, Lgyc;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_5

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p0, v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq p0, v1, :cond_0

    .line 13
    .line 14
    check-cast p1, Lgvs;

    .line 15
    .line 16
    check-cast p2, Lgvs;

    .line 17
    .line 18
    invoke-static {p1, p2, v0}, Lgyl;->b(Lgvs;Lgvs;Z)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    check-cast p1, Lgvs;

    .line 24
    .line 25
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 26
    .line 27
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 28
    .line 29
    check-cast p2, Lgvs;

    .line 30
    .line 31
    sget-object v0, Lgyl;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    iget-object p0, p2, Lgvs;->d:Lgvq;

    .line 40
    .line 41
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 42
    .line 43
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 50
    .line 51
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 52
    .line 53
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Lhdg;

    .line 58
    .line 59
    invoke-virtual {p0}, Lhdg;->a()J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    iget-object p0, p2, Lgvs;->d:Lgvq;

    .line 64
    .line 65
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 66
    .line 67
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Lhdg;

    .line 72
    .line 73
    invoke-virtual {p0}, Lhdg;->a()J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    cmp-long p0, v0, v2

    .line 78
    .line 79
    if-nez p0, :cond_1

    .line 80
    .line 81
    invoke-static {p1, p2}, Lgyl;->c(Lgvs;Lgvs;)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    invoke-static {p1, p2}, Lgyl;->c(Lgvs;Lgvs;)I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    :goto_0
    return p0

    .line 96
    :cond_3
    check-cast p1, Lgvs;

    .line 97
    .line 98
    check-cast p2, Lgvs;

    .line 99
    .line 100
    invoke-static {p1, p2}, Lgyl;->c(Lgvs;Lgvs;)I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    return p0

    .line 105
    :cond_4
    check-cast p1, Lgvs;

    .line 106
    .line 107
    check-cast p2, Lgvs;

    .line 108
    .line 109
    const/4 p0, 0x0

    .line 110
    invoke-static {p1, p2, p0}, Lgyl;->b(Lgvs;Lgvs;Z)I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    return p0

    .line 115
    :cond_5
    check-cast p1, Lgvs;

    .line 116
    .line 117
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 118
    .line 119
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 120
    .line 121
    check-cast p2, Lgvs;

    .line 122
    .line 123
    sget-object v0, Lgyl;->a:Llph;

    .line 124
    .line 125
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-eqz p0, :cond_7

    .line 130
    .line 131
    iget-object p0, p2, Lgvs;->d:Lgvq;

    .line 132
    .line 133
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 134
    .line 135
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_7

    .line 140
    .line 141
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 142
    .line 143
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 144
    .line 145
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Lhdg;

    .line 150
    .line 151
    invoke-virtual {p0}, Lhdg;->a()J

    .line 152
    .line 153
    .line 154
    move-result-wide v0

    .line 155
    iget-object p0, p2, Lgvs;->d:Lgvq;

    .line 156
    .line 157
    iget-object p0, p0, Lgvq;->b:Lj$/util/Optional;

    .line 158
    .line 159
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, Lhdg;

    .line 164
    .line 165
    invoke-virtual {p0}, Lhdg;->a()J

    .line 166
    .line 167
    .line 168
    move-result-wide v2

    .line 169
    cmp-long p0, v0, v2

    .line 170
    .line 171
    if-nez p0, :cond_6

    .line 172
    .line 173
    invoke-static {p1, p2}, Lgyl;->c(Lgvs;Lgvs;)I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    goto :goto_1

    .line 178
    :cond_6
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Long;->compare(JJ)I

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    goto :goto_1

    .line 183
    :cond_7
    invoke-static {p1, p2}, Lgyl;->c(Lgvs;Lgvs;)I

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    :goto_1
    return p0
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
