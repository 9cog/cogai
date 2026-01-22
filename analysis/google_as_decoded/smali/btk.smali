.class public final synthetic Lbtk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lbtk;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbtk;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 7
    .line 8
    iput-object p2, p0, Lbtk;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget v0, p0, Lbtk;->c:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 4
    .line 5
    const-string v2, "AttentionCheckService.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const-string v3, "onCheckAttention"

    .line 18
    .line 19
    const/16 v4, 0x164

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
    const-string v1, "Camera was not closed properly. Timeout & close."

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lbtk;->b:Ljava/lang/Object;

    .line 33
    .line 34
    iget-object p0, p0, Lbtk;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 35
    .line 36
    check-cast v0, Lbdy;

    .line 37
    .line 38
    const/4 v1, 0x5

    .line 39
    invoke-virtual {p0, v0, v1}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e(Lbdy;I)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iget-object v0, p0, Lbtk;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Landroid/content/res/Configuration;

    .line 46
    .line 47
    invoke-static {v0}, Lhty;->b(Landroid/content/res/Configuration;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object p0, p0, Lbtk;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 52
    .line 53
    iget-boolean v3, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->y:Z

    .line 54
    .line 55
    if-eq v3, v0, :cond_2

    .line 56
    .line 57
    iput-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->y:Z

    .line 58
    .line 59
    sget-object v0, Lhtj;->d:Lhtj;

    .line 60
    .line 61
    invoke-static {p0, v0}, Lhtf;->b(Landroid/content/Context;Lhtj;)Lhti;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-nez v0, :cond_1

    .line 66
    .line 67
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 68
    .line 69
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Llpe;

    .line 74
    .line 75
    const-string v0, "onConfigurationChanged"

    .line 76
    .line 77
    const/16 v3, 0xd6

    .line 78
    .line 79
    invoke-interface {p0, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Llpe;

    .line 84
    .line 85
    const-string v0, "Can\'t read the camera specs"

    .line 86
    .line 87
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e:Lnco;

    .line 92
    .line 93
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Lhte;

    .line 98
    .line 99
    invoke-interface {p0, v0}, Lhte;->b(Lhti;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    return-void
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
