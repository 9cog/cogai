.class public final synthetic Lixk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lnzn;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lnzn;II)V
    .locals 0

    .line 1
    iput p3, p0, Lixk;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lixk;->b:Lnzn;

    .line 7
    .line 8
    iput p2, p0, Lixk;->a:I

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
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lixk;->c:I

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
    const-string v4, "onPlaybackStarted"

    .line 19
    .line 20
    const/16 v5, 0xe6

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
    iget v1, p0, Lixk;->a:I

    .line 29
    .line 30
    const-string v2, "UplinkPlayerImpl::onPlaybackStarted(): started with duration %dms"

    .line 31
    .line 32
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lixk;->b:Lnzn;

    .line 36
    .line 37
    iget-object v0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-interface {v0}, Ldhg;->a()V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lnqj;

    .line 43
    .line 44
    invoke-direct {v0, v3, v3, v3, v3}, Lnqj;-><init>([B[B[B[B)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lnzn;->a:Ljava/lang/Object;

    .line 48
    .line 49
    iput-object v2, v0, Lnqj;->c:Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, Lnqj;->m(Ljava/lang/Integer;)V

    .line 57
    .line 58
    .line 59
    int-to-long v1, v1

    .line 60
    invoke-static {v1, v2}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, v0, Lnqj;->b:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v0}, Lnqj;->l()Lder;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object p0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Lpac;

    .line 77
    .line 78
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, Ldfr;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, Ldfr;->F(Lder;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_0
    sget-object v0, Ldhu;->a:Llph;

    .line 87
    .line 88
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Llpe;

    .line 93
    .line 94
    const-string v4, "onPlaybackProgress"

    .line 95
    .line 96
    const/16 v5, 0x107

    .line 97
    .line 98
    invoke-interface {v0, v1, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Llpe;

    .line 103
    .line 104
    iget v1, p0, Lixk;->a:I

    .line 105
    .line 106
    const-string v2, "UplinkPlayerImpl::onPlaybackProgress(): progress %s%%"

    .line 107
    .line 108
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lnqj;

    .line 112
    .line 113
    invoke-direct {v0, v3, v3, v3, v3}, Lnqj;-><init>([B[B[B[B)V

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, Lixk;->b:Lnzn;

    .line 117
    .line 118
    iget-object v2, p0, Lnzn;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v2, v0, Lnqj;->c:Ljava/lang/Object;

    .line 121
    .line 122
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, Lnqj;->m(Ljava/lang/Integer;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Lnqj;->l()Lder;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iget-object p0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p0, Lpac;

    .line 136
    .line 137
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p0, Ldfr;

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Ldfr;->F(Lder;)V

    .line 142
    .line 143
    .line 144
    return-void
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
