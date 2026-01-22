.class public final Legy;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field final synthetic a:Legz;

.field public final b:Lmns;

.field private final c:Lkzz;

.field private final d:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Legz;Lmsg;Ljava/lang/Long;)V
    .locals 3

    .line 1
    iput-object p1, p0, Legy;->a:Legz;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Legz;->c:Llai;

    .line 7
    .line 8
    invoke-static {p1}, Lkzz;->b(Llai;)Lkzz;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Legy;->c:Lkzz;

    .line 13
    .line 14
    sget-object p1, Lbgr;->a:Lbgr;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Legy;->b:Lmns;

    .line 21
    .line 22
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 23
    .line 24
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lmns;->o()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 34
    .line 35
    move-object v1, v0

    .line 36
    check-cast v1, Lbgr;

    .line 37
    .line 38
    iget p2, p2, Lmsg;->X:I

    .line 39
    .line 40
    iput p2, v1, Lbgr;->c:I

    .line 41
    .line 42
    iget p2, v1, Lbgr;->b:I

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    or-int/2addr p2, v2

    .line 46
    iput p2, v1, Lbgr;->b:I

    .line 47
    .line 48
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Lmns;->o()V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object p1, p1, Lmns;->b:Lmnz;

    .line 58
    .line 59
    check-cast p1, Lbgr;

    .line 60
    .line 61
    iget p2, p1, Lbgr;->b:I

    .line 62
    .line 63
    or-int/lit8 p2, p2, 0x4

    .line 64
    .line 65
    iput p2, p1, Lbgr;->b:I

    .line 66
    .line 67
    iput v2, p1, Lbgr;->e:I

    .line 68
    .line 69
    iput-object p3, p0, Legy;->d:Ljava/lang/Long;

    .line 70
    .line 71
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, v0}, Legy;->f(I)V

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

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0}, Legy;->f(I)V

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

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0}, Legy;->f(I)V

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

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Legy;->f(I)V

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

.method public final e()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Legy;->f(I)V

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

.method public final f(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Legy;->b:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lmns;->o()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, v0, Lmns;->b:Lmnz;

    .line 15
    .line 16
    check-cast v0, Lbgr;

    .line 17
    .line 18
    sget-object v1, Lbgr;->a:Lbgr;

    .line 19
    .line 20
    add-int/lit8 p1, p1, -0x1

    .line 21
    .line 22
    iput p1, v0, Lbgr;->d:I

    .line 23
    .line 24
    iget p1, v0, Lbgr;->b:I

    .line 25
    .line 26
    or-int/lit8 p1, p1, 0x2

    .line 27
    .line 28
    iput p1, v0, Lbgr;->b:I

    .line 29
    .line 30
    iget-object p1, p0, Legy;->d:Ljava/lang/Long;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p1, p0, Legy;->c:Lkzz;

    .line 40
    .line 41
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lkzz;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    :goto_0
    iget-object p1, p0, Legy;->a:Legz;

    .line 48
    .line 49
    iget-object p1, p1, Legz;->e:Legq;

    .line 50
    .line 51
    invoke-interface {p1, v0, v1}, Legq;->b(J)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-interface {p1, v0}, Legq;->a(I)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    iget-object p1, p0, Legy;->b:Lmns;

    .line 60
    .line 61
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 62
    .line 63
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p1}, Lmns;->o()V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object p1, p1, Lmns;->b:Lmnz;

    .line 73
    .line 74
    check-cast p1, Lbgr;

    .line 75
    .line 76
    iget v2, p1, Lbgr;->b:I

    .line 77
    .line 78
    or-int/lit8 v2, v2, 0x8

    .line 79
    .line 80
    iput v2, p1, Lbgr;->b:I

    .line 81
    .line 82
    iput-wide v0, p1, Lbgr;->f:J

    .line 83
    .line 84
    iget-object p1, p0, Legy;->a:Legz;

    .line 85
    .line 86
    new-instance v0, Legx;

    .line 87
    .line 88
    invoke-direct {v0, p0}, Legx;-><init>(Legy;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, p1, Legz;->d:Ljava/util/concurrent/ExecutorService;

    .line 92
    .line 93
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 94
    .line 95
    .line 96
    return-void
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

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Legy;->b:Lmns;

    .line 2
    .line 3
    iget-object v0, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v0, Lbgr;

    .line 6
    .line 7
    iget v0, v0, Lbgr;->c:I

    .line 8
    .line 9
    invoke-static {v0}, Lmsg;->b(I)Lmsg;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lmsg;->a:Lmsg;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Lmsg;->name()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Legy;->c:Lkzz;

    .line 22
    .line 23
    iget-object p0, p0, Legy;->b:Lmns;

    .line 24
    .line 25
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 26
    .line 27
    check-cast p0, Lbgr;

    .line 28
    .line 29
    iget v2, p0, Lbgr;->d:I

    .line 30
    .line 31
    invoke-static {v2}, Ldor;->D(I)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    packed-switch v2, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    const-string v2, "TIMEOUT"

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :pswitch_0
    const-string v2, "DUPLICATE"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :pswitch_1
    const-string v2, "FAILED_INTERNAL"

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :pswitch_2
    const-string v2, "FAILED_DEPENDENCY"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :pswitch_3
    const-string v2, "FAILED_VALIDATION"

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :pswitch_4
    const-string v2, "STATUS_FAILED"

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :pswitch_5
    const-string v2, "STATUS_SUCCEEDED"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :goto_0
    :pswitch_6
    const-string v2, "STATUS_UNKNOWN"

    .line 63
    .line 64
    :goto_1
    iget p0, p0, Lbgr;->e:I

    .line 65
    .line 66
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string v0, "StartedOperation{OpType=%s, Elapsed=%s, LastStatus=%s, LastCount=%s}"

    .line 75
    .line 76
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
