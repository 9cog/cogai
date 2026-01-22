.class final Lcux;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcuf;


# static fields
.field public static final a:Llph;

.field public static final b:Llhz;


# instance fields
.field private final A:Lcvx;

.field private final B:Lj$/util/Optional;

.field private final C:Lj$/util/Optional;

.field private final D:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final E:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final F:Ljava/util/concurrent/atomic/AtomicReference;

.field private final G:Ljava/util/List;

.field private H:I

.field private I:Lj$/util/Optional;

.field private final J:Lj$/util/Optional;

.field private K:Lj$/util/Optional;

.field private volatile L:Z

.field private M:Z

.field private final N:Liru;

.field public final c:Lcji;

.field public final d:Lcvb;

.field public final e:Lj$/util/Optional;

.field public final f:Lcqm;

.field public final g:Lj$/util/Optional;

.field public final h:Lmaq;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Ljava/util/concurrent/atomic/AtomicReference;

.field public final k:Ljava/util/concurrent/atomic/AtomicReference;

.field public final l:Ljava/util/concurrent/atomic/AtomicReference;

.field public final m:Ljava/util/HashSet;

.field public final n:Ljava/util/List;

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:J

.field public u:Lj$/util/Optional;

.field public v:Lj$/util/Optional;

.field public w:Lj$/util/Optional;

.field private final x:Landroid/content/Context;

.field private final y:Lcuh;

.field private final z:Lcue;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcux;->a:Llph;

    .line 4
    .line 5
    sget-object v0, Lchz;->b:Lchz;

    .line 6
    .line 7
    sget-object v1, Lchz;->c:Lchz;

    .line 8
    .line 9
    sget-object v2, Lchz;->d:Lchz;

    .line 10
    .line 11
    sget-object v3, Lchz;->e:Lchz;

    .line 12
    .line 13
    sget-object v4, Lchz;->f:Lchz;

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3, v4}, Llhz;->M(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcux;->b:Llhz;

    .line 20
    .line 21
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lcji;Lcuh;Lcue;Lcvb;Liru;Lcvx;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lmaq;)V
    .locals 5

    .line 1
    move-object v0, p0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lcux;->D:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    .line 20
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lcux;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 30
    .line 31
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 35
    .line 36
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 39
    .line 40
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, v0, Lcux;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v1, v0, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 54
    .line 55
    sget-object v3, Llmi;->a:Llmi;

    .line 56
    .line 57
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, v0, Lcux;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    new-instance v1, Ljava/util/HashSet;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v1, v0, Lcux;->m:Ljava/util/HashSet;

    .line 68
    .line 69
    new-instance v1, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v1, v0, Lcux;->n:Ljava/util/List;

    .line 75
    .line 76
    new-instance v1, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v1, v0, Lcux;->G:Ljava/util/List;

    .line 82
    .line 83
    const/4 v1, 0x1

    .line 84
    iput v1, v0, Lcux;->H:I

    .line 85
    .line 86
    iput v2, v0, Lcux;->o:I

    .line 87
    .line 88
    iput v2, v0, Lcux;->p:I

    .line 89
    .line 90
    iput v2, v0, Lcux;->q:I

    .line 91
    .line 92
    iput v2, v0, Lcux;->r:I

    .line 93
    .line 94
    iput v2, v0, Lcux;->s:I

    .line 95
    .line 96
    const-wide/16 v3, 0x0

    .line 97
    .line 98
    iput-wide v3, v0, Lcux;->t:J

    .line 99
    .line 100
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    iput-object v3, v0, Lcux;->u:Lj$/util/Optional;

    .line 105
    .line 106
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iput-object v3, v0, Lcux;->v:Lj$/util/Optional;

    .line 111
    .line 112
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    iput-object v3, v0, Lcux;->I:Lj$/util/Optional;

    .line 117
    .line 118
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iput-object v3, v0, Lcux;->J:Lj$/util/Optional;

    .line 123
    .line 124
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    iput-object v3, v0, Lcux;->K:Lj$/util/Optional;

    .line 132
    .line 133
    iput-boolean v1, v0, Lcux;->L:Z

    .line 134
    .line 135
    iput-boolean v2, v0, Lcux;->M:Z

    .line 136
    .line 137
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iput-object v1, v0, Lcux;->w:Lj$/util/Optional;

    .line 142
    .line 143
    move-object v1, p1

    .line 144
    iput-object v1, v0, Lcux;->x:Landroid/content/Context;

    .line 145
    .line 146
    move-object v1, p2

    .line 147
    iput-object v1, v0, Lcux;->c:Lcji;

    .line 148
    .line 149
    move-object v1, p3

    .line 150
    iput-object v1, v0, Lcux;->y:Lcuh;

    .line 151
    .line 152
    move-object v1, p4

    .line 153
    iput-object v1, v0, Lcux;->z:Lcue;

    .line 154
    .line 155
    move-object v1, p5

    .line 156
    iput-object v1, v0, Lcux;->d:Lcvb;

    .line 157
    .line 158
    move-object v1, p6

    .line 159
    iput-object v1, v0, Lcux;->N:Liru;

    .line 160
    .line 161
    move-object v1, p7

    .line 162
    iput-object v1, v0, Lcux;->A:Lcvx;

    .line 163
    .line 164
    move-object v1, p8

    .line 165
    iput-object v1, v0, Lcux;->f:Lcqm;

    .line 166
    .line 167
    move-object v1, p9

    .line 168
    iput-object v1, v0, Lcux;->g:Lj$/util/Optional;

    .line 169
    .line 170
    move-object v1, p10

    .line 171
    iput-object v1, v0, Lcux;->e:Lj$/util/Optional;

    .line 172
    .line 173
    move-object/from16 v1, p11

    .line 174
    .line 175
    iput-object v1, v0, Lcux;->B:Lj$/util/Optional;

    .line 176
    .line 177
    move-object/from16 v1, p12

    .line 178
    .line 179
    iput-object v1, v0, Lcux;->C:Lj$/util/Optional;

    .line 180
    .line 181
    new-instance v1, Lhsx;

    .line 182
    .line 183
    move-object/from16 v2, p13

    .line 184
    .line 185
    invoke-direct {v1, v2}, Lhsx;-><init>(Lmaq;)V

    .line 186
    .line 187
    .line 188
    iput-object v1, v0, Lcux;->h:Lmaq;

    .line 189
    .line 190
    return-void
.end method

