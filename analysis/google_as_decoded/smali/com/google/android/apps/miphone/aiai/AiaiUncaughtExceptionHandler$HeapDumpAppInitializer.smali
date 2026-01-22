.class public final Lcom/google/android/apps/miphone/aiai/AiaiUncaughtExceptionHandler$HeapDumpAppInitializer;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# instance fields
.field private final a:Leff;


# direct methods
.method public constructor <init>(Leff;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/AiaiUncaughtExceptionHandler$HeapDumpAppInitializer;->a:Leff;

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


# virtual methods
.method public final k()V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/AiaiUncaughtExceptionHandler$HeapDumpAppInitializer;->a:Leff;

    .line 2
    .line 3
    new-instance v0, Ljava/io/File;

    .line 4
    .line 5
    check-cast p0, Lefg;

    .line 6
    .line 7
    iget-object p0, p0, Lefg;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 20
    .line 21
    .line 22
    move-result p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    const-string v0, "ExternalHeapDumpManager.java"

    .line 24
    .line 25
    const-string v1, "deleteHeapDump"

    .line 26
    .line 27
    const-string v2, "com/google/android/apps/miphone/aiai/common/hprof/impl/ExternalHeapDumpManager"

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    :try_start_1
    sget-object p0, Lefg;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Llpe;

    .line 38
    .line 39
    const/16 v3, 0x25

    .line 40
    .line 41
    invoke-interface {p0, v2, v1, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llpe;

    .line 46
    .line 47
    const-string v0, "Deleted hprof file successfully."

    .line 48
    .line 49
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    sget-object p0, Lefg;->a:Llph;

    .line 54
    .line 55
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Llpe;

    .line 60
    .line 61
    const/16 v3, 0x27

    .line 62
    .line 63
    invoke-interface {p0, v2, v1, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Llpe;

    .line 68
    .line 69
    const-string v0, "Failed to delete hprof file."

    .line 70
    .line 71
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catch_0
    move-exception p0

    .line 76
    move-object v6, p0

    .line 77
    sget-object p0, Lefg;->a:Llph;

    .line 78
    .line 79
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v3, "deleteHeapDump"

    .line 84
    .line 85
    const/16 v4, 0x2a

    .line 86
    .line 87
    const-string v1, "Failed to delete hprof file. Access denied."

    .line 88
    .line 89
    const-string v2, "com/google/android/apps/miphone/aiai/common/hprof/impl/ExternalHeapDumpManager"

    .line 90
    .line 91
    const-string v5, "ExternalHeapDumpManager.java"

    .line 92
    .line 93
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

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
.end method
