.class public final Layr;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Ljava/lang/Object;

.field final synthetic e:Ljava/lang/Object;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Laps;Lbdx;Lawp;Loei;I)V
    .locals 0

    .line 1
    iput p6, p0, Layr;->f:I

    iput-object p1, p0, Layr;->b:Ljava/lang/Object;

    iput-object p2, p0, Layr;->c:Ljava/lang/Object;

    iput-object p3, p0, Layr;->d:Ljava/lang/Object;

    iput-object p4, p0, Layr;->e:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lbdx;Lawp;Ljava/util/concurrent/atomic/AtomicInteger;Lman;Loei;I)V
    .locals 0

    .line 2
    iput p6, p0, Layr;->f:I

    iput-object p1, p0, Layr;->c:Ljava/lang/Object;

    iput-object p2, p0, Layr;->d:Ljava/lang/Object;

    iput-object p3, p0, Layr;->b:Ljava/lang/Object;

    iput-object p4, p0, Layr;->e:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Layr;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Layr;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Layr;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Layr;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Layr;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Layr;->f:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Loeq;->a:Loeq;

    .line 7
    .line 8
    iget v2, p0, Layr;->a:I

    .line 9
    .line 10
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Layr;->c:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v2, p0, Layr;->d:Ljava/lang/Object;

    .line 19
    .line 20
    iput v1, p0, Layr;->a:I

    .line 21
    .line 22
    check-cast v2, Lawp;

    .line 23
    .line 24
    check-cast p1, Lbdx;

    .line 25
    .line 26
    invoke-static {p1, v2, p0}, Layx;->a(Lbdx;Lawp;Loei;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-ne p1, v0, :cond_1

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget-object v0, p0, Layr;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Layr;->e:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-interface {p0, v1}, Lman;->cancel(Z)Z

    .line 49
    .line 50
    .line 51
    sget-object p0, Locn;->a:Locn;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 55
    .line 56
    iget v2, p0, Layr;->a:I

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Layr;->b:Ljava/lang/Object;

    .line 68
    .line 69
    iget-object v2, p0, Layr;->c:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v3, p0, Layr;->d:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object v4, p0, Layr;->e:Ljava/lang/Object;

    .line 74
    .line 75
    iput v1, p0, Layr;->a:I

    .line 76
    .line 77
    check-cast v4, Lawp;

    .line 78
    .line 79
    check-cast v3, Lbdx;

    .line 80
    .line 81
    check-cast v2, Laps;

    .line 82
    .line 83
    check-cast p1, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 84
    .line 85
    invoke-virtual {p1, v2, v3, v4, p0}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->h(Laps;Lbdx;Lawp;Loei;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_4

    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_4
    :goto_1
    return-object p1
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
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 10

    .line 1
    iget p1, p0, Layr;->f:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Layr;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v0, p0, Layr;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v1, p0, Layr;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v6, p0, Layr;->e:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance p0, Layr;

    .line 14
    .line 15
    move-object v5, v1

    .line 16
    check-cast v5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    move-object v4, v0

    .line 19
    check-cast v4, Lawp;

    .line 20
    .line 21
    move-object v3, p1

    .line 22
    check-cast v3, Lbdx;

    .line 23
    .line 24
    const/4 v8, 0x1

    .line 25
    move-object v2, p0

    .line 26
    move-object v7, p2

    .line 27
    invoke-direct/range {v2 .. v8}, Layr;-><init>(Lbdx;Lawp;Ljava/util/concurrent/atomic/AtomicInteger;Lman;Loei;I)V

    .line 28
    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    iget-object p1, p0, Layr;->b:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v0, p0, Layr;->c:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v1, p0, Layr;->d:Ljava/lang/Object;

    .line 36
    .line 37
    iget-object p0, p0, Layr;->e:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance v9, Layr;

    .line 40
    .line 41
    move-object v6, p0

    .line 42
    check-cast v6, Lawp;

    .line 43
    .line 44
    move-object v5, v1

    .line 45
    check-cast v5, Lbdx;

    .line 46
    .line 47
    move-object v4, v0

    .line 48
    check-cast v4, Laps;

    .line 49
    .line 50
    move-object v3, p1

    .line 51
    check-cast v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 52
    .line 53
    const/4 v8, 0x0

    .line 54
    move-object v2, v9

    .line 55
    move-object v7, p2

    .line 56
    invoke-direct/range {v2 .. v8}, Layr;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Laps;Lbdx;Lawp;Loei;I)V

    .line 57
    .line 58
    .line 59
    return-object v9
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
