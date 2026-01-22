.class public final synthetic Lgod;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;I)V
    .locals 0

    .line 1
    iput p3, p0, Lgod;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgod;->a:Ljava/lang/Object;

    iput-object p2, p0, Lgod;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lgoe;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p3, p0, Lgod;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgod;->b:Ljava/lang/Object;

    iput-object p2, p0, Lgod;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lgod;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lgod;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lgoe;

    .line 8
    .line 9
    iget-object v0, v0, Lgoe;->c:Legv;

    .line 10
    .line 11
    iget-object p0, p0, Lgod;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v0, p0}, Legv;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lgod;->b:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object p0, p0, Lgod;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lgoe;

    .line 24
    .line 25
    iget-object v1, p0, Lgoe;->k:Lnzn;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v2, v1, Lnzn;->c:Ljava/lang/Object;

    .line 30
    .line 31
    monitor-enter v2

    .line 32
    :try_start_0
    iget-object v3, v1, Lnzn;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    move-object v4, v0

    .line 41
    check-cast v4, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 42
    .line 43
    invoke-virtual {v1, v4}, Lnzn;->y(Landroid/view/textclassifier/TextClassificationSessionId;)Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v3, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 48
    .line 49
    .line 50
    iget-object v1, v1, Lnzn;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    monitor-exit v2

    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p0

    .line 62
    :cond_1
    :goto_0
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object v1, p0, Lgoe;->i:Lpz;

    .line 65
    .line 66
    iget-object v2, v1, Lpz;->b:Lkr;

    .line 67
    .line 68
    monitor-enter v2

    .line 69
    :try_start_1
    iget-object v3, v1, Lpz;->c:Lbdx;

    .line 70
    .line 71
    invoke-virtual {v3, v0}, Lbdx;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    iget v4, v1, Lpz;->a:I

    .line 78
    .line 79
    invoke-static {v0, v3}, Lpz;->e(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 v4, v4, -0x1

    .line 83
    .line 84
    iput v4, v1, Lpz;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    :cond_2
    monitor-exit v2

    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    invoke-static {v0, v3}, Lpz;->d(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object v1, p0, Lgoe;->e:Lbkp;

    .line 93
    .line 94
    check-cast v0, Landroid/view/textclassifier/TextClassificationSessionId;

    .line 95
    .line 96
    invoke-virtual {v0}, Landroid/view/textclassifier/TextClassificationSessionId;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v1, v0}, Lbkp;->a(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p0, Lgoe;->g:Llgq;

    .line 104
    .line 105
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    const/4 v1, 0x0

    .line 110
    :goto_1
    if-ge v1, v0, :cond_4

    .line 111
    .line 112
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    check-cast v2, Lgnx;

    .line 117
    .line 118
    invoke-interface {v2}, Lgnx;->b()V

    .line 119
    .line 120
    .line 121
    add-int/lit8 v1, v1, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :catchall_1
    move-exception p0

    .line 125
    monitor-exit v2

    .line 126
    throw p0

    .line 127
    :cond_4
    return-void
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
