.class public final synthetic Lixl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lnzn;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lnzn;I)V
    .locals 0

    .line 1
    iput p2, p0, Lixl;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lixl;->a:Lnzn;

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
    .locals 6

    .line 1
    iget v0, p0, Lixl;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener"

    .line 4
    .line 5
    const-string v2, "UplinkPlayerImpl.java"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Ldhu;->a:Llph;

    .line 11
    .line 12
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llpe;

    .line 17
    .line 18
    const-string v4, "onPlaybackFinished"

    .line 19
    .line 20
    const/16 v5, 0xf4

    .line 21
    .line 22
    invoke-interface {v0, v1, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const-string v1, "UplinkPlayerImpl::onPlaybackFinished(): triggering playback finished."

    .line 29
    .line 30
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lixl;->a:Lnzn;

    .line 34
    .line 35
    iget-object v0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-interface {v0}, Ldhg;->b()V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lnqj;

    .line 41
    .line 42
    invoke-direct {v0, v3, v3, v3, v3}, Lnqj;-><init>([B[B[B[B)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lnzn;->a:Ljava/lang/Object;

    .line 46
    .line 47
    iput-object v1, v0, Lnqj;->c:Ljava/lang/Object;

    .line 48
    .line 49
    const/16 v1, 0x64

    .line 50
    .line 51
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lnqj;->m(Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lnqj;->l()Lder;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object p0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lpac;

    .line 65
    .line 66
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Ldfr;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Ldfr;->F(Lder;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_0
    sget-object v0, Ldhu;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Llpe;

    .line 81
    .line 82
    const/16 v4, 0xfd

    .line 83
    .line 84
    const-string v5, "onPlaybackInterrupted"

    .line 85
    .line 86
    invoke-interface {v0, v1, v5, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Llpe;

    .line 91
    .line 92
    const-string v1, "UplinkPlayerImpl::onPlaybackInterrupted(): triggering playback interrupted."

    .line 93
    .line 94
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lixl;->a:Lnzn;

    .line 98
    .line 99
    iget-object v0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 100
    .line 101
    invoke-interface {v0}, Ldhg;->b()V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lnqj;

    .line 105
    .line 106
    invoke-direct {v0, v3, v3, v3, v3}, Lnqj;-><init>([B[B[B[B)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lnzn;->a:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object p0, v0, Lnqj;->c:Ljava/lang/Object;

    .line 112
    .line 113
    const/4 p0, 0x0

    .line 114
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {v0, p0}, Lnqj;->m(Ljava/lang/Integer;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Lnqj;->l()Lder;

    .line 122
    .line 123
    .line 124
    sget-object p0, Ldfr;->a:Llph;

    .line 125
    .line 126
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Llpe;

    .line 131
    .line 132
    const-string v0, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$TypingMessageUplinkListener"

    .line 133
    .line 134
    const/16 v1, 0x295

    .line 135
    .line 136
    const-string v2, "CallSessionImpl.java"

    .line 137
    .line 138
    invoke-interface {p0, v0, v5, v1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Llpe;

    .line 143
    .line 144
    const-string v0, "playback interrupted"

    .line 145
    .line 146
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    return-void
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
