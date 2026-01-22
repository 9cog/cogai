.class public final Lgbz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Landroid/graphics/Bitmap;

.field public b:Leka;

.field public c:Lfor;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/Long;

.field public f:Landroid/net/Uri;

.field public g:Ljava/lang/Integer;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/Boolean;

.field public j:Landroid/os/UserHandle;

.field public k:Lfrc;

.field private l:Ljava/lang/String;

.field private m:Ljava/lang/String;

.field private n:I

.field private o:Lfte;

.field private p:B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lgca;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lgca;->a:Landroid/graphics/Bitmap;

    iput-object v0, p0, Lgbz;->a:Landroid/graphics/Bitmap;

    iget-object v0, p1, Lgca;->b:Leka;

    iput-object v0, p0, Lgbz;->b:Leka;

    iget-object v0, p1, Lgca;->c:Lfor;

    iput-object v0, p0, Lgbz;->c:Lfor;

    iget-object v0, p1, Lgca;->d:Ljava/lang/String;

    iput-object v0, p0, Lgbz;->d:Ljava/lang/String;

    iget-object v0, p1, Lgca;->e:Ljava/lang/Long;

    iput-object v0, p0, Lgbz;->e:Ljava/lang/Long;

    iget-object v0, p1, Lgca;->f:Landroid/net/Uri;

    iput-object v0, p0, Lgbz;->f:Landroid/net/Uri;

    iget-object v0, p1, Lgca;->g:Ljava/lang/Integer;

    iput-object v0, p0, Lgbz;->g:Ljava/lang/Integer;

    iget-object v0, p1, Lgca;->h:Ljava/lang/String;

    iput-object v0, p0, Lgbz;->h:Ljava/lang/String;

    iget-object v0, p1, Lgca;->i:Ljava/lang/String;

    iput-object v0, p0, Lgbz;->l:Ljava/lang/String;

    iget-object v0, p1, Lgca;->j:Ljava/lang/String;

    iput-object v0, p0, Lgbz;->m:Ljava/lang/String;

    iget v0, p1, Lgca;->k:I

    iput v0, p0, Lgbz;->n:I

    iget-object v0, p1, Lgca;->l:Lfte;

    iput-object v0, p0, Lgbz;->o:Lfte;

    iget-object v0, p1, Lgca;->m:Ljava/lang/Boolean;

    iput-object v0, p0, Lgbz;->i:Ljava/lang/Boolean;

    iget-object v0, p1, Lgca;->n:Landroid/os/UserHandle;

    iput-object v0, p0, Lgbz;->j:Landroid/os/UserHandle;

    iget-object p1, p1, Lgca;->o:Lfrc;

    iput-object p1, p0, Lgbz;->k:Lfrc;

    const/4 p1, 0x1

    iput-byte p1, p0, Lgbz;->p:B

    return-void
.end method


# virtual methods
.method public final a()Lgca;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-byte v1, v0, Lgbz;->p:B

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    iget-object v12, v0, Lgbz;->l:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v12, :cond_1

    .line 11
    .line 12
    iget-object v13, v0, Lgbz;->m:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v13, :cond_1

    .line 15
    .line 16
    iget-object v15, v0, Lgbz;->o:Lfte;

    .line 17
    .line 18
    if-nez v15, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lgca;

    .line 22
    .line 23
    iget-object v4, v0, Lgbz;->a:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    iget-object v5, v0, Lgbz;->b:Leka;

    .line 26
    .line 27
    iget-object v6, v0, Lgbz;->c:Lfor;

    .line 28
    .line 29
    iget-object v7, v0, Lgbz;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v8, v0, Lgbz;->e:Ljava/lang/Long;

    .line 32
    .line 33
    iget-object v9, v0, Lgbz;->f:Landroid/net/Uri;

    .line 34
    .line 35
    iget-object v10, v0, Lgbz;->g:Ljava/lang/Integer;

    .line 36
    .line 37
    iget-object v11, v0, Lgbz;->h:Ljava/lang/String;

    .line 38
    .line 39
    iget v14, v0, Lgbz;->n:I

    .line 40
    .line 41
    iget-object v2, v0, Lgbz;->i:Ljava/lang/Boolean;

    .line 42
    .line 43
    iget-object v3, v0, Lgbz;->j:Landroid/os/UserHandle;

    .line 44
    .line 45
    iget-object v0, v0, Lgbz;->k:Lfrc;

    .line 46
    .line 47
    move-object/from16 v17, v3

    .line 48
    .line 49
    move-object v3, v1

    .line 50
    move-object/from16 v16, v2

    .line 51
    .line 52
    move-object/from16 v18, v0

    .line 53
    .line 54
    invoke-direct/range {v3 .. v18}, Lgca;-><init>(Landroid/graphics/Bitmap;Leka;Lfor;Ljava/lang/String;Ljava/lang/Long;Landroid/net/Uri;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILfte;Ljava/lang/Boolean;Landroid/os/UserHandle;Lfrc;)V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    iget-object v2, v0, Lgbz;->l:Ljava/lang/String;

    .line 64
    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    const-string v2, " packageName"

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object v2, v0, Lgbz;->m:Ljava/lang/String;

    .line 73
    .line 74
    if-nez v2, :cond_3

    .line 75
    .line 76
    const-string v2, " activityName"

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-byte v2, v0, Lgbz;->p:B

    .line 82
    .line 83
    if-nez v2, :cond_4

    .line 84
    .line 85
    const-string v2, " taskId"

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v0, v0, Lgbz;->o:Lfte;

    .line 91
    .line 92
    if-nez v0, :cond_5

    .line 93
    .line 94
    const-string v0, " overviewConfig"

    .line 95
    .line 96
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v2, "Missing required properties:"

    .line 106
    .line 107
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v0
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

.method public final b(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lgbz;->m:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null activityName"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final c(Lfte;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lgbz;->o:Lfte;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null overviewConfig"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final d(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lgbz;->l:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null packageName"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgbz;->n:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-byte p1, p0, Lgbz;->p:B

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
