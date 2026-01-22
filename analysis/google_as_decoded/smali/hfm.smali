.class public final Lhfm;
.super Lhdv;
.source "PG"


# static fields
.field static final a:Lheb;

.field static final b:Lhee;

.field static final c:Lheb;


# instance fields
.field public final d:Lhei;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lheb;

    .line 7
    .line 8
    const-string v2, "PcsHttp__enable_on_ready_handler"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lhfm;->a:Lheb;

    .line 14
    .line 15
    const/16 v1, 0xfa0

    .line 16
    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lhee;

    .line 22
    .line 23
    const-string v3, "PcsHttp__ipc_streaming_throttle_ms"

    .line 24
    .line 25
    invoke-direct {v2, v3, v1}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 26
    .line 27
    .line 28
    sput-object v2, Lhfm;->b:Lhee;

    .line 29
    .line 30
    sget v1, Lus;->a:I

    .line 31
    .line 32
    new-instance v1, Lheb;

    .line 33
    .line 34
    const-string v2, "PcsHttp__write_to_pfd"

    .line 35
    .line 36
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 37
    .line 38
    .line 39
    sput-object v1, Lhfm;->c:Lheb;

    .line 40
    .line 41
    return-void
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

.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhfm;->d:Lhei;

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
.method public final synthetic a()Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lhfj;

    .line 2
    .line 3
    invoke-direct {v0}, Lhfj;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lhfj;->b(Z)V

    .line 8
    .line 9
    .line 10
    const/16 v2, 0xfa0

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lhfj;->a(I)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v2}, Lhfj;->c(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lhfm;->d:Lhei;

    .line 20
    .line 21
    sget-object v3, Lhfm;->a:Lheb;

    .line 22
    .line 23
    invoke-static {v2, v3}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {v0, v2}, Lhfj;->b(Z)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lhfm;->d:Lhei;

    .line 35
    .line 36
    sget-object v3, Lhfm;->b:Lhee;

    .line 37
    .line 38
    invoke-static {v2, v3}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {v0, v2}, Lhfj;->a(I)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lhfm;->d:Lhei;

    .line 50
    .line 51
    sget-object v2, Lhfm;->c:Lheb;

    .line 52
    .line 53
    invoke-static {p0, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-virtual {v0, p0}, Lhfj;->c(Z)V

    .line 62
    .line 63
    .line 64
    iget-byte p0, v0, Lhfj;->d:B

    .line 65
    .line 66
    const/4 v2, 0x7

    .line 67
    if-eq p0, v2, :cond_3

    .line 68
    .line 69
    new-instance p0, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    iget-byte v2, v0, Lhfj;->d:B

    .line 75
    .line 76
    and-int/2addr v1, v2

    .line 77
    if-nez v1, :cond_0

    .line 78
    .line 79
    const-string v1, " onReadyHandlerEnabled"

    .line 80
    .line 81
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_0
    iget-byte v1, v0, Lhfj;->d:B

    .line 85
    .line 86
    and-int/lit8 v1, v1, 0x2

    .line 87
    .line 88
    if-nez v1, :cond_1

    .line 89
    .line 90
    const-string v1, " ipcStreamingThrottleMs"

    .line 91
    .line 92
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_1
    iget-byte v0, v0, Lhfj;->d:B

    .line 96
    .line 97
    and-int/lit8 v0, v0, 0x4

    .line 98
    .line 99
    if-nez v0, :cond_2

    .line 100
    .line 101
    const-string v0, " writeToPfd"

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const-string v1, "Missing required properties:"

    .line 113
    .line 114
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_3
    new-instance p0, Lhfk;

    .line 123
    .line 124
    iget-boolean v1, v0, Lhfj;->a:Z

    .line 125
    .line 126
    iget v2, v0, Lhfj;->b:I

    .line 127
    .line 128
    iget-boolean v0, v0, Lhfj;->c:Z

    .line 129
    .line 130
    invoke-direct {p0, v1, v2, v0}, Lhfk;-><init>(ZIZ)V

    .line 131
    .line 132
    .line 133
    return-object p0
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
