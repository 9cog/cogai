.class final Lnuh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnih;


# instance fields
.field public a:Lnum;

.field final synthetic b:Lnun;


# direct methods
.method public constructor <init>(Lnun;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnuh;->b:Lnun;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a(Lngj;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lnuh;->b:Lnun;

    .line 2
    .line 3
    iget-boolean v0, v0, Lnun;->n:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v1, Lnun;->f:Ljava/util/logging/Logger;

    .line 8
    .line 9
    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 10
    .line 11
    iget-object v0, p0, Lnuh;->a:Lnum;

    .line 12
    .line 13
    iget-object v0, v0, Lnum;->a:Lnif;

    .line 14
    .line 15
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    const-string v4, "onSubchannelState"

    .line 20
    .line 21
    const-string v5, "Received health status {0} for subchannel {1}"

    .line 22
    .line 23
    const-string v3, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener"

    .line 24
    .line 25
    invoke-virtual/range {v1 .. v6}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lnuh;->a:Lnum;

    .line 29
    .line 30
    iput-object p1, v0, Lnum;->d:Lngj;

    .line 31
    .line 32
    iget-object p1, p0, Lnuh;->b:Lnun;

    .line 33
    .line 34
    iget-object p1, p1, Lnun;->i:Lnui;

    .line 35
    .line 36
    invoke-virtual {p1}, Lnui;->f()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    iget-object p1, p0, Lnuh;->a:Lnum;

    .line 43
    .line 44
    iget-object v0, p0, Lnuh;->b:Lnun;

    .line 45
    .line 46
    iget-object v1, v0, Lnun;->h:Ljava/util/Map;

    .line 47
    .line 48
    iget-object v0, v0, Lnun;->i:Lnui;

    .line 49
    .line 50
    invoke-virtual {v0}, Lnui;->b()Ljava/net/SocketAddress;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-ne p1, v0, :cond_0

    .line 59
    .line 60
    iget-object p1, p0, Lnuh;->b:Lnun;

    .line 61
    .line 62
    iget-object p0, p0, Lnuh;->a:Lnum;

    .line 63
    .line 64
    invoke-virtual {p1, p0}, Lnun;->i(Lnum;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void

    .line 68
    :cond_1
    sget-object v0, Lnun;->f:Ljava/util/logging/Logger;

    .line 69
    .line 70
    sget-object v1, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 71
    .line 72
    iget-object p0, p0, Lnuh;->a:Lnum;

    .line 73
    .line 74
    iget-object p0, p0, Lnum;->a:Lnif;

    .line 75
    .line 76
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    const-string v3, "onSubchannelState"

    .line 81
    .line 82
    const-string v4, "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy"

    .line 83
    .line 84
    const-string v2, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener"

    .line 85
    .line 86
    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void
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
