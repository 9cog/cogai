.class final Lcwe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcuf;


# static fields
.field public static final a:Llph;

.field private static final t:Llhz;


# instance fields
.field private final A:Lj$/util/Optional;

.field private final B:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final C:Ljava/util/List;

.field private D:I

.field private E:Lj$/util/Optional;

.field private final F:Lj$/util/Optional;

.field private G:Lj$/util/Optional;

.field private volatile H:Z

.field private I:Z

.field public final b:Lcji;

.field public final c:Lcwj;

.field public final d:Lj$/util/Optional;

.field public final e:Lcqm;

.field public final f:Lj$/util/Optional;

.field public final g:Lmaq;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Ljava/util/concurrent/atomic/AtomicReference;

.field public final j:Ljava/util/concurrent/atomic/AtomicReference;

.field public final k:Ljava/util/concurrent/atomic/AtomicReference;

.field public final l:Ljava/util/HashSet;

.field public final m:Ljava/util/List;

.field public n:I

.field public o:I

.field public p:I

.field public q:J

.field public r:Lj$/util/Optional;

.field public s:Lj$/util/Optional;

.field private final u:Landroid/content/Context;

.field private final v:Lcuh;

.field private final w:Lcue;

.field private final x:Lchy;

.field private final y:Z

.field private final z:Lj$/util/Optional;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcwe;->a:Llph;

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
    sput-object v0, Lcwe;->t:Llhz;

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

.method public constructor <init>(Landroid/content/Context;Lcji;Lcuh;Lcue;Lcwj;Lchy;ZLcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lmaq;)V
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
    iput-object v1, v0, Lcwe;->B:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lcwe;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    .line 20
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 23
    .line 24
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, v0, Lcwe;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 32
    .line 33
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, Lcwe;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    sget-object v3, Llmi;->a:Llmi;

    .line 41
    .line 42
    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, v0, Lcwe;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 46
    .line 47
    new-instance v1, Ljava/util/HashSet;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v1, v0, Lcwe;->l:Ljava/util/HashSet;

    .line 53
    .line 54
    new-instance v1, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v1, v0, Lcwe;->m:Ljava/util/List;

    .line 60
    .line 61
    new-instance v1, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v1, v0, Lcwe;->C:Ljava/util/List;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    iput v1, v0, Lcwe;->D:I

    .line 70
    .line 71
    iput v2, v0, Lcwe;->n:I

    .line 72
    .line 73
    iput v2, v0, Lcwe;->o:I

    .line 74
    .line 75
    iput v2, v0, Lcwe;->p:I

    .line 76
    .line 77
    const-wide/16 v3, 0x0

    .line 78
    .line 79
    iput-wide v3, v0, Lcwe;->q:J

    .line 80
    .line 81
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    iput-object v3, v0, Lcwe;->r:Lj$/util/Optional;

    .line 86
    .line 87
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    iput-object v3, v0, Lcwe;->s:Lj$/util/Optional;

    .line 92
    .line 93
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    iput-object v3, v0, Lcwe;->E:Lj$/util/Optional;

    .line 98
    .line 99
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    iput-object v3, v0, Lcwe;->F:Lj$/util/Optional;

    .line 104
    .line 105
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iput-object v3, v0, Lcwe;->G:Lj$/util/Optional;

    .line 113
    .line 114
    iput-boolean v1, v0, Lcwe;->H:Z

    .line 115
    .line 116
    iput-boolean v2, v0, Lcwe;->I:Z

    .line 117
    .line 118
    move-object v1, p1

    .line 119
    iput-object v1, v0, Lcwe;->u:Landroid/content/Context;

    .line 120
    .line 121
    move-object v1, p2

    .line 122
    iput-object v1, v0, Lcwe;->b:Lcji;

    .line 123
    .line 124
    move-object v1, p3

    .line 125
    iput-object v1, v0, Lcwe;->v:Lcuh;

    .line 126
    .line 127
    move-object v1, p4

    .line 128
    iput-object v1, v0, Lcwe;->w:Lcue;

    .line 129
    .line 130
    move-object v1, p5

    .line 131
    iput-object v1, v0, Lcwe;->c:Lcwj;

    .line 132
    .line 133
    move-object v1, p6

    .line 134
    iput-object v1, v0, Lcwe;->x:Lchy;

    .line 135
    .line 136
    move v1, p7

    .line 137
    iput-boolean v1, v0, Lcwe;->y:Z

    .line 138
    .line 139
    move-object v1, p8

    .line 140
    iput-object v1, v0, Lcwe;->e:Lcqm;

    .line 141
    .line 142
    move-object v1, p9

    .line 143
    iput-object v1, v0, Lcwe;->f:Lj$/util/Optional;

    .line 144
    .line 145
    move-object v1, p10

    .line 146
    iput-object v1, v0, Lcwe;->d:Lj$/util/Optional;

    .line 147
    .line 148
    move-object/from16 v1, p11

    .line 149
    .line 150
    iput-object v1, v0, Lcwe;->z:Lj$/util/Optional;

    .line 151
    .line 152
    move-object/from16 v1, p12

    .line 153
    .line 154
    iput-object v1, v0, Lcwe;->A:Lj$/util/Optional;

    .line 155
    .line 156
    new-instance v1, Lhsx;

    .line 157
    .line 158
    move-object/from16 v2, p13

    .line 159
    .line 160
    invoke-direct {v1, v2}, Lhsx;-><init>(Lmaq;)V

    .line 161
    .line 162
    .line 163
    iput-object v1, v0, Lcwe;->g:Lmaq;

    .line 164
    .line 165
    return-void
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
.end method

