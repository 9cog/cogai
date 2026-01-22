.class public final synthetic Lddu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lddv;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lddv;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lddu;->a:Lddv;

    .line 5
    .line 6
    iput p2, p0, Lddu;->b:I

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
    .locals 7

    .line 1
    iget v0, p0, Lddu;->b:I

    .line 2
    .line 3
    iget-object p0, p0, Lddu;->a:Lddv;

    .line 4
    .line 5
    iget-object v1, p0, Lddv;->a:Lddw;

    .line 6
    .line 7
    iget v1, v1, Lddw;->e:I

    .line 8
    .line 9
    const-string v2, "onReceive"

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver$CallStateBroadCastReceiver"

    .line 12
    .line 13
    const-string v4, "RemoteInCallServiceSourceObserver.java"

    .line 14
    .line 15
    if-eq v0, v1, :cond_3

    .line 16
    .line 17
    sget-object v1, Lddw;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Llpe;

    .line 24
    .line 25
    const/16 v5, 0x96

    .line 26
    .line 27
    invoke-interface {v1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Llpe;

    .line 32
    .line 33
    iget-object v5, p0, Lddv;->a:Lddw;

    .line 34
    .line 35
    iget v5, v5, Lddw;->e:I

    .line 36
    .line 37
    const-string v6, "CallStateBroadCastReceiver.onReceive(): New state: %d. Current state: %d"

    .line 38
    .line 39
    invoke-interface {v1, v6, v0, v5}, Llpe;->x(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x4

    .line 43
    if-eq v0, v1, :cond_2

    .line 44
    .line 45
    const/4 v5, 0x7

    .line 46
    if-eq v0, v5, :cond_0

    .line 47
    .line 48
    sget-object p0, Lddw;->a:Llph;

    .line 49
    .line 50
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const/16 v1, 0xaa

    .line 57
    .line 58
    invoke-interface {p0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const-string v1, "CallStateBroadCastReceiver.onReceive(): Skipping call state: %d"

    .line 65
    .line 66
    invoke-interface {p0, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    iget-object v2, p0, Lddv;->a:Lddw;

    .line 71
    .line 72
    iget v2, v2, Lddw;->e:I

    .line 73
    .line 74
    if-ne v2, v1, :cond_1

    .line 75
    .line 76
    iget-object v1, p0, Lddv;->a:Lddw;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Lddw;->b(I)V

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lddv;->a:Lddw;

    .line 82
    .line 83
    iget-object p0, p0, Lddw;->d:Lcfa;

    .line 84
    .line 85
    invoke-interface {p0}, Lcfa;->e()V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void

    .line 89
    :cond_2
    iget-object v1, p0, Lddv;->a:Lddw;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Lddw;->b(I)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lddv;->a:Lddw;

    .line 95
    .line 96
    iget-object v0, p0, Lddw;->d:Lcfa;

    .line 97
    .line 98
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p0}, Lddw;->a()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    sget-object v2, Lddw;->b:Lchv;

    .line 107
    .line 108
    const/4 v3, 0x0

    .line 109
    invoke-interface {v0, v1, p0, v2, v3}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    sget-object v0, Lddw;->a:Llph;

    .line 114
    .line 115
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Llpe;

    .line 120
    .line 121
    const/16 v1, 0x8f

    .line 122
    .line 123
    invoke-interface {v0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Llpe;

    .line 128
    .line 129
    iget-object p0, p0, Lddv;->a:Lddw;

    .line 130
    .line 131
    const-string v1, "CallStateBroadCastReceiver.onReceive(): The state [%d] hasn\'t changed - skipping the event."

    .line 132
    .line 133
    iget p0, p0, Lddw;->e:I

    .line 134
    .line 135
    invoke-interface {v0, v1, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 136
    .line 137
    .line 138
    return-void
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
