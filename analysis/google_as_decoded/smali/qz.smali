.class public final Lqz;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static a:Z = false

.field public static b:J


# instance fields
.field public c:Z

.field d:I

.field e:[Lqy;

.field public f:Z

.field public g:Z

.field h:I

.field i:I

.field public final j:Liru;

.field private k:I

.field private l:I

.field private m:I

.field private n:[Z

.field private o:I

.field private p:[Lrd;

.field private q:I

.field private final r:Lqy;

.field private s:Lqy;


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

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x3e8

    .line 5
    .line 6
    iput v0, p0, Lqz;->k:I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, Lqz;->c:Z

    .line 10
    .line 11
    iput v1, p0, Lqz;->d:I

    .line 12
    .line 13
    const/16 v2, 0x20

    .line 14
    .line 15
    iput v2, p0, Lqz;->l:I

    .line 16
    .line 17
    iput v2, p0, Lqz;->m:I

    .line 18
    .line 19
    iput-boolean v1, p0, Lqz;->f:Z

    .line 20
    .line 21
    iput-boolean v1, p0, Lqz;->g:Z

    .line 22
    .line 23
    new-array v3, v2, [Z

    .line 24
    .line 25
    iput-object v3, p0, Lqz;->n:[Z

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    iput v3, p0, Lqz;->h:I

    .line 29
    .line 30
    iput v1, p0, Lqz;->i:I

    .line 31
    .line 32
    iput v2, p0, Lqz;->o:I

    .line 33
    .line 34
    new-array v0, v0, [Lrd;

    .line 35
    .line 36
    iput-object v0, p0, Lqz;->p:[Lrd;

    .line 37
    .line 38
    iput v1, p0, Lqz;->q:I

    .line 39
    .line 40
    new-array v0, v2, [Lqy;

    .line 41
    .line 42
    iput-object v0, p0, Lqz;->e:[Lqy;

    .line 43
    .line 44
    invoke-direct {p0}, Lqz;->t()V

    .line 45
    .line 46
    .line 47
    new-instance v0, Liru;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, v1}, Liru;-><init>([B)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lqz;->j:Liru;

    .line 54
    .line 55
    new-instance v1, Lrc;

    .line 56
    .line 57
    invoke-direct {v1, v0}, Lrc;-><init>(Liru;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lqz;->r:Lqy;

    .line 61
    .line 62
    new-instance v1, Lqy;

    .line 63
    .line 64
    invoke-direct {v1, v0}, Lqy;-><init>(Liru;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lqz;->s:Lqy;

    .line 68
    .line 69
    return-void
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

.method public static final o(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p0, Lrh;

    .line 2
    .line 3
    iget-object p0, p0, Lrh;->h:Lrd;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget p0, p0, Lrd;->f:F

    .line 8
    .line 9
    const/high16 v0, 0x3f000000    # 0.5f

    .line 10
    .line 11
    add-float/2addr p0, v0

    .line 12
    float-to-int p0, p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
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

.method private final q(Lqy;)V
    .locals 7

    .line 1
    iget-boolean v0, p1, Lqy;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lqy;->a:Lrd;

    .line 6
    .line 7
    iget p1, p1, Lqy;->b:F

    .line 8
    .line 9
    invoke-virtual {v0, p0, p1}, Lrd;->d(Lqz;F)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lqz;->e:[Lqy;

    .line 14
    .line 15
    iget v1, p0, Lqz;->i:I

    .line 16
    .line 17
    aput-object p1, v0, v1

    .line 18
    .line 19
    iget-object v0, p1, Lqy;->a:Lrd;

    .line 20
    .line 21
    iput v1, v0, Lrd;->d:I

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    iput v1, p0, Lqz;->i:I

    .line 26
    .line 27
    invoke-virtual {v0, p0, p1}, Lrd;->e(Lqz;Lqy;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-boolean p1, p0, Lqz;->c:Z

    .line 31
    .line 32
    if-eqz p1, :cond_7

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    move v0, p1

    .line 36
    :goto_1
    iget v1, p0, Lqz;->i:I

    .line 37
    .line 38
    if-ge v0, v1, :cond_6

    .line 39
    .line 40
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 41
    .line 42
    aget-object v1, v1, v0

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 47
    .line 48
    const-string v2, "WTF"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 54
    .line 55
    aget-object v1, v1, v0

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    iget-boolean v2, v1, Lqy;->d:Z

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 64
    .line 65
    iget v3, v1, Lqy;->b:F

    .line 66
    .line 67
    invoke-virtual {v2, p0, v3}, Lrd;->d(Lqz;F)V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lqz;->j:Liru;

    .line 71
    .line 72
    iget-object v2, v2, Liru;->c:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Lout;

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Lout;->h(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    aput-object v2, v1, v0

    .line 83
    .line 84
    add-int/lit8 v1, v0, 0x1

    .line 85
    .line 86
    move v3, v1

    .line 87
    :goto_2
    iget v4, p0, Lqz;->i:I

    .line 88
    .line 89
    if-ge v1, v4, :cond_3

    .line 90
    .line 91
    iget-object v3, p0, Lqz;->e:[Lqy;

    .line 92
    .line 93
    add-int/lit8 v4, v1, -0x1

    .line 94
    .line 95
    aget-object v5, v3, v1

    .line 96
    .line 97
    aput-object v5, v3, v4

    .line 98
    .line 99
    iget-object v3, v5, Lqy;->a:Lrd;

    .line 100
    .line 101
    iget v5, v3, Lrd;->d:I

    .line 102
    .line 103
    if-ne v5, v1, :cond_2

    .line 104
    .line 105
    iput v4, v3, Lrd;->d:I

    .line 106
    .line 107
    :cond_2
    add-int/lit8 v3, v1, 0x1

    .line 108
    .line 109
    move v6, v3

    .line 110
    move v3, v1

    .line 111
    move v1, v6

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    if-ge v3, v4, :cond_4

    .line 114
    .line 115
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 116
    .line 117
    aput-object v2, v1, v3

    .line 118
    .line 119
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 120
    .line 121
    iput v4, p0, Lqz;->i:I

    .line 122
    .line 123
    add-int/lit8 v0, v0, -0x1

    .line 124
    .line 125
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_6
    iput-boolean p1, p0, Lqz;->c:Z

    .line 129
    .line 130
    :cond_7
    return-void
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

.method private final r()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lqz;->i:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 11
    .line 12
    iget v1, v1, Lqy;->b:F

    .line 13
    .line 14
    iput v1, v2, Lrd;->f:F

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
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

.method private final s()V
    .locals 2

    .line 1
    iget v0, p0, Lqz;->l:I

    .line 2
    .line 3
    add-int/2addr v0, v0

    .line 4
    iput v0, p0, Lqz;->l:I

    .line 5
    .line 6
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 7
    .line 8
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, [Lqy;

    .line 13
    .line 14
    iput-object v0, p0, Lqz;->e:[Lqy;

    .line 15
    .line 16
    iget-object v0, p0, Lqz;->j:Liru;

    .line 17
    .line 18
    iget-object v0, v0, Liru;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget v1, p0, Lqz;->l:I

    .line 21
    .line 22
    check-cast v0, [Ljava/lang/Object;

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [Lrd;

    .line 29
    .line 30
    iget-object v1, p0, Lqz;->j:Liru;

    .line 31
    .line 32
    iput-object v0, v1, Liru;->b:Ljava/lang/Object;

    .line 33
    .line 34
    iget v0, p0, Lqz;->l:I

    .line 35
    .line 36
    new-array v1, v0, [Z

    .line 37
    .line 38
    iput-object v1, p0, Lqz;->n:[Z

    .line 39
    .line 40
    iput v0, p0, Lqz;->m:I

    .line 41
    .line 42
    iput v0, p0, Lqz;->o:I

    .line 43
    .line 44
    return-void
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

.method private final t()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lqz;->i:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lqz;->j:Liru;

    .line 13
    .line 14
    iget-object v2, v2, Liru;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lout;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lout;->h(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object v2, v1, v0

    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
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

.method private final u(Lqy;)V
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget v2, p0, Lqz;->h:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lqz;->n:[Z

    .line 8
    .line 9
    aput-boolean v0, v2, v1

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v0

    .line 15
    move v2, v1

    .line 16
    :cond_1
    :goto_1
    if-nez v1, :cond_a

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    add-int/2addr v2, v1

    .line 20
    iget v3, p0, Lqz;->h:I

    .line 21
    .line 22
    add-int/2addr v3, v3

    .line 23
    if-lt v2, v3, :cond_2

    .line 24
    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_2
    iget-object v3, p1, Lqy;->a:Lrd;

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    iget-object v4, p0, Lqz;->n:[Z

    .line 32
    .line 33
    iget v3, v3, Lrd;->c:I

    .line 34
    .line 35
    aput-boolean v1, v4, v3

    .line 36
    .line 37
    :cond_3
    iget-object v3, p0, Lqz;->n:[Z

    .line 38
    .line 39
    invoke-virtual {p1, v3}, Lqy;->k([Z)Lrd;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    iget-object v4, p0, Lqz;->n:[Z

    .line 46
    .line 47
    iget v5, v3, Lrd;->c:I

    .line 48
    .line 49
    aget-boolean v6, v4, v5

    .line 50
    .line 51
    if-nez v6, :cond_a

    .line 52
    .line 53
    aput-boolean v1, v4, v5

    .line 54
    .line 55
    :cond_4
    if-eqz v3, :cond_1

    .line 56
    .line 57
    const/4 v4, -0x1

    .line 58
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 59
    .line 60
    .line 61
    move v6, v0

    .line 62
    move v7, v4

    .line 63
    :goto_2
    iget v8, p0, Lqz;->i:I

    .line 64
    .line 65
    if-ge v6, v8, :cond_8

    .line 66
    .line 67
    iget-object v8, p0, Lqz;->e:[Lqy;

    .line 68
    .line 69
    aget-object v8, v8, v6

    .line 70
    .line 71
    iget-object v9, v8, Lqy;->a:Lrd;

    .line 72
    .line 73
    iget v9, v9, Lrd;->n:I

    .line 74
    .line 75
    if-ne v9, v1, :cond_5

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    iget-boolean v9, v8, Lqy;->d:Z

    .line 79
    .line 80
    if-nez v9, :cond_7

    .line 81
    .line 82
    iget-object v9, v8, Lqy;->e:Lqx;

    .line 83
    .line 84
    iget v10, v9, Lqx;->e:I

    .line 85
    .line 86
    if-eq v10, v4, :cond_7

    .line 87
    .line 88
    move v11, v0

    .line 89
    :goto_3
    if-eq v10, v4, :cond_7

    .line 90
    .line 91
    iget v12, v9, Lqx;->a:I

    .line 92
    .line 93
    if-ge v11, v12, :cond_7

    .line 94
    .line 95
    iget-object v12, v9, Lqx;->b:[I

    .line 96
    .line 97
    aget v12, v12, v10

    .line 98
    .line 99
    iget v13, v3, Lrd;->c:I

    .line 100
    .line 101
    if-ne v12, v13, :cond_6

    .line 102
    .line 103
    iget-object v9, v8, Lqy;->e:Lqx;

    .line 104
    .line 105
    invoke-virtual {v9, v3}, Lqx;->a(Lrd;)F

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    const/4 v10, 0x0

    .line 110
    cmpg-float v10, v9, v10

    .line 111
    .line 112
    if-gez v10, :cond_7

    .line 113
    .line 114
    iget v8, v8, Lqy;->b:F

    .line 115
    .line 116
    neg-float v8, v8

    .line 117
    div-float/2addr v8, v9

    .line 118
    cmpg-float v9, v8, v5

    .line 119
    .line 120
    if-gez v9, :cond_7

    .line 121
    .line 122
    move v7, v6

    .line 123
    move v5, v8

    .line 124
    goto :goto_4

    .line 125
    :cond_6
    iget-object v12, v9, Lqx;->c:[I

    .line 126
    .line 127
    aget v10, v12, v10

    .line 128
    .line 129
    add-int/lit8 v11, v11, 0x1

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_8
    if-ltz v7, :cond_9

    .line 136
    .line 137
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 138
    .line 139
    aget-object v1, v1, v7

    .line 140
    .line 141
    iget-object v5, v1, Lqy;->a:Lrd;

    .line 142
    .line 143
    iput v4, v5, Lrd;->d:I

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Lqy;->b(Lrd;)V

    .line 146
    .line 147
    .line 148
    iget-object v3, v1, Lqy;->a:Lrd;

    .line 149
    .line 150
    iput v7, v3, Lrd;->d:I

    .line 151
    .line 152
    invoke-virtual {v3, p0, v1}, Lrd;->e(Lqz;Lqy;)V

    .line 153
    .line 154
    .line 155
    :cond_9
    move v1, v0

    .line 156
    goto/16 :goto_1

    .line 157
    .line 158
    :cond_a
    :goto_5
    return-void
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

.method private final v(I)Lrd;
    .locals 3

    .line 1
    iget-object v0, p0, Lqz;->j:Liru;

    .line 2
    .line 3
    iget-object v0, v0, Liru;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lout;

    .line 6
    .line 7
    invoke-virtual {v0}, Lout;->g()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lrd;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lrd;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lrd;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput p1, v0, Lrd;->n:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Lrd;->c()V

    .line 24
    .line 25
    .line 26
    iput p1, v0, Lrd;->n:I

    .line 27
    .line 28
    :goto_0
    iget p1, p0, Lqz;->q:I

    .line 29
    .line 30
    iget v1, p0, Lqz;->k:I

    .line 31
    .line 32
    if-lt p1, v1, :cond_1

    .line 33
    .line 34
    add-int/2addr v1, v1

    .line 35
    iput v1, p0, Lqz;->k:I

    .line 36
    .line 37
    iget-object p1, p0, Lqz;->p:[Lrd;

    .line 38
    .line 39
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, [Lrd;

    .line 44
    .line 45
    iput-object p1, p0, Lqz;->p:[Lrd;

    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, Lqz;->p:[Lrd;

    .line 48
    .line 49
    iget v1, p0, Lqz;->q:I

    .line 50
    .line 51
    add-int/lit8 v2, v1, 0x1

    .line 52
    .line 53
    iput v2, p0, Lqz;->q:I

    .line 54
    .line 55
    aput-object v0, p1, v1

    .line 56
    .line 57
    return-object v0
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
.end method


# virtual methods
.method public final a()Lqy;
    .locals 5

    .line 1
    iget-object v0, p0, Lqz;->j:Liru;

    .line 2
    .line 3
    iget-object v0, v0, Liru;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lout;

    .line 6
    .line 7
    invoke-virtual {v0}, Lout;->g()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lqy;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lqz;->j:Liru;

    .line 16
    .line 17
    new-instance v0, Lqy;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lqy;-><init>(Liru;)V

    .line 20
    .line 21
    .line 22
    sget-wide v1, Lqz;->b:J

    .line 23
    .line 24
    const-wide/16 v3, 0x1

    .line 25
    .line 26
    add-long/2addr v1, v3

    .line 27
    sput-wide v1, Lqz;->b:J

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    iput-object p0, v0, Lqy;->a:Lrd;

    .line 32
    .line 33
    iget-object p0, v0, Lqy;->e:Lqx;

    .line 34
    .line 35
    invoke-virtual {p0}, Lqx;->f()V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    iput p0, v0, Lqy;->b:F

    .line 40
    .line 41
    const/4 p0, 0x0

    .line 42
    iput-boolean p0, v0, Lqy;->d:Z

    .line 43
    .line 44
    :goto_0
    sget p0, Lrd;->a:I

    .line 45
    .line 46
    add-int/lit8 p0, p0, 0x1

    .line 47
    .line 48
    sput p0, Lrd;->a:I

    .line 49
    .line 50
    return-object v0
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

.method public final b(Ljava/lang/Object;)Lrd;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget v0, p0, Lqz;->h:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    add-int/2addr v0, v1

    .line 9
    iget v2, p0, Lqz;->m:I

    .line 10
    .line 11
    if-lt v0, v2, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Lqz;->s()V

    .line 14
    .line 15
    .line 16
    :cond_1
    check-cast p1, Lrh;

    .line 17
    .line 18
    iget-object v0, p1, Lrh;->h:Lrd;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Lrh;->i()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p1, Lrh;->h:Lrd;

    .line 26
    .line 27
    :cond_2
    iget p1, v0, Lrd;->c:I

    .line 28
    .line 29
    const/4 v2, -0x1

    .line 30
    if-eq p1, v2, :cond_4

    .line 31
    .line 32
    iget v3, p0, Lqz;->d:I

    .line 33
    .line 34
    if-gt p1, v3, :cond_3

    .line 35
    .line 36
    iget-object v3, p0, Lqz;->j:Liru;

    .line 37
    .line 38
    iget-object v3, v3, Liru;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, [Lrd;

    .line 41
    .line 42
    aget-object v3, v3, p1

    .line 43
    .line 44
    if-nez v3, :cond_5

    .line 45
    .line 46
    :cond_3
    if-eq p1, v2, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0}, Lrd;->c()V

    .line 49
    .line 50
    .line 51
    :cond_4
    iget p1, p0, Lqz;->d:I

    .line 52
    .line 53
    add-int/2addr p1, v1

    .line 54
    iput p1, p0, Lqz;->d:I

    .line 55
    .line 56
    iget v2, p0, Lqz;->h:I

    .line 57
    .line 58
    add-int/2addr v2, v1

    .line 59
    iput v2, p0, Lqz;->h:I

    .line 60
    .line 61
    iput p1, v0, Lrd;->c:I

    .line 62
    .line 63
    iput v1, v0, Lrd;->n:I

    .line 64
    .line 65
    iget-object p0, p0, Lqz;->j:Liru;

    .line 66
    .line 67
    iget-object p0, p0, Liru;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, [Lrd;

    .line 70
    .line 71
    aput-object v0, p0, p1

    .line 72
    .line 73
    :cond_5
    return-object v0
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
.end method

.method public final c()Lrd;
    .locals 3

    .line 1
    iget v0, p0, Lqz;->h:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, Lqz;->m:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lqz;->s()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x3

    .line 13
    invoke-direct {p0, v0}, Lqz;->v(I)Lrd;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, p0, Lqz;->d:I

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    iput v1, p0, Lqz;->d:I

    .line 22
    .line 23
    iget v2, p0, Lqz;->h:I

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    iput v2, p0, Lqz;->h:I

    .line 28
    .line 29
    iput v1, v0, Lrd;->c:I

    .line 30
    .line 31
    iget-object p0, p0, Lqz;->j:Liru;

    .line 32
    .line 33
    iget-object p0, p0, Liru;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, [Lrd;

    .line 36
    .line 37
    aput-object v0, p0, v1

    .line 38
    .line 39
    return-object v0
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

.method public final d(Lrd;Lrd;IFLrd;Lrd;II)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-ne p2, p5, :cond_0

    .line 8
    .line 9
    iget-object p3, v0, Lqy;->e:Lqx;

    .line 10
    .line 11
    invoke-virtual {p3, p1, v1}, Lqx;->g(Lrd;F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 15
    .line 16
    invoke-virtual {p1, p6, v1}, Lqx;->g(Lrd;F)V

    .line 17
    .line 18
    .line 19
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 20
    .line 21
    const/high16 p3, -0x40000000    # -2.0f

    .line 22
    .line 23
    invoke-virtual {p1, p2, p3}, Lqx;->g(Lrd;F)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/high16 v2, 0x3f000000    # 0.5f

    .line 28
    .line 29
    cmpl-float v2, p4, v2

    .line 30
    .line 31
    const/high16 v3, -0x40800000    # -1.0f

    .line 32
    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    iget-object p4, v0, Lqy;->e:Lqx;

    .line 36
    .line 37
    invoke-virtual {p4, p1, v1}, Lqx;->g(Lrd;F)V

    .line 38
    .line 39
    .line 40
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 41
    .line 42
    invoke-virtual {p1, p2, v3}, Lqx;->g(Lrd;F)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 46
    .line 47
    invoke-virtual {p1, p5, v3}, Lqx;->g(Lrd;F)V

    .line 48
    .line 49
    .line 50
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 51
    .line 52
    invoke-virtual {p1, p6, v1}, Lqx;->g(Lrd;F)V

    .line 53
    .line 54
    .line 55
    if-gtz p3, :cond_1

    .line 56
    .line 57
    if-lez p7, :cond_6

    .line 58
    .line 59
    :cond_1
    neg-int p1, p3

    .line 60
    add-int/2addr p1, p7

    .line 61
    int-to-float p1, p1

    .line 62
    iput p1, v0, Lqy;->b:F

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 v2, 0x0

    .line 66
    cmpg-float v2, p4, v2

    .line 67
    .line 68
    if-gtz v2, :cond_3

    .line 69
    .line 70
    iget-object p4, v0, Lqy;->e:Lqx;

    .line 71
    .line 72
    invoke-virtual {p4, p1, v3}, Lqx;->g(Lrd;F)V

    .line 73
    .line 74
    .line 75
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 76
    .line 77
    invoke-virtual {p1, p2, v1}, Lqx;->g(Lrd;F)V

    .line 78
    .line 79
    .line 80
    int-to-float p1, p3

    .line 81
    iput p1, v0, Lqy;->b:F

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    cmpl-float v2, p4, v1

    .line 85
    .line 86
    if-ltz v2, :cond_4

    .line 87
    .line 88
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 89
    .line 90
    invoke-virtual {p1, p6, v3}, Lqx;->g(Lrd;F)V

    .line 91
    .line 92
    .line 93
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 94
    .line 95
    invoke-virtual {p1, p5, v1}, Lqx;->g(Lrd;F)V

    .line 96
    .line 97
    .line 98
    neg-int p1, p7

    .line 99
    int-to-float p1, p1

    .line 100
    iput p1, v0, Lqy;->b:F

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    iget-object v2, v0, Lqy;->e:Lqx;

    .line 104
    .line 105
    sub-float/2addr v1, p4

    .line 106
    invoke-virtual {v2, p1, v1}, Lqx;->g(Lrd;F)V

    .line 107
    .line 108
    .line 109
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 110
    .line 111
    neg-float v2, v1

    .line 112
    invoke-virtual {p1, p2, v2}, Lqx;->g(Lrd;F)V

    .line 113
    .line 114
    .line 115
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 116
    .line 117
    neg-float p2, p4

    .line 118
    invoke-virtual {p1, p5, p2}, Lqx;->g(Lrd;F)V

    .line 119
    .line 120
    .line 121
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 122
    .line 123
    invoke-virtual {p1, p6, p4}, Lqx;->g(Lrd;F)V

    .line 124
    .line 125
    .line 126
    if-gtz p3, :cond_5

    .line 127
    .line 128
    if-lez p7, :cond_6

    .line 129
    .line 130
    :cond_5
    neg-int p1, p3

    .line 131
    int-to-float p2, p7

    .line 132
    mul-float/2addr p2, p4

    .line 133
    int-to-float p1, p1

    .line 134
    mul-float/2addr p1, v1

    .line 135
    add-float/2addr p1, p2

    .line 136
    iput p1, v0, Lqy;->b:F

    .line 137
    .line 138
    :cond_6
    :goto_0
    const/16 p1, 0x8

    .line 139
    .line 140
    if-eq p8, p1, :cond_7

    .line 141
    .line 142
    invoke-virtual {v0, p0, p8}, Lqy;->f(Lqz;I)V

    .line 143
    .line 144
    .line 145
    :cond_7
    invoke-virtual {p0, v0}, Lqz;->e(Lqy;)V

    .line 146
    .line 147
    .line 148
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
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
    .line 501
    .line 502
.end method

.method public final e(Lqy;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lqz;->i:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    add-int/2addr v2, v3

    .line 9
    iget v4, v0, Lqz;->o:I

    .line 10
    .line 11
    if-ge v2, v4, :cond_0

    .line 12
    .line 13
    iget v2, v0, Lqz;->h:I

    .line 14
    .line 15
    add-int/2addr v2, v3

    .line 16
    iget v4, v0, Lqz;->m:I

    .line 17
    .line 18
    if-lt v2, v4, :cond_1

    .line 19
    .line 20
    :cond_0
    invoke-direct/range {p0 .. p0}, Lqz;->s()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-boolean v2, v1, Lqy;->d:Z

    .line 24
    .line 25
    if-nez v2, :cond_1f

    .line 26
    .line 27
    iget-object v2, v0, Lqz;->e:[Lqy;

    .line 28
    .line 29
    array-length v2, v2

    .line 30
    const/4 v4, -0x1

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    goto :goto_5

    .line 34
    :cond_2
    const/4 v2, 0x0

    .line 35
    :goto_0
    if-nez v2, :cond_8

    .line 36
    .line 37
    iget-object v6, v1, Lqy;->e:Lqx;

    .line 38
    .line 39
    iget v6, v6, Lqx;->a:I

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    :goto_1
    if-ge v7, v6, :cond_4

    .line 43
    .line 44
    iget-object v8, v1, Lqy;->e:Lqx;

    .line 45
    .line 46
    invoke-virtual {v8, v7}, Lqx;->d(I)Lrd;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    iget v9, v8, Lrd;->d:I

    .line 51
    .line 52
    if-ne v9, v4, :cond_3

    .line 53
    .line 54
    iget-boolean v9, v8, Lrd;->g:Z

    .line 55
    .line 56
    if-nez v9, :cond_3

    .line 57
    .line 58
    iget-boolean v8, v8, Lrd;->m:Z

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    iget-object v9, v1, Lqy;->c:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    iget-object v6, v1, Lqy;->c:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-lez v6, :cond_7

    .line 76
    .line 77
    const/4 v7, 0x0

    .line 78
    :goto_3
    if-ge v7, v6, :cond_6

    .line 79
    .line 80
    iget-object v8, v1, Lqy;->c:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    check-cast v8, Lrd;

    .line 87
    .line 88
    iget-boolean v9, v8, Lrd;->g:Z

    .line 89
    .line 90
    if-eqz v9, :cond_5

    .line 91
    .line 92
    invoke-virtual {v1, v0, v8, v3}, Lqy;->c(Lqz;Lrd;Z)V

    .line 93
    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    iget-boolean v9, v8, Lrd;->m:Z

    .line 97
    .line 98
    iget-object v9, v0, Lqz;->e:[Lqy;

    .line 99
    .line 100
    iget v8, v8, Lrd;->d:I

    .line 101
    .line 102
    aget-object v8, v9, v8

    .line 103
    .line 104
    invoke-virtual {v1, v0, v8, v3}, Lqy;->d(Lqz;Lqy;Z)V

    .line 105
    .line 106
    .line 107
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    iget-object v6, v1, Lqy;->c:Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_7
    move v2, v3

    .line 117
    goto :goto_0

    .line 118
    :cond_8
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 119
    .line 120
    if-eqz v2, :cond_9

    .line 121
    .line 122
    iget-object v2, v1, Lqy;->e:Lqx;

    .line 123
    .line 124
    iget v2, v2, Lqx;->a:I

    .line 125
    .line 126
    if-nez v2, :cond_9

    .line 127
    .line 128
    iput-boolean v3, v1, Lqy;->d:Z

    .line 129
    .line 130
    iput-boolean v3, v0, Lqz;->c:Z

    .line 131
    .line 132
    :cond_9
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lqy;->e()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_a

    .line 137
    .line 138
    goto/16 :goto_e

    .line 139
    .line 140
    :cond_a
    iget v2, v1, Lqy;->b:F

    .line 141
    .line 142
    const/4 v6, 0x0

    .line 143
    cmpg-float v7, v2, v6

    .line 144
    .line 145
    if-gez v7, :cond_b

    .line 146
    .line 147
    neg-float v2, v2

    .line 148
    iput v2, v1, Lqy;->b:F

    .line 149
    .line 150
    iget-object v2, v1, Lqy;->e:Lqx;

    .line 151
    .line 152
    iget v7, v2, Lqx;->e:I

    .line 153
    .line 154
    const/4 v8, 0x0

    .line 155
    :goto_6
    if-eq v7, v4, :cond_b

    .line 156
    .line 157
    iget v9, v2, Lqx;->a:I

    .line 158
    .line 159
    if-ge v8, v9, :cond_b

    .line 160
    .line 161
    iget-object v9, v2, Lqx;->d:[F

    .line 162
    .line 163
    aget v10, v9, v7

    .line 164
    .line 165
    neg-float v10, v10

    .line 166
    aput v10, v9, v7

    .line 167
    .line 168
    iget-object v9, v2, Lqx;->c:[I

    .line 169
    .line 170
    aget v7, v9, v7

    .line 171
    .line 172
    add-int/lit8 v8, v8, 0x1

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_b
    iget-object v2, v1, Lqy;->e:Lqx;

    .line 176
    .line 177
    iget v2, v2, Lqx;->a:I

    .line 178
    .line 179
    const/4 v7, 0x0

    .line 180
    move v11, v6

    .line 181
    move v13, v11

    .line 182
    move-object v9, v7

    .line 183
    move-object v10, v9

    .line 184
    const/4 v8, 0x0

    .line 185
    const/4 v12, 0x0

    .line 186
    const/4 v14, 0x0

    .line 187
    :goto_7
    if-ge v8, v2, :cond_13

    .line 188
    .line 189
    iget-object v15, v1, Lqy;->e:Lqx;

    .line 190
    .line 191
    invoke-virtual {v15, v8}, Lqx;->b(I)F

    .line 192
    .line 193
    .line 194
    move-result v15

    .line 195
    iget-object v5, v1, Lqy;->e:Lqx;

    .line 196
    .line 197
    invoke-virtual {v5, v8}, Lqx;->d(I)Lrd;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    iget v4, v5, Lrd;->n:I

    .line 202
    .line 203
    if-ne v4, v3, :cond_e

    .line 204
    .line 205
    if-nez v9, :cond_c

    .line 206
    .line 207
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    :goto_8
    move-object v9, v5

    .line 212
    move v11, v15

    .line 213
    goto :goto_a

    .line 214
    :cond_c
    cmpl-float v4, v11, v15

    .line 215
    .line 216
    if-lez v4, :cond_d

    .line 217
    .line 218
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 219
    .line 220
    .line 221
    move-result v12

    .line 222
    goto :goto_8

    .line 223
    :cond_d
    if-nez v12, :cond_12

    .line 224
    .line 225
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-eqz v4, :cond_12

    .line 230
    .line 231
    move v12, v3

    .line 232
    goto :goto_8

    .line 233
    :cond_e
    if-nez v9, :cond_12

    .line 234
    .line 235
    cmpg-float v4, v15, v6

    .line 236
    .line 237
    if-gez v4, :cond_11

    .line 238
    .line 239
    if-nez v10, :cond_f

    .line 240
    .line 241
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 242
    .line 243
    .line 244
    move-result v14

    .line 245
    :goto_9
    move-object v10, v5

    .line 246
    move-object v9, v7

    .line 247
    move v13, v15

    .line 248
    goto :goto_a

    .line 249
    :cond_f
    cmpl-float v4, v13, v15

    .line 250
    .line 251
    if-lez v4, :cond_10

    .line 252
    .line 253
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 254
    .line 255
    .line 256
    move-result v14

    .line 257
    goto :goto_9

    .line 258
    :cond_10
    if-nez v14, :cond_11

    .line 259
    .line 260
    invoke-static {v5}, Lqy;->l(Lrd;)Z

    .line 261
    .line 262
    .line 263
    move-result v4

    .line 264
    if-eqz v4, :cond_11

    .line 265
    .line 266
    move v14, v3

    .line 267
    goto :goto_9

    .line 268
    :cond_11
    move-object v9, v7

    .line 269
    :cond_12
    :goto_a
    add-int/lit8 v8, v8, 0x1

    .line 270
    .line 271
    const/4 v4, -0x1

    .line 272
    goto :goto_7

    .line 273
    :cond_13
    if-nez v9, :cond_14

    .line 274
    .line 275
    move-object v9, v10

    .line 276
    :cond_14
    if-nez v9, :cond_15

    .line 277
    .line 278
    move v2, v3

    .line 279
    goto :goto_b

    .line 280
    :cond_15
    invoke-virtual {v1, v9}, Lqy;->b(Lrd;)V

    .line 281
    .line 282
    .line 283
    const/4 v2, 0x0

    .line 284
    :goto_b
    iget-object v4, v1, Lqy;->e:Lqx;

    .line 285
    .line 286
    iget v4, v4, Lqx;->a:I

    .line 287
    .line 288
    if-nez v4, :cond_16

    .line 289
    .line 290
    iput-boolean v3, v1, Lqy;->d:Z

    .line 291
    .line 292
    :cond_16
    if-eqz v2, :cond_1c

    .line 293
    .line 294
    iget v2, v0, Lqz;->h:I

    .line 295
    .line 296
    add-int/2addr v2, v3

    .line 297
    iget v4, v0, Lqz;->m:I

    .line 298
    .line 299
    if-lt v2, v4, :cond_17

    .line 300
    .line 301
    invoke-direct/range {p0 .. p0}, Lqz;->s()V

    .line 302
    .line 303
    .line 304
    :cond_17
    const/4 v2, 0x3

    .line 305
    invoke-direct {v0, v2}, Lqz;->v(I)Lrd;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    iget v4, v0, Lqz;->d:I

    .line 310
    .line 311
    add-int/2addr v4, v3

    .line 312
    iput v4, v0, Lqz;->d:I

    .line 313
    .line 314
    iget v5, v0, Lqz;->h:I

    .line 315
    .line 316
    add-int/2addr v5, v3

    .line 317
    iput v5, v0, Lqz;->h:I

    .line 318
    .line 319
    iput v4, v2, Lrd;->c:I

    .line 320
    .line 321
    iget-object v5, v0, Lqz;->j:Liru;

    .line 322
    .line 323
    iget-object v5, v5, Liru;->b:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v5, [Lrd;

    .line 326
    .line 327
    aput-object v2, v5, v4

    .line 328
    .line 329
    iput-object v2, v1, Lqy;->a:Lrd;

    .line 330
    .line 331
    iget v4, v0, Lqz;->i:I

    .line 332
    .line 333
    invoke-direct/range {p0 .. p1}, Lqz;->q(Lqy;)V

    .line 334
    .line 335
    .line 336
    iget v5, v0, Lqz;->i:I

    .line 337
    .line 338
    add-int/2addr v4, v3

    .line 339
    if-ne v5, v4, :cond_1c

    .line 340
    .line 341
    iget-object v4, v0, Lqz;->s:Lqy;

    .line 342
    .line 343
    iput-object v7, v4, Lqy;->a:Lrd;

    .line 344
    .line 345
    iget-object v5, v4, Lqy;->e:Lqx;

    .line 346
    .line 347
    invoke-virtual {v5}, Lqx;->f()V

    .line 348
    .line 349
    .line 350
    const/4 v5, 0x0

    .line 351
    :goto_c
    iget-object v8, v1, Lqy;->e:Lqx;

    .line 352
    .line 353
    iget v9, v8, Lqx;->a:I

    .line 354
    .line 355
    if-ge v5, v9, :cond_18

    .line 356
    .line 357
    invoke-virtual {v8, v5}, Lqx;->d(I)Lrd;

    .line 358
    .line 359
    .line 360
    move-result-object v8

    .line 361
    iget-object v9, v1, Lqy;->e:Lqx;

    .line 362
    .line 363
    invoke-virtual {v9, v5}, Lqx;->b(I)F

    .line 364
    .line 365
    .line 366
    move-result v9

    .line 367
    iget-object v10, v4, Lqy;->e:Lqx;

    .line 368
    .line 369
    invoke-virtual {v10, v8, v9, v3}, Lqx;->e(Lrd;FZ)V

    .line 370
    .line 371
    .line 372
    add-int/lit8 v5, v5, 0x1

    .line 373
    .line 374
    goto :goto_c

    .line 375
    :cond_18
    iget-object v4, v0, Lqz;->s:Lqy;

    .line 376
    .line 377
    invoke-direct {v0, v4}, Lqz;->u(Lqy;)V

    .line 378
    .line 379
    .line 380
    iget v4, v2, Lrd;->d:I

    .line 381
    .line 382
    const/4 v5, -0x1

    .line 383
    if-ne v4, v5, :cond_1b

    .line 384
    .line 385
    iget-object v4, v1, Lqy;->a:Lrd;

    .line 386
    .line 387
    if-ne v4, v2, :cond_19

    .line 388
    .line 389
    invoke-virtual {v1, v7, v2}, Lqy;->a([ZLrd;)Lrd;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    if-eqz v2, :cond_19

    .line 394
    .line 395
    invoke-virtual {v1, v2}, Lqy;->b(Lrd;)V

    .line 396
    .line 397
    .line 398
    :cond_19
    iget-boolean v2, v1, Lqy;->d:Z

    .line 399
    .line 400
    if-nez v2, :cond_1a

    .line 401
    .line 402
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 403
    .line 404
    invoke-virtual {v2, v0, v1}, Lrd;->e(Lqz;Lqy;)V

    .line 405
    .line 406
    .line 407
    :cond_1a
    iget-object v2, v0, Lqz;->j:Liru;

    .line 408
    .line 409
    iget-object v2, v2, Liru;->c:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v2, Lout;

    .line 412
    .line 413
    invoke-virtual {v2, v1}, Lout;->h(Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    iget v2, v0, Lqz;->i:I

    .line 417
    .line 418
    const/4 v4, -0x1

    .line 419
    add-int/2addr v2, v4

    .line 420
    iput v2, v0, Lqz;->i:I

    .line 421
    .line 422
    :cond_1b
    move v5, v3

    .line 423
    goto :goto_d

    .line 424
    :cond_1c
    const/4 v5, 0x0

    .line 425
    :goto_d
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 426
    .line 427
    if-eqz v2, :cond_1e

    .line 428
    .line 429
    iget v2, v2, Lrd;->n:I

    .line 430
    .line 431
    if-eq v2, v3, :cond_1d

    .line 432
    .line 433
    iget v2, v1, Lqy;->b:F

    .line 434
    .line 435
    cmpg-float v2, v2, v6

    .line 436
    .line 437
    if-ltz v2, :cond_1e

    .line 438
    .line 439
    :cond_1d
    if-nez v5, :cond_1e

    .line 440
    .line 441
    goto :goto_f

    .line 442
    :cond_1e
    :goto_e
    return-void

    .line 443
    :cond_1f
    :goto_f
    invoke-direct/range {p0 .. p1}, Lqz;->q(Lqy;)V

    .line 444
    .line 445
    .line 446
    return-void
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

.method public final f(Lrd;I)V
    .locals 3

    .line 1
    iget v0, p1, Lrd;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_1

    .line 6
    .line 7
    int-to-float p2, p2

    .line 8
    invoke-virtual {p1, p0, p2}, Lrd;->d(Lqz;F)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :goto_0
    iget p2, p0, Lqz;->d:I

    .line 13
    .line 14
    add-int/2addr p2, v1

    .line 15
    if-ge p1, p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lqz;->j:Liru;

    .line 18
    .line 19
    iget-object p2, p2, Liru;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p2, [Lrd;

    .line 22
    .line 23
    aget-object p2, p2, p1

    .line 24
    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    if-eq v0, v2, :cond_5

    .line 30
    .line 31
    iget-object v2, p0, Lqz;->e:[Lqy;

    .line 32
    .line 33
    aget-object v0, v2, v0

    .line 34
    .line 35
    iget-boolean v2, v0, Lqy;->d:Z

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    int-to-float p0, p2

    .line 40
    iput p0, v0, Lqy;->b:F

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    iget-object v2, v0, Lqy;->e:Lqx;

    .line 44
    .line 45
    iget v2, v2, Lqx;->a:I

    .line 46
    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    int-to-float p0, p2

    .line 50
    iput-boolean v1, v0, Lqy;->d:Z

    .line 51
    .line 52
    iput p0, v0, Lqy;->b:F

    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-gez p2, :cond_4

    .line 60
    .line 61
    neg-int p2, p2

    .line 62
    int-to-float p2, p2

    .line 63
    iput p2, v0, Lqy;->b:F

    .line 64
    .line 65
    iget-object p2, v0, Lqy;->e:Lqx;

    .line 66
    .line 67
    const/high16 v1, 0x3f800000    # 1.0f

    .line 68
    .line 69
    invoke-virtual {p2, p1, v1}, Lqx;->g(Lrd;F)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    int-to-float p2, p2

    .line 74
    iput p2, v0, Lqy;->b:F

    .line 75
    .line 76
    iget-object p2, v0, Lqy;->e:Lqx;

    .line 77
    .line 78
    const/high16 v1, -0x40800000    # -1.0f

    .line 79
    .line 80
    invoke-virtual {p2, p1, v1}, Lqx;->g(Lrd;F)V

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-virtual {p0, v0}, Lqz;->e(Lqy;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    int-to-float p2, p2

    .line 88
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object p1, v0, Lqy;->a:Lrd;

    .line 93
    .line 94
    iput p2, p1, Lrd;->f:F

    .line 95
    .line 96
    iput p2, v0, Lqy;->b:F

    .line 97
    .line 98
    iput-boolean v1, v0, Lqy;->d:Z

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lqz;->e(Lqy;)V

    .line 101
    .line 102
    .line 103
    return-void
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

.method public final g(Lrd;Lrd;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lqz;->c()Lrd;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, Lrd;->e:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, Lqy;->h(Lrd;Lrd;Lrd;I)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lqx;->a(Lrd;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    neg-float p1, p1

    .line 26
    float-to-int p1, p1

    .line 27
    invoke-virtual {p0, v0, p1, p4}, Lqz;->i(Lqy;II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0, v0}, Lqz;->e(Lqy;)V

    .line 31
    .line 32
    .line 33
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final h(Lrd;Lrd;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lqz;->c()Lrd;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, Lrd;->e:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, Lqy;->i(Lrd;Lrd;Lrd;I)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, Lqy;->e:Lqx;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lqx;->a(Lrd;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    neg-float p1, p1

    .line 26
    float-to-int p1, p1

    .line 27
    invoke-virtual {p0, v0, p1, p4}, Lqz;->i(Lqy;II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0, v0}, Lqz;->e(Lqy;)V

    .line 31
    .line 32
    .line 33
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method final i(Lqy;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, Lqz;->p(I)Lrd;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    int-to-float p2, p2

    .line 6
    iget-object p1, p1, Lqy;->e:Lqx;

    .line 7
    .line 8
    invoke-virtual {p1, p0, p2}, Lqx;->g(Lrd;F)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lqz;->r:Lqy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lqy;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lqz;->r()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v1, p0, Lqz;->g:Z

    .line 14
    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget v1, p0, Lqz;->i:I

    .line 19
    .line 20
    if-ge v0, v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lqz;->e:[Lqy;

    .line 23
    .line 24
    aget-object v1, v1, v0

    .line 25
    .line 26
    iget-boolean v1, v1, Lqy;->d:Z

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lqz;->r:Lqy;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lqz;->l(Lqy;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-direct {p0}, Lqz;->r()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    invoke-virtual {p0, v0}, Lqz;->l(Lqy;)V

    .line 44
    .line 45
    .line 46
    return-void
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
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lqz;->j:Liru;

    .line 4
    .line 5
    iget-object v3, v2, Liru;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v3, [Lrd;

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    if-ge v1, v4, :cond_1

    .line 11
    .line 12
    aget-object v2, v3, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Lrd;->c()V

    .line 17
    .line 18
    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v1, v2, Liru;->a:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object v2, p0, Lqz;->p:[Lrd;

    .line 25
    .line 26
    iget v3, p0, Lqz;->q:I

    .line 27
    .line 28
    array-length v4, v2

    .line 29
    if-le v3, v4, :cond_2

    .line 30
    .line 31
    move v3, v4

    .line 32
    :cond_2
    move v4, v0

    .line 33
    :goto_1
    if-ge v4, v3, :cond_4

    .line 34
    .line 35
    aget-object v5, v2, v4

    .line 36
    .line 37
    move-object v6, v1

    .line 38
    check-cast v6, Lout;

    .line 39
    .line 40
    iget v7, v6, Lout;->a:I

    .line 41
    .line 42
    const/16 v8, 0x100

    .line 43
    .line 44
    if-ge v7, v8, :cond_3

    .line 45
    .line 46
    iget-object v8, v6, Lout;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v8, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object v5, v8, v7

    .line 51
    .line 52
    add-int/lit8 v7, v7, 0x1

    .line 53
    .line 54
    iput v7, v6, Lout;->a:I

    .line 55
    .line 56
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    iput v0, p0, Lqz;->q:I

    .line 60
    .line 61
    iget-object v1, p0, Lqz;->j:Liru;

    .line 62
    .line 63
    iget-object v1, v1, Liru;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, [Ljava/lang/Object;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput v0, p0, Lqz;->d:I

    .line 72
    .line 73
    iget-object v1, p0, Lqz;->r:Lqy;

    .line 74
    .line 75
    check-cast v1, Lrc;

    .line 76
    .line 77
    iput v0, v1, Lrc;->f:I

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    iput v2, v1, Lrc;->b:F

    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    iput v1, p0, Lqz;->h:I

    .line 84
    .line 85
    move v1, v0

    .line 86
    :goto_2
    iget v2, p0, Lqz;->i:I

    .line 87
    .line 88
    if-ge v1, v2, :cond_5

    .line 89
    .line 90
    iget-object v2, p0, Lqz;->e:[Lqy;

    .line 91
    .line 92
    aget-object v2, v2, v1

    .line 93
    .line 94
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_5
    invoke-direct {p0}, Lqz;->t()V

    .line 98
    .line 99
    .line 100
    iput v0, p0, Lqz;->i:I

    .line 101
    .line 102
    iget-object v0, p0, Lqz;->j:Liru;

    .line 103
    .line 104
    new-instance v1, Lqy;

    .line 105
    .line 106
    invoke-direct {v1, v0}, Lqy;-><init>(Liru;)V

    .line 107
    .line 108
    .line 109
    iput-object v1, p0, Lqz;->s:Lqy;

    .line 110
    .line 111
    return-void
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

.method final l(Lqy;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget v3, v0, Lqz;->i:I

    .line 5
    .line 6
    if-ge v2, v3, :cond_c

    .line 7
    .line 8
    iget-object v3, v0, Lqz;->e:[Lqy;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    iget-object v4, v3, Lqy;->a:Lrd;

    .line 13
    .line 14
    iget v4, v4, Lrd;->n:I

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    if-ne v4, v5, :cond_0

    .line 18
    .line 19
    goto/16 :goto_9

    .line 20
    .line 21
    :cond_0
    iget v3, v3, Lqy;->b:F

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    cmpg-float v3, v3, v4

    .line 25
    .line 26
    if-gez v3, :cond_b

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_1
    if-nez v2, :cond_c

    .line 31
    .line 32
    add-int/2addr v3, v5

    .line 33
    const/4 v2, -0x1

    .line 34
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 35
    .line 36
    .line 37
    move v8, v2

    .line 38
    move v9, v8

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    :goto_2
    iget v11, v0, Lqz;->i:I

    .line 42
    .line 43
    if-ge v7, v11, :cond_8

    .line 44
    .line 45
    iget-object v11, v0, Lqz;->e:[Lqy;

    .line 46
    .line 47
    aget-object v11, v11, v7

    .line 48
    .line 49
    iget-object v12, v11, Lqy;->a:Lrd;

    .line 50
    .line 51
    iget v12, v12, Lrd;->n:I

    .line 52
    .line 53
    if-ne v12, v5, :cond_1

    .line 54
    .line 55
    goto :goto_6

    .line 56
    :cond_1
    iget-boolean v12, v11, Lqy;->d:Z

    .line 57
    .line 58
    if-nez v12, :cond_7

    .line 59
    .line 60
    iget v12, v11, Lqy;->b:F

    .line 61
    .line 62
    cmpg-float v12, v12, v4

    .line 63
    .line 64
    if-gez v12, :cond_7

    .line 65
    .line 66
    iget-object v12, v11, Lqy;->e:Lqx;

    .line 67
    .line 68
    iget v12, v12, Lqx;->a:I

    .line 69
    .line 70
    const/4 v13, 0x0

    .line 71
    :goto_3
    if-ge v13, v12, :cond_7

    .line 72
    .line 73
    iget-object v14, v11, Lqy;->e:Lqx;

    .line 74
    .line 75
    invoke-virtual {v14, v13}, Lqx;->d(I)Lrd;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    iget-object v15, v11, Lqy;->e:Lqx;

    .line 80
    .line 81
    invoke-virtual {v15, v14}, Lqx;->a(Lrd;)F

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    cmpg-float v16, v15, v4

    .line 86
    .line 87
    if-gtz v16, :cond_2

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_2
    const/4 v1, 0x0

    .line 91
    :goto_4
    const/16 v4, 0x9

    .line 92
    .line 93
    if-ge v1, v4, :cond_6

    .line 94
    .line 95
    iget-object v4, v14, Lrd;->h:[F

    .line 96
    .line 97
    aget v4, v4, v1

    .line 98
    .line 99
    div-float/2addr v4, v15

    .line 100
    cmpg-float v17, v4, v6

    .line 101
    .line 102
    if-gez v17, :cond_3

    .line 103
    .line 104
    if-eq v1, v10, :cond_4

    .line 105
    .line 106
    :cond_3
    if-le v1, v10, :cond_5

    .line 107
    .line 108
    :cond_4
    iget v9, v14, Lrd;->c:I

    .line 109
    .line 110
    move v10, v1

    .line 111
    move v6, v4

    .line 112
    move v8, v7

    .line 113
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    goto :goto_3

    .line 120
    :cond_7
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 121
    .line 122
    const/4 v4, 0x0

    .line 123
    goto :goto_2

    .line 124
    :cond_8
    if-eq v8, v2, :cond_9

    .line 125
    .line 126
    iget-object v1, v0, Lqz;->e:[Lqy;

    .line 127
    .line 128
    aget-object v1, v1, v8

    .line 129
    .line 130
    iget-object v4, v1, Lqy;->a:Lrd;

    .line 131
    .line 132
    iput v2, v4, Lrd;->d:I

    .line 133
    .line 134
    iget-object v2, v0, Lqz;->j:Liru;

    .line 135
    .line 136
    iget-object v2, v2, Liru;->b:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v2, [Lrd;

    .line 139
    .line 140
    aget-object v2, v2, v9

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Lqy;->b(Lrd;)V

    .line 143
    .line 144
    .line 145
    iget-object v2, v1, Lqy;->a:Lrd;

    .line 146
    .line 147
    iput v8, v2, Lrd;->d:I

    .line 148
    .line 149
    invoke-virtual {v2, v0, v1}, Lrd;->e(Lqz;Lqy;)V

    .line 150
    .line 151
    .line 152
    const/4 v1, 0x0

    .line 153
    goto :goto_7

    .line 154
    :cond_9
    move v1, v5

    .line 155
    :goto_7
    iget v2, v0, Lqz;->h:I

    .line 156
    .line 157
    div-int/lit8 v2, v2, 0x2

    .line 158
    .line 159
    if-le v3, v2, :cond_a

    .line 160
    .line 161
    const/4 v2, 0x0

    .line 162
    goto :goto_8

    .line 163
    :cond_a
    move v2, v5

    .line 164
    :goto_8
    xor-int/2addr v2, v5

    .line 165
    or-int/2addr v2, v1

    .line 166
    const/4 v4, 0x0

    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :cond_b
    :goto_9
    add-int/lit8 v2, v2, 0x1

    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_c
    invoke-direct/range {p0 .. p1}, Lqz;->u(Lqy;)V

    .line 174
    .line 175
    .line 176
    invoke-direct/range {p0 .. p0}, Lqz;->r()V

    .line 177
    .line 178
    .line 179
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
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
.end method

.method public final m(Lrd;Lrd;II)V
    .locals 5

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-ne p4, v0, :cond_2

    .line 4
    .line 5
    iget-boolean p4, p2, Lrd;->g:Z

    .line 6
    .line 7
    if-eqz p4, :cond_1

    .line 8
    .line 9
    iget p4, p1, Lrd;->d:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-eq p4, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget p2, p2, Lrd;->f:F

    .line 16
    .line 17
    int-to-float p3, p3

    .line 18
    add-float/2addr p2, p3

    .line 19
    invoke-virtual {p1, p0, p2}, Lrd;->d(Lqz;F)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    :goto_0
    move p4, v0

    .line 24
    :cond_2
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/high16 v2, 0x3f800000    # 1.0f

    .line 29
    .line 30
    const/high16 v3, -0x40800000    # -1.0f

    .line 31
    .line 32
    if-eqz p3, :cond_5

    .line 33
    .line 34
    if-gez p3, :cond_3

    .line 35
    .line 36
    neg-int p3, p3

    .line 37
    const/4 v4, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const/4 v4, 0x0

    .line 40
    :goto_1
    int-to-float p3, p3

    .line 41
    iput p3, v1, Lqy;->b:F

    .line 42
    .line 43
    if-nez v4, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object p3, v1, Lqy;->e:Lqx;

    .line 47
    .line 48
    invoke-virtual {p3, p1, v2}, Lqx;->g(Lrd;F)V

    .line 49
    .line 50
    .line 51
    iget-object p1, v1, Lqy;->e:Lqx;

    .line 52
    .line 53
    invoke-virtual {p1, p2, v3}, Lqx;->g(Lrd;F)V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_5
    :goto_2
    iget-object p3, v1, Lqy;->e:Lqx;

    .line 58
    .line 59
    invoke-virtual {p3, p1, v3}, Lqx;->g(Lrd;F)V

    .line 60
    .line 61
    .line 62
    iget-object p1, v1, Lqy;->e:Lqx;

    .line 63
    .line 64
    invoke-virtual {p1, p2, v2}, Lqx;->g(Lrd;F)V

    .line 65
    .line 66
    .line 67
    :goto_3
    if-eq p4, v0, :cond_6

    .line 68
    .line 69
    invoke-virtual {v1, p0, p4}, Lqy;->f(Lqz;I)V

    .line 70
    .line 71
    .line 72
    :cond_6
    invoke-virtual {p0, v1}, Lqz;->e(Lqy;)V

    .line 73
    .line 74
    .line 75
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final n(Lrd;Lrd;Lrd;Lrd;F)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lqz;->a()Lqy;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    move v5, p5

    .line 11
    invoke-virtual/range {v0 .. v5}, Lqy;->g(Lrd;Lrd;Lrd;Lrd;F)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v6}, Lqz;->e(Lqy;)V

    .line 15
    .line 16
    .line 17
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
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
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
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
.end method

.method public final p(I)Lrd;
    .locals 3

    .line 1
    iget v0, p0, Lqz;->h:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, Lqz;->m:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lqz;->s()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x4

    .line 13
    invoke-direct {p0, v0}, Lqz;->v(I)Lrd;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, p0, Lqz;->d:I

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    iput v1, p0, Lqz;->d:I

    .line 22
    .line 23
    iget v2, p0, Lqz;->h:I

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    iput v2, p0, Lqz;->h:I

    .line 28
    .line 29
    iput v1, v0, Lrd;->c:I

    .line 30
    .line 31
    iput p1, v0, Lrd;->e:I

    .line 32
    .line 33
    iget-object p1, p0, Lqz;->j:Liru;

    .line 34
    .line 35
    iget-object p1, p1, Liru;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, [Lrd;

    .line 38
    .line 39
    aput-object v0, p1, v1

    .line 40
    .line 41
    iget-object p0, p0, Lqz;->r:Lqy;

    .line 42
    .line 43
    check-cast p0, Lrc;

    .line 44
    .line 45
    iget-object p1, p0, Lrc;->g:Lrb;

    .line 46
    .line 47
    iput-object v0, p1, Lrb;->a:Lrd;

    .line 48
    .line 49
    iget-object p1, p1, Lrb;->a:Lrd;

    .line 50
    .line 51
    iget-object p1, p1, Lrd;->i:[F

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {p1, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 55
    .line 56
    .line 57
    iget-object p1, v0, Lrd;->i:[F

    .line 58
    .line 59
    iget v1, v0, Lrd;->e:I

    .line 60
    .line 61
    const/high16 v2, 0x3f800000    # 1.0f

    .line 62
    .line 63
    aput v2, p1, v1

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lrc;->m(Lrd;)V

    .line 66
    .line 67
    .line 68
    return-object v0
    .line 69
.end method
