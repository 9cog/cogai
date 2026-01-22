.class final Lhku;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lhis;

.field final synthetic b:Lhkv;


# direct methods
.method public constructor <init>(Lhkv;Lhis;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lhku;->a:Lhis;

    .line 2
    .line 3
    iput-object p1, p0, Lhku;->b:Lhkv;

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
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lhku;->b:Lhkv;

    .line 2
    .line 3
    iget-object v1, v0, Lhkv;->e:Lhkw;

    .line 4
    .line 5
    iget-object v1, v1, Lhkw;->j:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v0, v0, Lhkv;->b:Lhki;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lhks;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v1, p0, Lhku;->a:Lhis;

    .line 19
    .line 20
    invoke-virtual {v1}, Lhis;->b()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, Lhku;->b:Lhkv;

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    iput-boolean v2, v1, Lhkv;->d:Z

    .line 30
    .line 31
    iget-object v1, v1, Lhkv;->a:Lhjo;

    .line 32
    .line 33
    invoke-interface {v1}, Lhjo;->h()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lhku;->b:Lhkv;

    .line 40
    .line 41
    invoke-virtual {p0}, Lhkv;->c()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    :try_start_0
    iget-object v1, p0, Lhku;->b:Lhkv;

    .line 46
    .line 47
    iget-object v1, v1, Lhkv;->a:Lhjo;

    .line 48
    .line 49
    invoke-interface {v1}, Lhjo;->c()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-interface {v1, v3, v2}, Lhjo;->l(Lhmh;Ljava/util/Set;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catch_0
    move-exception v1

    .line 59
    const-string v2, "GoogleApiManager"

    .line 60
    .line 61
    const-string v3, "Failed to get service from broker. "

    .line 62
    .line 63
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lhku;->b:Lhkv;

    .line 67
    .line 68
    iget-object p0, p0, Lhkv;->a:Lhjo;

    .line 69
    .line 70
    const-string v1, "Failed to get service from broker."

    .line 71
    .line 72
    invoke-interface {p0, v1}, Lhjo;->e(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, Lhis;

    .line 76
    .line 77
    const/16 v1, 0xa

    .line 78
    .line 79
    invoke-direct {p0, v1}, Lhis;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p0}, Lhks;->i(Lhis;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    invoke-virtual {v0, v1}, Lhks;->i(Lhis;)V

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
.end method
