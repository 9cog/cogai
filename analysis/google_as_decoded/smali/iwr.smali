.class final Liwr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Liwr;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Liwr;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget v0, p0, Liwr;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    :try_start_0
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p0, v0}, Livx;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    sget-object p0, Lilj;->e:Llph;

    .line 23
    .line 24
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v3, "onFailure"

    .line 29
    .line 30
    const/16 v4, 0x104

    .line 31
    .line 32
    const-string v1, "Failed to invoke the failure callback"

    .line 33
    .line 34
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$4"

    .line 35
    .line 36
    const-string v5, "SuperpacksService.java"

    .line 37
    .line 38
    move-object v6, p1

    .line 39
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    :try_start_1
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p0, v0}, Livu;->e(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catch_1
    sget-object p0, Lilj;->e:Llph;

    .line 58
    .line 59
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v3, "onFailure"

    .line 64
    .line 65
    const/16 v4, 0xc9

    .line 66
    .line 67
    const-string v1, "Failed to invoke the failure callback"

    .line 68
    .line 69
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$2"

    .line 70
    .line 71
    const-string v5, "SuperpacksService.java"

    .line 72
    .line 73
    move-object v6, p1

    .line 74
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    :try_start_2
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p0, v0}, Liwg;->e(Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :catch_2
    sget-object p0, Lilj;->e:Llph;

    .line 93
    .line 94
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v3, "onFailure"

    .line 99
    .line 100
    const/16 v4, 0xe9

    .line 101
    .line 102
    const-string v1, "Failed to invoke the failure callback"

    .line 103
    .line 104
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$3"

    .line 105
    .line 106
    const-string v5, "SuperpacksService.java"

    .line 107
    .line 108
    move-object v6, p1

    .line 109
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Liwr;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Void;

    .line 9
    .line 10
    :try_start_0
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-interface {p0}, Livx;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    move-exception p0

    .line 17
    move-object v6, p0

    .line 18
    sget-object p0, Lilj;->e:Llph;

    .line 19
    .line 20
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v3, "onSuccess"

    .line 25
    .line 26
    const/16 v4, 0xfa

    .line 27
    .line 28
    const-string v1, "Failed to invoke the success callback"

    .line 29
    .line 30
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$4"

    .line 31
    .line 32
    const-string v5, "SuperpacksService.java"

    .line 33
    .line 34
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    check-cast p1, Lijj;

    .line 39
    .line 40
    :try_start_1
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-interface {p0, p1}, Livu;->f(Lijj;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catch_1
    move-exception p0

    .line 47
    move-object v6, p0

    .line 48
    sget-object p0, Lilj;->e:Llph;

    .line 49
    .line 50
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v3, "onSuccess"

    .line 55
    .line 56
    const/16 v4, 0xbf

    .line 57
    .line 58
    const-string v1, "Failed to invoke the success callback"

    .line 59
    .line 60
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$2"

    .line 61
    .line 62
    const-string v5, "SuperpacksService.java"

    .line 63
    .line 64
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    check-cast p1, Likn;

    .line 69
    .line 70
    :try_start_2
    iget-object p0, p0, Liwr;->a:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-interface {p0, p1}, Liwg;->f(Likn;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catch_2
    move-exception p0

    .line 77
    move-object v6, p0

    .line 78
    sget-object p0, Lilj;->e:Llph;

    .line 79
    .line 80
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v3, "onSuccess"

    .line 85
    .line 86
    const/16 v4, 0xdf

    .line 87
    .line 88
    const-string v1, "Failed to invoke the success callback"

    .line 89
    .line 90
    const-string v2, "com/google/android/libraries/micore/superpacks/service/SuperpacksService$3"

    .line 91
    .line 92
    const-string v5, "SuperpacksService.java"

    .line 93
    .line 94
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    return-void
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
