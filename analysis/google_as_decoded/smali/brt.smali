.class public final synthetic Lbrt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbrt;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbrt;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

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
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lbrt;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService"

    .line 4
    .line 5
    const-string v2, "AiAiContentCaptureService.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const-string v3, "onConnected"

    .line 18
    .line 19
    const/16 v4, 0x68

    .line 20
    .line 21
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "Connected AiAiContentCaptureService session."

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lbrt;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 35
    .line 36
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lboy;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->g:Lpac;

    .line 43
    .line 44
    invoke-interface {v0, p0}, Lboy;->i(Lpac;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->a:Llph;

    .line 49
    .line 50
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Llpe;

    .line 55
    .line 56
    const-string v3, "onDisconnected"

    .line 57
    .line 58
    const/16 v4, 0xed

    .line 59
    .line 60
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    const-string v1, "Disconnected AiAiContentCaptureService session."

    .line 67
    .line 68
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lbrt;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;

    .line 72
    .line 73
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentCaptureService;->b:Lnco;

    .line 74
    .line 75
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Lboy;

    .line 80
    .line 81
    invoke-interface {p0}, Lboy;->f()V

    .line 82
    .line 83
    .line 84
    return-void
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
