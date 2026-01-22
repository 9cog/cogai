.class public final synthetic Lhwu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lhxj;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lhxj;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhwu;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhwu;->a:Lhxj;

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
.method public final call()Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lhwu;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MobileDataDownload"

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Lhwu;->a:Lhxj;

    .line 9
    .line 10
    iget-object v0, p0, Lhxj;->c:Lkzi;

    .line 11
    .line 12
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const-string p0, "%s: Called schedulePeriodicTasksInternal when taskScheduler is not provided."

    .line 19
    .line 20
    invoke-static {p0, v2}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p0, Lhxj;->c:Lkzi;

    .line 25
    .line 26
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Licq;

    .line 31
    .line 32
    const/4 v6, 0x3

    .line 33
    sget-object v7, Lkyi;->a:Lkyi;

    .line 34
    .line 35
    const-string v3, "MDD.CHARGING.PERIODIC.TASK"

    .line 36
    .line 37
    const-wide/16 v4, 0x5460

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    invoke-virtual/range {v2 .. v7}, Licq;->b(Ljava/lang/String;JILkzi;)V

    .line 41
    .line 42
    .line 43
    sget-object v7, Lkyi;->a:Lkyi;

    .line 44
    .line 45
    const-string v3, "MDD.MAINTENANCE.PERIODIC.GCM.TASK"

    .line 46
    .line 47
    const-wide/32 v4, 0x15180

    .line 48
    .line 49
    .line 50
    invoke-virtual/range {v2 .. v7}, Licq;->b(Ljava/lang/String;JILkzi;)V

    .line 51
    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    sget-object v7, Lkyi;->a:Lkyi;

    .line 55
    .line 56
    const-string v3, "MDD.CELLULAR.CHARGING.PERIODIC.TASK"

    .line 57
    .line 58
    const-wide/16 v4, 0x5460

    .line 59
    .line 60
    invoke-virtual/range {v2 .. v7}, Licq;->b(Ljava/lang/String;JILkzi;)V

    .line 61
    .line 62
    .line 63
    const/4 v6, 0x2

    .line 64
    sget-object v7, Lkyi;->a:Lkyi;

    .line 65
    .line 66
    const-string v3, "MDD.WIFI.CHARGING.PERIODIC.TASK"

    .line 67
    .line 68
    invoke-virtual/range {v2 .. v7}, Licq;->b(Ljava/lang/String;JILkzi;)V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-object v1

    .line 72
    :cond_1
    iget-object p0, p0, Lhwu;->a:Lhxj;

    .line 73
    .line 74
    iget-object v0, p0, Lhxj;->c:Lkzi;

    .line 75
    .line 76
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_2

    .line 81
    .line 82
    const-string p0, "%s: Called cancelPeriodicTasksInternal when taskScheduler is not provided."

    .line 83
    .line 84
    invoke-static {p0, v2}, Liey;->h(Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    iget-object p0, p0, Lhxj;->c:Lkzi;

    .line 89
    .line 90
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Licq;

    .line 95
    .line 96
    const-string v0, "MDD.CHARGING.PERIODIC.TASK"

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Licq;->a(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "MDD.MAINTENANCE.PERIODIC.GCM.TASK"

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Licq;->a(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v0, "MDD.CELLULAR.CHARGING.PERIODIC.TASK"

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Licq;->a(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-string v0, "MDD.WIFI.CHARGING.PERIODIC.TASK"

    .line 112
    .line 113
    invoke-virtual {p0, v0}, Licq;->a(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :goto_1
    return-object v1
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
