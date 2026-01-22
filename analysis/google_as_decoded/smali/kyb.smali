.class public final Lkyb;
.super Lace;
.source "PG"


# static fields
.field private static volatile k:Landroid/os/Handler;


# instance fields
.field public final a:Lqb;

.field public final b:Ljava/util/Set;

.field public c:Lbd;

.field public d:Lkxs;

.field public e:Z

.field public f:Z

.field public g:Z

.field public i:Z

.field public final j:Ljava/lang/String;

.field private final l:Labs;


# direct methods
.method public constructor <init>(Labs;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lace;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lqb;

    .line 5
    .line 6
    invoke-direct {v0}, Lqb;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lkyb;->a:Lqb;

    .line 10
    .line 11
    new-instance v0, Lpv;

    .line 12
    .line 13
    invoke-direct {v0}, Lpv;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lkyb;->b:Ljava/util/Set;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lkyb;->c:Lbd;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lkyb;->e:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lkyb;->f:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lkyb;->g:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lkyb;->i:Z

    .line 29
    .line 30
    iput-object p1, p0, Lkyb;->l:Labs;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-class v2, Lac;

    .line 37
    .line 38
    const-class v3, Lkza;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, p0, Lkyb;->j:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1}, Labs;->c()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_0

    .line 77
    .line 78
    invoke-virtual {p1}, Labs;->d()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Landroid/os/Bundle;

    .line 83
    .line 84
    const/4 v2, 0x1

    .line 85
    iput-boolean v2, p0, Lkyb;->g:Z

    .line 86
    .line 87
    invoke-direct {p0, v1}, Lkyb;->i(Landroid/os/Bundle;)V

    .line 88
    .line 89
    .line 90
    const-string v2, "futures"

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_0

    .line 97
    .line 98
    :goto_0
    array-length v2, v1

    .line 99
    if-ge v0, v2, :cond_0

    .line 100
    .line 101
    iget-object v2, p0, Lkyb;->b:Ljava/util/Set;

    .line 102
    .line 103
    aget-object v3, v1, v0

    .line 104
    .line 105
    check-cast v3, Lkye;

    .line 106
    .line 107
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    add-int/lit8 v0, v0, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_0
    new-instance v0, Lkxz;

    .line 114
    .line 115
    invoke-direct {v0, p0}, Lkxz;-><init>(Lkyb;)V

    .line 116
    .line 117
    .line 118
    iget-object p0, p1, Labs;->b:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p0, Losh;

    .line 121
    .line 122
    iget-object p0, p0, Losh;->c:Ljava/lang/Object;

    .line 123
    .line 124
    const-string p1, "FutureListenerState"

    .line 125
    .line 126
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    return-void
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

.method public static final g()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    const-string v1, "Must be called from the main thread."

    .line 15
    .line 16
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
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

.method private final i(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "appVersion"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lkyb;->j:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, p0, Lkyb;->j:Ljava/lang/String;

    .line 19
    .line 20
    new-instance v0, Lkya;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "Got data from old app version: expected="

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, " got="

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v0, p0}, Lkya;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    new-instance p0, Lkya;

    .line 49
    .line 50
    const-string p1, "Got key but not value from saved state."

    .line 51
    .line 52
    invoke-direct {p0, p1}, Lkya;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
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
.end method


