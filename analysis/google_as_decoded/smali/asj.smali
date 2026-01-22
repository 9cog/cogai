.class public final synthetic Lasj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field public final synthetic a:Lask;


# direct methods
.method public synthetic constructor <init>(Lask;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lasj;->a:Lask;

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
.method public final a()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, Lasj;->a:Lask;

    .line 2
    .line 3
    iget-object v0, p0, Lask;->b:Landroid/content/Context;

    .line 4
    .line 5
    sget v1, Latv;->a:I

    .line 6
    .line 7
    invoke-static {v0}, Latt;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/app/job/JobScheduler;->cancelAll()V

    .line 12
    .line 13
    .line 14
    const-string v1, "jobscheduler"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/app/job/JobScheduler;

    .line 21
    .line 22
    invoke-static {v0, v1}, Latv;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Landroid/app/job/JobInfo;

    .line 49
    .line 50
    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-static {v1, v2}, Latv;->f(Landroid/app/job/JobScheduler;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object v0, p0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    move-object v1, v0

    .line 65
    check-cast v1, Laxj;

    .line 66
    .line 67
    iget-object v2, v1, Laxj;->a:Lagp;

    .line 68
    .line 69
    invoke-virtual {v2}, Lagp;->o()V

    .line 70
    .line 71
    .line 72
    iget-object v2, v1, Laxj;->h:Lagz;

    .line 73
    .line 74
    invoke-virtual {v2}, Lagz;->d()Lakg;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    :try_start_0
    move-object v3, v0

    .line 79
    check-cast v3, Laxj;

    .line 80
    .line 81
    iget-object v3, v3, Laxj;->a:Lagp;

    .line 82
    .line 83
    invoke-virtual {v3}, Lagp;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 84
    .line 85
    .line 86
    :try_start_1
    invoke-virtual {v2}, Lakg;->a()V

    .line 87
    .line 88
    .line 89
    move-object v3, v0

    .line 90
    check-cast v3, Laxj;

    .line 91
    .line 92
    iget-object v3, v3, Laxj;->a:Lagp;

    .line 93
    .line 94
    invoke-virtual {v3}, Lagp;->s()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    :try_start_2
    check-cast v0, Laxj;

    .line 98
    .line 99
    iget-object v0, v0, Laxj;->a:Lagp;

    .line 100
    .line 101
    invoke-virtual {v0}, Lagp;->q()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 102
    .line 103
    .line 104
    iget-object v0, v1, Laxj;->h:Lagz;

    .line 105
    .line 106
    invoke-virtual {v0, v2}, Lagz;->f(Lakg;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lask;->c:Laot;

    .line 110
    .line 111
    iget-object v1, p0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 112
    .line 113
    iget-object p0, p0, Lask;->e:Ljava/util/List;

    .line 114
    .line 115
    invoke-static {v0, v1, p0}, Larm;->a(Laot;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Locn;->a:Locn;

    .line 119
    .line 120
    return-object p0

    .line 121
    :catchall_0
    move-exception p0

    .line 122
    :try_start_3
    check-cast v0, Laxj;

    .line 123
    .line 124
    iget-object v0, v0, Laxj;->a:Lagp;

    .line 125
    .line 126
    invoke-virtual {v0}, Lagp;->q()V

    .line 127
    .line 128
    .line 129
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 130
    :catchall_1
    move-exception p0

    .line 131
    iget-object v0, v1, Laxj;->h:Lagz;

    .line 132
    .line 133
    invoke-virtual {v0, v2}, Lagz;->f(Lakg;)V

    .line 134
    .line 135
    .line 136
    throw p0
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