.method private final l(Ljava/util/Locale;Z)V
    .locals 2

    .line 1
    new-instance v0, Lcwc;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lcwc;-><init>(Lcwe;Ljava/lang/Object;ZI)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcwe;->g:Lmaq;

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


# virtual methods
.method public final a(Ldyz;Lmzz;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Ldyz;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-boolean v3, v1, Lcwe;->H:Z

    .line 14
    .line 15
    if-nez v3, :cond_c

    .line 16
    .line 17
    :cond_0
    iget-object v3, v1, Lcwe;->c:Lcwj;

    .line 18
    .line 19
    iget-object v4, v3, Lcwj;->e:Lcwh;

    .line 20
    .line 21
    iget-object v4, v4, Lcwh;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const-string v5, "update"

    .line 28
    .line 29
    const-string v6, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine"

    .line 30
    .line 31
    const-string v7, "CaptionsModelsStateMachine.java"

    .line 32
    .line 33
    if-nez v4, :cond_1

    .line 34
    .line 35
    sget-object v0, Lcwj;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Llpe;

    .line 42
    .line 43
    const/16 v1, 0x60

    .line 44
    .line 45
    invoke-interface {v0, v6, v5, v1, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Llpe;

    .line 50
    .line 51
    const-string v1, "canProcessAsrRecognitionEvent(): ASR result reported after ASR was turned off."

    .line 52
    .line 53
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    iget-object v4, v3, Lcwj;->i:Lchx;

    .line 58
    .line 59
    invoke-virtual {v4}, Lchx;->c()V

    .line 60
    .line 61
    .line 62
    iget-object v4, v0, Ldyz;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_2

    .line 69
    .line 70
    iget-object v4, v3, Lcwj;->j:Lchx;

    .line 71
    .line 72
    invoke-virtual {v4}, Lchx;->d()V

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-boolean v4, v0, Ldyz;->b:Z

    .line 76
    .line 77
    const/4 v8, 0x1

    .line 78
    xor-int/2addr v4, v8

    .line 79
    iput-boolean v4, v3, Lcwj;->g:Z

    .line 80
    .line 81
    iget-boolean v4, v0, Ldyz;->b:Z

    .line 82
    .line 83
    if-nez v4, :cond_3

    .line 84
    .line 85
    iget-boolean v4, v3, Lcwj;->f:Z

    .line 86
    .line 87
    if-eqz v4, :cond_3

    .line 88
    .line 89
    sget-object v4, Lcwj;->a:Llph;

    .line 90
    .line 91
    invoke-virtual {v4}, Llns;->f()Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Llpe;

    .line 96
    .line 97
    const/16 v9, 0x6f

    .line 98
    .line 99
    invoke-interface {v4, v6, v5, v9, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Llpe;

    .line 104
    .line 105
    iget-object v5, v3, Lcwj;->b:Lcji;

    .line 106
    .line 107
    const-string v6, "Forcing ASR restart (final event observed following the %d minutes timeout)"

    .line 108
    .line 109
    invoke-interface {v5}, Lcji;->k()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    invoke-interface {v4, v6, v5}, Llpe;->t(Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    iget-object v4, v3, Lcwj;->e:Lcwh;

    .line 117
    .line 118
    invoke-virtual {v3, v4}, Lcwj;->d(Lcwh;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    sget-object v3, Lcwe;->a:Llph;

    .line 122
    .line 123
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    check-cast v4, Llpe;

    .line 128
    .line 129
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 130
    .line 131
    const/4 v6, 0x2

    .line 132
    invoke-interface {v4, v6, v5}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    check-cast v4, Llpe;

    .line 137
    .line 138
    const/16 v5, 0xd3

    .line 139
    .line 140
    const-string v7, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 141
    .line 142
    const-string v9, "onAsrResult"

    .line 143
    .line 144
    const-string v10, "CaptionsEventFuserImpl.java"

    .line 145
    .line 146
    invoke-interface {v4, v7, v9, v5, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    check-cast v4, Llpe;

    .line 151
    .line 152
    const-string v5, "onAsrResult(): receive ASR result"

    .line 153
    .line 154
    invoke-interface {v4, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object v4, v0, Ldyz;->c:Lj$/util/Optional;

    .line 158
    .line 159
    invoke-virtual {v4}, Lj$/util/Optional;->isPresent()Z

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Ljava/lang/Long;

    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 169
    .line 170
    .line 171
    move-result-wide v11

    .line 172
    const-wide/16 v13, 0x1388

    .line 173
    .line 174
    cmp-long v5, v11, v13

    .line 175
    .line 176
    if-ltz v5, :cond_4

    .line 177
    .line 178
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    check-cast v5, Llpe;

    .line 183
    .line 184
    sget-object v11, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 185
    .line 186
    invoke-interface {v5, v6, v11}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    check-cast v5, Llpe;

    .line 191
    .line 192
    const/16 v11, 0xd8

    .line 193
    .line 194
    invoke-interface {v5, v7, v9, v11, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    check-cast v5, Llpe;

    .line 199
    .line 200
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    const-string v12, "onAsrResult(): ASR latency %d millis exceeded the limit"

    .line 205
    .line 206
    invoke-interface {v5, v12, v11}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_4
    invoke-virtual {v3}, Llns;->e()Lloq;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    check-cast v5, Llpe;

    .line 214
    .line 215
    const/16 v11, 0xdb

    .line 216
    .line 217
    invoke-interface {v5, v7, v9, v11, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    check-cast v5, Llpe;

    .line 222
    .line 223
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    const-string v12, "onAsrResult(): detected ASR latency of: %d millis"

    .line 228
    .line 229
    invoke-interface {v5, v12, v11}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    iget-object v5, v1, Lcwe;->A:Lj$/util/Optional;

    .line 233
    .line 234
    invoke-virtual {v5}, Lj$/util/Optional;->isPresent()Z

    .line 235
    .line 236
    .line 237
    iget-wide v11, v1, Lcwe;->q:J

    .line 238
    .line 239
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    check-cast v4, Ljava/lang/Long;

    .line 244
    .line 245
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 246
    .line 247
    .line 248
    move-result-wide v4

    .line 249
    add-long/2addr v11, v4

    .line 250
    iput-wide v11, v1, Lcwe;->q:J

    .line 251
    .line 252
    iget v4, v1, Lcwe;->p:I

    .line 253
    .line 254
    add-int/2addr v4, v8

    .line 255
    iput v4, v1, Lcwe;->p:I

    .line 256
    .line 257
    iget-boolean v4, v0, Ldyz;->b:Z

    .line 258
    .line 259
    iget-object v5, v0, Ldyz;->a:Ljava/lang/String;

    .line 260
    .line 261
    iget-object v0, v1, Lcwe;->s:Lj$/util/Optional;

    .line 262
    .line 263
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-eqz v0, :cond_5

    .line 268
    .line 269
    :try_start_0
    iget-object v0, v1, Lcwe;->s:Lj$/util/Optional;

    .line 270
    .line 271
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-interface {v0, v5, v4}, Lcqn;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 279
    goto :goto_1

    .line 280
    :catchall_0
    move-exception v0

    .line 281
    move-object/from16 v17, v0

    .line 282
    .line 283
    sget-object v0, Lcwe;->a:Llph;

    .line 284
    .line 285
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    const-string v14, "onAsrResult"

    .line 290
    .line 291
    const/16 v15, 0xea

    .line 292
    .line 293
    const-string v12, "onAsrResult(): error while punctuating text"

    .line 294
    .line 295
    const-string v13, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 296
    .line 297
    const-string v16, "CaptionsEventFuserImpl.java"

    .line 298
    .line 299
    invoke-static/range {v11 .. v17}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 300
    .line 301
    .line 302
    goto :goto_1

    .line 303
    :cond_5
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    iget-object v11, v1, Lcwe;->G:Lj$/util/Optional;

    .line 308
    .line 309
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 310
    .line 311
    .line 312
    move-result v11

    .line 313
    if-eqz v11, :cond_6

    .line 314
    .line 315
    iget-object v11, v1, Lcwe;->r:Lj$/util/Optional;

    .line 316
    .line 317
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 318
    .line 319
    .line 320
    move-result v11

    .line 321
    if-eqz v11, :cond_6

    .line 322
    .line 323
    iget-object v11, v1, Lcwe;->r:Lj$/util/Optional;

    .line 324
    .line 325
    invoke-virtual {v11}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v11

    .line 329
    iget-object v12, v1, Lcwe;->G:Lj$/util/Optional;

    .line 330
    .line 331
    invoke-virtual {v12}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v12

    .line 335
    check-cast v12, Ljava/lang/String;

    .line 336
    .line 337
    check-cast v11, Lcsx;

    .line 338
    .line 339
    invoke-virtual {v11, v5, v12}, Lcsx;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    :cond_6
    invoke-virtual {v3}, Llns;->e()Lloq;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    check-cast v3, Llpe;

    .line 348
    .line 349
    const/16 v11, 0xef

    .line 350
    .line 351
    invoke-interface {v3, v7, v9, v11, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    check-cast v3, Llpe;

    .line 356
    .line 357
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 358
    .line 359
    .line 360
    move-result-object v11

    .line 361
    invoke-static {v0, v11}, Lj$/time/Duration;->between(Lj$/time/temporal/Temporal;Lj$/time/temporal/Temporal;)Lj$/time/Duration;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 366
    .line 367
    .line 368
    move-result-wide v11

    .line 369
    const-string v0, "onAsrResult(): Flicker reduce run duration: %s ms"

    .line 370
    .line 371
    invoke-interface {v3, v0, v11, v12}, Llpe;->u(Ljava/lang/String;J)V

    .line 372
    .line 373
    .line 374
    if-eqz v4, :cond_7

    .line 375
    .line 376
    invoke-static {v5}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    goto :goto_0

    .line 381
    :cond_7
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    :goto_0
    iput-object v0, v1, Lcwe;->G:Lj$/util/Optional;

    .line 386
    .line 387
    :goto_1
    iget-object v0, v1, Lcwe;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 388
    .line 389
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    const/4 v3, 0x0

    .line 394
    if-eqz v0, :cond_8

    .line 395
    .line 396
    iget-object v0, v1, Lcwe;->g:Lmaq;

    .line 397
    .line 398
    new-instance v6, Lcwc;

    .line 399
    .line 400
    invoke-direct {v6, v1, v5, v4, v3}, Lcwc;-><init>(Lcwe;Ljava/lang/Object;ZI)V

    .line 401
    .line 402
    .line 403
    invoke-interface {v0, v6}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 404
    .line 405
    .line 406
    goto :goto_2

    .line 407
    :cond_8
    iget v0, v1, Lcwe;->D:I

    .line 408
    .line 409
    iget-object v11, v1, Lcwe;->A:Lj$/util/Optional;

    .line 410
    .line 411
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 412
    .line 413
    .line 414
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 415
    .line 416
    .line 417
    move-result v11

    .line 418
    invoke-static {}, Lchu;->h()Lcho;

    .line 419
    .line 420
    .line 421
    move-result-object v12

    .line 422
    if-nez v11, :cond_9

    .line 423
    .line 424
    if-eqz v4, :cond_a

    .line 425
    .line 426
    :cond_9
    move v3, v8

    .line 427
    :cond_a
    invoke-virtual {v12, v3}, Lcho;->d(Z)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v12, v5}, Lcho;->e(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v12, v0}, Lcho;->f(I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v12}, Lcho;->b()Lchp;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    iget-object v3, v1, Lcwe;->x:Lchy;

    .line 441
    .line 442
    invoke-virtual {v3, v0}, Lchy;->a(Lchu;)I

    .line 443
    .line 444
    .line 445
    move-result v3

    .line 446
    if-ne v3, v6, :cond_b

    .line 447
    .line 448
    iget-object v3, v1, Lcwe;->v:Lcuh;

    .line 449
    .line 450
    invoke-interface {v3, v0}, Lcuh;->a(Lchu;)V

    .line 451
    .line 452
    .line 453
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    iput-object v0, v1, Lcwe;->E:Lj$/util/Optional;

    .line 458
    .line 459
    if-nez v11, :cond_b

    .line 460
    .line 461
    if-nez v4, :cond_b

    .line 462
    .line 463
    iget v0, v1, Lcwe;->o:I

    .line 464
    .line 465
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    add-int/2addr v0, v3

    .line 470
    iput v0, v1, Lcwe;->o:I

    .line 471
    .line 472
    :cond_b
    xor-int/lit8 v0, v4, 0x1

    .line 473
    .line 474
    iput-boolean v0, v1, Lcwe;->H:Z

    .line 475
    .line 476
    :goto_2
    if-nez v2, :cond_c

    .line 477
    .line 478
    if-nez v4, :cond_c

    .line 479
    .line 480
    iget v0, v1, Lcwe;->D:I

    .line 481
    .line 482
    add-int/2addr v0, v8

    .line 483
    iput v0, v1, Lcwe;->D:I

    .line 484
    .line 485
    sget-object v0, Lcwe;->a:Llph;

    .line 486
    .line 487
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    check-cast v0, Llpe;

    .line 492
    .line 493
    const/16 v1, 0x103

    .line 494
    .line 495
    invoke-interface {v0, v7, v9, v1, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    check-cast v0, Llpe;

    .line 500
    .line 501
    const-string v1, "onAsrResult(): Final recognition event was received"

    .line 502
    .line 503
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    :cond_c
    return-void
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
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
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public final b(Lcdn;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Ldzl;)V
    .locals 3

    .line 2
    new-instance v0, Lcug;

    iget v1, p1, Ldzl;->a:I

    invoke-static {v1}, Lcug;->b(I)I

    move-result v1

    const-string v2, "Error running ASR"

    invoke-direct {v0, v2, p1, v1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    iget-object v1, p0, Lcwe;->v:Lcuh;

    .line 3
    invoke-interface {v1, v0}, Lcuh;->b(Lcug;)V

    iget-object p0, p0, Lcwe;->w:Lcue;

    .line 4
    invoke-interface {p0, p1}, Lcue;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public final c(Ldzj;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcwe;->B:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 10
    .line 11
    const-string v3, "CaptionsEventFuserImpl.java"

    .line 12
    .line 13
    if-nez v0, :cond_5

    .line 14
    .line 15
    iget-object v0, p0, Lcwe;->c:Lcwj;

    .line 16
    .line 17
    iget-object v0, v0, Lcwj;->e:Lcwh;

    .line 18
    .line 19
    iget-object v0, v0, Lcwh;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    sget-object p0, Lcwj;->a:Llph;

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
    const/16 v4, 0x7c

    .line 38
    .line 39
    const-string v5, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine"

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
    sget-object p0, Lcwe;->a:Llph;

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
    const/16 v0, 0x120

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
    iget-object v1, p0, Lcwe;->u:Landroid/content/Context;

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
    iget-object v2, p0, Lcwe;->b:Lcji;

    .line 114
    .line 115
    invoke-static {p1, v1, v2}, Lclu;->d(Ljava/util/Locale;Landroid/os/LocaleList;Lcji;)Ljava/util/Locale;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_1
    iget-object v1, p0, Lcwe;->z:Lj$/util/Optional;

    .line 120
    .line 121
    new-instance v2, Lcvz;

    .line 122
    .line 123
    invoke-direct {v2, p1, v0}, Lcvz;-><init>(Ljava/util/Locale;Ldzi;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 127
    .line 128
    .line 129
    sget-object v1, Ldzi;->b:Ldzi;

    .line 130
    .line 131
    if-ne v0, v1, :cond_4

    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    invoke-direct {p0, p1, v0}, Lcwe;->l(Ljava/util/Locale;Z)V

    .line 135
    .line 136
    .line 137
    :cond_4
    return-void

    .line 138
    :cond_5
    :goto_2
    sget-object p0, Lcwe;->a:Llph;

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
    const/16 v0, 0x117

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
    iget-object v0, p0, Lcwe;->B:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcwe;->c:Lcwj;

    .line 8
    .line 9
    iget-object v1, v0, Lcwj;->e:Lcwh;

    .line 10
    .line 11
    iget-object v1, v1, Lcwh;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcwj;->a()V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcwb;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcwb;-><init>(Lcwe;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcwe;->g:Lmaq;

    .line 26
    .line 27
    invoke-interface {p0, v0}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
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
    iget-object v0, p0, Lcwe;->v:Lcuh;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcuh;->b(Lcug;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcwe;->w:Lcue;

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
    .locals 8

    .line 1
    sget-object v0, Lcwe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-interface {v1, v3, v2}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Llpe;

    .line 17
    .line 18
    const/16 v2, 0x13f

    .line 19
    .line 20
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 21
    .line 22
    const-string v5, "onSoundRecognitionEvent"

    .line 23
    .line 24
    const-string v6, "CaptionsEventFuserImpl.java"

    .line 25
    .line 26
    invoke-interface {v1, v4, v5, v2, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Llpe;

    .line 31
    .line 32
    const-string v2, "onSoundRecognitionEvent(): receive sound recognition result"

    .line 33
    .line 34
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcwe;->d:Lj$/util/Optional;

    .line 38
    .line 39
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    iget-boolean v1, p0, Lcwe;->I:Z

    .line 47
    .line 48
    if-nez v1, :cond_0

    .line 49
    .line 50
    iget-object v1, p0, Lcwe;->d:Lj$/util/Optional;

    .line 51
    .line 52
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v1, p1}, Lcua;->b(Lcee;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    iput-boolean v2, p0, Lcwe;->I:Z

    .line 63
    .line 64
    iget-object v1, p0, Lcwe;->v:Lcuh;

    .line 65
    .line 66
    sget-object v7, Lcui;->a:Lcui;

    .line 67
    .line 68
    invoke-interface {v1, v7}, Lcuh;->c(Lcui;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llpe;

    .line 76
    .line 77
    const/16 v1, 0x148

    .line 78
    .line 79
    invoke-interface {v0, v4, v5, v1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Llpe;

    .line 84
    .line 85
    const-string v1, "onSoundRecognitionEvent(): CALL_ANSWERED event is identified and reported"

    .line 86
    .line 87
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    iget-object v0, p0, Lcwe;->c:Lcwj;

    .line 91
    .line 92
    iget-object v1, p1, Lcee;->a:Llgq;

    .line 93
    .line 94
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v4, Lcwf;

    .line 99
    .line 100
    invoke-direct {v4}, Lcwf;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v4}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    const/4 v4, 0x3

    .line 108
    if-eqz v1, :cond_2

    .line 109
    .line 110
    invoke-virtual {v0}, Lcwj;->c()V

    .line 111
    .line 112
    .line 113
    iget-object v1, v0, Lcwj;->h:Lchx;

    .line 114
    .line 115
    invoke-virtual {v1}, Lchx;->d()V

    .line 116
    .line 117
    .line 118
    iget-object v1, v0, Lcwj;->i:Lchx;

    .line 119
    .line 120
    invoke-virtual {v1}, Lchx;->c()V

    .line 121
    .line 122
    .line 123
    iget-object v1, v0, Lcwj;->j:Lchx;

    .line 124
    .line 125
    invoke-virtual {v1}, Lchx;->b()V

    .line 126
    .line 127
    .line 128
    iget-object v0, v0, Lcwj;->j:Lchx;

    .line 129
    .line 130
    invoke-virtual {v0}, Lchx;->e()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_1

    .line 135
    .line 136
    move v0, v4

    .line 137
    goto :goto_0

    .line 138
    :cond_1
    move v0, v2

    .line 139
    goto :goto_0

    .line 140
    :cond_2
    iget-object v1, v0, Lcwj;->h:Lchx;

    .line 141
    .line 142
    invoke-virtual {v1}, Lchx;->e()Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-nez v5, :cond_3

    .line 147
    .line 148
    invoke-virtual {v1}, Lchx;->b()V

    .line 149
    .line 150
    .line 151
    iget-object v1, v0, Lcwj;->h:Lchx;

    .line 152
    .line 153
    invoke-virtual {v1}, Lchx;->e()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_3

    .line 158
    .line 159
    invoke-virtual {v0}, Lcwj;->b()V

    .line 160
    .line 161
    .line 162
    :cond_3
    iget-object v1, v0, Lcwj;->j:Lchx;

    .line 163
    .line 164
    invoke-virtual {v1}, Lchx;->a()V

    .line 165
    .line 166
    .line 167
    iget-object v1, v0, Lcwj;->i:Lchx;

    .line 168
    .line 169
    invoke-virtual {v1}, Lchx;->a()V

    .line 170
    .line 171
    .line 172
    iget-object v0, v0, Lcwj;->i:Lchx;

    .line 173
    .line 174
    iget v0, v0, Lchx;->a:I

    .line 175
    .line 176
    if-nez v0, :cond_1

    .line 177
    .line 178
    move v0, v3

    .line 179
    :goto_0
    iget-object v1, p0, Lcwe;->b:Lcji;

    .line 180
    .line 181
    invoke-interface {v1}, Lcji;->T()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-eqz v1, :cond_4

    .line 186
    .line 187
    if-ne v0, v4, :cond_4

    .line 188
    .line 189
    invoke-virtual {p0}, Lcwe;->j()Ljava/util/Locale;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-static {p1}, Lclu;->e(Ljava/util/Locale;)Ljava/util/Locale;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iget-object v0, p0, Lcwe;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Ljava/util/Locale;

    .line 204
    .line 205
    invoke-virtual {v0, p1}, Ljava/util/Locale;->getDisplayLanguage(Ljava/util/Locale;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iget-object v1, p0, Lcwe;->u:Landroid/content/Context;

    .line 210
    .line 211
    const v4, 0x7f1300a3

    .line 212
    .line 213
    .line 214
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-static {v1, p1, v4, v0}, Lws;->u(Landroid/content/Context;Ljava/util/Locale;I[Ljava/lang/Object;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-static {}, Lchu;->h()Lcho;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0, v2}, Lcho;->d(Z)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, p1}, Lcho;->e(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iget p1, p0, Lcwe;->D:I

    .line 233
    .line 234
    invoke-virtual {v0, p1}, Lcho;->f(I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0}, Lcho;->b()Lchp;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    iget-object v0, p0, Lcwe;->x:Lchy;

    .line 242
    .line 243
    invoke-virtual {v0, p1}, Lchy;->a(Lchu;)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    if-ne v0, v3, :cond_7

    .line 248
    .line 249
    iget-object p0, p0, Lcwe;->v:Lcuh;

    .line 250
    .line 251
    invoke-interface {p0, p1}, Lcuh;->a(Lchu;)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_4
    if-ne v0, v3, :cond_7

    .line 256
    .line 257
    iget-object v0, p0, Lcwe;->b:Lcji;

    .line 258
    .line 259
    invoke-interface {v0}, Lcji;->ag()Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_7

    .line 264
    .line 265
    iget-boolean v0, p0, Lcwe;->y:Z

    .line 266
    .line 267
    if-eqz v0, :cond_7

    .line 268
    .line 269
    iget-boolean v0, p0, Lcwe;->H:Z

    .line 270
    .line 271
    if-eqz v0, :cond_7

    .line 272
    .line 273
    iget-object v0, p1, Lcee;->a:Llgq;

    .line 274
    .line 275
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-nez v0, :cond_7

    .line 280
    .line 281
    iget-object v0, p1, Lcee;->a:Llgq;

    .line 282
    .line 283
    sget-object v1, Lcwe;->t:Llhz;

    .line 284
    .line 285
    const/4 v4, 0x0

    .line 286
    invoke-virtual {v0, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    check-cast v0, Lced;

    .line 291
    .line 292
    iget-object v0, v0, Lced;->a:Lchz;

    .line 293
    .line 294
    invoke-virtual {v1, v0}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_7

    .line 299
    .line 300
    iget-object p1, p1, Lcee;->a:Llgq;

    .line 301
    .line 302
    invoke-virtual {p1, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p1, Lced;

    .line 307
    .line 308
    iget-object p1, p1, Lced;->a:Lchz;

    .line 309
    .line 310
    invoke-static {}, Lchu;->g()Lchi;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v0, p1}, Lchi;->f(Lchz;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p0}, Lcwe;->j()Ljava/util/Locale;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v0, v1}, Lchi;->c(Ljava/util/Locale;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0}, Lchi;->b()Lchj;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    iget-object v1, p0, Lcwe;->x:Lchy;

    .line 329
    .line 330
    invoke-virtual {v1, v0}, Lchy;->a(Lchu;)I

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-ne v1, v3, :cond_6

    .line 335
    .line 336
    iget-object v1, p0, Lcwe;->v:Lcuh;

    .line 337
    .line 338
    invoke-interface {v1, v0}, Lcuh;->a(Lchu;)V

    .line 339
    .line 340
    .line 341
    iget-object v0, p0, Lcwe;->E:Lj$/util/Optional;

    .line 342
    .line 343
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-nez v0, :cond_5

    .line 348
    .line 349
    iget-object v0, p0, Lcwe;->E:Lj$/util/Optional;

    .line 350
    .line 351
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {p1, v0}, Lchz;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-nez v0, :cond_7

    .line 360
    .line 361
    :cond_5
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    iput-object p1, p0, Lcwe;->E:Lj$/util/Optional;

    .line 366
    .line 367
    iget p1, p0, Lcwe;->n:I

    .line 368
    .line 369
    add-int/2addr p1, v2

    .line 370
    iput p1, p0, Lcwe;->n:I

    .line 371
    .line 372
    return-void

    .line 373
    :cond_6
    iget-object p0, p0, Lcwe;->F:Lj$/util/Optional;

    .line 374
    .line 375
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 376
    .line 377
    .line 378
    :cond_7
    return-void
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
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcwe;->d:Lj$/util/Optional;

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
    iget-object p0, p0, Lcwe;->m:Ljava/util/List;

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
    iget-object p0, p0, Lcwe;->C:Ljava/util/List;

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
    invoke-direct {p0, p1, v0}, Lcwe;->l(Ljava/util/Locale;Z)V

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
    iget-object v0, p0, Lcwe;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object p0, p0, Lcwe;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcwe;->i:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lcwe;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v0, p0, Lcwe;->f:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance v2, Lcwa;

    .line 13
    .line 14
    invoke-direct {v2, v1}, Lcwa;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcwe;->i:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lcwe;->j:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lcwe;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v1, p0, Lcwe;->C:Ljava/util/List;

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
    iget-object v1, p0, Lcwe;->C:Ljava/util/List;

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
    iget-object p0, p0, Lcwe;->C:Ljava/util/List;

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
