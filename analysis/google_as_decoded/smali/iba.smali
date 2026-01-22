.class public final Liba;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static volatile a:Z = false


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Liet;

.field public final d:Lhzv;

.field public final e:Lhzw;

.field public final f:Licb;

.field public final g:Licd;

.field public final h:Lhym;

.field public final i:Lkzi;

.field public final j:Ljava/util/concurrent/Executor;

.field public final k:Lkzi;

.field public final l:Lhuz;

.field public final m:Liez;

.field public final n:Lizc;

.field public final o:Ljzm;

.field public final p:Lnzn;


# direct methods
.method static constructor <clinit>()V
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
.end method

.method public constructor <init>(Landroid/content/Context;Liet;Licb;Licd;Lhzv;Lhzw;Lhym;Ljzm;Lizc;Lnzn;Lkzi;Ljava/util/concurrent/Executor;Lkzi;Lhuz;Liez;)V
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    move-object v1, p1

    .line 6
    iput-object v1, v0, Liba;->b:Landroid/content/Context;

    .line 7
    .line 8
    move-object v1, p2

    .line 9
    iput-object v1, v0, Liba;->c:Liet;

    .line 10
    .line 11
    move-object v1, p3

    .line 12
    iput-object v1, v0, Liba;->f:Licb;

    .line 13
    .line 14
    move-object v1, p4

    .line 15
    iput-object v1, v0, Liba;->g:Licd;

    .line 16
    .line 17
    move-object v1, p5

    .line 18
    iput-object v1, v0, Liba;->d:Lhzv;

    .line 19
    .line 20
    move-object v1, p6

    .line 21
    iput-object v1, v0, Liba;->e:Lhzw;

    .line 22
    .line 23
    move-object v1, p7

    .line 24
    iput-object v1, v0, Liba;->h:Lhym;

    .line 25
    .line 26
    move-object v1, p8

    .line 27
    iput-object v1, v0, Liba;->o:Ljzm;

    .line 28
    .line 29
    move-object v1, p9

    .line 30
    iput-object v1, v0, Liba;->n:Lizc;

    .line 31
    .line 32
    move-object v1, p10

    .line 33
    iput-object v1, v0, Liba;->p:Lnzn;

    .line 34
    .line 35
    move-object v1, p11

    .line 36
    iput-object v1, v0, Liba;->i:Lkzi;

    .line 37
    .line 38
    move-object v1, p12

    .line 39
    iput-object v1, v0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 40
    .line 41
    move-object v1, p13

    .line 42
    iput-object v1, v0, Liba;->k:Lkzi;

    .line 43
    .line 44
    move-object/from16 v1, p14

    .line 45
    .line 46
    iput-object v1, v0, Liba;->l:Lhuz;

    .line 47
    .line 48
    move-object/from16 v1, p15

    .line 49
    .line 50
    iput-object v1, v0, Liba;->m:Liez;

    .line 51
    .line 52
    return-void
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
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
.end method

.method public static final f(Lhvj;)Lman;
    .locals 2

    .line 1
    iget-wide v0, p0, Lhvj;->s:J

    .line 2
    .line 3
    sget-object p0, Lmai;->a:Lman;

    .line 4
    .line 5
    return-object p0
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


# virtual methods
.method public final a()Lman;
    .locals 3

    .line 1
    iget-object v0, p0, Liba;->f:Licb;

    .line 2
    .line 3
    invoke-virtual {v0}, Licb;->b()Lman;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Liar;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, v2}, Liar;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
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

.method public final b(ZLlzc;)Lman;
    .locals 3

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    invoke-virtual {p0}, Liba;->e()Lman;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Liay;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, p0, p1, p2, v2}, Liay;-><init>(Liba;ZLlzc;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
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

.method public final c(Lhvs;Lkzi;Llzc;)Lman;
    .locals 2

    .line 1
    iget-object v0, p1, Lhvs;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p1, Lhvs;->d:Ljava/lang/String;

    .line 4
    .line 5
    sget v0, Liey;->a:I

    .line 6
    .line 7
    invoke-virtual {p0}, Liba;->e()Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lias;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, p2, p3}, Lias;-><init>(Liba;Lhvs;Lkzi;Llzc;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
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
.end method

.method public final d(Lhvs;Z)Lman;
    .locals 3

    .line 1
    iget-object v0, p1, Lhvs;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p1, Lhvs;->d:Ljava/lang/String;

    .line 4
    .line 5
    sget v0, Liey;->a:I

    .line 6
    .line 7
    invoke-virtual {p0}, Liba;->e()Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Liay;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, p0, p1, p2, v2}, Liay;-><init>(Liba;Lhvs;ZI)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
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

.method public final e()Lman;
    .locals 4

    .line 1
    sget-boolean v0, Liba;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lmai;->a:Lman;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object v0, Lmai;->a:Lman;

    .line 9
    .line 10
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Liar;

    .line 15
    .line 16
    const/4 v2, 0x6

    .line 17
    invoke-direct {v1, p0, v2}, Liar;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Liar;

    .line 27
    .line 28
    const/4 v3, 0x7

    .line 29
    invoke-direct {v1, p0, v3}, Liar;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Liar;

    .line 39
    .line 40
    const/16 v3, 0x8

    .line 41
    .line 42
    invoke-direct {v1, p0, v3}, Liar;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 46
    .line 47
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Liar;

    .line 52
    .line 53
    const/16 v3, 0x9

    .line 54
    .line 55
    invoke-direct {v1, p0, v3}, Liar;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 59
    .line 60
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v1, Liaq;

    .line 65
    .line 66
    invoke-direct {v1, v2}, Liaq;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Liba;->j:Ljava/util/concurrent/Executor;

    .line 70
    .line 71
    invoke-virtual {v0, v1, p0}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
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
