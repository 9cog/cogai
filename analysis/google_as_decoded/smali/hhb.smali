.class public final synthetic Lhhb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lqq;


# instance fields
.field public final synthetic a:Lhgw;

.field public final synthetic b:Loap;

.field public final synthetic c:Lpac;


# direct methods
.method public synthetic constructor <init>(Lhgw;Loap;Lpac;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhhb;->a:Lhgw;

    .line 5
    .line 6
    iput-object p2, p0, Lhhb;->b:Loap;

    .line 7
    .line 8
    iput-object p3, p0, Lhhb;->c:Lpac;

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


# virtual methods
.method public final a(Lqo;)Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lmbc;

    .line 2
    .line 3
    invoke-direct {v0}, Lmbc;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lhhb;->a:Lhgw;

    .line 7
    .line 8
    new-instance v2, Lhha;

    .line 9
    .line 10
    invoke-direct {v2, v0, v1}, Lhha;-><init>(Lmbc;Lhgw;)V

    .line 11
    .line 12
    .line 13
    sget-object v3, Llzj;->a:Llzj;

    .line 14
    .line 15
    invoke-virtual {p1, v2, v3}, Lqo;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lhhe;->a:Llob;

    .line 19
    .line 20
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Llnz;

    .line 25
    .line 26
    const-string v3, "AstreaRemotePirDownloadClient.java"

    .line 27
    .line 28
    const-string v4, "com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient"

    .line 29
    .line 30
    const-string v5, "download"

    .line 31
    .line 32
    const/16 v6, 0x4c

    .line 33
    .line 34
    invoke-interface {v2, v4, v5, v6, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Llnz;

    .line 39
    .line 40
    const-string v3, "Initiating download for url [%s]"

    .line 41
    .line 42
    iget-object v4, v1, Lhgw;->c:Ljava/lang/String;

    .line 43
    .line 44
    invoke-interface {v2, v3, v4}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lhhb;->c:Lpac;

    .line 48
    .line 49
    new-instance v3, Lhhd;

    .line 50
    .line 51
    invoke-direct {v3, v1, v0, v2, p1}, Lhhd;-><init>(Lhgw;Lmbc;Lpac;Lqo;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lhgz;->a:Lnjc;

    .line 55
    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    const-class v0, Lhgz;

    .line 59
    .line 60
    monitor-enter v0

    .line 61
    :try_start_0
    sget-object p1, Lhgz;->a:Lnjc;

    .line 62
    .line 63
    if-nez p1, :cond_0

    .line 64
    .line 65
    invoke-static {}, Lnjc;->a()Lniz;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    sget-object v2, Lnjb;->c:Lnjb;

    .line 70
    .line 71
    iput-object v2, p1, Lniz;->c:Lnjb;

    .line 72
    .line 73
    const-string v2, "com.google.android.apps.miphone.astrea.pir.api.PirService"

    .line 74
    .line 75
    const-string v4, "Download"

    .line 76
    .line 77
    invoke-static {v2, v4}, Lnjc;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iput-object v2, p1, Lniz;->d:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Lniz;->b()V

    .line 84
    .line 85
    .line 86
    sget-object v2, Lhgw;->a:Lhgw;

    .line 87
    .line 88
    sget-object v4, Loam;->a:Lmnl;

    .line 89
    .line 90
    new-instance v4, Loal;

    .line 91
    .line 92
    invoke-direct {v4, v2}, Loal;-><init>(Lmpk;)V

    .line 93
    .line 94
    .line 95
    iput-object v4, p1, Lniz;->a:Lnja;

    .line 96
    .line 97
    sget-object v2, Lhgx;->a:Lhgx;

    .line 98
    .line 99
    new-instance v4, Loal;

    .line 100
    .line 101
    invoke-direct {v4, v2}, Loal;-><init>(Lmpk;)V

    .line 102
    .line 103
    .line 104
    iput-object v4, p1, Lniz;->b:Lnja;

    .line 105
    .line 106
    invoke-virtual {p1}, Lniz;->a()Lnjc;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    sput-object p1, Lhgz;->a:Lnjc;

    .line 111
    .line 112
    :cond_0
    monitor-exit v0

    .line 113
    goto :goto_0

    .line 114
    :catchall_0
    move-exception p0

    .line 115
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    throw p0

    .line 117
    :cond_1
    :goto_0
    iget-object p0, p0, Lhhb;->b:Loap;

    .line 118
    .line 119
    iget-object v0, p0, Loap;->a:Lnfx;

    .line 120
    .line 121
    iget-object p0, p0, Loap;->b:Lnfw;

    .line 122
    .line 123
    invoke-virtual {v0, p1, p0}, Lnfx;->a(Lnjc;Lnfw;)Lnfz;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0, v1, v3}, Loax;->b(Lnfz;Ljava/lang/Object;Lobe;)V

    .line 128
    .line 129
    .line 130
    iget-object p0, v1, Lhgw;->c:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    const-string p1, "PIR download scheduled for "

    .line 137
    .line 138
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0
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