# virtual methods
.method public final a(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lkyb;->i:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iput-boolean v0, p0, Lkyb;->i:Z

    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    iput-boolean v0, p0, Lkyb;->i:Z

    .line 13
    .line 14
    throw p1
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

.method public final b(Lkye;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Lkxx;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lkxx;-><init>(Ljava/lang/Object;Lkye;Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lkyb;->d(Lkye;Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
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

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lkyb;->b:Ljava/util/Set;

    .line 2
    .line 3
    check-cast v0, Lpv;

    .line 4
    .line 5
    iget v0, v0, Lpv;->c:I

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "Dropped results for "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, " pending futures."

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "FutureListener"

    .line 27
    .line 28
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lkyb;->b:Ljava/util/Set;

    .line 32
    .line 33
    new-instance v1, Lpu;

    .line 34
    .line 35
    check-cast v0, Lpv;

    .line 36
    .line 37
    invoke-direct {v1, v0}, Lpu;-><init>(Lpv;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lkye;

    .line 51
    .line 52
    iget-object v2, p0, Lkyb;->a:Lqb;

    .line 53
    .line 54
    iget v3, v0, Lkye;->a:I

    .line 55
    .line 56
    invoke-static {v2, v3}, Lqc;->a(Lqb;I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lpac;

    .line 61
    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    new-instance v2, Lkxy;

    .line 65
    .line 66
    const/4 v3, 0x1

    .line 67
    invoke-direct {v2, v0, v3}, Lkxy;-><init>(Lkye;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v2}, Lkyb;->a(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object p0, p0, Lkyb;->b:Ljava/util/Set;

    .line 75
    .line 76
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 77
    .line 78
    .line 79
    return-void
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

.method public final d(Lkye;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lkyb;->c:Lbd;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lkyb;->k:Landroid/os/Handler;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Landroid/os/Handler;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lkyb;->k:Landroid/os/Handler;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lkyb;->k:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v1, Lkxx;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, p0, p1, p2, v2}, Lkxx;-><init>(Ljava/lang/Object;Lkye;Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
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

.method final e(Lbd;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lkyb;->c:Lbd;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne p1, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    move v1, v0

    .line 16
    :goto_1
    invoke-static {v1}, Lhgz;->am(Z)V

    .line 17
    .line 18
    .line 19
    iget-boolean v1, p0, Lkyb;->f:Z

    .line 20
    .line 21
    if-nez v1, :cond_4

    .line 22
    .line 23
    iget-object v1, p0, Lkyb;->l:Labs;

    .line 24
    .line 25
    invoke-virtual {v1}, Labs;->c()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    iget-object v1, p0, Lkyb;->l:Labs;

    .line 32
    .line 33
    invoke-virtual {v1}, Labs;->d()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/os/Bundle;

    .line 38
    .line 39
    invoke-direct {p0, v1}, Lkyb;->i(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    const-string v3, "callback_ids"

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getIntArray(Ljava/lang/String;)[I

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    array-length v3, v1

    .line 49
    move v4, v2

    .line 50
    :goto_2
    if-ge v4, v3, :cond_3

    .line 51
    .line 52
    iget-object v5, p0, Lkyb;->a:Lqb;

    .line 53
    .line 54
    aget v6, v1, v4

    .line 55
    .line 56
    invoke-static {v5, v6}, Lqc;->a(Lqb;I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    move v5, v0

    .line 63
    goto :goto_3

    .line 64
    :cond_2
    move v5, v2

    .line 65
    :goto_3
    const-string v6, "Didn\'t re-register callback."

    .line 66
    .line 67
    invoke-static {v5, v6}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    iput-boolean v0, p0, Lkyb;->f:Z

    .line 74
    .line 75
    :cond_4
    iget-boolean v1, p0, Lkyb;->e:Z

    .line 76
    .line 77
    if-nez v1, :cond_6

    .line 78
    .line 79
    iget-object v1, p0, Lkyb;->c:Lbd;

    .line 80
    .line 81
    if-nez v1, :cond_5

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move v0, v2

    .line 85
    :cond_6
    :goto_4
    iget-object v1, p0, Lkyb;->c:Lbd;

    .line 86
    .line 87
    if-nez v1, :cond_7

    .line 88
    .line 89
    iput-object p1, p0, Lkyb;->c:Lbd;

    .line 90
    .line 91
    :cond_7
    if-eqz v0, :cond_9

    .line 92
    .line 93
    iput-boolean v2, p0, Lkyb;->e:Z

    .line 94
    .line 95
    iget-object p1, p0, Lkyb;->b:Ljava/util/Set;

    .line 96
    .line 97
    new-instance v0, Lpu;

    .line 98
    .line 99
    check-cast p1, Lpv;

    .line 100
    .line 101
    invoke-direct {v0, p1}, Lpu;-><init>(Lpv;)V

    .line 102
    .line 103
    .line 104
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_9

    .line 109
    .line 110
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Lkye;

    .line 115
    .line 116
    invoke-virtual {p1}, Lkye;->b()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_8

    .line 121
    .line 122
    iget-object v1, p0, Lkyb;->a:Lqb;

    .line 123
    .line 124
    iget v2, p1, Lkye;->a:I

    .line 125
    .line 126
    invoke-static {v1, v2}, Lqc;->a(Lqb;I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lpac;

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Lkyb;->h(Lkye;)V

    .line 133
    .line 134
    .line 135
    :cond_8
    invoke-virtual {p1, p0}, Lkye;->c(Lkyb;)V

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_9
    return-void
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

.method public final h(Lkye;)V
    .locals 2

    .line 1
    new-instance v0, Lkxy;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Lkxy;-><init>(Lkye;I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lkyb;->a(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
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