.method private final l()Lcvv;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcux;->A:Lcvx;

    .line 4
    .line 5
    iget-object v2, v1, Lcvx;->c:Lmzz;

    .line 6
    .line 7
    iget v3, v2, Lmzz;->b:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    if-ne v3, v5, :cond_0

    .line 12
    .line 13
    move v6, v5

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v6, v4

    .line 16
    :goto_0
    const/4 v7, 0x2

    .line 17
    if-eqz v6, :cond_1

    .line 18
    .line 19
    iget-object v2, v2, Lmzz;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lmzk;

    .line 22
    .line 23
    iget-object v2, v2, Lmzk;->c:Lmoo;

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    if-ne v3, v7, :cond_2

    .line 27
    .line 28
    iget-object v2, v2, Lmzz;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, Lmzw;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    sget-object v2, Lmzw;->a:Lmzw;

    .line 34
    .line 35
    :goto_1
    iget-object v2, v2, Lmzw;->c:Lmoo;

    .line 36
    .line 37
    :goto_2
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    const-string v2, ""

    .line 55
    .line 56
    :goto_3
    invoke-virtual {v1}, Lcvx;->g()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-nez v3, :cond_5

    .line 61
    .line 62
    invoke-virtual {v1}, Lcvx;->e()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_5

    .line 67
    .line 68
    invoke-virtual {v1}, Lcvx;->f()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_4
    new-instance v1, Lcvv;

    .line 76
    .line 77
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-direct {v1, v2, v3, v6}, Lcvv;-><init>(Ljava/lang/String;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_21

    .line 89
    .line 90
    :cond_5
    :goto_4
    if-eqz v6, :cond_7

    .line 91
    .line 92
    iget-object v3, v1, Lcvx;->c:Lmzz;

    .line 93
    .line 94
    iget v8, v3, Lmzz;->b:I

    .line 95
    .line 96
    if-ne v8, v5, :cond_6

    .line 97
    .line 98
    iget-object v3, v3, Lmzz;->c:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v3, Lmzk;

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_6
    sget-object v3, Lmzk;->a:Lmzk;

    .line 104
    .line 105
    :goto_5
    iget-object v3, v3, Lmzk;->f:Lnaf;

    .line 106
    .line 107
    if-nez v3, :cond_9

    .line 108
    .line 109
    sget-object v3, Lnaf;->a:Lnaf;

    .line 110
    .line 111
    goto :goto_7

    .line 112
    :cond_7
    iget-object v3, v1, Lcvx;->c:Lmzz;

    .line 113
    .line 114
    iget v8, v3, Lmzz;->b:I

    .line 115
    .line 116
    if-ne v8, v7, :cond_8

    .line 117
    .line 118
    iget-object v3, v3, Lmzz;->c:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v3, Lmzw;

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_8
    sget-object v3, Lmzw;->a:Lmzw;

    .line 124
    .line 125
    :goto_6
    iget-object v3, v3, Lmzw;->e:Lnaf;

    .line 126
    .line 127
    if-nez v3, :cond_9

    .line 128
    .line 129
    sget-object v3, Lnaf;->a:Lnaf;

    .line 130
    .line 131
    :cond_9
    :goto_7
    if-eqz v6, :cond_b

    .line 132
    .line 133
    iget-object v7, v1, Lcvx;->c:Lmzz;

    .line 134
    .line 135
    iget v8, v7, Lmzz;->b:I

    .line 136
    .line 137
    if-ne v8, v5, :cond_a

    .line 138
    .line 139
    iget-object v7, v7, Lmzz;->c:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v7, Lmzk;

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_a
    sget-object v7, Lmzk;->a:Lmzk;

    .line 145
    .line 146
    :goto_8
    iget-object v7, v7, Lmzk;->d:Lmoo;

    .line 147
    .line 148
    goto :goto_a

    .line 149
    :cond_b
    iget-object v8, v1, Lcvx;->c:Lmzz;

    .line 150
    .line 151
    iget v9, v8, Lmzz;->b:I

    .line 152
    .line 153
    if-ne v9, v7, :cond_c

    .line 154
    .line 155
    iget-object v7, v8, Lmzz;->c:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v7, Lmzw;

    .line 158
    .line 159
    goto :goto_9

    .line 160
    :cond_c
    sget-object v7, Lmzw;->a:Lmzw;

    .line 161
    .line 162
    :goto_9
    iget-object v7, v7, Lmzw;->d:Lmoo;

    .line 163
    .line 164
    :goto_a
    iget-wide v8, v3, Lnaf;->c:J

    .line 165
    .line 166
    invoke-static {v8, v9}, Llxt;->a(J)Lj$/time/Duration;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    iget-wide v9, v1, Lcvx;->k:J

    .line 171
    .line 172
    invoke-virtual {v8, v9, v10}, Lj$/time/Duration;->plusMillis(J)Lj$/time/Duration;

    .line 173
    .line 174
    .line 175
    move-result-object v14

    .line 176
    iget-wide v8, v3, Lnaf;->d:J

    .line 177
    .line 178
    invoke-static {v8, v9}, Llxt;->a(J)Lj$/time/Duration;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    iget-wide v8, v1, Lcvx;->k:J

    .line 183
    .line 184
    invoke-virtual {v3, v8, v9}, Lj$/time/Duration;->plusMillis(J)Lj$/time/Duration;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    sget-object v8, Lcvx;->a:Llph;

    .line 189
    .line 190
    invoke-virtual {v8}, Llns;->e()Lloq;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    check-cast v8, Llpe;

    .line 195
    .line 196
    const-string v9, "TimelineFuser.java"

    .line 197
    .line 198
    const-string v10, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 199
    .line 200
    const-string v11, "getFusedResult"

    .line 201
    .line 202
    const/16 v12, 0x13a

    .line 203
    .line 204
    invoke-interface {v8, v10, v11, v12, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    check-cast v8, Llpe;

    .line 209
    .line 210
    invoke-virtual {v14}, Lj$/time/Duration;->toMillis()J

    .line 211
    .line 212
    .line 213
    move-result-wide v9

    .line 214
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    invoke-virtual {v3}, Lj$/time/Duration;->toMillis()J

    .line 219
    .line 220
    .line 221
    move-result-wide v11

    .line 222
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    if-eq v5, v6, :cond_d

    .line 227
    .line 228
    const-string v9, "partial"

    .line 229
    .line 230
    goto :goto_b

    .line 231
    :cond_d
    const-string v9, "final"

    .line 232
    .line 233
    :goto_b
    move-object v12, v9

    .line 234
    const-string v9, "[EC-DEBUG]: getStyledFusedResult(): [%d-%d] asrText[%s]: %s"

    .line 235
    .line 236
    move-object v13, v2

    .line 237
    invoke-interface/range {v8 .. v13}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    iget-object v8, v1, Lcvx;->c:Lmzz;

    .line 241
    .line 242
    iget-object v8, v8, Lmzz;->f:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 245
    .line 246
    .line 247
    move-result v9

    .line 248
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 253
    .line 254
    .line 255
    move-result-object v11

    .line 256
    if-eqz v6, :cond_16

    .line 257
    .line 258
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 259
    .line 260
    .line 261
    move-result v12

    .line 262
    invoke-virtual {v1}, Lcvx;->g()Z

    .line 263
    .line 264
    .line 265
    move-result v13

    .line 266
    if-eqz v13, :cond_15

    .line 267
    .line 268
    iget-object v13, v1, Lcvx;->e:Ljava/util/List;

    .line 269
    .line 270
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 271
    .line 272
    .line 273
    move-result v13

    .line 274
    if-nez v13, :cond_15

    .line 275
    .line 276
    iget-object v13, v1, Lcvx;->g:Ljava/util/List;

    .line 277
    .line 278
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 279
    .line 280
    .line 281
    move-result v13

    .line 282
    if-eqz v13, :cond_e

    .line 283
    .line 284
    goto/16 :goto_10

    .line 285
    .line 286
    :cond_e
    new-instance v13, Ljava/util/ArrayList;

    .line 287
    .line 288
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 289
    .line 290
    .line 291
    new-instance v15, Ljava/util/HashSet;

    .line 292
    .line 293
    invoke-direct {v15}, Ljava/util/HashSet;-><init>()V

    .line 294
    .line 295
    .line 296
    iget-object v5, v1, Lcvx;->j:Ljava/lang/Object;

    .line 297
    .line 298
    monitor-enter v5

    .line 299
    :try_start_0
    iget-object v4, v1, Lcvx;->e:Ljava/util/List;

    .line 300
    .line 301
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    move-object/from16 v16, v10

    .line 306
    .line 307
    const/4 v10, 0x0

    .line 308
    const/16 v17, 0x0

    .line 309
    .line 310
    const/16 v18, 0x0

    .line 311
    .line 312
    :goto_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 313
    .line 314
    .line 315
    move-result v19

    .line 316
    if-eqz v19, :cond_14

    .line 317
    .line 318
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v19

    .line 322
    move-object/from16 v20, v4

    .line 323
    .line 324
    move-object/from16 v4, v19

    .line 325
    .line 326
    check-cast v4, Lced;

    .line 327
    .line 328
    invoke-static {v4}, Lcvx;->c(Lced;)Z

    .line 329
    .line 330
    .line 331
    move-result v19

    .line 332
    if-eqz v19, :cond_13

    .line 333
    .line 334
    move-object/from16 v19, v11

    .line 335
    .line 336
    iget-object v11, v1, Lcvx;->g:Ljava/util/List;

    .line 337
    .line 338
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 339
    .line 340
    .line 341
    move-result v11

    .line 342
    move/from16 v21, v6

    .line 343
    .line 344
    if-ne v10, v11, :cond_f

    .line 345
    .line 346
    move-object/from16 v24, v7

    .line 347
    .line 348
    move-object/from16 v22, v8

    .line 349
    .line 350
    move/from16 v25, v9

    .line 351
    .line 352
    goto/16 :goto_f

    .line 353
    .line 354
    :cond_f
    move/from16 v11, v17

    .line 355
    .line 356
    move/from16 v0, v18

    .line 357
    .line 358
    :goto_d
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 359
    .line 360
    .line 361
    move-result v6

    .line 362
    if-ge v11, v6, :cond_10

    .line 363
    .line 364
    iget-object v6, v1, Lcvx;->g:Ljava/util/List;

    .line 365
    .line 366
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    check-cast v6, Ljava/lang/Integer;

    .line 371
    .line 372
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    if-ge v11, v6, :cond_10

    .line 377
    .line 378
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    check-cast v6, Lmzq;

    .line 383
    .line 384
    iget-object v6, v6, Lmzq;->c:Lmoo;

    .line 385
    .line 386
    move-object/from16 v22, v8

    .line 387
    .line 388
    const/4 v8, 0x0

    .line 389
    invoke-interface {v6, v8}, Lmoo;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    check-cast v6, Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 396
    .line 397
    .line 398
    move-result v6

    .line 399
    const/4 v8, 0x1

    .line 400
    add-int/2addr v6, v8

    .line 401
    add-int/2addr v0, v6

    .line 402
    add-int/lit8 v11, v11, 0x1

    .line 403
    .line 404
    invoke-static {v0, v12}, Ljava/lang/Math;->min(II)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    move-object/from16 v8, v22

    .line 409
    .line 410
    goto :goto_d

    .line 411
    :cond_10
    move-object/from16 v22, v8

    .line 412
    .line 413
    iget-object v6, v1, Lcvx;->g:Ljava/util/List;

    .line 414
    .line 415
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    check-cast v6, Ljava/lang/Integer;

    .line 420
    .line 421
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    if-ne v11, v6, :cond_11

    .line 426
    .line 427
    invoke-virtual {v1, v13, v4, v0, v15}, Lcvx;->b(Ljava/util/List;Lced;ILjava/util/Set;)V

    .line 428
    .line 429
    .line 430
    sget-object v6, Lcvx;->a:Llph;

    .line 431
    .line 432
    invoke-virtual {v6}, Llns;->c()Lloq;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    check-cast v6, Llpe;

    .line 437
    .line 438
    const-string v8, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 439
    .line 440
    move-object/from16 v23, v14

    .line 441
    .line 442
    const-string v14, "calculateOverlappingVocalBurstPositionsInFinalResult"

    .line 443
    .line 444
    move-object/from16 v24, v7

    .line 445
    .line 446
    const-string v7, "TimelineFuser.java"

    .line 447
    .line 448
    move/from16 v25, v9

    .line 449
    .line 450
    const/16 v9, 0x1db

    .line 451
    .line 452
    invoke-interface {v6, v8, v14, v9, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    check-cast v6, Llpe;

    .line 457
    .line 458
    const-string v7, "[EC-DEBUG]: update final vocal burst position %s[%d][%d]"

    .line 459
    .line 460
    iget-object v4, v4, Lced;->a:Lchz;

    .line 461
    .line 462
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 463
    .line 464
    .line 465
    move-result-object v8

    .line 466
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 467
    .line 468
    .line 469
    move-result-object v9

    .line 470
    invoke-interface {v6, v7, v4, v8, v9}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    goto :goto_e

    .line 474
    :cond_11
    move-object/from16 v24, v7

    .line 475
    .line 476
    move/from16 v25, v9

    .line 477
    .line 478
    move-object/from16 v23, v14

    .line 479
    .line 480
    iget-object v6, v1, Lcvx;->g:Ljava/util/List;

    .line 481
    .line 482
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v6

    .line 486
    check-cast v6, Ljava/lang/Integer;

    .line 487
    .line 488
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    if-ge v11, v6, :cond_12

    .line 493
    .line 494
    iget-object v6, v4, Lced;->c:Lj$/util/Optional;

    .line 495
    .line 496
    invoke-virtual {v6}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v6

    .line 500
    sget-object v7, Lcvx;->b:Lj$/time/Duration;

    .line 501
    .line 502
    invoke-virtual {v3, v7}, Lj$/time/Duration;->plus(Lj$/time/Duration;)Lj$/time/Duration;

    .line 503
    .line 504
    .line 505
    move-result-object v7

    .line 506
    check-cast v6, Lj$/time/Duration;

    .line 507
    .line 508
    invoke-virtual {v6, v7}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 509
    .line 510
    .line 511
    move-result v6

    .line 512
    if-gez v6, :cond_12

    .line 513
    .line 514
    invoke-virtual {v1, v13, v4, v12, v15}, Lcvx;->b(Ljava/util/List;Lced;ILjava/util/Set;)V

    .line 515
    .line 516
    .line 517
    sget-object v6, Lcvx;->a:Llph;

    .line 518
    .line 519
    invoke-virtual {v6}, Llns;->c()Lloq;

    .line 520
    .line 521
    .line 522
    move-result-object v6

    .line 523
    check-cast v6, Llpe;

    .line 524
    .line 525
    const-string v7, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 526
    .line 527
    const-string v8, "calculateOverlappingVocalBurstPositionsInFinalResult"

    .line 528
    .line 529
    const-string v9, "TimelineFuser.java"

    .line 530
    .line 531
    const/16 v14, 0x1e8

    .line 532
    .line 533
    invoke-interface {v6, v7, v8, v14, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 534
    .line 535
    .line 536
    move-result-object v6

    .line 537
    check-cast v6, Llpe;

    .line 538
    .line 539
    const-string v7, "[EC-DEBUG]: update final vocal burst position %s in the end"

    .line 540
    .line 541
    iget-object v4, v4, Lced;->a:Lchz;

    .line 542
    .line 543
    invoke-interface {v6, v7, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    :cond_12
    :goto_e
    add-int/lit8 v10, v10, 0x1

    .line 547
    .line 548
    move/from16 v18, v0

    .line 549
    .line 550
    move/from16 v17, v11

    .line 551
    .line 552
    move-object/from16 v11, v19

    .line 553
    .line 554
    move-object/from16 v4, v20

    .line 555
    .line 556
    move/from16 v6, v21

    .line 557
    .line 558
    move-object/from16 v8, v22

    .line 559
    .line 560
    move-object/from16 v14, v23

    .line 561
    .line 562
    move-object/from16 v7, v24

    .line 563
    .line 564
    move/from16 v9, v25

    .line 565
    .line 566
    move-object/from16 v0, p0

    .line 567
    .line 568
    goto/16 :goto_c

    .line 569
    .line 570
    :cond_13
    move-object/from16 v0, p0

    .line 571
    .line 572
    move-object/from16 v4, v20

    .line 573
    .line 574
    goto/16 :goto_c

    .line 575
    .line 576
    :cond_14
    move/from16 v21, v6

    .line 577
    .line 578
    move-object/from16 v24, v7

    .line 579
    .line 580
    move-object/from16 v22, v8

    .line 581
    .line 582
    move/from16 v25, v9

    .line 583
    .line 584
    move-object/from16 v19, v11

    .line 585
    .line 586
    :goto_f
    move-object/from16 v23, v14

    .line 587
    .line 588
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 589
    invoke-static {v13}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    goto :goto_11

    .line 594
    :catchall_0
    move-exception v0

    .line 595
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 596
    throw v0

    .line 597
    :cond_15
    :goto_10
    move/from16 v21, v6

    .line 598
    .line 599
    move-object/from16 v24, v7

    .line 600
    .line 601
    move-object/from16 v22, v8

    .line 602
    .line 603
    move/from16 v25, v9

    .line 604
    .line 605
    move-object/from16 v16, v10

    .line 606
    .line 607
    move-object/from16 v19, v11

    .line 608
    .line 609
    move-object/from16 v23, v14

    .line 610
    .line 611
    sget v0, Llgq;->d:I

    .line 612
    .line 613
    sget-object v0, Llmc;->a:Llgq;

    .line 614
    .line 615
    :goto_11
    move-object/from16 v13, v23

    .line 616
    .line 617
    goto/16 :goto_19

    .line 618
    .line 619
    :cond_16
    move/from16 v21, v6

    .line 620
    .line 621
    move-object/from16 v24, v7

    .line 622
    .line 623
    move-object/from16 v22, v8

    .line 624
    .line 625
    move/from16 v25, v9

    .line 626
    .line 627
    move-object/from16 v16, v10

    .line 628
    .line 629
    move-object/from16 v19, v11

    .line 630
    .line 631
    move-object/from16 v23, v14

    .line 632
    .line 633
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 634
    .line 635
    .line 636
    move-result v0

    .line 637
    invoke-virtual {v1}, Lcvx;->g()Z

    .line 638
    .line 639
    .line 640
    move-result v4

    .line 641
    if-eqz v4, :cond_22

    .line 642
    .line 643
    iget-object v4, v1, Lcvx;->e:Ljava/util/List;

    .line 644
    .line 645
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 646
    .line 647
    .line 648
    move-result v4

    .line 649
    if-eqz v4, :cond_17

    .line 650
    .line 651
    goto/16 :goto_18

    .line 652
    .line 653
    :cond_17
    new-instance v4, Ljava/util/ArrayList;

    .line 654
    .line 655
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 656
    .line 657
    .line 658
    new-instance v5, Ljava/util/HashSet;

    .line 659
    .line 660
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 661
    .line 662
    .line 663
    iget-object v6, v1, Lcvx;->g:Ljava/util/List;

    .line 664
    .line 665
    invoke-interface {v6}, Ljava/util/List;->clear()V

    .line 666
    .line 667
    .line 668
    iget-object v6, v1, Lcvx;->j:Ljava/lang/Object;

    .line 669
    .line 670
    monitor-enter v6

    .line 671
    if-eqz v25, :cond_1a

    .line 672
    .line 673
    :try_start_2
    iget-object v0, v1, Lcvx;->e:Ljava/util/List;

    .line 674
    .line 675
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    :cond_18
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 680
    .line 681
    .line 682
    move-result v7

    .line 683
    if-eqz v7, :cond_19

    .line 684
    .line 685
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v7

    .line 689
    check-cast v7, Lced;

    .line 690
    .line 691
    invoke-static {v7}, Lcvx;->c(Lced;)Z

    .line 692
    .line 693
    .line 694
    move-result v8

    .line 695
    if-eqz v8, :cond_18

    .line 696
    .line 697
    const/4 v8, 0x0

    .line 698
    invoke-virtual {v1, v4, v7, v8, v5}, Lcvx;->b(Ljava/util/List;Lced;ILjava/util/Set;)V

    .line 699
    .line 700
    .line 701
    iget-object v7, v1, Lcvx;->g:Ljava/util/List;

    .line 702
    .line 703
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 704
    .line 705
    .line 706
    move-result-object v9

    .line 707
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    goto :goto_12

    .line 711
    :cond_19
    invoke-static {v4}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    monitor-exit v6

    .line 716
    goto :goto_11

    .line 717
    :cond_1a
    invoke-interface/range {v24 .. v24}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 718
    .line 719
    .line 720
    move-result-object v7

    .line 721
    const/4 v8, 0x0

    .line 722
    const/4 v9, 0x0

    .line 723
    const/4 v10, 0x0

    .line 724
    :goto_13
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 725
    .line 726
    .line 727
    move-result v11

    .line 728
    if-eqz v11, :cond_1f

    .line 729
    .line 730
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v11

    .line 734
    check-cast v11, Lmzq;

    .line 735
    .line 736
    iget-object v12, v1, Lcvx;->e:Ljava/util/List;

    .line 737
    .line 738
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 739
    .line 740
    .line 741
    move-result v12

    .line 742
    if-lt v8, v12, :cond_1b

    .line 743
    .line 744
    goto :goto_16

    .line 745
    :cond_1b
    iget-wide v12, v11, Lmzq;->d:J

    .line 746
    .line 747
    invoke-static {v12, v13}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 748
    .line 749
    .line 750
    move-result-object v12

    .line 751
    move-object/from16 v13, v23

    .line 752
    .line 753
    invoke-virtual {v12, v13}, Lj$/time/Duration;->plus(Lj$/time/Duration;)Lj$/time/Duration;

    .line 754
    .line 755
    .line 756
    move-result-object v12

    .line 757
    :goto_14
    iget-object v14, v1, Lcvx;->e:Ljava/util/List;

    .line 758
    .line 759
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 760
    .line 761
    .line 762
    move-result v14

    .line 763
    if-ge v8, v14, :cond_1e

    .line 764
    .line 765
    iget-object v14, v1, Lcvx;->e:Ljava/util/List;

    .line 766
    .line 767
    invoke-interface {v14, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v14

    .line 771
    check-cast v14, Lced;

    .line 772
    .line 773
    iget-object v15, v14, Lced;->c:Lj$/util/Optional;

    .line 774
    .line 775
    invoke-virtual {v15}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v15

    .line 779
    check-cast v15, Lj$/time/Duration;

    .line 780
    .line 781
    invoke-virtual {v15, v12}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 782
    .line 783
    .line 784
    move-result v15

    .line 785
    if-lez v15, :cond_1c

    .line 786
    .line 787
    goto :goto_15

    .line 788
    :cond_1c
    invoke-static {v14}, Lcvx;->c(Lced;)Z

    .line 789
    .line 790
    .line 791
    move-result v15

    .line 792
    if-eqz v15, :cond_1d

    .line 793
    .line 794
    invoke-virtual {v1, v4, v14, v10, v5}, Lcvx;->b(Ljava/util/List;Lced;ILjava/util/Set;)V

    .line 795
    .line 796
    .line 797
    iget-object v14, v1, Lcvx;->g:Ljava/util/List;

    .line 798
    .line 799
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 800
    .line 801
    .line 802
    move-result-object v15

    .line 803
    invoke-interface {v14, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    :cond_1d
    add-int/lit8 v8, v8, 0x1

    .line 807
    .line 808
    goto :goto_14

    .line 809
    :cond_1e
    :goto_15
    add-int/lit8 v9, v9, 0x1

    .line 810
    .line 811
    iget-object v11, v11, Lmzq;->c:Lmoo;

    .line 812
    .line 813
    const/4 v12, 0x0

    .line 814
    invoke-interface {v11, v12}, Lmoo;->get(I)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object v11

    .line 818
    check-cast v11, Ljava/lang/String;

    .line 819
    .line 820
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 821
    .line 822
    .line 823
    move-result v11

    .line 824
    const/4 v12, 0x1

    .line 825
    add-int/2addr v11, v12

    .line 826
    add-int/2addr v10, v11

    .line 827
    invoke-static {v10, v0}, Ljava/lang/Math;->min(II)I

    .line 828
    .line 829
    .line 830
    move-result v10

    .line 831
    move-object/from16 v23, v13

    .line 832
    .line 833
    goto :goto_13

    .line 834
    :cond_1f
    :goto_16
    move-object/from16 v13, v23

    .line 835
    .line 836
    :goto_17
    iget-object v7, v1, Lcvx;->e:Ljava/util/List;

    .line 837
    .line 838
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 839
    .line 840
    .line 841
    move-result v7

    .line 842
    if-ge v8, v7, :cond_21

    .line 843
    .line 844
    iget-object v7, v1, Lcvx;->e:Ljava/util/List;

    .line 845
    .line 846
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v7

    .line 850
    check-cast v7, Lced;

    .line 851
    .line 852
    invoke-static {v7}, Lcvx;->c(Lced;)Z

    .line 853
    .line 854
    .line 855
    move-result v10

    .line 856
    if-eqz v10, :cond_20

    .line 857
    .line 858
    invoke-virtual {v1, v4, v7, v0, v5}, Lcvx;->b(Ljava/util/List;Lced;ILjava/util/Set;)V

    .line 859
    .line 860
    .line 861
    iget-object v7, v1, Lcvx;->g:Ljava/util/List;

    .line 862
    .line 863
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 864
    .line 865
    .line 866
    move-result-object v10

    .line 867
    invoke-interface {v7, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 868
    .line 869
    .line 870
    :cond_20
    add-int/lit8 v8, v8, 0x1

    .line 871
    .line 872
    goto :goto_17

    .line 873
    :cond_21
    monitor-exit v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 874
    invoke-static {v4}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    goto :goto_19

    .line 879
    :catchall_1
    move-exception v0

    .line 880
    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 881
    throw v0

    .line 882
    :cond_22
    :goto_18
    move-object/from16 v13, v23

    .line 883
    .line 884
    sget v0, Llgq;->d:I

    .line 885
    .line 886
    sget-object v0, Llmc;->a:Llgq;

    .line 887
    .line 888
    :goto_19
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 889
    .line 890
    .line 891
    move-result v4

    .line 892
    if-nez v4, :cond_23

    .line 893
    .line 894
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 895
    .line 896
    .line 897
    move-result-object v11

    .line 898
    goto :goto_1a

    .line 899
    :cond_23
    move-object/from16 v11, v19

    .line 900
    .line 901
    :goto_1a
    invoke-virtual {v1}, Lcvx;->f()Z

    .line 902
    .line 903
    .line 904
    move-result v0

    .line 905
    if-eqz v0, :cond_29

    .line 906
    .line 907
    if-nez v25, :cond_29

    .line 908
    .line 909
    invoke-interface/range {v24 .. v24}, Ljava/util/List;->isEmpty()Z

    .line 910
    .line 911
    .line 912
    move-result v0

    .line 913
    if-nez v0, :cond_29

    .line 914
    .line 915
    iget-object v0, v1, Lcvx;->d:Lcdo;

    .line 916
    .line 917
    iget-object v0, v0, Lcdo;->b:Lnce;

    .line 918
    .line 919
    iget-wide v4, v0, Lnce;->b:J

    .line 920
    .line 921
    invoke-static {v4, v5}, Llxt;->a(J)Lj$/time/Duration;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    iget-wide v4, v1, Lcvx;->l:J

    .line 926
    .line 927
    invoke-virtual {v0, v4, v5}, Lj$/time/Duration;->plusMillis(J)Lj$/time/Duration;

    .line 928
    .line 929
    .line 930
    move-result-object v0

    .line 931
    invoke-virtual {v0, v13}, Lj$/time/Duration;->equals(Ljava/lang/Object;)Z

    .line 932
    .line 933
    .line 934
    move-result v0

    .line 935
    if-eqz v0, :cond_29

    .line 936
    .line 937
    invoke-static/range {v22 .. v22}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 942
    .line 943
    invoke-virtual {v0, v4}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 944
    .line 945
    .line 946
    move-result v0

    .line 947
    if-eqz v0, :cond_29

    .line 948
    .line 949
    new-instance v0, Llgl;

    .line 950
    .line 951
    invoke-direct {v0}, Llgl;-><init>()V

    .line 952
    .line 953
    .line 954
    const/4 v4, 0x0

    .line 955
    const/4 v8, 0x0

    .line 956
    :goto_1b
    iget-object v5, v1, Lcvx;->d:Lcdo;

    .line 957
    .line 958
    iget-object v5, v5, Lcdo;->b:Lnce;

    .line 959
    .line 960
    iget-object v5, v5, Lnce;->d:Lmoo;

    .line 961
    .line 962
    invoke-interface {v5}, Lmoo;->size()I

    .line 963
    .line 964
    .line 965
    move-result v5

    .line 966
    if-ge v8, v5, :cond_28

    .line 967
    .line 968
    iget-object v5, v1, Lcvx;->d:Lcdo;

    .line 969
    .line 970
    if-ltz v8, :cond_25

    .line 971
    .line 972
    iget-object v6, v5, Lcdo;->b:Lnce;

    .line 973
    .line 974
    iget-object v6, v6, Lnce;->d:Lmoo;

    .line 975
    .line 976
    invoke-interface {v6}, Lmoo;->size()I

    .line 977
    .line 978
    .line 979
    move-result v6

    .line 980
    if-ge v8, v6, :cond_25

    .line 981
    .line 982
    const/4 v6, 0x0

    .line 983
    const/4 v7, 0x0

    .line 984
    :goto_1c
    iget-object v9, v5, Lcdo;->b:Lnce;

    .line 985
    .line 986
    iget-object v9, v9, Lnce;->d:Lmoo;

    .line 987
    .line 988
    invoke-interface {v9, v8}, Lmoo;->get(I)Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v9

    .line 992
    check-cast v9, Lncd;

    .line 993
    .line 994
    iget-object v9, v9, Lncd;->d:Lmoo;

    .line 995
    .line 996
    invoke-interface {v9}, Lmoo;->size()I

    .line 997
    .line 998
    .line 999
    move-result v9

    .line 1000
    if-ge v6, v9, :cond_24

    .line 1001
    .line 1002
    iget-object v9, v5, Lcdo;->b:Lnce;

    .line 1003
    .line 1004
    iget-object v9, v9, Lnce;->d:Lmoo;

    .line 1005
    .line 1006
    invoke-interface {v9, v8}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v9

    .line 1010
    check-cast v9, Lncd;

    .line 1011
    .line 1012
    iget-object v9, v9, Lncd;->d:Lmoo;

    .line 1013
    .line 1014
    invoke-interface {v9, v6}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v9

    .line 1018
    check-cast v9, Ljava/lang/String;

    .line 1019
    .line 1020
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 1021
    .line 1022
    .line 1023
    move-result v9

    .line 1024
    const/4 v10, 0x1

    .line 1025
    add-int/2addr v9, v10

    .line 1026
    add-int/2addr v7, v9

    .line 1027
    add-int/lit8 v6, v6, 0x1

    .line 1028
    .line 1029
    goto :goto_1c

    .line 1030
    :cond_24
    add-int/lit8 v5, v7, -0x1

    .line 1031
    .line 1032
    goto :goto_1d

    .line 1033
    :cond_25
    const/4 v5, 0x0

    .line 1034
    :goto_1d
    add-int v6, v4, v5

    .line 1035
    .line 1036
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1037
    .line 1038
    .line 1039
    move-result v7

    .line 1040
    if-le v6, v7, :cond_26

    .line 1041
    .line 1042
    sget-object v5, Lcvx;->a:Llph;

    .line 1043
    .line 1044
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v5

    .line 1048
    check-cast v5, Llpe;

    .line 1049
    .line 1050
    const-string v7, "TimelineFuser.java"

    .line 1051
    .line 1052
    const-string v9, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 1053
    .line 1054
    const-string v10, "getStyledFusedResult"

    .line 1055
    .line 1056
    const/16 v12, 0x195

    .line 1057
    .line 1058
    invoke-interface {v5, v9, v10, v12, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v5

    .line 1062
    move-object/from16 v22, v5

    .line 1063
    .line 1064
    check-cast v22, Llpe;

    .line 1065
    .line 1066
    iget-object v5, v1, Lcvx;->d:Lcdo;

    .line 1067
    .line 1068
    invoke-virtual {v5, v8}, Lcdo;->c(I)F

    .line 1069
    .line 1070
    .line 1071
    move-result v5

    .line 1072
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v24

    .line 1076
    invoke-virtual {v1}, Lcvx;->a()F

    .line 1077
    .line 1078
    .line 1079
    move-result v5

    .line 1080
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v25

    .line 1084
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v26

    .line 1088
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v27

    .line 1092
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1093
    .line 1094
    .line 1095
    move-result v5

    .line 1096
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v28

    .line 1100
    const-string v23, "[EC-DEBUG]: arousal: %f, threshold: %f, segment=[%d,%d], out of index with asrText.length() = %d"

    .line 1101
    .line 1102
    invoke-interface/range {v22 .. v28}, Llpe;->M(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1103
    .line 1104
    .line 1105
    goto :goto_1e

    .line 1106
    :cond_26
    sget-object v7, Lcvx;->a:Llph;

    .line 1107
    .line 1108
    invoke-virtual {v7}, Llns;->e()Lloq;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v7

    .line 1112
    check-cast v7, Llpe;

    .line 1113
    .line 1114
    const-string v9, "TimelineFuser.java"

    .line 1115
    .line 1116
    const-string v10, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 1117
    .line 1118
    const-string v12, "getStyledFusedResult"

    .line 1119
    .line 1120
    const/16 v13, 0x19f

    .line 1121
    .line 1122
    invoke-interface {v7, v10, v12, v13, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v7

    .line 1126
    move-object/from16 v22, v7

    .line 1127
    .line 1128
    check-cast v22, Llpe;

    .line 1129
    .line 1130
    iget-object v7, v1, Lcvx;->d:Lcdo;

    .line 1131
    .line 1132
    invoke-virtual {v7, v8}, Lcdo;->c(I)F

    .line 1133
    .line 1134
    .line 1135
    move-result v7

    .line 1136
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v24

    .line 1140
    invoke-virtual {v1}, Lcvx;->a()F

    .line 1141
    .line 1142
    .line 1143
    move-result v7

    .line 1144
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v25

    .line 1148
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v26

    .line 1152
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v27

    .line 1156
    invoke-virtual {v2, v4, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v28

    .line 1160
    const-string v23, "[EC-DEBUG]: arousal: %f, threshold: %f, segment=[%d,%d], string = %s"

    .line 1161
    .line 1162
    invoke-interface/range {v22 .. v28}, Llpe;->M(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1163
    .line 1164
    .line 1165
    iget-object v7, v1, Lcvx;->d:Lcdo;

    .line 1166
    .line 1167
    invoke-virtual {v7, v8}, Lcdo;->c(I)F

    .line 1168
    .line 1169
    .line 1170
    move-result v7

    .line 1171
    invoke-virtual {v1}, Lcvx;->a()F

    .line 1172
    .line 1173
    .line 1174
    move-result v9

    .line 1175
    cmpl-float v7, v7, v9

    .line 1176
    .line 1177
    if-ltz v7, :cond_27

    .line 1178
    .line 1179
    new-instance v7, Lchd;

    .line 1180
    .line 1181
    invoke-direct {v7, v4, v6}, Lchd;-><init>(II)V

    .line 1182
    .line 1183
    .line 1184
    invoke-virtual {v0, v7}, Llgl;->h(Ljava/lang/Object;)V

    .line 1185
    .line 1186
    .line 1187
    :cond_27
    add-int/lit8 v5, v5, 0x1

    .line 1188
    .line 1189
    add-int/2addr v4, v5

    .line 1190
    :goto_1e
    add-int/lit8 v8, v8, 0x1

    .line 1191
    .line 1192
    goto/16 :goto_1b

    .line 1193
    .line 1194
    :cond_28
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v5

    .line 1198
    invoke-virtual {v5}, Llgq;->isEmpty()Z

    .line 1199
    .line 1200
    .line 1201
    move-result v5

    .line 1202
    if-nez v5, :cond_29

    .line 1203
    .line 1204
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1205
    .line 1206
    .line 1207
    move-result v5

    .line 1208
    add-int/lit8 v4, v4, -0x1

    .line 1209
    .line 1210
    if-ne v5, v4, :cond_29

    .line 1211
    .line 1212
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v10

    .line 1220
    goto :goto_1f

    .line 1221
    :cond_29
    move-object/from16 v10, v16

    .line 1222
    .line 1223
    :goto_1f
    new-instance v0, Lcvv;

    .line 1224
    .line 1225
    invoke-direct {v0, v2, v11, v10}, Lcvv;-><init>(Ljava/lang/String;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 1226
    .line 1227
    .line 1228
    if-eqz v21, :cond_2a

    .line 1229
    .line 1230
    iget-object v2, v1, Lcvx;->j:Ljava/lang/Object;

    .line 1231
    .line 1232
    monitor-enter v2

    .line 1233
    :try_start_4
    iget-object v4, v1, Lcvx;->e:Ljava/util/List;

    .line 1234
    .line 1235
    sget-object v5, Lcvx;->b:Lj$/time/Duration;

    .line 1236
    .line 1237
    invoke-virtual {v3, v5}, Lj$/time/Duration;->plus(Lj$/time/Duration;)Lj$/time/Duration;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v3

    .line 1241
    invoke-static {v4, v3}, Lcvx;->h(Ljava/util/List;Lj$/time/Duration;)V

    .line 1242
    .line 1243
    .line 1244
    iget-object v3, v1, Lcvx;->g:Ljava/util/List;

    .line 1245
    .line 1246
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 1247
    .line 1248
    .line 1249
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1250
    sget-object v2, Lmzz;->a:Lmzz;

    .line 1251
    .line 1252
    iput-object v2, v1, Lcvx;->c:Lmzz;

    .line 1253
    .line 1254
    goto :goto_20

    .line 1255
    :catchall_2
    move-exception v0

    .line 1256
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1257
    throw v0

    .line 1258
    :cond_2a
    :goto_20
    move-object v1, v0

    .line 1259
    :goto_21
    iget-object v0, v1, Lcvv;->b:Lj$/util/Optional;

    .line 1260
    .line 1261
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 1262
    .line 1263
    .line 1264
    move-result v0

    .line 1265
    if-nez v0, :cond_31

    .line 1266
    .line 1267
    iget-object v0, v1, Lcvv;->b:Lj$/util/Optional;

    .line 1268
    .line 1269
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v0

    .line 1273
    check-cast v0, Llgq;

    .line 1274
    .line 1275
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 1276
    .line 1277
    .line 1278
    move-result v0

    .line 1279
    if-eqz v0, :cond_2b

    .line 1280
    .line 1281
    goto/16 :goto_23

    .line 1282
    .line 1283
    :cond_2b
    iget-object v0, v1, Lcvv;->b:Lj$/util/Optional;

    .line 1284
    .line 1285
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 1286
    .line 1287
    .line 1288
    move-result v2

    .line 1289
    if-eqz v2, :cond_2c

    .line 1290
    .line 1291
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v0

    .line 1295
    goto :goto_22

    .line 1296
    :cond_2c
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v2

    .line 1300
    check-cast v2, Llgq;

    .line 1301
    .line 1302
    invoke-virtual {v2}, Llgq;->size()I

    .line 1303
    .line 1304
    .line 1305
    move-result v2

    .line 1306
    if-eqz v2, :cond_2f

    .line 1307
    .line 1308
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v3

    .line 1312
    check-cast v3, Llgq;

    .line 1313
    .line 1314
    const/4 v4, 0x0

    .line 1315
    invoke-virtual {v3, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v3

    .line 1319
    check-cast v3, Lcht;

    .line 1320
    .line 1321
    iget v3, v3, Lcht;->b:I

    .line 1322
    .line 1323
    if-nez v3, :cond_2f

    .line 1324
    .line 1325
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v3

    .line 1329
    check-cast v3, Llgq;

    .line 1330
    .line 1331
    invoke-virtual {v3, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v3

    .line 1335
    check-cast v3, Lcht;

    .line 1336
    .line 1337
    iget-object v3, v3, Lcht;->a:Lchz;

    .line 1338
    .line 1339
    move-object/from16 v4, p0

    .line 1340
    .line 1341
    iget-object v4, v4, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 1342
    .line 1343
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v4

    .line 1347
    invoke-virtual {v3, v4}, Lchz;->equals(Ljava/lang/Object;)Z

    .line 1348
    .line 1349
    .line 1350
    move-result v3

    .line 1351
    if-nez v3, :cond_2d

    .line 1352
    .line 1353
    goto :goto_22

    .line 1354
    :cond_2d
    const/4 v3, 0x1

    .line 1355
    if-ne v2, v3, :cond_2e

    .line 1356
    .line 1357
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v0

    .line 1361
    goto :goto_22

    .line 1362
    :cond_2e
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v0

    .line 1366
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v0

    .line 1370
    const-wide/16 v2, 0x1

    .line 1371
    .line 1372
    invoke-interface {v0, v2, v3}, Lj$/util/stream/Stream;->skip(J)Lj$/util/stream/Stream;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v0

    .line 1376
    sget-object v2, Lled;->a:Lj$/util/stream/Collector;

    .line 1377
    .line 1378
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v0

    .line 1382
    check-cast v0, Llgq;

    .line 1383
    .line 1384
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    :cond_2f
    :goto_22
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1389
    .line 1390
    .line 1391
    move-result v2

    .line 1392
    if-eqz v2, :cond_30

    .line 1393
    .line 1394
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v2

    .line 1398
    check-cast v2, Llgq;

    .line 1399
    .line 1400
    invoke-virtual {v2}, Llgq;->size()I

    .line 1401
    .line 1402
    .line 1403
    move-result v2

    .line 1404
    iget-object v3, v1, Lcvv;->b:Lj$/util/Optional;

    .line 1405
    .line 1406
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1407
    .line 1408
    .line 1409
    move-result-object v3

    .line 1410
    check-cast v3, Llgq;

    .line 1411
    .line 1412
    invoke-virtual {v3}, Llgq;->size()I

    .line 1413
    .line 1414
    .line 1415
    move-result v3

    .line 1416
    if-eq v2, v3, :cond_31

    .line 1417
    .line 1418
    :cond_30
    iget-object v2, v1, Lcvv;->a:Ljava/lang/String;

    .line 1419
    .line 1420
    iget-object v1, v1, Lcvv;->c:Lj$/util/Optional;

    .line 1421
    .line 1422
    new-instance v3, Lcvv;

    .line 1423
    .line 1424
    invoke-direct {v3, v2, v0, v1}, Lcvv;-><init>(Ljava/lang/String;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 1425
    .line 1426
    .line 1427
    return-object v3

    .line 1428
    :cond_31
    :goto_23
    return-object v1
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
.end method

.method private static m(Lmzz;JJ)Lmzz;
    .locals 6

    .line 1
    sub-long/2addr p1, p3

    .line 2
    const-wide/16 p3, 0x0

    .line 3
    .line 4
    cmp-long p3, p1, p3

    .line 5
    .line 6
    if-eqz p3, :cond_13

    .line 7
    .line 8
    iget p3, p0, Lmzz;->b:I

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    if-ne p3, p4, :cond_0

    .line 12
    .line 13
    move v0, p4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    const/4 v1, 0x2

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p3, p0, Lmzz;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p3, Lmzk;

    .line 22
    .line 23
    iget-object p3, p3, Lmzk;->f:Lnaf;

    .line 24
    .line 25
    if-nez p3, :cond_3

    .line 26
    .line 27
    sget-object p3, Lnaf;->a:Lnaf;

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    if-ne p3, v1, :cond_2

    .line 31
    .line 32
    iget-object p3, p0, Lmzz;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p3, Lmzw;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    sget-object p3, Lmzw;->a:Lmzw;

    .line 38
    .line 39
    :goto_1
    iget-object p3, p3, Lmzw;->e:Lnaf;

    .line 40
    .line 41
    if-nez p3, :cond_3

    .line 42
    .line 43
    sget-object p3, Lnaf;->a:Lnaf;

    .line 44
    .line 45
    :cond_3
    :goto_2
    const-wide/16 v2, 0x3e8

    .line 46
    .line 47
    mul-long/2addr p1, v2

    .line 48
    iget-wide v2, p3, Lnaf;->c:J

    .line 49
    .line 50
    add-long/2addr v2, p1

    .line 51
    iget-wide v4, p3, Lnaf;->d:J

    .line 52
    .line 53
    add-long/2addr v4, p1

    .line 54
    invoke-virtual {p0}, Lmnz;->toBuilder()Lmns;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lmnu;

    .line 59
    .line 60
    if-eqz v0, :cond_b

    .line 61
    .line 62
    iget p2, p0, Lmzz;->b:I

    .line 63
    .line 64
    if-ne p2, p4, :cond_4

    .line 65
    .line 66
    iget-object p2, p0, Lmzz;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p2, Lmzk;

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    sget-object p2, Lmzk;->a:Lmzk;

    .line 72
    .line 73
    :goto_3
    invoke-virtual {p2}, Lmnz;->toBuilder()Lmns;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    check-cast p2, Lmnu;

    .line 78
    .line 79
    iget p3, p0, Lmzz;->b:I

    .line 80
    .line 81
    if-ne p3, p4, :cond_5

    .line 82
    .line 83
    iget-object p0, p0, Lmzz;->c:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p0, Lmzk;

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    sget-object p0, Lmzk;->a:Lmzk;

    .line 89
    .line 90
    :goto_4
    iget-object p0, p0, Lmzk;->f:Lnaf;

    .line 91
    .line 92
    if-nez p0, :cond_6

    .line 93
    .line 94
    sget-object p0, Lnaf;->a:Lnaf;

    .line 95
    .line 96
    :cond_6
    invoke-virtual {p0}, Lmnz;->toBuilder()Lmns;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 101
    .line 102
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    if-nez p3, :cond_7

    .line 107
    .line 108
    invoke-virtual {p0}, Lmns;->o()V

    .line 109
    .line 110
    .line 111
    :cond_7
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 112
    .line 113
    move-object v0, p3

    .line 114
    check-cast v0, Lnaf;

    .line 115
    .line 116
    iget v1, v0, Lnaf;->b:I

    .line 117
    .line 118
    or-int/lit8 v1, v1, 0x4

    .line 119
    .line 120
    iput v1, v0, Lnaf;->b:I

    .line 121
    .line 122
    iput-wide v2, v0, Lnaf;->c:J

    .line 123
    .line 124
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 125
    .line 126
    .line 127
    move-result p3

    .line 128
    if-nez p3, :cond_8

    .line 129
    .line 130
    invoke-virtual {p0}, Lmns;->o()V

    .line 131
    .line 132
    .line 133
    :cond_8
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 134
    .line 135
    check-cast p3, Lnaf;

    .line 136
    .line 137
    iget v0, p3, Lnaf;->b:I

    .line 138
    .line 139
    or-int/lit8 v0, v0, 0x10

    .line 140
    .line 141
    iput v0, p3, Lnaf;->b:I

    .line 142
    .line 143
    iput-wide v4, p3, Lnaf;->d:J

    .line 144
    .line 145
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Lnaf;

    .line 150
    .line 151
    iget-object p3, p2, Lmns;->b:Lmnz;

    .line 152
    .line 153
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 154
    .line 155
    .line 156
    move-result p3

    .line 157
    if-nez p3, :cond_9

    .line 158
    .line 159
    invoke-virtual {p2}, Lmns;->o()V

    .line 160
    .line 161
    .line 162
    :cond_9
    iget-object p3, p2, Lmnu;->b:Lmnz;

    .line 163
    .line 164
    check-cast p3, Lmzk;

    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    iput-object p0, p3, Lmzk;->f:Lnaf;

    .line 170
    .line 171
    iget p0, p3, Lmzk;->b:I

    .line 172
    .line 173
    or-int/lit16 p0, p0, 0x80

    .line 174
    .line 175
    iput p0, p3, Lmzk;->b:I

    .line 176
    .line 177
    invoke-virtual {p2}, Lmns;->j()Lmnz;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    check-cast p0, Lmzk;

    .line 182
    .line 183
    iget-object p2, p1, Lmns;->b:Lmnz;

    .line 184
    .line 185
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    if-nez p2, :cond_a

    .line 190
    .line 191
    invoke-virtual {p1}, Lmns;->o()V

    .line 192
    .line 193
    .line 194
    :cond_a
    iget-object p2, p1, Lmnu;->b:Lmnz;

    .line 195
    .line 196
    check-cast p2, Lmzz;

    .line 197
    .line 198
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    iput-object p0, p2, Lmzz;->c:Ljava/lang/Object;

    .line 202
    .line 203
    iput p4, p2, Lmzz;->b:I

    .line 204
    .line 205
    goto/16 :goto_7

    .line 206
    .line 207
    :cond_b
    iget p2, p0, Lmzz;->b:I

    .line 208
    .line 209
    if-ne p2, v1, :cond_c

    .line 210
    .line 211
    iget-object p2, p0, Lmzz;->c:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast p2, Lmzw;

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_c
    sget-object p2, Lmzw;->a:Lmzw;

    .line 217
    .line 218
    :goto_5
    invoke-virtual {p2}, Lmnz;->toBuilder()Lmns;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    check-cast p2, Lmnu;

    .line 223
    .line 224
    iget p3, p0, Lmzz;->b:I

    .line 225
    .line 226
    if-ne p3, v1, :cond_d

    .line 227
    .line 228
    iget-object p0, p0, Lmzz;->c:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast p0, Lmzw;

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_d
    sget-object p0, Lmzw;->a:Lmzw;

    .line 234
    .line 235
    :goto_6
    iget-object p0, p0, Lmzw;->e:Lnaf;

    .line 236
    .line 237
    if-nez p0, :cond_e

    .line 238
    .line 239
    sget-object p0, Lnaf;->a:Lnaf;

    .line 240
    .line 241
    :cond_e
    invoke-virtual {p0}, Lmnz;->toBuilder()Lmns;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 246
    .line 247
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 248
    .line 249
    .line 250
    move-result p3

    .line 251
    if-nez p3, :cond_f

    .line 252
    .line 253
    invoke-virtual {p0}, Lmns;->o()V

    .line 254
    .line 255
    .line 256
    :cond_f
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 257
    .line 258
    move-object p4, p3

    .line 259
    check-cast p4, Lnaf;

    .line 260
    .line 261
    iget v0, p4, Lnaf;->b:I

    .line 262
    .line 263
    or-int/lit8 v0, v0, 0x4

    .line 264
    .line 265
    iput v0, p4, Lnaf;->b:I

    .line 266
    .line 267
    iput-wide v2, p4, Lnaf;->c:J

    .line 268
    .line 269
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 270
    .line 271
    .line 272
    move-result p3

    .line 273
    if-nez p3, :cond_10

    .line 274
    .line 275
    invoke-virtual {p0}, Lmns;->o()V

    .line 276
    .line 277
    .line 278
    :cond_10
    iget-object p3, p0, Lmns;->b:Lmnz;

    .line 279
    .line 280
    check-cast p3, Lnaf;

    .line 281
    .line 282
    iget p4, p3, Lnaf;->b:I

    .line 283
    .line 284
    or-int/lit8 p4, p4, 0x10

    .line 285
    .line 286
    iput p4, p3, Lnaf;->b:I

    .line 287
    .line 288
    iput-wide v4, p3, Lnaf;->d:J

    .line 289
    .line 290
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    check-cast p0, Lnaf;

    .line 295
    .line 296
    iget-object p3, p2, Lmns;->b:Lmnz;

    .line 297
    .line 298
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 299
    .line 300
    .line 301
    move-result p3

    .line 302
    if-nez p3, :cond_11

    .line 303
    .line 304
    invoke-virtual {p2}, Lmns;->o()V

    .line 305
    .line 306
    .line 307
    :cond_11
    iget-object p3, p2, Lmnu;->b:Lmnz;

    .line 308
    .line 309
    check-cast p3, Lmzw;

    .line 310
    .line 311
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    .line 313
    .line 314
    iput-object p0, p3, Lmzw;->e:Lnaf;

    .line 315
    .line 316
    iget p0, p3, Lmzw;->b:I

    .line 317
    .line 318
    or-int/2addr p0, v1

    .line 319
    iput p0, p3, Lmzw;->b:I

    .line 320
    .line 321
    invoke-virtual {p2}, Lmns;->j()Lmnz;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    check-cast p0, Lmzw;

    .line 326
    .line 327
    iget-object p2, p1, Lmns;->b:Lmnz;

    .line 328
    .line 329
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 330
    .line 331
    .line 332
    move-result p2

    .line 333
    if-nez p2, :cond_12

    .line 334
    .line 335
    invoke-virtual {p1}, Lmns;->o()V

    .line 336
    .line 337
    .line 338
    :cond_12
    iget-object p2, p1, Lmnu;->b:Lmnz;

    .line 339
    .line 340
    check-cast p2, Lmzz;

    .line 341
    .line 342
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    iput-object p0, p2, Lmzz;->c:Ljava/lang/Object;

    .line 346
    .line 347
    iput v1, p2, Lmzz;->b:I

    .line 348
    .line 349
    :goto_7
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    check-cast p0, Lmzz;

    .line 354
    .line 355
    :cond_13
    return-object p0
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method private final n(ILjava/lang/String;ZLcvv;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcux;->C:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {}, Lchu;->h()Lcho;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v4, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    move v4, v3

    .line 24
    :goto_1
    invoke-virtual {v1, v4}, Lcho;->d(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p2}, Lcho;->e(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcho;->f(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcux;->j()Ljava/util/Locale;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v1, p1}, Lcho;->g(Lj$/util/Optional;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p4, Lcvv;->c:Lj$/util/Optional;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Lcho;->c(Lj$/util/Optional;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p4, Lcvv;->b:Lj$/util/Optional;

    .line 50
    .line 51
    iput-object p1, v1, Lcho;->a:Lj$/util/Optional;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcho;->b()Lchp;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v1, p0, Lcux;->N:Liru;

    .line 58
    .line 59
    invoke-virtual {v1, p1}, Liru;->c(Lchu;)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    xor-int/lit8 v4, p3, 0x1

    .line 64
    .line 65
    const/4 v5, 0x2

    .line 66
    if-ne v1, v5, :cond_6

    .line 67
    .line 68
    iget-object v1, p0, Lcux;->y:Lcuh;

    .line 69
    .line 70
    invoke-interface {v1, p1}, Lcuh;->a(Lchu;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcux;->c:Lcji;

    .line 74
    .line 75
    invoke-interface {p1}, Lcji;->O()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    iget-object p1, p0, Lcux;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 82
    .line 83
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iget-object v1, p4, Lcvv;->b:Lj$/util/Optional;

    .line 95
    .line 96
    if-eqz p3, :cond_2

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    const/4 v6, 0x0

    .line 104
    if-eqz v5, :cond_3

    .line 105
    .line 106
    iget-object p1, p0, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 107
    .line 108
    invoke-virtual {p1, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    check-cast v5, Llgq;

    .line 117
    .line 118
    invoke-virtual {v5}, Llgq;->size()I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    add-int/lit8 v5, v5, -0x1

    .line 127
    .line 128
    check-cast v7, Llgq;

    .line 129
    .line 130
    invoke-virtual {v7, v5}, Llgq;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    check-cast v7, Lcht;

    .line 135
    .line 136
    iget v7, v7, Lcht;->b:I

    .line 137
    .line 138
    if-eq v7, p1, :cond_4

    .line 139
    .line 140
    iget-object p1, p0, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 141
    .line 142
    invoke-virtual {p1, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_4
    iget-object p1, p0, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 147
    .line 148
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Llgq;

    .line 153
    .line 154
    invoke-virtual {v1, v5}, Llgq;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Lcht;

    .line 159
    .line 160
    iget-object v1, v1, Lcht;->a:Lchz;

    .line 161
    .line 162
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    :goto_2
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iput-object p1, p0, Lcux;->I:Lj$/util/Optional;

    .line 170
    .line 171
    if-nez v0, :cond_6

    .line 172
    .line 173
    if-nez p3, :cond_6

    .line 174
    .line 175
    iget p1, p0, Lcux;->p:I

    .line 176
    .line 177
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result p2

    .line 181
    add-int/2addr p1, p2

    .line 182
    iput p1, p0, Lcux;->p:I

    .line 183
    .line 184
    iget-object p1, p4, Lcvv;->b:Lj$/util/Optional;

    .line 185
    .line 186
    new-instance p2, Lcup;

    .line 187
    .line 188
    invoke-direct {p2, p0, v3}, Lcup;-><init>(Lcux;I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, p2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p4, Lcvv;->c:Lj$/util/Optional;

    .line 195
    .line 196
    new-instance p2, Lcup;

    .line 197
    .line 198
    invoke-direct {p2, p0, v2}, Lcup;-><init>(Lcux;I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, p2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 202
    .line 203
    .line 204
    :cond_6
    iput-boolean v4, p0, Lcux;->L:Z

    .line 205
    .line 206
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method private final o(Ljava/util/Locale;Z)V
    .locals 2

    .line 1
    new-instance v0, Lcut;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lcut;-><init>(Lcux;Ljava/lang/Object;ZI)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcux;->h:Lmaq;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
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

.method private final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcux;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcux;->c:Lcji;

    .line 10
    .line 11
    invoke-interface {v0}, Lcji;->ag()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcux;->A:Lcvx;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcvx;->g()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/util/Locale;

    .line 40
    .line 41
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_0
    const/4 p0, 0x0

    .line 52
    return p0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method public final a(Ldyz;Lmzz;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Ldyz;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    iget-boolean v4, v1, Lcux;->L:Z

    .line 16
    .line 17
    if-nez v4, :cond_f

    .line 18
    .line 19
    :cond_0
    iget-object v4, v1, Lcux;->d:Lcvb;

    .line 20
    .line 21
    iget-object v5, v4, Lcvb;->e:Lcuz;

    .line 22
    .line 23
    iget-object v5, v5, Lcuz;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const-string v6, "update"

    .line 30
    .line 31
    const-string v7, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine"

    .line 32
    .line 33
    const-string v8, "CaptionsModelsStateMachine.java"

    .line 34
    .line 35
    if-eqz v5, :cond_10

    .line 36
    .line 37
    iget-object v5, v0, Ldyz;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_1

    .line 44
    .line 45
    iget-object v5, v4, Lcvb;->i:Lchx;

    .line 46
    .line 47
    invoke-virtual {v5}, Lchx;->d()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-boolean v5, v0, Ldyz;->b:Z

    .line 51
    .line 52
    const/4 v9, 0x1

    .line 53
    xor-int/2addr v5, v9

    .line 54
    iput-boolean v5, v4, Lcvb;->g:Z

    .line 55
    .line 56
    iget-boolean v5, v0, Ldyz;->b:Z

    .line 57
    .line 58
    if-nez v5, :cond_2

    .line 59
    .line 60
    iget-boolean v5, v4, Lcvb;->f:Z

    .line 61
    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    sget-object v5, Lcvb;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {v5}, Llns;->f()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Llpe;

    .line 71
    .line 72
    const/16 v10, 0x62

    .line 73
    .line 74
    invoke-interface {v5, v7, v6, v10, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Llpe;

    .line 79
    .line 80
    iget-object v6, v4, Lcvb;->b:Lcji;

    .line 81
    .line 82
    const-string v7, "Forcing ASR restart (final event observed following the %d minutes timeout)"

    .line 83
    .line 84
    invoke-interface {v6}, Lcji;->k()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    invoke-interface {v5, v7, v6}, Llpe;->t(Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    iget-object v5, v4, Lcvb;->e:Lcuz;

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Lcvb;->d(Lcuz;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    sget-object v4, Lcux;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, Llpe;

    .line 103
    .line 104
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 105
    .line 106
    const/4 v7, 0x2

    .line 107
    invoke-interface {v5, v7, v6}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Llpe;

    .line 112
    .line 113
    const/16 v6, 0xdf

    .line 114
    .line 115
    const-string v8, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 116
    .line 117
    const-string v10, "onAsrResult"

    .line 118
    .line 119
    const-string v11, "CaptionsEventFuserImpl.java"

    .line 120
    .line 121
    invoke-interface {v5, v8, v10, v6, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    check-cast v5, Llpe;

    .line 126
    .line 127
    const-string v6, "onAsrResult(): receive ASR result in EC flow"

    .line 128
    .line 129
    invoke-interface {v5, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    iget-object v5, v0, Ldyz;->c:Lj$/util/Optional;

    .line 133
    .line 134
    invoke-virtual {v5}, Lj$/util/Optional;->isPresent()Z

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    check-cast v6, Ljava/lang/Long;

    .line 142
    .line 143
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 144
    .line 145
    .line 146
    move-result-wide v12

    .line 147
    const-wide/16 v14, 0x1388

    .line 148
    .line 149
    cmp-long v6, v12, v14

    .line 150
    .line 151
    if-ltz v6, :cond_3

    .line 152
    .line 153
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    check-cast v6, Llpe;

    .line 158
    .line 159
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 160
    .line 161
    invoke-interface {v6, v7, v12}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Llpe;

    .line 166
    .line 167
    const/16 v12, 0xe4

    .line 168
    .line 169
    invoke-interface {v6, v8, v10, v12, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    check-cast v6, Llpe;

    .line 174
    .line 175
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    const-string v13, "onAsrResult(): ASR latency %d millis exceeded the limit"

    .line 180
    .line 181
    invoke-interface {v6, v13, v12}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_3
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    check-cast v6, Llpe;

    .line 189
    .line 190
    const/16 v12, 0xe7

    .line 191
    .line 192
    invoke-interface {v6, v8, v10, v12, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    check-cast v6, Llpe;

    .line 197
    .line 198
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v12

    .line 202
    const-string v13, "onAsrResult(): detected ASR latency of: %d millis"

    .line 203
    .line 204
    invoke-interface {v6, v13, v12}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    iget-object v6, v1, Lcux;->C:Lj$/util/Optional;

    .line 208
    .line 209
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z

    .line 210
    .line 211
    .line 212
    iget-wide v12, v1, Lcux;->t:J

    .line 213
    .line 214
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    check-cast v5, Ljava/lang/Long;

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 221
    .line 222
    .line 223
    move-result-wide v5

    .line 224
    add-long/2addr v12, v5

    .line 225
    iput-wide v12, v1, Lcux;->t:J

    .line 226
    .line 227
    iget v5, v1, Lcux;->q:I

    .line 228
    .line 229
    add-int/2addr v5, v9

    .line 230
    iput v5, v1, Lcux;->q:I

    .line 231
    .line 232
    iget-object v5, v2, Lmzz;->f:Ljava/lang/String;

    .line 233
    .line 234
    iget-object v6, v1, Lcux;->c:Lcji;

    .line 235
    .line 236
    invoke-interface {v6}, Lcji;->O()Z

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    if-eqz v6, :cond_9

    .line 241
    .line 242
    iget-object v6, v1, Lcux;->A:Lcvx;

    .line 243
    .line 244
    invoke-virtual {v6}, Lcvx;->f()Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-eqz v6, :cond_9

    .line 249
    .line 250
    iget-object v6, v1, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 251
    .line 252
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    if-nez v6, :cond_9

    .line 257
    .line 258
    iget-object v6, v1, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 259
    .line 260
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    check-cast v6, Ljava/util/Locale;

    .line 265
    .line 266
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 267
    .line 268
    invoke-virtual {v6, v12}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v6

    .line 272
    if-eqz v6, :cond_9

    .line 273
    .line 274
    invoke-static {v5}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 279
    .line 280
    invoke-virtual {v5, v6}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    if-eqz v5, :cond_9

    .line 285
    .line 286
    iget-object v5, v1, Lcux;->A:Lcvx;

    .line 287
    .line 288
    iget-wide v12, v5, Lcvx;->k:J

    .line 289
    .line 290
    iget-wide v5, v5, Lcvx;->l:J

    .line 291
    .line 292
    invoke-static {v2, v12, v13, v5, v6}, Lcux;->m(Lmzz;JJ)Lmzz;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    iget v6, v5, Lmzz;->b:I

    .line 297
    .line 298
    const-wide/16 v12, 0x0

    .line 299
    .line 300
    if-ne v6, v9, :cond_5

    .line 301
    .line 302
    iget-object v6, v5, Lmzz;->c:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v6, Lmzk;

    .line 305
    .line 306
    iget-object v6, v6, Lmzk;->f:Lnaf;

    .line 307
    .line 308
    if-nez v6, :cond_4

    .line 309
    .line 310
    sget-object v6, Lnaf;->a:Lnaf;

    .line 311
    .line 312
    :cond_4
    iget-wide v6, v6, Lnaf;->c:J

    .line 313
    .line 314
    cmp-long v6, v6, v12

    .line 315
    .line 316
    if-gez v6, :cond_8

    .line 317
    .line 318
    goto :goto_1

    .line 319
    :cond_5
    if-ne v6, v7, :cond_6

    .line 320
    .line 321
    iget-object v6, v5, Lmzz;->c:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v6, Lmzw;

    .line 324
    .line 325
    goto :goto_0

    .line 326
    :cond_6
    sget-object v6, Lmzw;->a:Lmzw;

    .line 327
    .line 328
    :goto_0
    iget-object v6, v6, Lmzw;->e:Lnaf;

    .line 329
    .line 330
    if-nez v6, :cond_7

    .line 331
    .line 332
    sget-object v6, Lnaf;->a:Lnaf;

    .line 333
    .line 334
    :cond_7
    iget-wide v6, v6, Lnaf;->c:J

    .line 335
    .line 336
    cmp-long v6, v6, v12

    .line 337
    .line 338
    if-ltz v6, :cond_9

    .line 339
    .line 340
    :cond_8
    iget-object v1, v1, Lcux;->w:Lj$/util/Optional;

    .line 341
    .line 342
    new-instance v2, Lcur;

    .line 343
    .line 344
    invoke-direct {v2, v0, v5, v9}, Lcur;-><init>(Ldyz;Lmzz;I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :cond_9
    :goto_1
    iget-boolean v5, v0, Ldyz;->b:Z

    .line 352
    .line 353
    iget-object v6, v0, Ldyz;->a:Ljava/lang/String;

    .line 354
    .line 355
    iget-object v0, v1, Lcux;->v:Lj$/util/Optional;

    .line 356
    .line 357
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_a

    .line 362
    .line 363
    :try_start_0
    iget-object v0, v1, Lcux;->v:Lj$/util/Optional;

    .line 364
    .line 365
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-interface {v0, v6, v5}, Lcqn;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 373
    goto :goto_3

    .line 374
    :catchall_0
    move-exception v0

    .line 375
    move-object/from16 v18, v0

    .line 376
    .line 377
    sget-object v0, Lcux;->a:Llph;

    .line 378
    .line 379
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 380
    .line 381
    .line 382
    move-result-object v12

    .line 383
    const-string v15, "onAsrResult"

    .line 384
    .line 385
    const/16 v16, 0x103

    .line 386
    .line 387
    const-string v13, "onAsrResult(): error while punctuating text"

    .line 388
    .line 389
    const-string v14, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 390
    .line 391
    const-string v17, "CaptionsEventFuserImpl.java"

    .line 392
    .line 393
    invoke-static/range {v12 .. v18}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 394
    .line 395
    .line 396
    goto :goto_3

    .line 397
    :cond_a
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    iget-object v7, v1, Lcux;->K:Lj$/util/Optional;

    .line 402
    .line 403
    invoke-virtual {v7}, Lj$/util/Optional;->isPresent()Z

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    if-eqz v7, :cond_b

    .line 408
    .line 409
    iget-object v7, v1, Lcux;->u:Lj$/util/Optional;

    .line 410
    .line 411
    invoke-virtual {v7}, Lj$/util/Optional;->isPresent()Z

    .line 412
    .line 413
    .line 414
    move-result v7

    .line 415
    if-eqz v7, :cond_b

    .line 416
    .line 417
    iget-object v7, v1, Lcux;->u:Lj$/util/Optional;

    .line 418
    .line 419
    invoke-virtual {v7}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v7

    .line 423
    iget-object v12, v1, Lcux;->K:Lj$/util/Optional;

    .line 424
    .line 425
    invoke-virtual {v12}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v12

    .line 429
    check-cast v12, Ljava/lang/String;

    .line 430
    .line 431
    check-cast v7, Lcsx;

    .line 432
    .line 433
    invoke-virtual {v7, v6, v12}, Lcsx;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    :cond_b
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    check-cast v4, Llpe;

    .line 442
    .line 443
    const/16 v7, 0x108

    .line 444
    .line 445
    invoke-interface {v4, v8, v10, v7, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    check-cast v4, Llpe;

    .line 450
    .line 451
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    invoke-static {v0, v7}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 460
    .line 461
    .line 462
    move-result-wide v12

    .line 463
    const-string v0, "onAsrResult(): Flicker reduce run duration: %s ms"

    .line 464
    .line 465
    invoke-interface {v4, v0, v12, v13}, Llpe;->u(Ljava/lang/String;J)V

    .line 466
    .line 467
    .line 468
    if-eqz v5, :cond_c

    .line 469
    .line 470
    invoke-static {v6}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    goto :goto_2

    .line 475
    :cond_c
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    :goto_2
    iput-object v0, v1, Lcux;->K:Lj$/util/Optional;

    .line 480
    .line 481
    :goto_3
    iget-object v0, v1, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 482
    .line 483
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-eqz v0, :cond_d

    .line 488
    .line 489
    iget-object v0, v1, Lcux;->h:Lmaq;

    .line 490
    .line 491
    new-instance v2, Lcut;

    .line 492
    .line 493
    invoke-direct {v2, v1, v6, v5, v9}, Lcut;-><init>(Lcux;Ljava/lang/Object;ZI)V

    .line 494
    .line 495
    .line 496
    invoke-interface {v0, v2}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 497
    .line 498
    .line 499
    goto :goto_4

    .line 500
    :cond_d
    iget-object v0, v1, Lcux;->c:Lcji;

    .line 501
    .line 502
    invoke-interface {v0}, Lcji;->O()Z

    .line 503
    .line 504
    .line 505
    move-result v0

    .line 506
    if-eqz v0, :cond_e

    .line 507
    .line 508
    iget-object v0, v1, Lcux;->A:Lcvx;

    .line 509
    .line 510
    iput-object v2, v0, Lcvx;->c:Lmzz;

    .line 511
    .line 512
    invoke-direct/range {p0 .. p0}, Lcux;->l()Lcvv;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    iget v2, v1, Lcux;->H:I

    .line 517
    .line 518
    iget-object v4, v0, Lcvv;->a:Ljava/lang/String;

    .line 519
    .line 520
    invoke-direct {v1, v2, v4, v5, v0}, Lcux;->n(ILjava/lang/String;ZLcvv;)V

    .line 521
    .line 522
    .line 523
    goto :goto_4

    .line 524
    :cond_e
    iget v0, v1, Lcux;->H:I

    .line 525
    .line 526
    new-instance v2, Lcvv;

    .line 527
    .line 528
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 529
    .line 530
    .line 531
    move-result-object v4

    .line 532
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 533
    .line 534
    .line 535
    move-result-object v7

    .line 536
    const-string v12, ""

    .line 537
    .line 538
    invoke-direct {v2, v12, v4, v7}, Lcvv;-><init>(Ljava/lang/String;Lj$/util/Optional;Lj$/util/Optional;)V

    .line 539
    .line 540
    .line 541
    invoke-direct {v1, v0, v6, v5, v2}, Lcux;->n(ILjava/lang/String;ZLcvv;)V

    .line 542
    .line 543
    .line 544
    :goto_4
    if-nez v3, :cond_f

    .line 545
    .line 546
    if-nez v5, :cond_f

    .line 547
    .line 548
    iget v0, v1, Lcux;->H:I

    .line 549
    .line 550
    add-int/2addr v0, v9

    .line 551
    iput v0, v1, Lcux;->H:I

    .line 552
    .line 553
    sget-object v0, Lcux;->a:Llph;

    .line 554
    .line 555
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    check-cast v0, Llpe;

    .line 560
    .line 561
    const/16 v1, 0x121

    .line 562
    .line 563
    invoke-interface {v0, v8, v10, v1, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    check-cast v0, Llpe;

    .line 568
    .line 569
    const-string v1, "onAsrResult(): Final recognition event was received"

    .line 570
    .line 571
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    :cond_f
    return-void

    .line 575
    :cond_10
    sget-object v0, Lcvb;->a:Llph;

    .line 576
    .line 577
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    check-cast v0, Llpe;

    .line 582
    .line 583
    const/16 v1, 0x56

    .line 584
    .line 585
    invoke-interface {v0, v7, v6, v1, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    check-cast v0, Llpe;

    .line 590
    .line 591
    const-string v1, "canProcessAsrRecognitionEvent(): ASR result reported after ASR was turned off."

    .line 592
    .line 593
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    return-void
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method public final aU(Lcdo;Lmzz;)V
    .locals 5

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    sget-object v0, Lcux;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llpe;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v1, "onEmotionResult"

    .line 21
    .line 22
    const/16 v2, 0x1df

    .line 23
    .line 24
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 25
    .line 26
    const-string v4, "CaptionsEventFuserImpl.java"

    .line 27
    .line 28
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    const-string v1, "onEmotionResult(): receive emotion recognition result"

    .line 35
    .line 36
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcux;->A:Lcvx;

    .line 40
    .line 41
    iget-wide v1, v0, Lcvx;->l:J

    .line 42
    .line 43
    iget-wide v3, v0, Lcvx;->k:J

    .line 44
    .line 45
    invoke-static {p2, v1, v2, v3, v4}, Lcux;->m(Lmzz;JJ)Lmzz;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcux;->A:Lcvx;

    .line 50
    .line 51
    iput-object v0, v1, Lcvx;->c:Lmzz;

    .line 52
    .line 53
    iput-object p1, v1, Lcvx;->d:Lcdo;

    .line 54
    .line 55
    iget p1, p2, Lmzz;->b:I

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    if-ne p1, p2, :cond_0

    .line 59
    .line 60
    move p1, p2

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 p1, 0x0

    .line 63
    :goto_0
    invoke-direct {p0}, Lcux;->l()Lcvv;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget v1, p0, Lcux;->H:I

    .line 68
    .line 69
    iget-object v2, v0, Lcvv;->a:Ljava/lang/String;

    .line 70
    .line 71
    xor-int/lit8 v3, p1, 0x1

    .line 72
    .line 73
    invoke-direct {p0, v1, v2, v3, v0}, Lcux;->n(ILjava/lang/String;ZLcvv;)V

    .line 74
    .line 75
    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    iget p1, p0, Lcux;->H:I

    .line 79
    .line 80
    add-int/2addr p1, p2

    .line 81
    iput p1, p0, Lcux;->H:I

    .line 82
    .line 83
    :cond_1
    return-void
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

.method public final b(Lcdn;)V
    .locals 3

    .line 1
    new-instance v0, Lcug;

    iget v1, p1, Lcdn;->a:I

    if-nez v1, :cond_0

    const/16 v1, 0x23

    goto :goto_0

    :cond_0
    add-int/lit8 v1, v1, -0x1

    if-eqz v1, :cond_4

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x3

    if-eq v1, v2, :cond_1

    const/16 v1, 0x1e

    goto :goto_0

    :cond_1
    const/16 v1, 0x1d

    goto :goto_0

    :cond_2
    const/16 v1, 0x1c

    goto :goto_0

    :cond_3
    const/16 v1, 0x1b

    goto :goto_0

    :cond_4
    const/16 v1, 0x1a

    :goto_0
    iget-object p0, p0, Lcux;->y:Lcuh;

    const-string v2, "Error running Emotion Recognition"

    invoke-direct {v0, v2, p1, v1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 2
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    return-void
.end method

.method public final b(Ldzl;)V
    .locals 3

    .line 3
    new-instance v0, Lcug;

    iget v1, p1, Ldzl;->a:I

    invoke-static {v1}, Lcug;->b(I)I

    move-result v1

    const-string v2, "Error running ASR"

    invoke-direct {v0, v2, p1, v1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    iget-object v1, p0, Lcux;->y:Lcuh;

    .line 4
    invoke-interface {v1, v0}, Lcuh;->b(Lcug;)V

    iget-object p0, p0, Lcux;->z:Lcue;

    .line 5
    invoke-interface {p0, p1}, Lcue;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public final c(Ldzj;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcux;->D:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "onLangIdRecognitionEvent"

    .line 8
    .line 9
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 10
    .line 11
    const-string v3, "CaptionsEventFuserImpl.java"

    .line 12
    .line 13
    if-nez v0, :cond_5

    .line 14
    .line 15
    iget-object v0, p0, Lcux;->d:Lcvb;

    .line 16
    .line 17
    iget-object v0, v0, Lcvb;->e:Lcuz;

    .line 18
    .line 19
    iget-object v0, v0, Lcuz;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcvb;->a:Llph;

    .line 28
    .line 29
    invoke-virtual {p0}, Llns;->c()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string v0, "update"

    .line 36
    .line 37
    const/16 v4, 0x6f

    .line 38
    .line 39
    const-string v5, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine"

    .line 40
    .line 41
    const-string v6, "CaptionsModelsStateMachine.java"

    .line 42
    .line 43
    invoke-interface {p0, v5, v0, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string v0, "canProcessLangIdRecognitionEvent(): Lang id result reported after ASR was turned off."

    .line 50
    .line 51
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_0
    iget-object v0, p1, Ldzj;->b:Ldzi;

    .line 56
    .line 57
    sget-object v4, Ldzi;->c:Ldzi;

    .line 58
    .line 59
    if-ne v0, v4, :cond_1

    .line 60
    .line 61
    sget-object p0, Lcux;->a:Llph;

    .line 62
    .line 63
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Llpe;

    .line 68
    .line 69
    const/16 v0, 0x13e

    .line 70
    .line 71
    invoke-interface {p0, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Llpe;

    .line 76
    .line 77
    iget-object p1, p1, Ldzj;->a:Ljava/util/Locale;

    .line 78
    .line 79
    const-string v0, "onLangIdRecognitionEvent(): ASR switch failed, resources for locale %s are corrupted."

    .line 80
    .line 81
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    sget-object v1, Ldzi;->d:Ldzi;

    .line 86
    .line 87
    if-eq v0, v1, :cond_3

    .line 88
    .line 89
    sget-object v1, Ldzi;->g:Ldzi;

    .line 90
    .line 91
    if-ne v0, v1, :cond_2

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    iget-object p1, p1, Ldzj;->a:Ljava/util/Locale;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    :goto_0
    iget-object p1, p1, Ldzj;->a:Ljava/util/Locale;

    .line 98
    .line 99
    iget-object v1, p0, Lcux;->x:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v2, p0, Lcux;->c:Lcji;

    .line 114
    .line 115
    invoke-static {p1, v1, v2}, Lclu;->d(Ljava/util/Locale;Landroid/os/LocaleList;Lcji;)Ljava/util/Locale;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_1
    iget-object v1, p0, Lcux;->B:Lj$/util/Optional;

    .line 120
    .line 121
    new-instance v2, Lcur;

    .line 122
    .line 123
    const/4 v3, 0x0

    .line 124
    invoke-direct {v2, p1, v0, v3}, Lcur;-><init>(Ljava/util/Locale;Ldzi;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 128
    .line 129
    .line 130
    sget-object v1, Ldzi;->b:Ldzi;

    .line 131
    .line 132
    if-ne v0, v1, :cond_4

    .line 133
    .line 134
    invoke-direct {p0, p1, v3}, Lcux;->o(Ljava/util/Locale;Z)V

    .line 135
    .line 136
    .line 137
    :cond_4
    return-void

    .line 138
    :cond_5
    :goto_2
    sget-object p0, Lcux;->a:Llph;

    .line 139
    .line 140
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    check-cast p0, Llpe;

    .line 145
    .line 146
    const/16 v0, 0x135

    .line 147
    .line 148
    invoke-interface {p0, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, Llpe;

    .line 153
    .line 154
    iget-object p1, p1, Ldzj;->a:Ljava/util/Locale;

    .line 155
    .line 156
    const-string v0, "onLangIdRecognitionEvent(): got locale %s but was ignored."

    .line 157
    .line 158
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    return-void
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

.method public final close()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcux;->D:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcux;->d:Lcvb;

    .line 8
    .line 9
    iget-object v1, v0, Lcvb;->e:Lcuz;

    .line 10
    .line 11
    iget-object v1, v1, Lcuz;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcvb;->a()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcux;->c:Lcji;

    .line 21
    .line 22
    invoke-interface {v0}, Lcji;->O()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcux;->A:Lcvx;

    .line 29
    .line 30
    sget-object v1, Lmzz;->a:Lmzz;

    .line 31
    .line 32
    iput-object v1, v0, Lcvx;->c:Lmzz;

    .line 33
    .line 34
    invoke-static {}, Lcdo;->d()Lcdo;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, v0, Lcvx;->d:Lcdo;

    .line 39
    .line 40
    iget-object v1, v0, Lcvx;->e:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object v1, v0, Lcvx;->g:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 48
    .line 49
    .line 50
    sget-object v1, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 51
    .line 52
    iput-object v1, v0, Lcvx;->h:Lj$/time/Duration;

    .line 53
    .line 54
    :cond_0
    new-instance v0, Lcuq;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lcuq;-><init>(Lcux;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lcux;->h:Lmaq;

    .line 60
    .line 61
    invoke-interface {p0, v0}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    return-void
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
.end method

.method public final d(Lceb;)V
    .locals 3

    .line 1
    iget v0, p1, Lceb;->a:I

    .line 2
    .line 3
    invoke-static {v0}, Lcug;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Lcug;

    .line 8
    .line 9
    const-string v2, "Error running Sound Recognition"

    .line 10
    .line 11
    invoke-direct {v1, v2, p1, v0}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcux;->y:Lcuh;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcuh;->b(Lcug;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcux;->z:Lcue;

    .line 20
    .line 21
    invoke-interface {p0, p1}, Lcue;->a(Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    return-void
    .line 25
.end method

.method public final e(Lcee;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lcux;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Llpe;

    .line 12
    .line 13
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    const/4 v5, 0x2

    .line 16
    invoke-interface {v3, v5, v4}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Llpe;

    .line 21
    .line 22
    const-string v4, "CaptionsEventFuserImpl.java"

    .line 23
    .line 24
    const-string v6, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 25
    .line 26
    const-string v7, "onSoundRecognitionEvent"

    .line 27
    .line 28
    const/16 v8, 0x15d

    .line 29
    .line 30
    invoke-interface {v3, v6, v7, v8, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Llpe;

    .line 35
    .line 36
    const-string v4, "onSoundRecognitionEvent(): receive sound recognition result in EC flow"

    .line 37
    .line 38
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, Lcux;->e:Lj$/util/Optional;

    .line 42
    .line 43
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/4 v4, 0x1

    .line 48
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    iget-boolean v3, v0, Lcux;->M:Z

    .line 55
    .line 56
    if-nez v3, :cond_0

    .line 57
    .line 58
    iget-object v3, v0, Lcux;->e:Lj$/util/Optional;

    .line 59
    .line 60
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v3, v1}, Lcua;->b(Lcee;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    iput-boolean v4, v0, Lcux;->M:Z

    .line 71
    .line 72
    iget-object v3, v0, Lcux;->y:Lcuh;

    .line 73
    .line 74
    sget-object v7, Lcui;->a:Lcui;

    .line 75
    .line 76
    invoke-interface {v3, v7}, Lcuh;->c(Lcui;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Llpe;

    .line 84
    .line 85
    const-string v3, "CaptionsEventFuserImpl.java"

    .line 86
    .line 87
    const-string v7, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 88
    .line 89
    const-string v8, "onSoundRecognitionEvent"

    .line 90
    .line 91
    const/16 v9, 0x166

    .line 92
    .line 93
    invoke-interface {v2, v7, v8, v9, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Llpe;

    .line 98
    .line 99
    const-string v3, "onSoundRecognitionEvent(): CALL_ANSWERED event is identified and reported"

    .line 100
    .line 101
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_0
    invoke-direct/range {p0 .. p0}, Lcux;->p()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_5

    .line 109
    .line 110
    iget-object v2, v0, Lcux;->A:Lcvx;

    .line 111
    .line 112
    invoke-virtual {v2}, Lcvx;->g()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    iget-object v3, v1, Lcee;->a:Llgq;

    .line 119
    .line 120
    invoke-virtual {v3}, Llgq;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    iget-object v3, v2, Lcvx;->j:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    monitor-enter v3

    .line 134
    :try_start_0
    iget-object v8, v1, Lcee;->a:Llgq;

    .line 135
    .line 136
    invoke-virtual {v8}, Llgq;->D()Llnr;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    :cond_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    if-eqz v9, :cond_3

    .line 145
    .line 146
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    check-cast v9, Lced;

    .line 151
    .line 152
    iget-object v10, v9, Lced;->a:Lchz;

    .line 153
    .line 154
    sget-object v11, Lchz;->a:Lchz;

    .line 155
    .line 156
    invoke-virtual {v10, v11}, Lchz;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    if-nez v10, :cond_2

    .line 161
    .line 162
    iget-object v10, v9, Lced;->j:Lj$/util/Optional;

    .line 163
    .line 164
    invoke-virtual {v10, v6}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    check-cast v10, Ljava/lang/Boolean;

    .line 169
    .line 170
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 171
    .line 172
    .line 173
    move-result v10

    .line 174
    if-nez v10, :cond_2

    .line 175
    .line 176
    invoke-static {v9}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    :cond_3
    new-instance v8, Lcvu;

    .line 181
    .line 182
    invoke-direct {v8, v2}, Lcvu;-><init>(Lcvx;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v8}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 186
    .line 187
    .line 188
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    invoke-virtual {v7}, Lj$/util/Optional;->isPresent()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_5

    .line 194
    .line 195
    invoke-direct/range {p0 .. p0}, Lcux;->l()Lcvv;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iget-object v3, v2, Lcvv;->a:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-nez v3, :cond_4

    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_4
    iget-object v3, v2, Lcvv;->b:Lj$/util/Optional;

    .line 209
    .line 210
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_5

    .line 215
    .line 216
    :goto_0
    iget v3, v0, Lcux;->H:I

    .line 217
    .line 218
    iget-object v7, v2, Lcvv;->a:Ljava/lang/String;

    .line 219
    .line 220
    invoke-direct {v0, v3, v7, v4, v2}, Lcux;->n(ILjava/lang/String;ZLcvv;)V

    .line 221
    .line 222
    .line 223
    goto :goto_1

    .line 224
    :catchall_0
    move-exception v0

    .line 225
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 226
    throw v0

    .line 227
    :cond_5
    :goto_1
    iget-object v2, v0, Lcux;->d:Lcvb;

    .line 228
    .line 229
    iget-object v3, v1, Lcee;->a:Llgq;

    .line 230
    .line 231
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    const/4 v9, 0x0

    .line 236
    :cond_6
    const/4 v10, 0x3

    .line 237
    if-ge v9, v7, :cond_a

    .line 238
    .line 239
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    check-cast v11, Lced;

    .line 244
    .line 245
    iget-object v11, v11, Lced;->a:Lchz;

    .line 246
    .line 247
    add-int/lit8 v9, v9, 0x1

    .line 248
    .line 249
    sget-object v12, Lchz;->a:Lchz;

    .line 250
    .line 251
    if-ne v11, v12, :cond_6

    .line 252
    .line 253
    invoke-virtual {v2}, Lcvb;->c()V

    .line 254
    .line 255
    .line 256
    iget-object v3, v2, Lcvb;->h:Lchx;

    .line 257
    .line 258
    invoke-virtual {v3}, Lchx;->d()V

    .line 259
    .line 260
    .line 261
    iget-object v3, v2, Lcvb;->i:Lchx;

    .line 262
    .line 263
    invoke-virtual {v3}, Lchx;->b()V

    .line 264
    .line 265
    .line 266
    iget-object v3, v2, Lcvb;->i:Lchx;

    .line 267
    .line 268
    invoke-virtual {v3}, Lchx;->e()Z

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    if-eqz v3, :cond_7

    .line 273
    .line 274
    move v2, v10

    .line 275
    goto :goto_3

    .line 276
    :cond_7
    iget-object v3, v1, Lcee;->a:Llgq;

    .line 277
    .line 278
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    const/4 v9, 0x0

    .line 283
    :cond_8
    if-ge v9, v7, :cond_9

    .line 284
    .line 285
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    check-cast v11, Lced;

    .line 290
    .line 291
    iget-object v11, v11, Lced;->j:Lj$/util/Optional;

    .line 292
    .line 293
    invoke-virtual {v11, v6}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    check-cast v11, Ljava/lang/Boolean;

    .line 298
    .line 299
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 300
    .line 301
    .line 302
    move-result v11

    .line 303
    add-int/lit8 v9, v9, 0x1

    .line 304
    .line 305
    if-eqz v11, :cond_8

    .line 306
    .line 307
    sget-object v3, Lcvb;->a:Llph;

    .line 308
    .line 309
    invoke-virtual {v3}, Llns;->c()Lloq;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    check-cast v3, Llpe;

    .line 314
    .line 315
    const-string v7, "CaptionsModelsStateMachine.java"

    .line 316
    .line 317
    const-string v9, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine"

    .line 318
    .line 319
    const-string v11, "update"

    .line 320
    .line 321
    const/16 v12, 0x94

    .line 322
    .line 323
    invoke-interface {v3, v9, v11, v12, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    check-cast v3, Llpe;

    .line 328
    .line 329
    const-string v7, "[EC-DEBUG]: AS event comes with speech event"

    .line 330
    .line 331
    invoke-interface {v3, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    goto :goto_2

    .line 335
    :cond_9
    move v2, v4

    .line 336
    goto :goto_3

    .line 337
    :cond_a
    iget-object v3, v2, Lcvb;->h:Lchx;

    .line 338
    .line 339
    invoke-virtual {v3}, Lchx;->e()Z

    .line 340
    .line 341
    .line 342
    move-result v7

    .line 343
    if-nez v7, :cond_b

    .line 344
    .line 345
    invoke-virtual {v3}, Lchx;->b()V

    .line 346
    .line 347
    .line 348
    iget-object v3, v2, Lcvb;->h:Lchx;

    .line 349
    .line 350
    invoke-virtual {v3}, Lchx;->e()Z

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    if-eqz v3, :cond_b

    .line 355
    .line 356
    invoke-virtual {v2}, Lcvb;->b()V

    .line 357
    .line 358
    .line 359
    :cond_b
    :goto_2
    iget-object v2, v2, Lcvb;->i:Lchx;

    .line 360
    .line 361
    invoke-virtual {v2}, Lchx;->a()V

    .line 362
    .line 363
    .line 364
    move v2, v5

    .line 365
    :goto_3
    iget-object v3, v0, Lcux;->c:Lcji;

    .line 366
    .line 367
    invoke-interface {v3}, Lcji;->T()Z

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-eqz v3, :cond_d

    .line 372
    .line 373
    if-ne v2, v10, :cond_d

    .line 374
    .line 375
    invoke-direct/range {p0 .. p0}, Lcux;->p()Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_c

    .line 380
    .line 381
    iget-object v1, v0, Lcux;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 382
    .line 383
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    if-nez v1, :cond_1c

    .line 388
    .line 389
    :cond_c
    invoke-virtual/range {p0 .. p0}, Lcux;->j()Ljava/util/Locale;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    invoke-static {v1}, Lclu;->e(Ljava/util/Locale;)Ljava/util/Locale;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    iget-object v2, v0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 398
    .line 399
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    check-cast v2, Ljava/util/Locale;

    .line 404
    .line 405
    invoke-virtual {v2, v1}, Ljava/util/Locale;->getDisplayLanguage(Ljava/util/Locale;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    iget-object v3, v0, Lcux;->x:Landroid/content/Context;

    .line 410
    .line 411
    const v6, 0x7f1300a3

    .line 412
    .line 413
    .line 414
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-static {v3, v1, v6, v2}, Lws;->u(Landroid/content/Context;Ljava/util/Locale;I[Ljava/lang/Object;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-static {}, Lchu;->h()Lcho;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-virtual {v2, v4}, Lcho;->d(Z)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v2, v1}, Lcho;->e(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    iget v1, v0, Lcux;->H:I

    .line 433
    .line 434
    invoke-virtual {v2, v1}, Lcho;->f(I)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v2}, Lcho;->b()Lchp;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    iget-object v2, v0, Lcux;->N:Liru;

    .line 442
    .line 443
    invoke-virtual {v2, v1}, Liru;->c(Lchu;)I

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    if-ne v2, v5, :cond_1c

    .line 448
    .line 449
    iget-object v0, v0, Lcux;->y:Lcuh;

    .line 450
    .line 451
    invoke-interface {v0, v1}, Lcuh;->a(Lchu;)V

    .line 452
    .line 453
    .line 454
    return-void

    .line 455
    :cond_d
    if-ne v2, v5, :cond_1c

    .line 456
    .line 457
    iget-object v2, v0, Lcux;->c:Lcji;

    .line 458
    .line 459
    invoke-interface {v2}, Lcji;->ag()Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eqz v2, :cond_1c

    .line 464
    .line 465
    iget-boolean v2, v0, Lcux;->L:Z

    .line 466
    .line 467
    if-eqz v2, :cond_1c

    .line 468
    .line 469
    iget-object v2, v0, Lcux;->A:Lcvx;

    .line 470
    .line 471
    invoke-virtual {v2}, Lcvx;->e()Z

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    if-eqz v2, :cond_1c

    .line 476
    .line 477
    iget-object v2, v1, Lcee;->a:Llgq;

    .line 478
    .line 479
    invoke-virtual {v2}, Llgq;->isEmpty()Z

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    if-nez v2, :cond_1c

    .line 484
    .line 485
    iget-object v2, v0, Lcux;->A:Lcvx;

    .line 486
    .line 487
    iget-object v1, v1, Lcee;->a:Llgq;

    .line 488
    .line 489
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    new-instance v7, Lcuu;

    .line 498
    .line 499
    invoke-direct {v7}, Lcuu;-><init>()V

    .line 500
    .line 501
    .line 502
    invoke-interface {v1, v7}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    sget-object v7, Lled;->a:Lj$/util/stream/Collector;

    .line 507
    .line 508
    invoke-interface {v1, v7}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    check-cast v1, Llgq;

    .line 513
    .line 514
    new-instance v7, Llgl;

    .line 515
    .line 516
    invoke-direct {v7}, Llgl;-><init>()V

    .line 517
    .line 518
    .line 519
    iget-object v9, v2, Lcvx;->j:Ljava/lang/Object;

    .line 520
    .line 521
    monitor-enter v9

    .line 522
    :try_start_2
    invoke-virtual {v1}, Llgq;->D()Llnr;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 527
    .line 528
    .line 529
    move-result v10

    .line 530
    const/4 v11, 0x0

    .line 531
    if-eqz v10, :cond_13

    .line 532
    .line 533
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v10

    .line 537
    check-cast v10, Lced;

    .line 538
    .line 539
    invoke-virtual {v10}, Lced;->c()Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v12

    .line 543
    iget-object v13, v2, Lcvx;->f:Ljava/util/Map;

    .line 544
    .line 545
    invoke-interface {v13, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v13

    .line 549
    if-eqz v13, :cond_10

    .line 550
    .line 551
    iget-object v13, v2, Lcvx;->f:Ljava/util/Map;

    .line 552
    .line 553
    invoke-interface {v13, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v13

    .line 557
    check-cast v13, Lced;

    .line 558
    .line 559
    iget-object v13, v13, Lced;->d:Lj$/util/Optional;

    .line 560
    .line 561
    invoke-virtual {v13}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v13

    .line 565
    iget-object v14, v10, Lced;->c:Lj$/util/Optional;

    .line 566
    .line 567
    invoke-virtual {v14}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v14

    .line 571
    check-cast v13, Lj$/time/Duration;

    .line 572
    .line 573
    invoke-virtual {v13, v14}, Lj$/time/Duration;->equals(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v13

    .line 577
    if-eqz v13, :cond_10

    .line 578
    .line 579
    sget-object v13, Lcvx;->a:Llph;

    .line 580
    .line 581
    invoke-virtual {v13}, Llns;->e()Lloq;

    .line 582
    .line 583
    .line 584
    move-result-object v13

    .line 585
    check-cast v13, Llpe;

    .line 586
    .line 587
    const-string v14, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 588
    .line 589
    const-string v15, "addBackgroundSoundsAndSmooth"

    .line 590
    .line 591
    const-string v5, "TimelineFuser.java"

    .line 592
    .line 593
    const/16 v8, 0x7f

    .line 594
    .line 595
    invoke-interface {v13, v14, v15, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 596
    .line 597
    .line 598
    move-result-object v5

    .line 599
    check-cast v5, Llpe;

    .line 600
    .line 601
    const-string v8, "addBackgroundSoundsAndSmooth(): Found consecutive match for %s."

    .line 602
    .line 603
    invoke-interface {v5, v8, v12}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 604
    .line 605
    .line 606
    iget-object v5, v2, Lcvx;->f:Ljava/util/Map;

    .line 607
    .line 608
    invoke-interface {v5, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v5

    .line 612
    check-cast v5, Lced;

    .line 613
    .line 614
    iget-object v8, v5, Lced;->k:Lj$/util/Optional;

    .line 615
    .line 616
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 617
    .line 618
    .line 619
    move-result-object v13

    .line 620
    invoke-virtual {v8, v13}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v8

    .line 624
    check-cast v8, Ljava/lang/Integer;

    .line 625
    .line 626
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 627
    .line 628
    .line 629
    move-result v8

    .line 630
    add-int/2addr v8, v4

    .line 631
    new-instance v14, Lcec;

    .line 632
    .line 633
    invoke-direct {v14, v11}, Lcec;-><init>([B)V

    .line 634
    .line 635
    .line 636
    iget-object v11, v10, Lced;->a:Lchz;

    .line 637
    .line 638
    invoke-virtual {v14, v11}, Lcec;->g(Lchz;)V

    .line 639
    .line 640
    .line 641
    iget v11, v10, Lced;->b:F

    .line 642
    .line 643
    invoke-virtual {v14, v11}, Lcec;->i(F)V

    .line 644
    .line 645
    .line 646
    iget-object v11, v5, Lced;->c:Lj$/util/Optional;

    .line 647
    .line 648
    invoke-virtual {v11}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v11

    .line 652
    check-cast v11, Lj$/time/Duration;

    .line 653
    .line 654
    invoke-virtual {v14, v11}, Lcec;->k(Lj$/time/Duration;)V

    .line 655
    .line 656
    .line 657
    iget-object v11, v10, Lced;->d:Lj$/util/Optional;

    .line 658
    .line 659
    invoke-virtual {v11}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v11

    .line 663
    check-cast v11, Lj$/time/Duration;

    .line 664
    .line 665
    invoke-virtual {v14, v11}, Lcec;->b(Lj$/time/Duration;)V

    .line 666
    .line 667
    .line 668
    iget-object v11, v10, Lced;->e:Lj$/util/Optional;

    .line 669
    .line 670
    const/4 v15, 0x0

    .line 671
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 672
    .line 673
    .line 674
    move-result-object v15

    .line 675
    invoke-virtual {v11, v15}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v11

    .line 679
    check-cast v11, Ljava/lang/Float;

    .line 680
    .line 681
    invoke-virtual {v14, v11}, Lcec;->h(Ljava/lang/Float;)V

    .line 682
    .line 683
    .line 684
    iget-object v11, v10, Lced;->f:Lj$/util/Optional;

    .line 685
    .line 686
    invoke-virtual {v11, v13}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    move-result-object v11

    .line 690
    check-cast v11, Ljava/lang/Integer;

    .line 691
    .line 692
    invoke-virtual {v14, v11}, Lcec;->j(Ljava/lang/Integer;)V

    .line 693
    .line 694
    .line 695
    iget-object v11, v10, Lced;->g:Lj$/util/Optional;

    .line 696
    .line 697
    const/4 v13, 0x0

    .line 698
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 699
    .line 700
    .line 701
    move-result-object v15

    .line 702
    invoke-virtual {v11, v15}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v11

    .line 706
    check-cast v11, Ljava/lang/Integer;

    .line 707
    .line 708
    invoke-virtual {v14, v11}, Lcec;->d(Ljava/lang/Integer;)V

    .line 709
    .line 710
    .line 711
    iget-object v11, v10, Lced;->h:Lj$/util/Optional;

    .line 712
    .line 713
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 714
    .line 715
    .line 716
    move-result-object v15

    .line 717
    invoke-virtual {v11, v15}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v11

    .line 721
    check-cast v11, Ljava/lang/Boolean;

    .line 722
    .line 723
    invoke-virtual {v14, v11}, Lcec;->f(Ljava/lang/Boolean;)V

    .line 724
    .line 725
    .line 726
    iget-object v11, v10, Lced;->i:Lj$/util/Optional;

    .line 727
    .line 728
    invoke-virtual {v11, v15}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v11

    .line 732
    check-cast v11, Ljava/lang/Boolean;

    .line 733
    .line 734
    invoke-virtual {v14, v11}, Lcec;->l(Ljava/lang/Boolean;)V

    .line 735
    .line 736
    .line 737
    iget-object v11, v10, Lced;->j:Lj$/util/Optional;

    .line 738
    .line 739
    invoke-virtual {v11, v6}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v11

    .line 743
    check-cast v11, Ljava/lang/Boolean;

    .line 744
    .line 745
    invoke-virtual {v14, v11}, Lcec;->e(Ljava/lang/Boolean;)V

    .line 746
    .line 747
    .line 748
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 749
    .line 750
    .line 751
    move-result-object v11

    .line 752
    invoke-virtual {v14, v11}, Lcec;->c(Ljava/lang/Integer;)V

    .line 753
    .line 754
    .line 755
    iget-object v11, v5, Lced;->c:Lj$/util/Optional;

    .line 756
    .line 757
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 758
    .line 759
    .line 760
    move-result v11

    .line 761
    if-eqz v11, :cond_e

    .line 762
    .line 763
    iget-object v11, v5, Lced;->c:Lj$/util/Optional;

    .line 764
    .line 765
    invoke-virtual {v11}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v11

    .line 769
    check-cast v11, Lj$/time/Duration;

    .line 770
    .line 771
    invoke-virtual {v14, v11}, Lcec;->k(Lj$/time/Duration;)V

    .line 772
    .line 773
    .line 774
    :cond_e
    iget-object v11, v5, Lced;->d:Lj$/util/Optional;

    .line 775
    .line 776
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 777
    .line 778
    .line 779
    move-result v11

    .line 780
    if-eqz v11, :cond_f

    .line 781
    .line 782
    iget-object v5, v5, Lced;->d:Lj$/util/Optional;

    .line 783
    .line 784
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v5

    .line 788
    check-cast v5, Lj$/time/Duration;

    .line 789
    .line 790
    invoke-virtual {v14, v5}, Lcec;->b(Lj$/time/Duration;)V

    .line 791
    .line 792
    .line 793
    :cond_f
    iget-object v5, v2, Lcvx;->f:Ljava/util/Map;

    .line 794
    .line 795
    invoke-virtual {v14}, Lcec;->a()Lced;

    .line 796
    .line 797
    .line 798
    move-result-object v11

    .line 799
    invoke-interface {v5, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    goto :goto_6

    .line 803
    :cond_10
    iget-object v5, v2, Lcvx;->f:Ljava/util/Map;

    .line 804
    .line 805
    invoke-interface {v5, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    move-result v5

    .line 809
    if-eqz v5, :cond_11

    .line 810
    .line 811
    iget-object v5, v2, Lcvx;->f:Ljava/util/Map;

    .line 812
    .line 813
    invoke-interface {v5, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    check-cast v5, Lced;

    .line 818
    .line 819
    sget-object v8, Lcvx;->a:Llph;

    .line 820
    .line 821
    invoke-virtual {v8}, Llns;->e()Lloq;

    .line 822
    .line 823
    .line 824
    move-result-object v8

    .line 825
    check-cast v8, Llpe;

    .line 826
    .line 827
    const-string v11, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 828
    .line 829
    const-string v13, "addBackgroundSoundsAndSmooth"

    .line 830
    .line 831
    const-string v14, "TimelineFuser.java"

    .line 832
    .line 833
    const/16 v15, 0x9f

    .line 834
    .line 835
    invoke-interface {v8, v11, v13, v15, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 836
    .line 837
    .line 838
    move-result-object v8

    .line 839
    check-cast v8, Llpe;

    .line 840
    .line 841
    const-string v11, "addBackgroundSoundsAndSmooth(): %s is not consecutive. Last occurrence ends at %s, current start time: %s"

    .line 842
    .line 843
    iget-object v5, v5, Lced;->d:Lj$/util/Optional;

    .line 844
    .line 845
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v5

    .line 849
    iget-object v13, v10, Lced;->c:Lj$/util/Optional;

    .line 850
    .line 851
    invoke-virtual {v13}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v13

    .line 855
    invoke-interface {v8, v11, v12, v5, v13}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 856
    .line 857
    .line 858
    goto :goto_5

    .line 859
    :cond_11
    sget-object v5, Lcvx;->a:Llph;

    .line 860
    .line 861
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 862
    .line 863
    .line 864
    move-result-object v5

    .line 865
    check-cast v5, Llpe;

    .line 866
    .line 867
    const-string v8, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 868
    .line 869
    const-string v11, "addBackgroundSoundsAndSmooth"

    .line 870
    .line 871
    const-string v13, "TimelineFuser.java"

    .line 872
    .line 873
    const/16 v14, 0xa6

    .line 874
    .line 875
    invoke-interface {v5, v8, v11, v14, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 876
    .line 877
    .line 878
    move-result-object v5

    .line 879
    check-cast v5, Llpe;

    .line 880
    .line 881
    const-string v8, "addBackgroundSoundsAndSmooth(): first time seeing %s"

    .line 882
    .line 883
    invoke-interface {v5, v8, v12}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 884
    .line 885
    .line 886
    :goto_5
    iget-object v5, v2, Lcvx;->f:Ljava/util/Map;

    .line 887
    .line 888
    invoke-interface {v5, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 889
    .line 890
    .line 891
    move v8, v4

    .line 892
    :goto_6
    invoke-static {v10, v8}, Lcvx;->d(Lced;I)Z

    .line 893
    .line 894
    .line 895
    move-result v5

    .line 896
    if-eqz v5, :cond_12

    .line 897
    .line 898
    invoke-virtual {v7, v10}, Llgl;->h(Ljava/lang/Object;)V

    .line 899
    .line 900
    .line 901
    sget-object v5, Lcvx;->a:Llph;

    .line 902
    .line 903
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 904
    .line 905
    .line 906
    move-result-object v5

    .line 907
    check-cast v5, Llpe;

    .line 908
    .line 909
    const-string v8, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 910
    .line 911
    const-string v11, "addBackgroundSoundsAndSmooth"

    .line 912
    .line 913
    const-string v12, "TimelineFuser.java"

    .line 914
    .line 915
    const/16 v13, 0xae

    .line 916
    .line 917
    invoke-interface {v5, v8, v11, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 918
    .line 919
    .line 920
    move-result-object v5

    .line 921
    check-cast v5, Llpe;

    .line 922
    .line 923
    const-string v8, "addBackgroundSoundsAndSmooth(): %s passed smoothing at start time %s"

    .line 924
    .line 925
    invoke-virtual {v10}, Lced;->c()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v11

    .line 929
    iget-object v10, v10, Lced;->c:Lj$/util/Optional;

    .line 930
    .line 931
    invoke-virtual {v10}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    move-result-object v10

    .line 935
    invoke-interface {v5, v8, v11, v10}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 936
    .line 937
    .line 938
    goto :goto_7

    .line 939
    :cond_12
    sget-object v5, Lcvx;->a:Llph;

    .line 940
    .line 941
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 942
    .line 943
    .line 944
    move-result-object v5

    .line 945
    check-cast v5, Llpe;

    .line 946
    .line 947
    const-string v8, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser"

    .line 948
    .line 949
    const-string v11, "addBackgroundSoundsAndSmooth"

    .line 950
    .line 951
    const-string v12, "TimelineFuser.java"

    .line 952
    .line 953
    const/16 v13, 0xb2

    .line 954
    .line 955
    invoke-interface {v5, v8, v11, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 956
    .line 957
    .line 958
    move-result-object v5

    .line 959
    check-cast v5, Llpe;

    .line 960
    .line 961
    const-string v8, "addBackgroundSoundsAndSmooth(): %s did not pass smoothing at start time %s"

    .line 962
    .line 963
    invoke-virtual {v10}, Lced;->c()Ljava/lang/String;

    .line 964
    .line 965
    .line 966
    move-result-object v11

    .line 967
    iget-object v10, v10, Lced;->c:Lj$/util/Optional;

    .line 968
    .line 969
    invoke-virtual {v10}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object v10

    .line 973
    invoke-interface {v5, v8, v11, v10}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 974
    .line 975
    .line 976
    :goto_7
    const/4 v5, 0x2

    .line 977
    goto/16 :goto_4

    .line 978
    .line 979
    :cond_13
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 980
    invoke-virtual {v7}, Llgl;->g()Llgq;

    .line 981
    .line 982
    .line 983
    move-result-object v1

    .line 984
    new-instance v2, Lcuw;

    .line 985
    .line 986
    invoke-direct {v2}, Lcuw;-><init>()V

    .line 987
    .line 988
    .line 989
    invoke-static {v2, v1}, Llgq;->C(Ljava/util/Comparator;Ljava/lang/Iterable;)Llgq;

    .line 990
    .line 991
    .line 992
    move-result-object v1

    .line 993
    move-object v2, v1

    .line 994
    check-cast v2, Llmc;

    .line 995
    .line 996
    iget v5, v2, Llmc;->c:I

    .line 997
    .line 998
    if-lez v5, :cond_14

    .line 999
    .line 1000
    const/4 v5, 0x0

    .line 1001
    invoke-virtual {v1, v5}, Llgq;->get(I)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v6

    .line 1005
    check-cast v6, Lced;

    .line 1006
    .line 1007
    goto :goto_8

    .line 1008
    :cond_14
    move-object v6, v11

    .line 1009
    :goto_8
    iget v2, v2, Llmc;->c:I

    .line 1010
    .line 1011
    const/4 v5, 0x2

    .line 1012
    if-lt v2, v5, :cond_15

    .line 1013
    .line 1014
    invoke-virtual {v1, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v1

    .line 1018
    check-cast v1, Lced;

    .line 1019
    .line 1020
    iget-object v1, v1, Lced;->a:Lchz;

    .line 1021
    .line 1022
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v3

    .line 1026
    :cond_15
    if-eqz v6, :cond_1c

    .line 1027
    .line 1028
    iget-object v1, v6, Lced;->a:Lchz;

    .line 1029
    .line 1030
    sget-object v2, Lchz;->e:Lchz;

    .line 1031
    .line 1032
    if-ne v1, v2, :cond_16

    .line 1033
    .line 1034
    sget-object v1, Lchz;->d:Lchz;

    .line 1035
    .line 1036
    invoke-static {v2}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v3

    .line 1040
    goto :goto_9

    .line 1041
    :cond_16
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 1042
    .line 1043
    .line 1044
    move-result v2

    .line 1045
    if-eqz v2, :cond_17

    .line 1046
    .line 1047
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v2

    .line 1051
    sget-object v5, Lchz;->e:Lchz;

    .line 1052
    .line 1053
    if-ne v2, v5, :cond_17

    .line 1054
    .line 1055
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v3

    .line 1059
    :cond_17
    :goto_9
    invoke-static {}, Lchu;->g()Lchi;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v2

    .line 1063
    invoke-virtual {v2, v1}, Lchi;->f(Lchz;)V

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual/range {p0 .. p0}, Lcux;->j()Ljava/util/Locale;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    invoke-virtual {v2, v1}, Lchi;->c(Ljava/util/Locale;)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v2, v3}, Lchi;->d(Lj$/util/Optional;)V

    .line 1074
    .line 1075
    .line 1076
    iget-object v1, v6, Lced;->c:Lj$/util/Optional;

    .line 1077
    .line 1078
    invoke-virtual {v2, v1}, Lchi;->e(Lj$/util/Optional;)V

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v2}, Lchi;->b()Lchj;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v1

    .line 1085
    iget-object v2, v0, Lcux;->N:Liru;

    .line 1086
    .line 1087
    invoke-virtual {v2, v1}, Liru;->c(Lchu;)I

    .line 1088
    .line 1089
    .line 1090
    move-result v2

    .line 1091
    const/4 v3, 0x2

    .line 1092
    if-ne v2, v3, :cond_1b

    .line 1093
    .line 1094
    iget-object v2, v0, Lcux;->y:Lcuh;

    .line 1095
    .line 1096
    invoke-interface {v2, v1}, Lcuh;->a(Lchu;)V

    .line 1097
    .line 1098
    .line 1099
    iget-object v1, v0, Lcux;->c:Lcji;

    .line 1100
    .line 1101
    invoke-interface {v1}, Lcji;->O()Z

    .line 1102
    .line 1103
    .line 1104
    move-result v1

    .line 1105
    if-eqz v1, :cond_19

    .line 1106
    .line 1107
    iget-object v1, v0, Lcux;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1108
    .line 1109
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 1110
    .line 1111
    .line 1112
    move-result v1

    .line 1113
    if-eqz v1, :cond_19

    .line 1114
    .line 1115
    iget-object v1, v0, Lcux;->E:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1116
    .line 1117
    const/4 v2, 0x0

    .line 1118
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 1119
    .line 1120
    .line 1121
    iget v1, v0, Lcux;->H:I

    .line 1122
    .line 1123
    add-int/2addr v1, v4

    .line 1124
    iput v1, v0, Lcux;->H:I

    .line 1125
    .line 1126
    iget-object v1, v0, Lcux;->A:Lcvx;

    .line 1127
    .line 1128
    iget-object v2, v1, Lcvx;->j:Ljava/lang/Object;

    .line 1129
    .line 1130
    monitor-enter v2

    .line 1131
    :try_start_3
    iget-object v3, v1, Lcvx;->h:Lj$/time/Duration;

    .line 1132
    .line 1133
    invoke-virtual {v3}, Lj$/time/Duration;->isZero()Z

    .line 1134
    .line 1135
    .line 1136
    move-result v3

    .line 1137
    if-nez v3, :cond_18

    .line 1138
    .line 1139
    iget-object v3, v1, Lcvx;->e:Ljava/util/List;

    .line 1140
    .line 1141
    iget-object v1, v1, Lcvx;->h:Lj$/time/Duration;

    .line 1142
    .line 1143
    invoke-static {v3, v1}, Lcvx;->h(Ljava/util/List;Lj$/time/Duration;)V

    .line 1144
    .line 1145
    .line 1146
    :cond_18
    monitor-exit v2

    .line 1147
    goto :goto_a

    .line 1148
    :catchall_1
    move-exception v0

    .line 1149
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 1150
    throw v0

    .line 1151
    :cond_19
    :goto_a
    iget-object v1, v0, Lcux;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 1152
    .line 1153
    invoke-virtual {v1, v11}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 1154
    .line 1155
    .line 1156
    iget-object v1, v0, Lcux;->I:Lj$/util/Optional;

    .line 1157
    .line 1158
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 1159
    .line 1160
    .line 1161
    move-result v1

    .line 1162
    if-nez v1, :cond_1a

    .line 1163
    .line 1164
    iget-object v1, v6, Lced;->a:Lchz;

    .line 1165
    .line 1166
    iget-object v2, v0, Lcux;->I:Lj$/util/Optional;

    .line 1167
    .line 1168
    invoke-virtual {v2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v2

    .line 1172
    invoke-virtual {v1, v2}, Lchz;->equals(Ljava/lang/Object;)Z

    .line 1173
    .line 1174
    .line 1175
    move-result v1

    .line 1176
    if-nez v1, :cond_1c

    .line 1177
    .line 1178
    :cond_1a
    iget-object v1, v6, Lced;->a:Lchz;

    .line 1179
    .line 1180
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v1

    .line 1184
    iput-object v1, v0, Lcux;->I:Lj$/util/Optional;

    .line 1185
    .line 1186
    iget v1, v0, Lcux;->o:I

    .line 1187
    .line 1188
    add-int/2addr v1, v4

    .line 1189
    iput v1, v0, Lcux;->o:I

    .line 1190
    .line 1191
    return-void

    .line 1192
    :cond_1b
    iget-object v0, v0, Lcux;->J:Lj$/util/Optional;

    .line 1193
    .line 1194
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1195
    .line 1196
    .line 1197
    return-void

    .line 1198
    :catchall_2
    move-exception v0

    .line 1199
    :try_start_4
    monitor-exit v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1200
    throw v0

    .line 1201
    :cond_1c
    return-void
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcux;->e:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final g()Llgq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcux;->n:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final h()Llgq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcux;->G:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final i(Ljava/util/Locale;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcux;->o(Ljava/util/Locale;Z)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final j()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcux;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/util/Locale;

    .line 19
    .line 20
    return-object p0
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

.method public final k()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcux;->g:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance v2, Lcus;

    .line 13
    .line 14
    invoke-direct {v2, v1}, Lcus;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    move-object v2, v0

    .line 27
    check-cast v2, Ljava/util/Locale;

    .line 28
    .line 29
    iget-object v0, p0, Lcux;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    move-object v3, v0

    .line 36
    check-cast v3, Ljava/util/Locale;

    .line 37
    .line 38
    iget-object v0, p0, Lcux;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    new-instance v0, Lcun;

    .line 53
    .line 54
    move-object v1, v0

    .line 55
    invoke-direct/range {v1 .. v6}, Lcun;-><init>(Ljava/util/Locale;Ljava/util/Locale;ZJ)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcux;->G:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    iget-object v1, p0, Lcux;->G:Ljava/util/List;

    .line 67
    .line 68
    invoke-static {v1}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lcun;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcun;->a(Lcun;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    iget-object p0, p0, Lcux;->G:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    return-void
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
.end method
